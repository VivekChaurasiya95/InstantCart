package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        boolean zBooleanValue = false;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferHalfCard(strDecode, strDecode5, strDecode2, strDecode3, zBooleanValue, strDecode4, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferHalfCard offerHalfCard = (OfferHalfCard) obj;
        if (!Intrinsics.e(offerHalfCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerHalfCard.getTitle());
        }
        if (!Intrinsics.e(offerHalfCard.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerHalfCard.getSubtitle());
        }
        if (!Intrinsics.e(offerHalfCard.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerHalfCard.getCoupon_code());
        }
        if (!Intrinsics.e(offerHalfCard.getOffer_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerHalfCard.getOffer_image_id());
        }
        if (offerHalfCard.getShow_copy_button()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(offerHalfCard.getShow_copy_button()));
        }
        if (!Intrinsics.e(offerHalfCard.getTnc_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, offerHalfCard.getTnc_title());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 7, offerHalfCard.getTnc());
        protoWriter.writeBytes(offerHalfCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferHalfCard offerHalfCard = (OfferHalfCard) obj;
        int iE = offerHalfCard.unknownFields().e();
        if (!Intrinsics.e(offerHalfCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerHalfCard.getTitle());
        }
        if (!Intrinsics.e(offerHalfCard.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerHalfCard.getSubtitle());
        }
        if (!Intrinsics.e(offerHalfCard.getCoupon_code(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerHalfCard.getCoupon_code());
        }
        if (!Intrinsics.e(offerHalfCard.getOffer_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offerHalfCard.getOffer_image_id());
        }
        if (offerHalfCard.getShow_copy_button()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(offerHalfCard.getShow_copy_button()));
        }
        if (!Intrinsics.e(offerHalfCard.getTnc_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, offerHalfCard.getTnc_title());
        }
        return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(7, offerHalfCard.getTnc()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return OfferHalfCard.a((OfferHalfCard) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferHalfCard offerHalfCard = (OfferHalfCard) obj;
        reverseProtoWriter.writeBytes(offerHalfCard.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 7, offerHalfCard.getTnc());
        if (!Intrinsics.e(offerHalfCard.getTnc_title(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, offerHalfCard.getTnc_title());
        }
        if (offerHalfCard.getShow_copy_button()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(offerHalfCard.getShow_copy_button()));
        }
        if (!Intrinsics.e(offerHalfCard.getOffer_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, offerHalfCard.getOffer_image_id());
        }
        if (!Intrinsics.e(offerHalfCard.getCoupon_code(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, offerHalfCard.getCoupon_code());
        }
        if (!Intrinsics.e(offerHalfCard.getSubtitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, offerHalfCard.getSubtitle());
        }
        if (Intrinsics.e(offerHalfCard.getTitle(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, offerHalfCard.getTitle());
    }
}
