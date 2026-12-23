Feature: Registro de usuarios en DemoBlaze

  Background:
    * url baseUrl
    * def UUID = Java.type('java.util.UUID')
    * def username = 'sofka_qa_' + UUID.randomUUID().toString().replace(/-/g, '')
    * def password = 'SofkaQA2026'
    * def isEmpty = function(r){ return r == null || (typeof r == 'string' && (r.trim() == '' || r.trim() == '""')) }

  @API01
  Scenario: Crear un nuevo usuario
    Given path 'signup'
    And request { username: '#(username)', password: '#(password)' }
    When method post
    Then status 200
    * print 'Respuesta signup:', response
    And assert isEmpty(response)

  @API02
  Scenario: Intentar crear un usuario existente
    Given path 'signup'
    And request { username: '#(username)', password: '#(password)' }
    When method post
    Then status 200
    And assert isEmpty(response)

    Given path 'signup'
    And request { username: '#(username)', password: '#(password)' }
    When method post
    Then status 200
    * print 'Respuesta usuario duplicado:', response
    And match response.errorMessage == 'This user already exist.'