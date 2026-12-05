package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityGSTDetails(fFloatValue, fFloatValue2, fFloatValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 2) {
                fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityGSTDetails entityGSTDetails = (EntityGSTDetails) obj;
        Float fValueOf = Float.valueOf(entityGSTDetails.getSgst());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, Float.valueOf(entityGSTDetails.getSgst()));
        }
        if (!Float.valueOf(entityGSTDetails.getCgst()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(entityGSTDetails.getCgst()));
        }
        if (!Float.valueOf(entityGSTDetails.getIgst()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(entityGSTDetails.getIgst()));
        }
        protoWriter.writeBytes(entityGSTDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityGSTDetails entityGSTDetails = (EntityGSTDetails) obj;
        int iE = entityGSTDetails.unknownFields().e();
        Float fValueOf = Float.valueOf(entityGSTDetails.getSgst());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(1, Float.valueOf(entityGSTDetails.getSgst()));
        }
        if (!Float.valueOf(entityGSTDetails.getCgst()).equals(fValueOf2)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(entityGSTDetails.getCgst()));
        }
        return !Float.valueOf(entityGSTDetails.getIgst()).equals(fValueOf2) ? ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(entityGSTDetails.getIgst())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return EntityGSTDetails.a((EntityGSTDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityGSTDetails entityGSTDetails = (EntityGSTDetails) obj;
        reverseProtoWriter.writeBytes(entityGSTDetails.unknownFields());
        Float fValueOf = Float.valueOf(entityGSTDetails.getIgst());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(entityGSTDetails.getIgst()));
        }
        if (!Float.valueOf(entityGSTDetails.getCgst()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(entityGSTDetails.getCgst()));
        }
        if (Float.valueOf(entityGSTDetails.getSgst()).equals(fValueOf2)) {
            return;
        }
        ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 1, Float.valueOf(entityGSTDetails.getSgst()));
    }
}
