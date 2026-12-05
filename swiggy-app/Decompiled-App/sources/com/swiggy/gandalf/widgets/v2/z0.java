package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        VegClassifier vegClassifierDecode = VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        int iIntValue = 0;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BillingOrderItem(strDecode3, iIntValue, vegClassifierDecode, strDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 3) {
                try {
                    vegClassifierDecode = VegClassifier.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 4) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BillingOrderItem billingOrderItem = (BillingOrderItem) obj;
        if (!Intrinsics.e(billingOrderItem.getItem_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, billingOrderItem.getItem_name());
        }
        if (billingOrderItem.getItem_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(billingOrderItem.getItem_quantity()));
        }
        if (!Intrinsics.e(billingOrderItem.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(protoWriter, 3, billingOrderItem.getVeg_classifier());
        }
        if (!Intrinsics.e(billingOrderItem.getItem_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, billingOrderItem.getItem_price());
        }
        if (!Intrinsics.e(billingOrderItem.getCustomisation_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, billingOrderItem.getCustomisation_text());
        }
        protoWriter.writeBytes(billingOrderItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BillingOrderItem billingOrderItem = (BillingOrderItem) obj;
        int iE = billingOrderItem.unknownFields().e();
        if (!Intrinsics.e(billingOrderItem.getItem_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, billingOrderItem.getItem_name());
        }
        if (billingOrderItem.getItem_quantity() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(billingOrderItem.getItem_quantity()));
        }
        if (!Intrinsics.e(billingOrderItem.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            iE += VegClassifier.ADAPTER.encodedSizeWithTag(3, billingOrderItem.getVeg_classifier());
        }
        if (!Intrinsics.e(billingOrderItem.getItem_price(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, billingOrderItem.getItem_price());
        }
        return !Intrinsics.e(billingOrderItem.getCustomisation_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, billingOrderItem.getCustomisation_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return BillingOrderItem.a((BillingOrderItem) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BillingOrderItem billingOrderItem = (BillingOrderItem) obj;
        reverseProtoWriter.writeBytes(billingOrderItem.unknownFields());
        if (!Intrinsics.e(billingOrderItem.getCustomisation_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, billingOrderItem.getCustomisation_text());
        }
        if (!Intrinsics.e(billingOrderItem.getItem_price(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, billingOrderItem.getItem_price());
        }
        if (!Intrinsics.e(billingOrderItem.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(reverseProtoWriter, 3, billingOrderItem.getVeg_classifier());
        }
        if (billingOrderItem.getItem_quantity() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 2, Integer.valueOf(billingOrderItem.getItem_quantity()));
        }
        if (Intrinsics.e(billingOrderItem.getItem_name(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, billingOrderItem.getItem_name());
    }
}
