package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        GradientDirection gradientDirectionDecode = GradientDirection.GRADIENT_DIRECTION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        List arrayList2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag == 1) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 3) {
                try {
                    gradientDirectionDecode = GradientDirection.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                if (arrayList2 == null) {
                    long jNextFieldMinLengthInBytes = protoReader.nextFieldMinLengthInBytes() / 4;
                    if (jNextFieldMinLengthInBytes > 2147483647L) {
                        jNextFieldMinLengthInBytes = 2147483647L;
                    }
                    arrayList2 = new ArrayList((int) jNextFieldMinLengthInBytes);
                }
                arrayList2.add(ProtoAdapter.FLOAT.decode(protoReader));
            }
        }
        ByteString byteStringEndMessageAndGetUnknownFields = protoReader.endMessageAndGetUnknownFields(jBeginMessage);
        GradientDirection gradientDirection = gradientDirectionDecode;
        if (arrayList2 == null) {
            arrayList2 = EmptyList.f87280a;
        }
        return new LinearGradient(arrayList, gradientDirection, arrayList2, byteStringEndMessageAndGetUnknownFields);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LinearGradient linearGradient = (LinearGradient) obj;
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, linearGradient.getColours());
        if (!Intrinsics.e(linearGradient.getGradient_direction(), GradientDirection.GRADIENT_DIRECTION_INVALID.INSTANCE)) {
            GradientDirection.ADAPTER.encodeWithTag(protoWriter, 3, linearGradient.getGradient_direction());
        }
        ProtoAdapter.FLOAT.asPacked().encodeWithTag(protoWriter, 4, linearGradient.getOpacities());
        protoWriter.writeBytes(linearGradient.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LinearGradient linearGradient = (LinearGradient) obj;
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, linearGradient.getColours()) + linearGradient.unknownFields().e();
        if (!Intrinsics.e(linearGradient.getGradient_direction(), GradientDirection.GRADIENT_DIRECTION_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += GradientDirection.ADAPTER.encodedSizeWithTag(3, linearGradient.getGradient_direction());
        }
        return ProtoAdapter.FLOAT.asPacked().encodedSizeWithTag(4, linearGradient.getOpacities()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LinearGradient.a((LinearGradient) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LinearGradient linearGradient = (LinearGradient) obj;
        reverseProtoWriter.writeBytes(linearGradient.unknownFields());
        ProtoAdapter.FLOAT.asPacked().encodeWithTag(reverseProtoWriter, 4, linearGradient.getOpacities());
        if (!Intrinsics.e(linearGradient.getGradient_direction(), GradientDirection.GRADIENT_DIRECTION_INVALID.INSTANCE)) {
            GradientDirection.ADAPTER.encodeWithTag(reverseProtoWriter, 3, linearGradient.getGradient_direction());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 1, linearGradient.getColours());
    }
}
