package com.google.type;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LatLng(dDoubleValue, dDoubleValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        LatLng latLng = (LatLng) obj;
        Double dValueOf = Double.valueOf(latLng.getLatitude());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 1, Double.valueOf(latLng.getLatitude()));
        }
        if (!Double.valueOf(latLng.getLongitude()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(latLng.getLongitude()));
        }
        protoWriter.writeBytes(latLng.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LatLng latLng = (LatLng) obj;
        int iE = latLng.unknownFields().e();
        Double dValueOf = Double.valueOf(latLng.getLatitude());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(1, Double.valueOf(latLng.getLatitude()));
        }
        return !Double.valueOf(latLng.getLongitude()).equals(dValueOf2) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(latLng.getLongitude())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LatLng.a((LatLng) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LatLng latLng = (LatLng) obj;
        reverseProtoWriter.writeBytes(latLng.unknownFields());
        Double dValueOf = Double.valueOf(latLng.getLongitude());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 2, Double.valueOf(latLng.getLongitude()));
        }
        if (Double.valueOf(latLng.getLatitude()).equals(dValueOf2)) {
            return;
        }
        ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 1, Double.valueOf(latLng.getLatitude()));
    }
}
