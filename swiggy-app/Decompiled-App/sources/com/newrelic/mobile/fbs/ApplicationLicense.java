package com.newrelic.mobile.fbs;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class ApplicationLicense extends Table {
    public static ApplicationLicense __lookup_by_key(ApplicationLicense applicationLicense, int i2, String str, ByteBuffer byteBuffer) {
        byte[] bytes = str.getBytes(Table.UTF8_CHARSET.get());
        int i3 = byteBuffer.getInt(i2 - 4);
        int i4 = 0;
        while (i3 != 0) {
            int i5 = i3 / 2;
            int i__indirect = Table.__indirect(((i4 + i5) * 4) + i2, byteBuffer);
            int iCompareStrings = Table.compareStrings(Table.__offset(4, byteBuffer.capacity() - i__indirect, byteBuffer), bytes, byteBuffer);
            if (iCompareStrings > 0) {
                i3 = i5;
            } else {
                if (iCompareStrings >= 0) {
                    if (applicationLicense == null) {
                        applicationLicense = new ApplicationLicense();
                    }
                    return applicationLicense.__assign(i__indirect, byteBuffer);
                }
                int i6 = i5 + 1;
                i4 += i6;
                i3 -= i6;
            }
        }
        return null;
    }

    public static void addAccountId(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(1, j2, 0L);
    }

    public static void addClusterAgentId(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(2, j2, 0L);
    }

    public static void addLicenseKey(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2, 0);
    }

    public static int createApplicationLicense(FlatBufferBuilder flatBufferBuilder, int i2, long j2, long j3) {
        flatBufferBuilder.startObject(3);
        addClusterAgentId(flatBufferBuilder, j3);
        addAccountId(flatBufferBuilder, j2);
        addLicenseKey(flatBufferBuilder, i2);
        return endApplicationLicense(flatBufferBuilder);
    }

    public static int endApplicationLicense(FlatBufferBuilder flatBufferBuilder) {
        int iEndObject = flatBufferBuilder.endObject();
        flatBufferBuilder.required(iEndObject, 4);
        return iEndObject;
    }

    public static ApplicationLicense getRootAsApplicationLicense(ByteBuffer byteBuffer, ApplicationLicense applicationLicense) {
        return applicationLicense.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startApplicationLicense(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(3);
    }

    public ApplicationLicense __assign(int i2, ByteBuffer byteBuffer) {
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

    public long accountId() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public long clusterAgentId() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    @Override // com.newrelic.com.google.flatbuffers.Table
    public int keysCompare(Integer num, Integer num2, ByteBuffer byteBuffer) {
        return Table.compareStrings(Table.__offset(4, num.intValue(), byteBuffer), Table.__offset(4, num2.intValue(), byteBuffer), byteBuffer);
    }

    public String licenseKey() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer licenseKeyAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer licenseKeyInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public boolean mutateAccountId(long j2) {
        int i__offset = __offset(6);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public boolean mutateClusterAgentId(long j2) {
        int i__offset = __offset(8);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public static ApplicationLicense getRootAsApplicationLicense(ByteBuffer byteBuffer) {
        return getRootAsApplicationLicense(byteBuffer, new ApplicationLicense());
    }
}
