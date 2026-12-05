package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        long jLongValue2 = 0;
        long jLongValue3 = 0;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StoreDetails(strDecode, strDecode2, strDecode3, jLongValue, jLongValue2, jLongValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 5:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 6:
                    jLongValue3 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StoreDetails storeDetails = (StoreDetails) obj;
        if (!Intrinsics.e(storeDetails.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, storeDetails.getId());
        }
        if (!Intrinsics.e(storeDetails.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, storeDetails.getName());
        }
        if (!Intrinsics.e(storeDetails.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, storeDetails.getImage_id());
        }
        if (storeDetails.getMax_allowed_items_in_cart() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(storeDetails.getMax_allowed_items_in_cart()));
        }
        if (storeDetails.getMax_allowed_weight_in_grams() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 5, Long.valueOf(storeDetails.getMax_allowed_weight_in_grams()));
        }
        if (storeDetails.getMax_allowed_cart_voulme_in_cc() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(storeDetails.getMax_allowed_cart_voulme_in_cc()));
        }
        protoWriter.writeBytes(storeDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StoreDetails storeDetails = (StoreDetails) obj;
        int iE = storeDetails.unknownFields().e();
        if (!Intrinsics.e(storeDetails.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, storeDetails.getId());
        }
        if (!Intrinsics.e(storeDetails.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, storeDetails.getName());
        }
        if (!Intrinsics.e(storeDetails.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, storeDetails.getImage_id());
        }
        if (storeDetails.getMax_allowed_items_in_cart() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(storeDetails.getMax_allowed_items_in_cart()));
        }
        if (storeDetails.getMax_allowed_weight_in_grams() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(5, Long.valueOf(storeDetails.getMax_allowed_weight_in_grams()));
        }
        return storeDetails.getMax_allowed_cart_voulme_in_cc() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(storeDetails.getMax_allowed_cart_voulme_in_cc())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return StoreDetails.a((StoreDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StoreDetails storeDetails = (StoreDetails) obj;
        reverseProtoWriter.writeBytes(storeDetails.unknownFields());
        if (storeDetails.getMax_allowed_cart_voulme_in_cc() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 6, Long.valueOf(storeDetails.getMax_allowed_cart_voulme_in_cc()));
        }
        if (storeDetails.getMax_allowed_weight_in_grams() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 5, Long.valueOf(storeDetails.getMax_allowed_weight_in_grams()));
        }
        if (storeDetails.getMax_allowed_items_in_cart() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 4, Long.valueOf(storeDetails.getMax_allowed_items_in_cart()));
        }
        if (!Intrinsics.e(storeDetails.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, storeDetails.getImage_id());
        }
        if (!Intrinsics.e(storeDetails.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, storeDetails.getName());
        }
        if (Intrinsics.e(storeDetails.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, storeDetails.getId());
    }
}
