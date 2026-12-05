package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.RichText;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Rating ratingDecode = null;
        OfferInfoV3 offerInfoV3Decode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Outlets.OutletInfo(strDecode, ratingDecode, arrayList, offerInfoV3Decode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                ratingDecode = Rating.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(RichText.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                offerInfoV3Decode = OfferInfoV3.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Outlets.OutletInfo outletInfo = (Outlets.OutletInfo) obj;
        if (!Intrinsics.e(outletInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, outletInfo.getAddress());
        }
        if (outletInfo.getRatings_info() != null) {
            Rating.ADAPTER.encodeWithTag(protoWriter, 2, outletInfo.getRatings_info());
        }
        RichText.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, outletInfo.getInfo_list());
        if (outletInfo.getOffer_info() != null) {
            OfferInfoV3.ADAPTER.encodeWithTag(protoWriter, 4, outletInfo.getOffer_info());
        }
        protoWriter.writeBytes(outletInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Outlets.OutletInfo outletInfo = (Outlets.OutletInfo) obj;
        int iE = outletInfo.unknownFields().e();
        if (!Intrinsics.e(outletInfo.getAddress(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, outletInfo.getAddress());
        }
        if (outletInfo.getRatings_info() != null) {
            iE += Rating.ADAPTER.encodedSizeWithTag(2, outletInfo.getRatings_info());
        }
        int iEncodedSizeWithTag = RichText.ADAPTER.asRepeated().encodedSizeWithTag(3, outletInfo.getInfo_list()) + iE;
        return outletInfo.getOffer_info() != null ? OfferInfoV3.ADAPTER.encodedSizeWithTag(4, outletInfo.getOffer_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Outlets.OutletInfo outletInfo = (Outlets.OutletInfo) obj;
        Rating ratings_info = outletInfo.getRatings_info();
        Rating ratingRedact = ratings_info != null ? Rating.ADAPTER.redact(ratings_info) : null;
        List listM256redactElements = Internal.m256redactElements(outletInfo.getInfo_list(), RichText.ADAPTER);
        OfferInfoV3 offer_info = outletInfo.getOffer_info();
        return Outlets.OutletInfo.a(outletInfo, ratingRedact, listM256redactElements, offer_info != null ? OfferInfoV3.ADAPTER.redact(offer_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Outlets.OutletInfo outletInfo = (Outlets.OutletInfo) obj;
        reverseProtoWriter.writeBytes(outletInfo.unknownFields());
        if (outletInfo.getOffer_info() != null) {
            OfferInfoV3.ADAPTER.encodeWithTag(reverseProtoWriter, 4, outletInfo.getOffer_info());
        }
        RichText.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, outletInfo.getInfo_list());
        if (outletInfo.getRatings_info() != null) {
            Rating.ADAPTER.encodeWithTag(reverseProtoWriter, 2, outletInfo.getRatings_info());
        }
        if (Intrinsics.e(outletInfo.getAddress(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, outletInfo.getAddress());
    }
}
