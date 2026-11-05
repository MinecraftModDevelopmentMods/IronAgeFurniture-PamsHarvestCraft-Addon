# Iron Age Furniture: Pam's HarvestCraft Add-on

Unreleased local 1.10.2 prototype. Requires Iron Age Furniture 0.5 and Pam's HarvestCraft. It contributes surface-food descriptions independently of Iron Age Brewing; when brewing is installed it adds ingredient alternatives and recipes before the brewing catalogue is finalised. No HarvestCraft classes, models, or artwork are redistributed.

Build with Java 17 and the checked-in Gradle wrapper; output classes target
Java 8. The build defaults to the active IAF110 and IAB110 development JARs;
`-PiafDeobfJar=<path>` and `-PiabDeobfJar=<path>` override those locations.
It verifies HarvestCraft 1.10.2j (CurseForge project 221857, file 2428363)
as a fixture; `-PharvestCraftJar=<path>` accepts the same verified bytes.
No dependency is bundled. The optional IAB bridge is loaded only when IAB
is present.

Run `gradlew check build javadoc auditArtifacts` to produce and audit the
runtime, sources and Javadoc JARs. No CurseForge project ID, release or
public artwork is assigned to this candidate.
