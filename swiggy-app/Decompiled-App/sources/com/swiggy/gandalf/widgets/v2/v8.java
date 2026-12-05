package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GiftRevealWidget.OfferBanner(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GiftRevealWidget.OfferBanner offerBanner = (GiftRevealWidget.OfferBanner) obj;
        if (!Intrinsics.e(offerBanner.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerBanner.getTitle());
        }
        if (!Intrinsics.e(offerBanner.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerBanner.getSub_title());
        }
        if (!Intrinsics.e(offerBanner.getPrefix_offer_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerBanner.getPrefix_offer_text());
        }
        if (!Intrinsics.e(offerBanner.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerBanner.getCoupon_code());
        }
        protoWriter.writeBytes(offerBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GiftRevealWidget.OfferBanner offerBanner = (GiftRevealWidget.OfferBanner) obj;
        int iE = offerBanner.unknownFields().e();
        if (!Intrinsics.e(offerBanner.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerBanner.getTitle());
        }
        if (!Intrinsics.e(offerBanner.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerBanner.getSub_title());
        }
        if (!Intrinsics.e(offerBanner.getPrefix_offer_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerBanner.getPrefix_offer_text());
        }
        return !Intrinsics.e(offerBanner.getCoupon_code(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, offerBanner.getCoupon_code()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GiftRevealWidget.OfferBanner.a((GiftRevealWidget.OfferBanner) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GiftRevealWidget.OfferBanner offerBanner = (GiftRevealWidget.OfferBanner) obj;
        reverseProtoWriter.writeBytes(offerBanner.unknownFields());
        if (!Intrinsics.e(offerBanner.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerBanner.getCoupon_code());
        }
        if (!Intrinsics.e(offerBanner.getPrefix_offer_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerBanner.getPrefix_offer_text());
        }
        if (!Intrinsics.e(offerBanner.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerBanner.getSub_title());
        }
        if (Intrinsics.e(offerBanner.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerBanner.getTitle());
    }
}
