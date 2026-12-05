package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ul extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SolidBorderConfig(strDecode, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SolidBorderConfig solidBorderConfig = (SolidBorderConfig) obj;
        if (!Intrinsics.e(solidBorderConfig.getColor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, solidBorderConfig.getColor());
        }
        if (!Float.valueOf(solidBorderConfig.getWidth()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(solidBorderConfig.getWidth()));
        }
        protoWriter.writeBytes(solidBorderConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SolidBorderConfig solidBorderConfig = (SolidBorderConfig) obj;
        int iE = solidBorderConfig.unknownFields().e();
        if (!Intrinsics.e(solidBorderConfig.getColor(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, solidBorderConfig.getColor());
        }
        return !Float.valueOf(solidBorderConfig.getWidth()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(solidBorderConfig.getWidth())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return SolidBorderConfig.a((SolidBorderConfig) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SolidBorderConfig solidBorderConfig = (SolidBorderConfig) obj;
        reverseProtoWriter.writeBytes(solidBorderConfig.unknownFields());
        if (!Float.valueOf(solidBorderConfig.getWidth()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(solidBorderConfig.getWidth()));
        }
        if (Intrinsics.e(solidBorderConfig.getColor(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, solidBorderConfig.getColor());
    }
}
