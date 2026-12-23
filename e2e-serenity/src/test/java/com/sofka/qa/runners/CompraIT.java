package com.sofka.qa.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "classpath:features",
    glue = "com.sofka.qa.steps",
    plugin = {"pretty"},
    monochrome = true
)
public class CompraIT {}
