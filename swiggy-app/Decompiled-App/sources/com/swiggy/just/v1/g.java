package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue2 = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Badge.ViewStyling(fFloatValue, fFloatValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Badge.ViewStyling viewStyling = (Badge.ViewStyling) obj;
        Float fValueOf = Float.valueOf(viewStyling.getWidth());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, Float.valueOf(viewStyling.getWidth()));
        }
        if (!Float.valueOf(viewStyling.getHeight()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(viewStyling.getHeight()));
        }
        protoWriter.writeBytes(viewStyling.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Badge.ViewStyling viewStyling = (Badge.ViewStyling) obj;
        int iE = viewStyling.unknownFields().e();
        Float fValueOf = Float.valueOf(viewStyling.getWidth());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(1, Float.valueOf(viewStyling.getWidth()));
        }
        return !Float.valueOf(viewStyling.getHeight()).equals(fValueOf2) ? ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(viewStyling.getHeight())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Badge.ViewStyling.a((Badge.ViewStyling) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Badge.ViewStyling viewStyling = (Badge.ViewStyling) obj;
        reverseProtoWriter.writeBytes(viewStyling.unknownFields());
        Float fValueOf = Float.valueOf(viewStyling.getHeight());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(viewStyling.getHeight()));
        }
        if (Float.valueOf(viewStyling.getWidth()).equals(fValueOf2)) {
            return;
        }
        ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 1, Float.valueOf(viewStyling.getWidth()));
    }
}
