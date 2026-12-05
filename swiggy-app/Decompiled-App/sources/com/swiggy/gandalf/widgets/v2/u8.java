package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        GiftRevealWidget.OfferBanner offerBannerDecode = null;
        GiftRevealWidget.Timer timerDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        Cta ctaDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GiftRevealWidget(strDecode, strDecode5, strDecode2, strDecode3, offerBannerDecode, timerDecode, accessibilityDecode, ctaDecode, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    offerBannerDecode = GiftRevealWidget.OfferBanner.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    timerDecode = GiftRevealWidget.Timer.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GiftRevealWidget giftRevealWidget = (GiftRevealWidget) obj;
        if (!Intrinsics.e(giftRevealWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, giftRevealWidget.getWidget_id());
        }
        if (!Intrinsics.e(giftRevealWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, giftRevealWidget.getBanner_id());
        }
        if (!Intrinsics.e(giftRevealWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, giftRevealWidget.getTitle());
        }
        if (!Intrinsics.e(giftRevealWidget.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, giftRevealWidget.getSub_title());
        }
        if (giftRevealWidget.getOffer() != null) {
            GiftRevealWidget.OfferBanner.ADAPTER.encodeWithTag(protoWriter, 5, giftRevealWidget.getOffer());
        }
        if (giftRevealWidget.getTimer() != null) {
            GiftRevealWidget.Timer.ADAPTER.encodeWithTag(protoWriter, 6, giftRevealWidget.getTimer());
        }
        if (giftRevealWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 7, giftRevealWidget.getAccessibility());
        }
        if (giftRevealWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, giftRevealWidget.getAction());
        }
        if (!Intrinsics.e(giftRevealWidget.getLottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, giftRevealWidget.getLottie_id());
        }
        protoWriter.writeBytes(giftRevealWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GiftRevealWidget giftRevealWidget = (GiftRevealWidget) obj;
        int iE = giftRevealWidget.unknownFields().e();
        if (!Intrinsics.e(giftRevealWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, giftRevealWidget.getWidget_id());
        }
        if (!Intrinsics.e(giftRevealWidget.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, giftRevealWidget.getBanner_id());
        }
        if (!Intrinsics.e(giftRevealWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, giftRevealWidget.getTitle());
        }
        if (!Intrinsics.e(giftRevealWidget.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, giftRevealWidget.getSub_title());
        }
        if (giftRevealWidget.getOffer() != null) {
            iE += GiftRevealWidget.OfferBanner.ADAPTER.encodedSizeWithTag(5, giftRevealWidget.getOffer());
        }
        if (giftRevealWidget.getTimer() != null) {
            iE += GiftRevealWidget.Timer.ADAPTER.encodedSizeWithTag(6, giftRevealWidget.getTimer());
        }
        if (giftRevealWidget.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(7, giftRevealWidget.getAccessibility());
        }
        if (giftRevealWidget.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(8, giftRevealWidget.getAction());
        }
        return !Intrinsics.e(giftRevealWidget.getLottie_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, giftRevealWidget.getLottie_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GiftRevealWidget giftRevealWidget = (GiftRevealWidget) obj;
        GiftRevealWidget.OfferBanner offer = giftRevealWidget.getOffer();
        GiftRevealWidget.OfferBanner offerBannerRedact = offer != null ? GiftRevealWidget.OfferBanner.ADAPTER.redact(offer) : null;
        GiftRevealWidget.Timer timer = giftRevealWidget.getTimer();
        GiftRevealWidget.Timer timerRedact = timer != null ? GiftRevealWidget.Timer.ADAPTER.redact(timer) : null;
        ImageInfoLayoutCard.Accessibility accessibility = giftRevealWidget.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        Cta action = giftRevealWidget.getAction();
        return GiftRevealWidget.a(giftRevealWidget, offerBannerRedact, timerRedact, accessibilityRedact, action != null ? Cta.ADAPTER.redact(action) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GiftRevealWidget giftRevealWidget = (GiftRevealWidget) obj;
        reverseProtoWriter.writeBytes(giftRevealWidget.unknownFields());
        if (!Intrinsics.e(giftRevealWidget.getLottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, giftRevealWidget.getLottie_id());
        }
        if (giftRevealWidget.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, giftRevealWidget.getAction());
        }
        if (giftRevealWidget.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 7, giftRevealWidget.getAccessibility());
        }
        if (giftRevealWidget.getTimer() != null) {
            GiftRevealWidget.Timer.ADAPTER.encodeWithTag(reverseProtoWriter, 6, giftRevealWidget.getTimer());
        }
        if (giftRevealWidget.getOffer() != null) {
            GiftRevealWidget.OfferBanner.ADAPTER.encodeWithTag(reverseProtoWriter, 5, giftRevealWidget.getOffer());
        }
        if (!Intrinsics.e(giftRevealWidget.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, giftRevealWidget.getSub_title());
        }
        if (!Intrinsics.e(giftRevealWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, giftRevealWidget.getTitle());
        }
        if (!Intrinsics.e(giftRevealWidget.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, giftRevealWidget.getBanner_id());
        }
        if (Intrinsics.e(giftRevealWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, giftRevealWidget.getWidget_id());
    }
}
