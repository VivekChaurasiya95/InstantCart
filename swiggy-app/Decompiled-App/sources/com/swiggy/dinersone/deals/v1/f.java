package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMetaDecode = null;
        boolean zBooleanValue = false;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutOfferPresentationInfo(strDecode, strDecode3, strDecode4, strDecode2, dineoutOfferPresentationInfoMetaDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    dineoutOfferPresentationInfoMetaDecode = DineoutOfferPresentationInfoMeta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutOfferPresentationInfo dineoutOfferPresentationInfo = (DineoutOfferPresentationInfo) obj;
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dineoutOfferPresentationInfo.getType());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dineoutOfferPresentationInfo.getTitle());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getSlot_str(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dineoutOfferPresentationInfo.getSlot_str());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dineoutOfferPresentationInfo.getSubtitle());
        }
        if (dineoutOfferPresentationInfo.getDineout_offer_presentation_info_meta() != null) {
            DineoutOfferPresentationInfoMeta.ADAPTER.encodeWithTag(protoWriter, 5, dineoutOfferPresentationInfo.getDineout_offer_presentation_info_meta());
        }
        if (dineoutOfferPresentationInfo.getIs_offer_applicable_now()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(dineoutOfferPresentationInfo.getIs_offer_applicable_now()));
        }
        protoWriter.writeBytes(dineoutOfferPresentationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutOfferPresentationInfo dineoutOfferPresentationInfo = (DineoutOfferPresentationInfo) obj;
        int iE = dineoutOfferPresentationInfo.unknownFields().e();
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dineoutOfferPresentationInfo.getType());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dineoutOfferPresentationInfo.getTitle());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getSlot_str(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dineoutOfferPresentationInfo.getSlot_str());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dineoutOfferPresentationInfo.getSubtitle());
        }
        if (dineoutOfferPresentationInfo.getDineout_offer_presentation_info_meta() != null) {
            iE += DineoutOfferPresentationInfoMeta.ADAPTER.encodedSizeWithTag(5, dineoutOfferPresentationInfo.getDineout_offer_presentation_info_meta());
        }
        return dineoutOfferPresentationInfo.getIs_offer_applicable_now() ? ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(dineoutOfferPresentationInfo.getIs_offer_applicable_now())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutOfferPresentationInfo dineoutOfferPresentationInfo = (DineoutOfferPresentationInfo) obj;
        DineoutOfferPresentationInfoMeta dineout_offer_presentation_info_meta = dineoutOfferPresentationInfo.getDineout_offer_presentation_info_meta();
        return DineoutOfferPresentationInfo.a(dineoutOfferPresentationInfo, dineout_offer_presentation_info_meta != null ? DineoutOfferPresentationInfoMeta.ADAPTER.redact(dineout_offer_presentation_info_meta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutOfferPresentationInfo dineoutOfferPresentationInfo = (DineoutOfferPresentationInfo) obj;
        reverseProtoWriter.writeBytes(dineoutOfferPresentationInfo.unknownFields());
        if (dineoutOfferPresentationInfo.getIs_offer_applicable_now()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(dineoutOfferPresentationInfo.getIs_offer_applicable_now()));
        }
        if (dineoutOfferPresentationInfo.getDineout_offer_presentation_info_meta() != null) {
            DineoutOfferPresentationInfoMeta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, dineoutOfferPresentationInfo.getDineout_offer_presentation_info_meta());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dineoutOfferPresentationInfo.getSubtitle());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getSlot_str(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dineoutOfferPresentationInfo.getSlot_str());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dineoutOfferPresentationInfo.getTitle());
        }
        if (Intrinsics.e(dineoutOfferPresentationInfo.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dineoutOfferPresentationInfo.getType());
    }
}
