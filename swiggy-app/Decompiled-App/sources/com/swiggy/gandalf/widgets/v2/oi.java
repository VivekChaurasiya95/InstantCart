package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class oi extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        OfferApplied offerAppliedDecode = null;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        double dDoubleValue3 = 0.0d;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Price(iIntValue, strDecode, iIntValue2, iIntValue3, offerAppliedDecode, dDoubleValue, dDoubleValue2, dDoubleValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 5:
                    offerAppliedDecode = OfferApplied.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    break;
                case 7:
                    dDoubleValue2 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    break;
                case 8:
                    dDoubleValue3 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Price price = (Price) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (price.getMrp() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(price.getMrp()));
        }
        if (!Intrinsics.e(price.getCurrency(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, price.getCurrency());
        }
        if (price.getStore_price() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(price.getStore_price()));
        }
        if (price.getOffer_price() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(price.getOffer_price()));
        }
        if (price.getOffer_applied() != null) {
            OfferApplied.ADAPTER.encodeWithTag(protoWriter, 5, price.getOffer_applied());
        }
        if (!Double.valueOf(price.getMrp_double()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 6, Double.valueOf(price.getMrp_double()));
        }
        if (!Double.valueOf(price.getStore_price_double()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 7, Double.valueOf(price.getStore_price_double()));
        }
        if (!Double.valueOf(price.getOffer_price_double()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 8, Double.valueOf(price.getOffer_price_double()));
        }
        protoWriter.writeBytes(price.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Price price = (Price) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int iE = price.unknownFields().e();
        if (price.getMrp() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(price.getMrp()));
        }
        if (!Intrinsics.e(price.getCurrency(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, price.getCurrency());
        }
        if (price.getStore_price() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(price.getStore_price()));
        }
        if (price.getOffer_price() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(price.getOffer_price()));
        }
        if (price.getOffer_applied() != null) {
            iE += OfferApplied.ADAPTER.encodedSizeWithTag(5, price.getOffer_applied());
        }
        if (!Double.valueOf(price.getMrp_double()).equals(dValueOf)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(6, Double.valueOf(price.getMrp_double()));
        }
        if (!Double.valueOf(price.getStore_price_double()).equals(dValueOf)) {
            iE += ProtoAdapter.DOUBLE.encodedSizeWithTag(7, Double.valueOf(price.getStore_price_double()));
        }
        return !Double.valueOf(price.getOffer_price_double()).equals(dValueOf) ? ProtoAdapter.DOUBLE.encodedSizeWithTag(8, Double.valueOf(price.getOffer_price_double())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Price price = (Price) obj;
        OfferApplied offer_applied = price.getOffer_applied();
        return Price.a(price, offer_applied != null ? OfferApplied.ADAPTER.redact(offer_applied) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Price price = (Price) obj;
        reverseProtoWriter.writeBytes(price.unknownFields());
        Double dValueOf = Double.valueOf(price.getOffer_price_double());
        Double dValueOf2 = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!dValueOf.equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 8, Double.valueOf(price.getOffer_price_double()));
        }
        if (!Double.valueOf(price.getStore_price_double()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 7, Double.valueOf(price.getStore_price_double()));
        }
        if (!Double.valueOf(price.getMrp_double()).equals(dValueOf2)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 6, Double.valueOf(price.getMrp_double()));
        }
        if (price.getOffer_applied() != null) {
            OfferApplied.ADAPTER.encodeWithTag(reverseProtoWriter, 5, price.getOffer_applied());
        }
        if (price.getOffer_price() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(price.getOffer_price()));
        }
        if (price.getStore_price() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(price.getStore_price()));
        }
        if (!Intrinsics.e(price.getCurrency(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, price.getCurrency());
        }
        if (price.getMrp() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(price.getMrp()));
        }
    }
}
