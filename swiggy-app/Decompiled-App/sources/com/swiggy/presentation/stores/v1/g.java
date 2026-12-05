package com.swiggy.presentation.stores.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        StoreServiceabilityInfo.NonServiceableReason nonServiceableReasonDecode = StoreServiceabilityInfo.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StoreServiceabilityInfo(strDecode, nonServiceableReasonDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                try {
                    nonServiceableReasonDecode = StoreServiceabilityInfo.NonServiceableReason.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoreServiceabilityInfo storeServiceabilityInfo = (StoreServiceabilityInfo) obj;
        if (!Intrinsics.e(storeServiceabilityInfo.getServiceability(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, storeServiceabilityInfo.getServiceability());
        }
        if (!Intrinsics.e(storeServiceabilityInfo.getNon_serviceable_reason(), StoreServiceabilityInfo.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE)) {
            StoreServiceabilityInfo.NonServiceableReason.ADAPTER.encodeWithTag(protoWriter, 2, storeServiceabilityInfo.getNon_serviceable_reason());
        }
        if (!Intrinsics.e(storeServiceabilityInfo.getLast_mile_distance_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, storeServiceabilityInfo.getLast_mile_distance_string());
        }
        if (!Intrinsics.e(storeServiceabilityInfo.getSla_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, storeServiceabilityInfo.getSla_string());
        }
        protoWriter.writeBytes(storeServiceabilityInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoreServiceabilityInfo storeServiceabilityInfo = (StoreServiceabilityInfo) obj;
        int iE = storeServiceabilityInfo.unknownFields().e();
        if (!Intrinsics.e(storeServiceabilityInfo.getServiceability(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, storeServiceabilityInfo.getServiceability());
        }
        if (!Intrinsics.e(storeServiceabilityInfo.getNon_serviceable_reason(), StoreServiceabilityInfo.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE)) {
            iE += StoreServiceabilityInfo.NonServiceableReason.ADAPTER.encodedSizeWithTag(2, storeServiceabilityInfo.getNon_serviceable_reason());
        }
        if (!Intrinsics.e(storeServiceabilityInfo.getLast_mile_distance_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, storeServiceabilityInfo.getLast_mile_distance_string());
        }
        return !Intrinsics.e(storeServiceabilityInfo.getSla_string(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, storeServiceabilityInfo.getSla_string()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StoreServiceabilityInfo.a((StoreServiceabilityInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoreServiceabilityInfo storeServiceabilityInfo = (StoreServiceabilityInfo) obj;
        reverseProtoWriter.writeBytes(storeServiceabilityInfo.unknownFields());
        if (!Intrinsics.e(storeServiceabilityInfo.getSla_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, storeServiceabilityInfo.getSla_string());
        }
        if (!Intrinsics.e(storeServiceabilityInfo.getLast_mile_distance_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, storeServiceabilityInfo.getLast_mile_distance_string());
        }
        if (!Intrinsics.e(storeServiceabilityInfo.getNon_serviceable_reason(), StoreServiceabilityInfo.NonServiceableReason.NON_SERVICEABLE_REASON_INVALID.INSTANCE)) {
            StoreServiceabilityInfo.NonServiceableReason.ADAPTER.encodeWithTag(reverseProtoWriter, 2, storeServiceabilityInfo.getNon_serviceable_reason());
        }
        if (Intrinsics.e(storeServiceabilityInfo.getServiceability(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, storeServiceabilityInfo.getServiceability());
    }
}
