# Iris Extra

Iris Extra is a mod that aims to add additional features to Iris including:
- New features not in Iris
- Performance improvements
- Fixes backported from newer Iris versions
- Improvements from newer Iris versions

It is compatible and has no overlapping feature with [Iris & Occulus Additions](https://modrinth.com/mod/irisadditions)

## Features:

| Feature                                                          | Description                                                                                                             | Version           | Credits | Toggleable |
|------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------|-------------------|---------|------------|
| Shadow Culling                                                   | Enables back face culling when rendering shadows, which can improve performance and visuals in some cases               | All               | maDU59_ | ✅         |
| Shadow Caching                                                   | Adds shadow caching, allowing the user to choose how often the shadow map is updated to improve performance             | All               | maDU59_ | ✅         |
| Shadow Optimization                                              | Adds optimizations from [Faster Iris Shadow Mapper](https://modrinth.com/mod/fism) to improve performance               | 1.21.11 and older | maDU59_ | ✅         |
| Custom Defines                                                   | Adds custom defines so that shaders can improve mod compatibility, mods can use the provided API to register their owns | All               | maDU59_ | ✅         |
| Custom Uniforms                                                  | Adds custom uniforms so that shaders can access more data, mods can use the provided API to register their owns         | All               | maDU59_ | ✅         |
| Backports [#3328](https://github.com/IrisShaders/Iris/pull/3328) | Fixes wrong VertexFormatElement of at_midBlock for the vanilla terrain format                                           | 1.21.11 and older | fayer3  | ❌         |
| Backports [#3328](https://github.com/IrisShaders/Iris/pull/3328) | Fix mc_Entity being zero on the vanilla and core shader paths                                                           | 1.21.11 and older | wVibzz  | ❌         |

---

## Showcase

### Shadow Culling
Back face culling during shadow rendering skips unnecessary geometry facing away from the light source, improving FPS and fixing some visual artifacts on cutout terrain.

![Shadow Culling Example](https://cdn.modrinth.com/data/dcTxz7he/images/24c536ee1d8e6818d0fee465314f4b91c7325083.gif)