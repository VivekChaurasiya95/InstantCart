package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class la extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        String strDecode2 = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IMCrossSellDummyWidget(strDecode, dDoubleValue, dDoubleValue2, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else if (iNextTag == 3) {
                dDoubleValue2 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IMCrossSellDummyWidget iMCrossSellDummyWidget = (IMCrossSellDummyWidget) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!Intrinsics.e(iMCrossSellDummyWidget.getDelivery_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, iMCrossSellDummyWidget.getDelivery_address_id());
        }
        if (!Double.valueOf(iMCrossSellDummyWidget.getLatitude()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(iMCrossSellDummyWidget.getLatitude()));
        }
        if (!Double.valueOf(iMCrossSellDummyWidget.getLongitude()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, Double.valueOf(iMCrossSellDummyWidget.getLongitude()));
        }
        if (!Intrinsics.e(iMCrossSellDummyWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, iMCrossSellDummyWidget.getWidget_id());
        }
        protoWriter.writeBytes(iMCrossSellDummyWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IMCrossSellDummyWidget iMCrossSellDummyWidget = (IMCrossSellDummyWidget) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int iE = iMCrossSellDummyWidget.unknownFields().e();
        if (!Intrinsics.e(iMCrossSellDummyWidget.getDelivery_address_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, iMCrossSellDummyWidget.getDelivery_address_id());
        }
        if (!Double.valueOf(iMCrossSellDummyWidget.getLatitude()).equals(dValueOf)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(iMCrossSellDummyWidget.getLatitude()));
        }
        if (!Double.valueOf(iMCrossSellDummyWidget.getLongitude()).equals(dValueOf)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(3, Double.valueOf(iMCrossSellDummyWidget.getLongitude()));
        }
        return !Intrinsics.e(iMCrossSellDummyWidget.getWidget_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, iMCrossSellDummyWidget.getWidget_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return IMCrossSellDummyWidget.a((IMCrossSellDummyWidget) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IMCrossSellDummyWidget iMCrossSellDummyWidget = (IMCrossSellDummyWidget) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        reverseProtoWriter.writeBytes(iMCrossSellDummyWidget.unknownFields());
        if (!Intrinsics.e(iMCrossSellDummyWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, iMCrossSellDummyWidget.getWidget_id());
        }
        if (!Double.valueOf(iMCrossSellDummyWidget.getLongitude()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 3, Double.valueOf(iMCrossSellDummyWidget.getLongitude()));
        }
        if (!Double.valueOf(iMCrossSellDummyWidget.getLatitude()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 2, Double.valueOf(iMCrossSellDummyWidget.getLatitude()));
        }
        if (Intrinsics.e(iMCrossSellDummyWidget.getDelivery_address_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, iMCrossSellDummyWidget.getDelivery_address_id());
    }
}
