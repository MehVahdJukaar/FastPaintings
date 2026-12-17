plugins {
    id("com.possible-triangle.common")
}

common {
    neoformVersion = providers.gradleProperty("neoform_version").get()
    accessWidener()
}

