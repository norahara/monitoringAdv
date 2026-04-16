FROM postgres:15
WORKDIR /app
COPY init.sql /docker-entrypoint-initdb.d/
EXPOSE 5432