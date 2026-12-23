Feature: Inicio de sesion en DemoBlaze

  Background:
    * url baseUrl
    * def UUID = Java.type('java.util.UUID')
    * def username = 'sofka_qa_' + UUID.randomUUID().toString().replace(/-/g, '')
    * def password = 'SofkaQA2026'
    * def isEmpty = function(r){ return r == null || (typeof r == 'string' && (r.trim() == '' || r.trim() == '""')) }

    Given path 'signup'
    And request { username: '#(username)', password: '#(password)' }
    When method post
    Then status 200
    And assert isEmpty(response)

  @API03
  Scenario: Login con usuario y password correctos
    Given path 'login'
    And request { username: '#(username)', password: '#(password)' }
    When method post
    Then status 200
    And match response == '#string'
    * def loginResponse = response.trim().replace(/^"|"$/g, '')
    And assert loginResponse.indexOf('Auth_token:') == 0
    And assert loginResponse.substring(11).trim().length > 0

  @API04
  Scenario: Login con usuario y password incorrectos
    Given path 'login'
    And request { username: '#(username)', password: 'PasswordIncorrecto2026' }
    When method post
    Then status 200
    * print 'Respuesta password incorrecto:', response
    And match response.errorMessage == 'Wrong password.'

    Given path 'login'
    And request { username: '#(username + "_invalid")', password: 'PasswordIncorrecto2026' }
    When method post
    Then status 200
    * print 'Respuesta usuario inexistente:', response
    And match response.errorMessage == 'User does not exist.'