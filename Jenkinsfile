pipeline {
    agent any

    parameters {
        choice(
                name: "TEST_NAME",
                choices: [
                        'FirstTest',
                        'FirstTest#checkExampleDomainTest',
                        'FirstTest#wrongPasswordTest'
                ],
                description: 'Выбрать класс или отдельный тест для запуска тестов'
        )
    }


    triggers {
        cron('H * * * *')
    }

    stages {
        stage('Checkout') {
            steps {
                echo 'Качаем актуальный код с гитхаба'
                checkout scm
            }
        }

        stage('Запуск фронт тестов') {
            steps {
                echo "запускаем тесты: ${params.TEST_NAME}"
                sh "mvn clean test -Dtest=${params.TEST_NAME}"
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
        }
        success {
            echo 'Все тесты прошли успешно'
        }
        failure {
            echo 'Обнаружены упавшие тесты. Проверьте отчет JUnit'
        }
    }
}