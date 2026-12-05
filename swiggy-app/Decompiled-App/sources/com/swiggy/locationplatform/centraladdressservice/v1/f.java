package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddressDefaulting(dDoubleValue, dDoubleValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dDoubleValue2 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddressDefaulting addressDefaulting = (AddressDefaulting) obj;
        Double dValueOf = Double.valueOf(addressDefaulting.getWeighted_order_share_score());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 1, Double.valueOf(addressDefaulting.getWeighted_order_share_score()));
        }
        if (!Double.valueOf(addressDefaulting.getSort_score()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(addressDefaulting.getSort_score()));
        }
        protoWriter.writeBytes(addressDefaulting.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddressDefaulting addressDefaulting = (AddressDefaulting) obj;
        int iE = addressDefaulting.unknownFields().e();
        Double dValueOf = Double.valueOf(addressDefaulting.getWeighted_order_share_score());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(1, Double.valueOf(addressDefaulting.getWeighted_order_share_score()));
        }
        return !Double.valueOf(addressDefaulting.getSort_score()).equals(dValueOf2) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(addressDefaulting.getSort_score())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return AddressDefaulting.a((AddressDefaulting) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddressDefaulting addressDefaulting = (AddressDefaulting) obj;
        reverseProtoWriter.writeBytes(addressDefaulting.unknownFields());
        Double dValueOf = Double.valueOf(addressDefaulting.getSort_score());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 2, Double.valueOf(addressDefaulting.getSort_score()));
        }
        if (Double.valueOf(addressDefaulting.getWeighted_order_share_score()).equals(dValueOf2)) {
            return;
        }
        ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 1, Double.valueOf(addressDefaulting.getWeighted_order_share_score()));
    }
}
