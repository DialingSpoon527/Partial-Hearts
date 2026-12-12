package net.dialingspoon.partialhearts.rendering;

import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import net.minecraft.client.renderer.DynamicGpuDataStorage;
import net.minecraft.client.renderer.DynamicGpuDataStorageMapped;

public class DynamicCustomUniforms implements AutoCloseable {
    public static final int UBO_SIZE = new Std140SizeCalculator().putMat4f().putVec4().putVec3().putMat4f().putFloat().get();
    private static final int INITIAL_CAPACITY = 2;
    private final DynamicGpuDataStorage<HeartMaskRenderState> storage = new DynamicGpuDataStorageMapped<>("Dynamic Data UBO", UBO_SIZE, GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_MAP_WRITE, INITIAL_CAPACITY);

    public void reset() {
        this.storage.endFrame();
    }

    @Override
    public void close() {
        this.storage.close();
    }

    public GpuBufferSlice[] writeHeartUniforms(HeartMaskRenderState... Data) {
        return this.storage.writeData(Data);
    }
}