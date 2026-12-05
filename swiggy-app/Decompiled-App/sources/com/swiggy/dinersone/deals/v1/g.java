package com.swiggy.dinersone.deals.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutOfferPresentationInfoMeta(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta = (DineoutOfferPresentationInfoMeta) obj;
        if (!Intrinsics.e(dineoutOfferPresentationInfoMeta.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dineoutOfferPresentationInfoMeta.getSubtitle());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfoMeta.getDetail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dineoutOfferPresentationInfoMeta.getDetail());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfoMeta.getSlot_detail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dineoutOfferPresentationInfoMeta.getSlot_detail());
        }
        protoWriter.writeBytes(dineoutOfferPresentationInfoMeta.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta = (DineoutOfferPresentationInfoMeta) obj;
        int iE = dineoutOfferPresentationInfoMeta.unknownFields().e();
        if (!Intrinsics.e(dineoutOfferPresentationInfoMeta.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dineoutOfferPresentationInfoMeta.getSubtitle());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfoMeta.getDetail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dineoutOfferPresentationInfoMeta.getDetail());
        }
        return !Intrinsics.e(dineoutOfferPresentationInfoMeta.getSlot_detail(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, dineoutOfferPresentationInfoMeta.getSlot_detail()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DineoutOfferPresentationInfoMeta.a((DineoutOfferPresentationInfoMeta) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutOfferPresentationInfoMeta dineoutOfferPresentationInfoMeta = (DineoutOfferPresentationInfoMeta) obj;
        reverseProtoWriter.writeBytes(dineoutOfferPresentationInfoMeta.unknownFields());
        if (!Intrinsics.e(dineoutOfferPresentationInfoMeta.getSlot_detail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dineoutOfferPresentationInfoMeta.getSlot_detail());
        }
        if (!Intrinsics.e(dineoutOfferPresentationInfoMeta.getDetail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dineoutOfferPresentationInfoMeta.getDetail());
        }
        if (Intrinsics.e(dineoutOfferPresentationInfoMeta.getSubtitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dineoutOfferPresentationInfoMeta.getSubtitle());
    }
}
