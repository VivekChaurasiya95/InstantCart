package com.swiggy.presentation.stores.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        StoreServiceabilityInfo storeServiceabilityInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StoreOrderability(strDecode, zBooleanValue, storeServiceabilityInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                storeServiceabilityInfoDecode = StoreServiceabilityInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoreOrderability storeOrderability = (StoreOrderability) obj;
        if (!Intrinsics.e(storeOrderability.getStore_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, storeOrderability.getStore_id());
        }
        if (storeOrderability.getIs_orderable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(storeOrderability.getIs_orderable()));
        }
        if (storeOrderability.getServiceability_info() != null) {
            StoreServiceabilityInfo.ADAPTER.encodeWithTag(protoWriter, 3, storeOrderability.getServiceability_info());
        }
        protoWriter.writeBytes(storeOrderability.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoreOrderability storeOrderability = (StoreOrderability) obj;
        int iE = storeOrderability.unknownFields().e();
        if (!Intrinsics.e(storeOrderability.getStore_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, storeOrderability.getStore_id());
        }
        if (storeOrderability.getIs_orderable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(storeOrderability.getIs_orderable()));
        }
        return storeOrderability.getServiceability_info() != null ? StoreServiceabilityInfo.ADAPTER.encodedSizeWithTag(3, storeOrderability.getServiceability_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StoreOrderability storeOrderability = (StoreOrderability) obj;
        StoreServiceabilityInfo serviceability_info = storeOrderability.getServiceability_info();
        return StoreOrderability.a(storeOrderability, serviceability_info != null ? StoreServiceabilityInfo.ADAPTER.redact(serviceability_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoreOrderability storeOrderability = (StoreOrderability) obj;
        reverseProtoWriter.writeBytes(storeOrderability.unknownFields());
        if (storeOrderability.getServiceability_info() != null) {
            StoreServiceabilityInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, storeOrderability.getServiceability_info());
        }
        if (storeOrderability.getIs_orderable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(storeOrderability.getIs_orderable()));
        }
        if (Intrinsics.e(storeOrderability.getStore_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, storeOrderability.getStore_id());
    }
}
