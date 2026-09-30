# Iron Age Furniture: Pam's HarvestCraft Add-on

Unreleased local 1.10.2 prototype. Requires Iron Age Furniture 0.5 and Pam's HarvestCraft. It contributes surface-food descriptions independently of Iron Age Brewing; when brewing is installed it adds ingredient alternatives and recipes before the brewing catalogue is finalised. No HarvestCraft classes, models, or artwork are redistributed.

Build with Java 17 and the checked-in Gradle wrapper; output classes target
Java 8. The build expects local IAF and IAB deobfuscated JARs, plus a
HarvestCraft JAR whose SHA-256 matches `gradle.properties`. On another
machine pass `-PiafDeobfJar=<path>`, `-PiabDeobfJar=<path>` and
`-PharvestCraftJar=<path>`. All three are compile-only and excluded from
the addon JAR. The optional IAB bridge is loaded only when IAB is present.

Run `gradlew check build javadoc auditArtifacts` to produce and audit the
runtime, sources and Javadoc JARs. No CurseForge project ID, release or
public artwork is assigned to this candidate.
