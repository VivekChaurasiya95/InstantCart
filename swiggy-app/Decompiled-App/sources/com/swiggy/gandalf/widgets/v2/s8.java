package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        GestureConfig.GestureType gestureTypeDecode = GestureConfig.GestureType.GESTURE_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GestureConfig(gestureTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    gestureTypeDecode = GestureConfig.GestureType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GestureConfig gestureConfig = (GestureConfig) obj;
        if (!Intrinsics.e(gestureConfig.getGesture_type(), GestureConfig.GestureType.GESTURE_TYPE_INVALID.INSTANCE)) {
            GestureConfig.GestureType.ADAPTER.encodeWithTag(protoWriter, 1, gestureConfig.getGesture_type());
        }
        protoWriter.writeBytes(gestureConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GestureConfig gestureConfig = (GestureConfig) obj;
        int iE = gestureConfig.unknownFields().e();
        return !Intrinsics.e(gestureConfig.getGesture_type(), GestureConfig.GestureType.GESTURE_TYPE_INVALID.INSTANCE) ? GestureConfig.GestureType.ADAPTER.encodedSizeWithTag(1, gestureConfig.getGesture_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GestureConfig.a((GestureConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GestureConfig gestureConfig = (GestureConfig) obj;
        reverseProtoWriter.writeBytes(gestureConfig.unknownFields());
        if (Intrinsics.e(gestureConfig.getGesture_type(), GestureConfig.GestureType.GESTURE_TYPE_INVALID.INSTANCE)) {
            return;
        }
        GestureConfig.GestureType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, gestureConfig.getGesture_type());
    }
}
