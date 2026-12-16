package com.teamtasks;


import io.micronaut.http.annotation.*;

@Controller("/teamTasks")
public class TeamTasksController {

    @Get(uri="/", produces="text/plain")
    public String index() {
        return "Example Response";
    }
}