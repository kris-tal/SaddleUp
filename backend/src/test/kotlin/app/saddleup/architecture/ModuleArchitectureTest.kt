package app.saddleup.architecture

import com.tngtech.archunit.core.importer.ImportOption
import com.tngtech.archunit.junit.AnalyzeClasses
import com.tngtech.archunit.junit.ArchTest
import com.tngtech.archunit.lang.ArchRule
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses
import com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices

@AnalyzeClasses(
    packages = ["app.saddleup"],
    importOptions = [ImportOption.DoNotIncludeTests::class]
)
class ModuleArchitectureTest {

    private val businessModules = listOf(
        "account",
        "stable",
        "horse",
        "membership",
        "reservation"
    )

    @ArchTest
    val modulesShouldBeFreeOfCycles: ArchRule =
        slices()
            .matching("app.saddleup.(*)..")
            .should().beFreeOfCycles()
            .allowEmptyShould(true)

    @ArchTest
    val domainShouldNotDependOnApplicationOrAdapters: ArchRule =
        noClasses()
            .that().resideInAPackage("app.saddleup.*.domain..")
            .should().dependOnClassesThat()
            .resideInAnyPackage(
                "app.saddleup.*.application..",
                "app.saddleup.*.adapter.."
            )
            .allowEmptyShould(true)

    @ArchTest
    val applicationShouldNotDependOnAdapters: ArchRule =
        noClasses()
            .that().resideInAPackage("app.saddleup.*.application..")
            .should().dependOnClassesThat()
            .resideInAPackage("app.saddleup.*.adapter..")
            .allowEmptyShould(true)

    @ArchTest
    val webAdaptersShouldNotDependOnPersistenceAdapters: ArchRule =
        noClasses()
            .that().resideInAPackage("app.saddleup.*.adapter.web..")
            .should().dependOnClassesThat()
            .resideInAPackage("app.saddleup.*.adapter.persistence..")
            .allowEmptyShould(true)

    @ArchTest
    val persistenceAdaptersShouldNotDependOnWebAdapters: ArchRule =
        noClasses()
            .that().resideInAPackage("app.saddleup.*.adapter.persistence..")
            .should().dependOnClassesThat()
            .resideInAPackage("app.saddleup.*.adapter.web..")
            .allowEmptyShould(true)

    @ArchTest
    val internalLibraryShouldNotDependOnBusinessModules: ArchRule =
        noClasses()
            .that().resideInAPackage("app.saddleup.lib..")
            .should().dependOnClassesThat()
            .resideInAnyPackage(
                *businessModules
                    .map { "app.saddleup.$it.." }
                    .toTypedArray()
            )
            .allowEmptyShould(true)

    @ArchTest
    val businessModulesShouldNotDependOnSecurity: ArchRule =
        noClasses()
            .that().resideInAnyPackage(
                *businessModules
                    .map { "app.saddleup.$it.." }
                    .toTypedArray()
            )
            .should().dependOnClassesThat()
            .resideInAPackage("app.saddleup.security..")
            .allowEmptyShould(true)

    @ArchTest
    val modulesShouldOnlyExposePublicApi: ArchRule =
        businessModules
            .map { module ->
                noClasses()
                    .that().resideOutsideOfPackage(
                        "app.saddleup.$module.."
                    )
                    .should().dependOnClassesThat()
                    .resideInAnyPackage(
                        "app.saddleup.$module.domain..",
                        "app.saddleup.$module.application..",
                        "app.saddleup.$module.adapter.."
                    )
                    .allowEmptyShould(true)
            }
            .reduce { combined, rule ->
                com.tngtech.archunit.lang.CompositeArchRule
                    .of(combined)
                    .and(rule)
            }
}