package com.ops.miniproject.docker_cloud

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class DockerCloudApplication

fun main(args: Array<String>) {
	runApplication<DockerCloudApplication>(*args)
}
