package com.newrelic.mobile.fbs;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class ApplicationInfo extends Table {
    public static void addAppVersion(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(2, i2, 0);
    }

    public static void addAppVersionId(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(3, j2, 0L);
    }

    public static void addApplicationLicense(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2, 0);
    }

    public static void addFramework(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addByte(4, (byte) i2, 0);
    }

    public static void addPlatform(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addByte(1, (byte) i2, 0);
    }

    public static int createApplicationInfo(FlatBufferBuilder flatBufferBuilder, int i2, int i3, int i4, long j2, int i5) {
        flatBufferBuilder.startObject(5);
        addAppVersionId(flatBufferBuilder, j2);
        addAppVersion(flatBufferBuilder, i4);
        addApplicationLicense(flatBufferBuilder, i2);
        addFramework(flatBufferBuilder, i5);
        addPlatform(flatBufferBuilder, i3);
        return endApplicationInfo(flatBufferBuilder);
    }

    public static int endApplicationInfo(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endObject();
    }

    public static ApplicationInfo getRootAsApplicationInfo(ByteBuffer byteBuffer, ApplicationInfo applicationInfo) {
        return applicationInfo.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startApplicationInfo(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(5);
    }

    public ApplicationInfo __assign(int i2, ByteBuffer byteBuffer) {
        __init(i2, byteBuffer);
        return this;
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        this.bb_pos = i2;
        this.bb = byteBuffer;
        int i3 = i2 - byteBuffer.getInt(i2);
        this.vtable_start = i3;
        this.vtable_size = this.bb.getShort(i3);
    }

    public String appVersion() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer appVersionAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public long appVersionId() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public ByteBuffer appVersionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public ApplicationLicense applicationLicense(ApplicationLicense applicationLicense) {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return applicationLicense.__assign(__indirect(i__offset + this.bb_pos), this.bb);
        }
        return null;
    }

    public int framework() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos) & 255;
        }
        return 0;
    }

    public boolean mutateAppVersionId(long j2) {
        int i__offset = __offset(10);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public boolean mutateFramework(int i2) {
        int i__offset = __offset(12);
        if (i__offset == 0) {
            return false;
        }
        this.bb.put(i__offset + this.bb_pos, (byte) i2);
        return true;
    }

    public boolean mutatePlatform(int i2) {
        int i__offset = __offset(6);
        if (i__offset == 0) {
            return false;
        }
        this.bb.put(i__offset + this.bb_pos, (byte) i2);
        return true;
    }

    public int platform() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos) & 255;
        }
        return 0;
    }

    public static ApplicationInfo getRootAsApplicationInfo(ByteBuffer byteBuffer) {
        return getRootAsApplicationInfo(byteBuffer, new ApplicationInfo());
    }

    public ApplicationLicense applicationLicense() {
        return applicationLicense(new ApplicationLicense());
    }
}
