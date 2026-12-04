# Вариант 11 — Jenkins и GitHub Actions

Java-исходники восстановлены из all_code Java.docx.pdf. Maven POM составлен заново; версии отдельных плагинов отличаются от методички (фиксированные версии 3.5.3 и 0.8.13), Actions v4 для совместимости. Полный Maven/CI запуск требует сети и инфраструктуры.

## Jenkins
1. Установить JDK 21, Maven, Git, Jenkins; подключить Windows Agent с меткой `windows-java21-agent`; проверить PATH именно агента.
2. В Manage Jenkins → Plugins установить Git, Pipeline, JUnit, Mailer, Credentials Binding, Timestamper. Настроить SMTP в System → E-mail Notification и проверить тестовое письмо. Создать Secret text с ID `ci-notify-email` и реальным адресом согласованного учебного канала. Не хранить пароль SMTP в Jenkinsfile.
3. Создать Pipeline script from SCM, выбрать Git, указать URL своего репозитория, ветку main и Jenkinsfile. Build Now; проверить Console Output, Test Result, Artifacts и получение письма. При ошибке SMTP лог содержит предупреждение, но статус сборки не подменяется.
4. Для отрицательного сценария временно заменить ожидаемый NORMAL на HIGH в тесте createAssignsIdNormalizesTextAndDefaultsPriority, закоммитить и отправить в feature-ветку или рабочую ветку задания. Проверить FAILURE, наличие отчёта, отсутствие нового JAR и уведомление. Восстановить тест отдельным коммитом.

## GitHub Actions
1. Создать репозиторий и отправить проект в main. Actions → Java Application CI → Run workflow → run_docker=true.
2. Проверить verify, два артефакта, docker-build-smoke-test, HTTP 200 и docker-diagnostics. Проверить запуск с run_docker=false: Docker Job skipped.
3. Для отрицательного сценария временно изменить URL в scripts/docker-smoke.sh на /missing; при ручном запуске проверка готовности завершится ненулевым кодом, логи сохранятся, контейнер будет удалён. Вернуть URL.

Локально: `mvn -B -ntp clean verify`, затем `docker build -t task-manager-cicd:ci .`, `bash scripts/docker-smoke.sh`, `docker logs task-manager-ci`, `docker rm -f task-manager-ci` (Linux/WSL, curl и python3). Порт 8080 должен быть свободен.
