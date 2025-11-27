package com.stockbit.qa.runner; // Baris 1

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions; // Baris 5 (dan 6)

// Baris 7: Dimulai dengan Annotation @RunWith (BUKAN illegal start of expression)
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features", 
    glue = {"com.stockbit.qa.stepdefs"},       
    plugin = {"pretty", "html:target/cucumber-reports.html"}, 
    tags = "@SmokeTest or @E2E_Shopping", // Pastikan tags Anda sudah benar
    monochrome = true
)
public class TestRunner {
    // Kelas ini kosong; hanya berfungsi sebagai entry point untuk Maven/JUnit
}