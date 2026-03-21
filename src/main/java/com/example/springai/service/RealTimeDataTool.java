package com.example.springai.service;

@Component
public class RealTimeDataTool {

     @Autowired
    private RestTemplate restTemplate;

    @Tool(description = "Get current weather for a given city")
    public String getWhetherInformation(@ToolParam(description = "City name like Bangalore , London") String city) {
        System.out.println("TOOL Calling : -- Fetching weather information for city: " + city);
        return restTemplate
                .getForObject("https://api.weatherapi.com/v1/current.json?q=" + city + "&key=cbadb6cabe224ddd864182546261803", String.class);
    }

    @Tool(description = "Get current time, local time, timezone or clock details for any city")
    public String getTimezoneInformation(@ToolParam(description = "City name like Bangalore , London") String city) {
        System.out.println("TOOL Calling : -- Fetching timezone information for city: " + city);
        return restTemplate
                .getForObject("https://api.weatherapi.com/v1/timezone.json?q=" + city + "&key=cbadb6cabe224ddd864182546261803", String.class);
    }

}
