package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DefaultingInfo(dDoubleValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DefaultingInfo defaultingInfo = (DefaultingInfo) obj;
        if (!Double.valueOf(defaultingInfo.getProximity_weight()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 1, Double.valueOf(defaultingInfo.getProximity_weight()));
        }
        protoWriter.writeBytes(defaultingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DefaultingInfo defaultingInfo = (DefaultingInfo) obj;
        int iE = defaultingInfo.unknownFields().e();
        return !Double.valueOf(defaultingInfo.getProximity_weight()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(1, Double.valueOf(defaultingInfo.getProximity_weight())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DefaultingInfo.a((DefaultingInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DefaultingInfo defaultingInfo = (DefaultingInfo) obj;
        reverseProtoWriter.writeBytes(defaultingInfo.unknownFields());
        if (Double.valueOf(defaultingInfo.getProximity_weight()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            return;
        }
        ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 1, Double.valueOf(defaultingInfo.getProximity_weight()));
    }
}
