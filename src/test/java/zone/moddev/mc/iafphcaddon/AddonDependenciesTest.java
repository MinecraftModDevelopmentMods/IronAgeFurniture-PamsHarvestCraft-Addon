package zone.moddev.mc.iafphcaddon;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.versioning.ArtifactVersion;
import net.minecraftforge.fml.common.versioning.DefaultArtifactVersion;
import net.minecraftforge.fml.common.versioning.VersionParser;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class AddonDependenciesTest {
	private final Mod addon = IafPhcAddon.class.getAnnotation(Mod.class);
	private final List<String> rules = Arrays.asList(addon.dependencies().split(";"));

	@Test
	public void forgeReportsTheBuildVersion() throws IOException {
		Properties build = new Properties();

		try (InputStream stream = Files.newInputStream(Paths.get("gradle.properties"))) {
			build.load(stream);
		}

		assertEquals(build.getProperty("mod_id"), addon.modid());
		assertEquals(build.getProperty("mod_name"), addon.name());
		assertEquals(build.getProperty("mod_version"), addon.version());
	}

	@Test
	public void displaysRequireCoreFurnitureAndHarvestCraft() {
		assertEquals("[1.10.2]", addon.acceptedMinecraftVersions());
		assertEquals(4, rules.size());
		assertTrue(rules.contains("required-after:skysfurniturecore@[0.1.0.110021]"));
		assertTrue(rules.contains("required-after:harvestcraft"));

		ArtifactVersion furniture = dependency("required-after:ironagefurniture");
		assertTrue(accepts(furniture, "0.5.0.110021"));
		assertTrue(accepts(furniture, "0.5.1.110021"));
		assertTrue(accepts(furniture, "0.5.12.110021"));
		assertFalse(accepts(furniture, "0.4.0.110021"));
		assertFalse(accepts(furniture, "0.6.0.110021"));
	}

	@Test
	public void brewingIsOptionalAndAcceptsPatchUpdates() {
		ArtifactVersion brewing = dependency("after:ironagebrewing");
		assertTrue(accepts(brewing, "0.1.0.110021"));
		assertTrue(accepts(brewing, "0.1.1.110021"));
		assertTrue(accepts(brewing, "0.1.12.110021"));
		assertFalse(accepts(brewing, "0.2.0.110021"));
	}

	private ArtifactVersion dependency(String prefix) {
		for (String rule : rules) {
			if (rule.startsWith(prefix + "@")) {
				return VersionParser.parseVersionReference(rule.substring(rule.indexOf(':') + 1));
			}
		}

		throw new AssertionError("Missing Forge dependency " + prefix);
	}

	private static boolean accepts(ArtifactVersion requirement, String version) {
		return requirement.containsVersion(new DefaultArtifactVersion(requirement.getLabel(), version));
	}
}
