package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        AnimationConfig animationConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PayAtRestaurantOffers(arrayList, textInfoDecode, animationConfigDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(PayAtRestaurantOffers.OfferList.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                animationConfigDecode = AnimationConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers payAtRestaurantOffers = (PayAtRestaurantOffers) obj;
        PayAtRestaurantOffers.OfferList.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, payAtRestaurantOffers.getOffers());
        if (payAtRestaurantOffers.getAdditional_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, payAtRestaurantOffers.getAdditional_info());
        }
        if (payAtRestaurantOffers.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(protoWriter, 3, payAtRestaurantOffers.getAnimation_config());
        }
        if (!Intrinsics.e(payAtRestaurantOffers.getCelebratory_offer_lottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, payAtRestaurantOffers.getCelebratory_offer_lottie_url());
        }
        protoWriter.writeBytes(payAtRestaurantOffers.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PayAtRestaurantOffers payAtRestaurantOffers = (PayAtRestaurantOffers) obj;
        int iEncodedSizeWithTag = PayAtRestaurantOffers.OfferList.ADAPTER.asRepeated().encodedSizeWithTag(1, payAtRestaurantOffers.getOffers()) + payAtRestaurantOffers.unknownFields().e();
        if (payAtRestaurantOffers.getAdditional_info() != null) {
            iEncodedSizeWithTag += TextInfo.ADAPTER.encodedSizeWithTag(2, payAtRestaurantOffers.getAdditional_info());
        }
        if (payAtRestaurantOffers.getAnimation_config() != null) {
            iEncodedSizeWithTag += AnimationConfig.ADAPTER.encodedSizeWithTag(3, payAtRestaurantOffers.getAnimation_config());
        }
        return !Intrinsics.e(payAtRestaurantOffers.getCelebratory_offer_lottie_url(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, payAtRestaurantOffers.getCelebratory_offer_lottie_url()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PayAtRestaurantOffers payAtRestaurantOffers = (PayAtRestaurantOffers) obj;
        List listM256redactElements = Internal.m256redactElements(payAtRestaurantOffers.getOffers(), PayAtRestaurantOffers.OfferList.ADAPTER);
        TextInfo additional_info = payAtRestaurantOffers.getAdditional_info();
        TextInfo textInfoRedact = additional_info != null ? TextInfo.ADAPTER.redact(additional_info) : null;
        AnimationConfig animation_config = payAtRestaurantOffers.getAnimation_config();
        return PayAtRestaurantOffers.a(payAtRestaurantOffers, listM256redactElements, textInfoRedact, animation_config != null ? AnimationConfig.ADAPTER.redact(animation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers payAtRestaurantOffers = (PayAtRestaurantOffers) obj;
        reverseProtoWriter.writeBytes(payAtRestaurantOffers.unknownFields());
        if (!Intrinsics.e(payAtRestaurantOffers.getCelebratory_offer_lottie_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, payAtRestaurantOffers.getCelebratory_offer_lottie_url());
        }
        if (payAtRestaurantOffers.getAnimation_config() != null) {
            AnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, payAtRestaurantOffers.getAnimation_config());
        }
        if (payAtRestaurantOffers.getAdditional_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, payAtRestaurantOffers.getAdditional_info());
        }
        PayAtRestaurantOffers.OfferList.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, payAtRestaurantOffers.getOffers());
    }
}
