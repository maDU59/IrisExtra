package fr.madu59.irisextra.api.client.uniforms;

import fr.madu59.irisextra.client.uniforms.CustomUniformRegistry;
import net.irisshaders.iris.gl.uniform.FloatSupplier;
import net.irisshaders.iris.gl.uniform.UniformType;
import net.irisshaders.iris.gl.uniform.UniformUpdateFrequency;
import org.joml.*;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class CustomUniformRegistryAPI {
    /**
     * Registers a float uniform from a {@link FloatSupplier}.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the float value
     * @since 1.0.0
     */
    public static void floatUniform(String name, UniformUpdateFrequency frequency, FloatSupplier supplier) {
        CustomUniformRegistry.floatUniform(name, frequency, supplier);
    }

    /**
     * Registers a float uniform from an {@link IntSupplier}.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the integer value converted to float
     * @since 1.0.0
     */
    public static void floatUniform(String name, UniformUpdateFrequency frequency, IntSupplier supplier) {
        CustomUniformRegistry.floatUniform(name, frequency, supplier);
    }

    /**
     * Registers a float uniform from a {@link DoubleSupplier}.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the double value converted to float
     * @since 1.0.0
     */
    public static void floatUniform(String name, UniformUpdateFrequency frequency, DoubleSupplier supplier) {
        CustomUniformRegistry.floatUniform(name, frequency, supplier);
    }

    /**
     * Registers an integer uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the integer value
     * @since 1.0.0
     */
    public static void intUniform(String name, UniformUpdateFrequency frequency, IntSupplier supplier) {
        CustomUniformRegistry.intUniform(name, frequency, supplier);
    }

    /**
     * Registers a boolean uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the boolean value
     * @since 1.0.0
     */
    public static void boolUniform(String name, UniformUpdateFrequency frequency, BooleanSupplier supplier) {
        CustomUniformRegistry.boolUniform(name, frequency, supplier);
    }

    /**
     * Registers a 2-component float vector uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Vector2f} value
     * @since 1.0.0
     */
    public static void vec2fUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector2f> supplier) {
        CustomUniformRegistry.vec2fUniform(name, frequency, supplier);
    }

    /**
     * Registers a 2-component integer vector uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Vector2i} value
     * @since 1.0.0
     */
    public static void vec2iUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector2i> supplier) {
        CustomUniformRegistry.vec2iUniform(name, frequency, supplier);
    }

    /**
     * Registers a 3-component float vector uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Vector3f} value
     * @since 1.0.0
     */
    public static void vec3fUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector3f> supplier) {
        CustomUniformRegistry.vec3fUniform(name, frequency, supplier);
    }

    /**
     * Registers a 3-component integer vector uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Vector3i} value
     * @since 1.0.0
     */
    public static void vec3iUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector3i> supplier) {
        CustomUniformRegistry.vec3iUniform(name, frequency, supplier);
    }

    /**
     * Registers a 3-component float vector uniform truncated from a {@link Vector4f}.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Vector4f} value whose first three components are used
     * @since 1.0.0
     */
    public static void truncatedVec3fUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector4f> supplier) {
        CustomUniformRegistry.truncatedVec3fUniform(name, frequency, supplier);
    }

    /**
     * Registers a 3-component double vector uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Vector3d} value
     * @since 1.0.0
     */
    public static void vec3dUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector3d> supplier) {
        CustomUniformRegistry.vec3dUniform(name, frequency, supplier);
    }

    /**
     * Registers a 4-component float vector uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Vector4f} value
     * @since 1.0.0
     */
    public static void vec4fUniform(String name, UniformUpdateFrequency frequency, Supplier<Vector4f> supplier) {
        CustomUniformRegistry.vec4fUniform(name, frequency, supplier);
    }

    /**
     * Registers an array of 4-component float vector uniforms.
     * @param name      the name of the uniform array in shader programs
     * @param frequency how often the uniform values are updated
     * @param supplier  the supplier providing the packed float array
     * @since 1.0.0
     */
    public static void vec4fArrayUniform(String name, UniformUpdateFrequency frequency, Supplier<float[]> supplier) {
        CustomUniformRegistry.vec4fArrayUniform(name, frequency, supplier);
    }

    /**
     * Registers a 4x4 float matrix uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Matrix4fc} value
     * @since 1.0.0
     */
    public static void matrixUniform(String name, UniformUpdateFrequency frequency, Supplier<Matrix4fc> supplier) {
        CustomUniformRegistry.matrixUniform(name, frequency, supplier);
    }

    /**
     * Registers a 3x3 float matrix uniform.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the {@link Matrix3fc} value
     * @since 1.0.0
     */
//    public static void matrix3Uniform(String name, UniformUpdateFrequency frequency, Supplier<Matrix3fc> supplier) {
//        CustomUniformRegistry.matrix3Uniform(name, frequency, supplier);
//    }

    /**
     * Registers a matrix uniform populated from a raw float array.
     * @param name      the name of the uniform in shader programs
     * @param frequency how often the uniform value is updated
     * @param supplier  the supplier providing the matrix elements as a float array
     * @since 1.0.0
     */
    public static void matrixFromArrayUniform(String name, UniformUpdateFrequency frequency, Supplier<float[]> supplier) {
        CustomUniformRegistry.matrixFromArrayUniform(name, frequency, supplier);
    }

    /**
     * Registers an externally managed uniform whose updates are handled outside the standard supplier loop.
     * @param name the name of the uniform in shader programs
     * @param type the data type of the uniform
     * @since 1.0.0
     */
    public static void externallyManagedUniform(String name, UniformType type) {
        CustomUniformRegistry.externallyManagedUniform(name, type);
    }
}
