package ma.smet;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import org.junit.jupiter.api.Test;
class ArchitectureTest {
    private final JavaClasses classes = new ClassFileImporter()
            .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
            .importPackages("ma.smet");
    @Test
    void pasDeCycleEntreModules() {
        slices().matching("ma.smet.(*)..").should().beFreeOfCycles().check(classes);
    }
    @Test
    void metierSansFramework() {
        noClasses().that().resideInAPackage("..metier..")
                .should().dependOnClassesThat().resideInAPackage("org.springframework..")
                .check(classes);
    }
    @Test
    void metierSansAdaptateurs() {
        noClasses().that().resideInAPackage("..metier..")
                .should().dependOnClassesThat().resideInAPackage("..adaptateurs..")
                .check(classes);
    }
}