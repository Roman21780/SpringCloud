# Проверка работы сервера:

После запуска сервера проверка эндпоинтов:

http://localhost:8888/{application}/{profile}

Например:

http://localhost:8888/config-client/dev

http://localhost:8888/config-client/prod

Должен вернуть конфигурацию из вашего репозитория.

# Проверка работы клиента:

Запустите config-client с разными профилями (изменяя spring.profiles.active в bootstrap.properties)

Проверьте эндпоинты клиента:

http://localhost:8080/message

http://localhost:8080/profile

http://localhost:8080/app-name