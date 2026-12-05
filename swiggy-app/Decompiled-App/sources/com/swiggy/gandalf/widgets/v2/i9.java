package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue2 = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GradientBorderConfig(arrayList, fFloatValue, fFloatValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag == 2) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GradientBorderConfig gradientBorderConfig = (GradientBorderConfig) obj;
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, gradientBorderConfig.getColors());
        Float fValueOf = Float.valueOf(gradientBorderConfig.getWidth());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(gradientBorderConfig.getWidth()));
        }
        if (!Float.valueOf(gradientBorderConfig.getAngle()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(gradientBorderConfig.getAngle()));
        }
        protoWriter.writeBytes(gradientBorderConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GradientBorderConfig gradientBorderConfig = (GradientBorderConfig) obj;
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, gradientBorderConfig.getColors()) + gradientBorderConfig.unknownFields().e();
        Float fValueOf = Float.valueOf(gradientBorderConfig.getWidth());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(gradientBorderConfig.getWidth()));
        }
        return !Float.valueOf(gradientBorderConfig.getAngle()).equals(fValueOf2) ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(gradientBorderConfig.getAngle())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GradientBorderConfig.a((GradientBorderConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GradientBorderConfig gradientBorderConfig = (GradientBorderConfig) obj;
        reverseProtoWriter.writeBytes(gradientBorderConfig.unknownFields());
        Float fValueOf = Float.valueOf(gradientBorderConfig.getAngle());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(gradientBorderConfig.getAngle()));
        }
        if (!Float.valueOf(gradientBorderConfig.getWidth()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(gradientBorderConfig.getWidth()));
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 1, gradientBorderConfig.getColors());
    }
}
