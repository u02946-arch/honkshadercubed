# Chaos Cubed - scaffold for honkshadercubed

This repository branch contains a scaffold for the Chaos Cubed Fabric mod (Minecraft 1.26.2).

Contents pushed:
- build.gradle (scaffold)
- settings.gradle
- src/main/java/... Java scaffold classes
  - ChaosCubedMod.java (entrypoint)
  - ShaderInjector.java (ResourceReloadListener scaffold)
  - CloudVoxelGenerator.java (voxel generator stub)
- src/main/resources/chaos_cubed.glsl (GLSL utilities include)
- src/main/resources/fabric.mod.json

How to build
1. This scaffold does not include Fabric Loom configuration or the Gradle wrapper. To build:
   - Install Fabric Loom and the correct mappings into build.gradle (see Fabric documentation).
   - Add the Gradle wrapper or run with your local Gradle installation.
2. Run ./gradlew build to produce build/libs/chaoscubed-0.1.0.jar (after adding proper Loom config).

Notes
- This is an initial scaffold. The ShaderInjector is a safe demonstration and does not rewrite shader sources yet.
- For Iris compatibility, additional hooks and careful shader parsing are required. Use the chaos_cubed.glsl utilities as the injected include.

Next steps I can take for you
- Expand the ShaderInjector to safely patch shaders on-resource-load and provide per-shader rules.
- Add full Fabric Loom build configuration for 1.26.2 and a working dev environment.
- Implement GPU texture upload code for cloud voxels and shader examples for water/fog/cloud integration.

If you'd like me to continue, tell me which step to do next and I will push updates to this branch.
