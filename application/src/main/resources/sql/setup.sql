
CREATE
    DATABASE warehousing;
GRANT ALL
    ON warehousing.* TO 'user'@'%';
GRANT SHOW
    DATABASES ON *.* TO 'user'@'%';
FLUSH
    PRIVILEGES;

CREATE
    DATABASE landside;
GRANT ALL
    ON landside.* TO 'user'@'%';
GRANT SHOW
    DATABASES ON *.* TO 'user'@'%';
FLUSH
    PRIVILEGES;