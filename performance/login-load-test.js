import http from 'k6/http';
import { check } from 'k6';
import { SharedArray } from 'k6/data';
import { Rate } from 'k6/metrics';
import exec from 'k6/execution';

const users = new SharedArray('users', function () {
    return open('./data/users.csv')
        .trim()
        .split(/\r?\n/)
        .slice(1)
        .map(line => {
            const [user, passwd] = line.split(',');
            return { user, passwd };
        });
});

const loginErrors = new Rate('login_errors');

export const options = {
    scenarios: {
        login_load: {
            executor: 'constant-arrival-rate',
            rate: 20,
            timeUnit: '1s',
            duration: '60s',
            preAllocatedVUs: 40,
            maxVUs: 100,
        },
    },

    thresholds: {
        http_req_duration: ['max<=1500'],
        http_req_failed: ['rate<0.03'],
        login_errors: ['rate<0.03'],
        dropped_iterations: ['count==0'],
        http_reqs: ['count>=1200'],
    },
};

export default function () {
    const index =
        exec.scenario.iterationInTest % users.length;

    const user = users[index];

    const payload = JSON.stringify({
        username: user.user,
        password: user.passwd,
    });

    const params = {
        headers: {
            'Content-Type': 'application/json',
        },
        timeout: '60s',
        redirects: 0,
    };

    const response = http.post(
        __ENV.BASE_URL + '/auth/login',
        payload,
        params
    );

    let validToken = false;

    try {
        const token = response.json('token');

        validToken =
            typeof token === 'string' &&
            token.trim().length > 0;
    } catch (error) {
        validToken = false;
    }

    const success = check(response, {
        'HTTP status is 201': r => r.status === 201,
        'Authentication token generated': () => validToken,
    });

    loginErrors.add(!success);

    check(response, {
        'Response time <= 1500 ms':
            r => r.timings.duration <= 1500,
    });
}

export function handleSummary(data) {
    return {
        'reports/summary.json':
            JSON.stringify(data, null, 2),
    };
}
