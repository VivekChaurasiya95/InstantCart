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
public final class k9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        GradientType gradientTypeDecode = GradientType.GRADIENT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GradientStyle(arrayList, iIntValue3, gradientTypeDecode, iIntValue, iIntValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 2) {
                iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                try {
                    gradientTypeDecode = GradientType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GradientStyle gradientStyle = (GradientStyle) obj;
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, gradientStyle.getColours());
        if (gradientStyle.getGradient_angle() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(gradientStyle.getGradient_angle()));
        }
        if (!Intrinsics.e(gradientStyle.getType(), GradientType.GRADIENT_TYPE_INVALID.INSTANCE)) {
            GradientType.ADAPTER.encodeWithTag(protoWriter, 3, gradientStyle.getType());
        }
        if (gradientStyle.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(gradientStyle.getHeight()));
        }
        if (gradientStyle.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(gradientStyle.getWidth()));
        }
        protoWriter.writeBytes(gradientStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GradientStyle gradientStyle = (GradientStyle) obj;
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, gradientStyle.getColours()) + gradientStyle.unknownFields().e();
        if (gradientStyle.getGradient_angle() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(gradientStyle.getGradient_angle()));
        }
        if (!Intrinsics.e(gradientStyle.getType(), GradientType.GRADIENT_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += GradientType.ADAPTER.encodedSizeWithTag(3, gradientStyle.getType());
        }
        if (gradientStyle.getHeight() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(gradientStyle.getHeight()));
        }
        return gradientStyle.getWidth() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(gradientStyle.getWidth())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GradientStyle.a((GradientStyle) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GradientStyle gradientStyle = (GradientStyle) obj;
        reverseProtoWriter.writeBytes(gradientStyle.unknownFields());
        if (gradientStyle.getWidth() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(gradientStyle.getWidth()));
        }
        if (gradientStyle.getHeight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(gradientStyle.getHeight()));
        }
        if (!Intrinsics.e(gradientStyle.getType(), GradientType.GRADIENT_TYPE_INVALID.INSTANCE)) {
            GradientType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, gradientStyle.getType());
        }
        if (gradientStyle.getGradient_angle() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(gradientStyle.getGradient_angle()));
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 1, gradientStyle.getColours());
    }
}
