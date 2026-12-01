# Iris Extra

Iris Extra is a mod that aims to add additional features to Iris as well as backport fixes and improvements to older versions.

## Features:

| Feature                                                          | Description                                                                                                             | Version           | Credits | Toggleable |
|------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------|-------------------|---------|------------|
| Shadow Culling                                                   | Allows for back face culling to be enabled for shadows, which can improve performance and visuals in some cases         | All               | maDU59_ | ✅         |
| Shadow Caching                                                   | Adds shadow caching, allowing the user to choose how often the shadow map is updated to improve performance             | All               | maDU59_ | ✅         |
| Shadow Optimization                                              | Adds optimizations from [Faster Iris Shadow Mapper](https://modrinth.com/mod/fism) to improve performance               | 1.21.11 and older | maDU59_ | ✅         |
| Custom Defines                                                   | Adds custom defines so that shaders can improve mod compatibility, mods can use the provided API to register their owns | All               | maDU59_ | ✅         |
| Custom Uniforms                                                  | Adds custom uniforms so that shaders can access more data, mods can use the provided API to register their owns         | All               | maDU59_ | ✅         |
| Backports [#3328](https://github.com/IrisShaders/Iris/pull/3328) | Fixes wrong VertexFormatElement of at_midBlock for the vanilla terrain format                                           | 1.21.11 and older | fayer3  | ❌         |
| Backports [#3328](https://github.com/IrisShaders/Iris/pull/3328) | Fix mc_Entity being zero on the vanilla and core shader paths                                                           | 1.21.11 and older | wVibzz  | ❌         |