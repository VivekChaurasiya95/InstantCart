package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ym extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        StoreDetails storeDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StoreInfo(strDecode, storeDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                storeDetailsDecode = StoreDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoreInfo storeInfo = (StoreInfo) obj;
        if (!Intrinsics.e(storeInfo.getStore_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, storeInfo.getStore_id());
        }
        if (storeInfo.getStore_details() != null) {
            StoreDetails.ADAPTER.encodeWithTag(protoWriter, 2, storeInfo.getStore_details());
        }
        protoWriter.writeBytes(storeInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoreInfo storeInfo = (StoreInfo) obj;
        int iE = storeInfo.unknownFields().e();
        if (!Intrinsics.e(storeInfo.getStore_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, storeInfo.getStore_id());
        }
        return storeInfo.getStore_details() != null ? StoreDetails.ADAPTER.encodedSizeWithTag(2, storeInfo.getStore_details()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StoreInfo storeInfo = (StoreInfo) obj;
        StoreDetails store_details = storeInfo.getStore_details();
        return StoreInfo.a(storeInfo, store_details != null ? StoreDetails.ADAPTER.redact(store_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoreInfo storeInfo = (StoreInfo) obj;
        reverseProtoWriter.writeBytes(storeInfo.unknownFields());
        if (storeInfo.getStore_details() != null) {
            StoreDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, storeInfo.getStore_details());
        }
        if (Intrinsics.e(storeInfo.getStore_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, storeInfo.getStore_id());
    }
}
