package info.solidsoft.gradle.pitest.functional

import groovy.transform.CompileDynamic
import nebula.test.functional.ExecutionResult
import spock.lang.Issue

@CompileDynamic
class Junit6FunctionalSpec extends AbstractPitestFunctionalSpec {

    @Issue("https://github.com/szpak/gradle-pitest-plugin/pull/404")
    void "should resolve launcher version with Spring dependency management and JUnit 6"() {
        given:
            copyResources("testProjects/junit6spring", "")
        when:
            ExecutionResult result = runTasks('pitest')
        then:
            !result.standardError.contains("Build failed with an exception")
            !result.failure
            result.wasExecuted('pitest')
            result.standardOutput.contains('Generated 1 mutations Killed 1 (100%)')
    }

}
