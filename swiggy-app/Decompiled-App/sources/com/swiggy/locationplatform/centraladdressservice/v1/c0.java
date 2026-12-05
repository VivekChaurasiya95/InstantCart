package com.swiggy.locationplatform.centraladdressservice.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        double dDoubleValue3 = 0.0d;
        double dDoubleValue4 = 0.0d;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Geofence(dDoubleValue, dDoubleValue2, dDoubleValue3, dDoubleValue4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else if (iNextTag == 2) {
                dDoubleValue2 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else if (iNextTag == 3) {
                dDoubleValue3 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dDoubleValue4 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Geofence geofence = (Geofence) obj;
        Double dValueOf = Double.valueOf(geofence.getRadius_level_1());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 1, Double.valueOf(geofence.getRadius_level_1()));
        }
        if (!Double.valueOf(geofence.getRadius_level_2()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(geofence.getRadius_level_2()));
        }
        if (!Double.valueOf(geofence.getDelivery_radius_level_1()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, Double.valueOf(geofence.getDelivery_radius_level_1()));
        }
        if (!Double.valueOf(geofence.getDelivery_radius_level_2()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 4, Double.valueOf(geofence.getDelivery_radius_level_2()));
        }
        protoWriter.writeBytes(geofence.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Geofence geofence = (Geofence) obj;
        int iE = geofence.unknownFields().e();
        Double dValueOf = Double.valueOf(geofence.getRadius_level_1());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(1, Double.valueOf(geofence.getRadius_level_1()));
        }
        if (!Double.valueOf(geofence.getRadius_level_2()).equals(dValueOf2)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(geofence.getRadius_level_2()));
        }
        if (!Double.valueOf(geofence.getDelivery_radius_level_1()).equals(dValueOf2)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(3, Double.valueOf(geofence.getDelivery_radius_level_1()));
        }
        return !Double.valueOf(geofence.getDelivery_radius_level_2()).equals(dValueOf2) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(4, Double.valueOf(geofence.getDelivery_radius_level_2())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Geofence.a((Geofence) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Geofence geofence = (Geofence) obj;
        reverseProtoWriter.writeBytes(geofence.unknownFields());
        Double dValueOf = Double.valueOf(geofence.getDelivery_radius_level_2());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 4, Double.valueOf(geofence.getDelivery_radius_level_2()));
        }
        if (!Double.valueOf(geofence.getDelivery_radius_level_1()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 3, Double.valueOf(geofence.getDelivery_radius_level_1()));
        }
        if (!Double.valueOf(geofence.getRadius_level_2()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 2, Double.valueOf(geofence.getRadius_level_2()));
        }
        if (Double.valueOf(geofence.getRadius_level_1()).equals(dValueOf2)) {
            return;
        }
        ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 1, Double.valueOf(geofence.getRadius_level_1()));
    }
}
