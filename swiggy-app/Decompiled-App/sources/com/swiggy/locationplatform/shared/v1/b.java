package com.swiggy.locationplatform.shared.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Location(dDoubleValue, dDoubleValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        Location location = (Location) obj;
        Double dValueOf = Double.valueOf(location.getLat());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 1, Double.valueOf(location.getLat()));
        }
        if (!Double.valueOf(location.getLng()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(location.getLng()));
        }
        protoWriter.writeBytes(location.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Location location = (Location) obj;
        int iE = location.unknownFields().e();
        Double dValueOf = Double.valueOf(location.getLat());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(1, Double.valueOf(location.getLat()));
        }
        return !Double.valueOf(location.getLng()).equals(dValueOf2) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(location.getLng())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return Location.a((Location) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Location location = (Location) obj;
        reverseProtoWriter.writeBytes(location.unknownFields());
        Double dValueOf = Double.valueOf(location.getLng());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 2, Double.valueOf(location.getLng()));
        }
        if (Double.valueOf(location.getLat()).equals(dValueOf2)) {
            return;
        }
        ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 1, Double.valueOf(location.getLat()));
    }
}
