package fr.madu59.irisextra.client.uniforms;

import fr.madu59.irisextra.api.client.defines.CustomDefineRegistryAPI;
import fr.madu59.irisextra.client.defines.CustomDefineRegistry;
import net.irisshaders.iris.gl.uniform.FloatSupplier;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.irisshaders.iris.gl.uniform.UniformType;
import net.irisshaders.iris.gl.uniform.UniformUpdateFrequency;
import org.joml.*;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.*;

public final class CustomUniformRegistry {
    private static final List<Consumer<UniformHolder>> REGISTRATIONS = new CopyOnWriteArrayList<>();

    public static void floatUniform(String name, UniformUpdateFrequency frequency, FloatSupplier supplier) {
        REGISTRATIONS.add(holder -> holder.uniform1f(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void floatUniform(String name, UniformUpdateFrequency frequency, IntSupplier supplier) {
        REGISTRATIONS.add(holder -> holder.uniform1f(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void floatUniform(String name, UniformUpdateFrequency frequency, DoubleSupplier supplier) {
        REGISTRATIONS.add(holder -> holder.uniform1f(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void intUniform(String name, UniformUpdateFrequency frequency, IntSupplier supplier) {
        REGISTRATIONS.add(holder -> holder.uniform1i(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void boolUniform(String name, UniformUpdateFrequency frequency, BooleanSupplier supplier) {
        REGISTRATIONS.add(holder -> holder.uniform1b(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void vec2fUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector2f> supplier) {
        REGISTRATIONS.add(holder -> holder.uniform2f(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void vec2iUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector2i> supplier) {
        REGISTRATIONS.add(holder -> holder.uniform2i(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void vec3fUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector3f> supplier) {
        REGISTRATIONS.add(holder -> holder.uniform3f(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void vec3iUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector3i> supplier) {
        REGISTRATIONS.add(holder -> holder.uniform3i(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void truncatedVec3fUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector4f> supplier) {
        REGISTRATIONS.add(holder -> holder.uniformTruncated3f(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void vec3dUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector3d> supplier) {
        REGISTRATIONS.add(holder -> holder.uniform3d(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void vec4fUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector4f> supplier) {
        REGISTRATIONS.add(holder -> holder.uniform4f(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void vec4fArrayUniform(String name, UniformUpdateFrequency frequency, Supplier<float[]> supplier) {
        REGISTRATIONS.add(holder -> holder.uniform4fArray(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void matrixUniform(String name, UniformUpdateFrequency frequency, Supplier<Matrix4fc> supplier) {
        REGISTRATIONS.add(holder -> holder.uniformMatrix(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void matrix3Uniform(String name, UniformUpdateFrequency frequency, Supplier<Matrix3fc> supplier) {
        REGISTRATIONS.add(holder -> holder.uniformMatrix3(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void matrixFromArrayUniform(String name, UniformUpdateFrequency frequency, Supplier<float[]> supplier) {
        REGISTRATIONS.add(holder -> holder.uniformMatrixFromArray(frequency, name, supplier));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void externallyManagedUniform(String name, UniformType type) {
        REGISTRATIONS.add(holder -> holder.externallyManagedUniform(name, type));
        CustomDefineRegistryAPI.registerDefine("CUSTOM_UNIFORM_" + name.toUpperCase() + "_REGISTERED");
    }

    public static void applyTo(UniformHolder holder) {
        for(Consumer<UniformHolder> uniform : REGISTRATIONS) {
            uniform.accept(holder);
        }
    }
}