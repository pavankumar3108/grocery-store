FROM mysql/mysql-server:5.7

EXPOSE 3306

ENV MYSQL_USER=root

ENV MYSQL_ROOT_PASSWORD=root

COPY schema.sql /docker-entrypoint-initdb.d/

COPY sample-data.sql /docker-entrypoint-initdb.d/
