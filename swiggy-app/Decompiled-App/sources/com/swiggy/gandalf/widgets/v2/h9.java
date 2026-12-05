package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GradientBackgroundConfig(arrayList, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GradientBackgroundConfig gradientBackgroundConfig = (GradientBackgroundConfig) obj;
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, gradientBackgroundConfig.getColors());
        if (!Float.valueOf(gradientBackgroundConfig.getAngle()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(gradientBackgroundConfig.getAngle()));
        }
        protoWriter.writeBytes(gradientBackgroundConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GradientBackgroundConfig gradientBackgroundConfig = (GradientBackgroundConfig) obj;
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, gradientBackgroundConfig.getColors()) + gradientBackgroundConfig.unknownFields().e();
        return !Float.valueOf(gradientBackgroundConfig.getAngle()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(gradientBackgroundConfig.getAngle())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GradientBackgroundConfig.a((GradientBackgroundConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GradientBackgroundConfig gradientBackgroundConfig = (GradientBackgroundConfig) obj;
        reverseProtoWriter.writeBytes(gradientBackgroundConfig.unknownFields());
        if (!Float.valueOf(gradientBackgroundConfig.getAngle()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(gradientBackgroundConfig.getAngle()));
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 1, gradientBackgroundConfig.getColors());
    }
}
