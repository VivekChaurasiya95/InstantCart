package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        float fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TipOptionView(fFloatValue, zBooleanValue, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TipOptionView tipOptionView = (TipOptionView) obj;
        if (!Float.valueOf(tipOptionView.getAmount()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 1, Float.valueOf(tipOptionView.getAmount()));
        }
        if (tipOptionView.getPre_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(tipOptionView.getPre_selected()));
        }
        if (tipOptionView.getMost_tipped()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(tipOptionView.getMost_tipped()));
        }
        protoWriter.writeBytes(tipOptionView.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TipOptionView tipOptionView = (TipOptionView) obj;
        int iE = tipOptionView.unknownFields().e();
        if (!Float.valueOf(tipOptionView.getAmount()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(1, Float.valueOf(tipOptionView.getAmount()));
        }
        if (tipOptionView.getPre_selected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(tipOptionView.getPre_selected()));
        }
        return tipOptionView.getMost_tipped() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(tipOptionView.getMost_tipped())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return TipOptionView.a((TipOptionView) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TipOptionView tipOptionView = (TipOptionView) obj;
        reverseProtoWriter.writeBytes(tipOptionView.unknownFields());
        if (tipOptionView.getMost_tipped()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(tipOptionView.getMost_tipped()));
        }
        if (tipOptionView.getPre_selected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(tipOptionView.getPre_selected()));
        }
        if (Float.valueOf(tipOptionView.getAmount()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            return;
        }
        ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 1, Float.valueOf(tipOptionView.getAmount()));
    }
}
