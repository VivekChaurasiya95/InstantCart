package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class uc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        Layout.GyroScopeStyle gyroScopeStyleDecode = Layout.GyroScopeStyle.GYRO_SCOPE_STYLE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        int iIntValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.GyroConfig(zBooleanValue, arrayList, iIntValue, gyroScopeStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 3) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    gyroScopeStyleDecode = Layout.GyroScopeStyle.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.GyroConfig gyroConfig = (Layout.GyroConfig) obj;
        if (gyroConfig.getIs_gyro_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(gyroConfig.getIs_gyro_enabled()));
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 2, gyroConfig.getStokes_gradient_config_list());
        if (gyroConfig.getGyroscope_angle() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(gyroConfig.getGyroscope_angle()));
        }
        if (!Intrinsics.e(gyroConfig.getGyro_scope_style(), Layout.GyroScopeStyle.GYRO_SCOPE_STYLE_INVALID.INSTANCE)) {
            Layout.GyroScopeStyle.ADAPTER.encodeWithTag(protoWriter, 4, gyroConfig.getGyro_scope_style());
        }
        protoWriter.writeBytes(gyroConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.GyroConfig gyroConfig = (Layout.GyroConfig) obj;
        int iE = gyroConfig.unknownFields().e();
        if (gyroConfig.getIs_gyro_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(gyroConfig.getIs_gyro_enabled()));
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(2, gyroConfig.getStokes_gradient_config_list()) + iE;
        if (gyroConfig.getGyroscope_angle() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(gyroConfig.getGyroscope_angle()));
        }
        return !Intrinsics.e(gyroConfig.getGyro_scope_style(), Layout.GyroScopeStyle.GYRO_SCOPE_STYLE_INVALID.INSTANCE) ? Layout.GyroScopeStyle.ADAPTER.encodedSizeWithTag(4, gyroConfig.getGyro_scope_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Layout.GyroConfig.a((Layout.GyroConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.GyroConfig gyroConfig = (Layout.GyroConfig) obj;
        reverseProtoWriter.writeBytes(gyroConfig.unknownFields());
        if (!Intrinsics.e(gyroConfig.getGyro_scope_style(), Layout.GyroScopeStyle.GYRO_SCOPE_STYLE_INVALID.INSTANCE)) {
            Layout.GyroScopeStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, gyroConfig.getGyro_scope_style());
        }
        if (gyroConfig.getGyroscope_angle() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(gyroConfig.getGyroscope_angle()));
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 2, gyroConfig.getStokes_gradient_config_list());
        if (gyroConfig.getIs_gyro_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(gyroConfig.getIs_gyro_enabled()));
        }
    }
}
