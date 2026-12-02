JAVA_HOME ?= /usr/lib/jvm/java-8-openjdk-amd64
export JAVA_HOME
export PATH := $(JAVA_HOME)/bin:$(PATH)

.PHONY: build clean test server refresh release

build:
	./gradlew build

clean:
	./gradlew clean

test:
	./gradlew test

server:
	./gradlew runServer

refresh:
	git checkout develop
	git pull
	git checkout master
	git pull

release:
	git checkout develop
	git push
	git checkout master
	git push
