package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class sc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        float fFloatValue4 = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Layout.CornerRadius(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 2) {
                fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 3) {
                fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue4 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Layout.CornerRadius cornerRadius = (Layout.CornerRadius) obj;
        Float fValueOf = Float.valueOf(cornerRadius.getTop_left());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, Float.valueOf(cornerRadius.getTop_left()));
        }
        if (!Float.valueOf(cornerRadius.getTop_right()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(cornerRadius.getTop_right()));
        }
        if (!Float.valueOf(cornerRadius.getBottom_left()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(cornerRadius.getBottom_left()));
        }
        if (!Float.valueOf(cornerRadius.getBottom_right()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 4, Float.valueOf(cornerRadius.getBottom_right()));
        }
        protoWriter.writeBytes(cornerRadius.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Layout.CornerRadius cornerRadius = (Layout.CornerRadius) obj;
        int iE = cornerRadius.unknownFields().e();
        Float fValueOf = Float.valueOf(cornerRadius.getTop_left());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(1, Float.valueOf(cornerRadius.getTop_left()));
        }
        if (!Float.valueOf(cornerRadius.getTop_right()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(cornerRadius.getTop_right()));
        }
        if (!Float.valueOf(cornerRadius.getBottom_left()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(cornerRadius.getBottom_left()));
        }
        return !Float.valueOf(cornerRadius.getBottom_right()).equals(fValueOf2) ? ProtoAdapter.FLOAT.encodedSizeWithTag(4, Float.valueOf(cornerRadius.getBottom_right())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Layout.CornerRadius.a((Layout.CornerRadius) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Layout.CornerRadius cornerRadius = (Layout.CornerRadius) obj;
        reverseProtoWriter.writeBytes(cornerRadius.unknownFields());
        Float fValueOf = Float.valueOf(cornerRadius.getBottom_right());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 4, Float.valueOf(cornerRadius.getBottom_right()));
        }
        if (!Float.valueOf(cornerRadius.getBottom_left()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(cornerRadius.getBottom_left()));
        }
        if (!Float.valueOf(cornerRadius.getTop_right()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(cornerRadius.getTop_right()));
        }
        if (Float.valueOf(cornerRadius.getTop_left()).equals(fValueOf2)) {
            return;
        }
        ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 1, Float.valueOf(cornerRadius.getTop_left()));
    }
}
