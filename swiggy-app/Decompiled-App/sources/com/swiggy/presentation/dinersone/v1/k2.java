package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipInfo;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class k2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        LogoCtx logoCtxDecode = null;
        Timer timerDecode = null;
        TooltipInfo tooltipInfoDecode = null;
        PayAtRestaurantOffers.Offer.Header headerDecode = null;
        PayAtRestaurantOffers.Offer.Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PayAtRestaurantOffers.Offer(textInfoDecode, textInfoDecode2, logoCtxDecode, timerDecode, tooltipInfoDecode, arrayList, headerDecode, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    timerDecode = Timer.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    tooltipInfoDecode = TooltipInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 7:
                    headerDecode = PayAtRestaurantOffers.Offer.Header.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    styleDecode = PayAtRestaurantOffers.Offer.Style.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers.Offer offer = (PayAtRestaurantOffers.Offer) obj;
        if (offer.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, offer.getText());
        }
        if (offer.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, offer.getSubtext());
        }
        if (offer.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 3, offer.getLogo_ctx());
        }
        if (offer.getTimer() != null) {
            Timer.ADAPTER.encodeWithTag(protoWriter, 4, offer.getTimer());
        }
        if (offer.getExpiry_tool_tip() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(protoWriter, 5, offer.getExpiry_tool_tip());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 6, offer.getOffer_ids());
        if (offer.getHeader_() != null) {
            PayAtRestaurantOffers.Offer.Header.ADAPTER.encodeWithTag(protoWriter, 7, offer.getHeader_());
        }
        if (offer.getExpired_style() != null) {
            PayAtRestaurantOffers.Offer.Style.ADAPTER.encodeWithTag(protoWriter, 8, offer.getExpired_style());
        }
        protoWriter.writeBytes(offer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PayAtRestaurantOffers.Offer offer = (PayAtRestaurantOffers.Offer) obj;
        int iE = offer.unknownFields().e();
        if (offer.getText() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, offer.getText());
        }
        if (offer.getSubtext() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, offer.getSubtext());
        }
        if (offer.getLogo_ctx() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(3, offer.getLogo_ctx());
        }
        if (offer.getTimer() != null) {
            iE += Timer.ADAPTER.encodedSizeWithTag(4, offer.getTimer());
        }
        if (offer.getExpiry_tool_tip() != null) {
            iE += TooltipInfo.ADAPTER.encodedSizeWithTag(5, offer.getExpiry_tool_tip());
        }
        int iEncodedSizeWithTag = ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(6, offer.getOffer_ids()) + iE;
        if (offer.getHeader_() != null) {
            iEncodedSizeWithTag += PayAtRestaurantOffers.Offer.Header.ADAPTER.encodedSizeWithTag(7, offer.getHeader_());
        }
        return offer.getExpired_style() != null ? PayAtRestaurantOffers.Offer.Style.ADAPTER.encodedSizeWithTag(8, offer.getExpired_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PayAtRestaurantOffers.Offer offer = (PayAtRestaurantOffers.Offer) obj;
        TextInfo text = offer.getText();
        TextInfo textInfoRedact = text != null ? TextInfo.ADAPTER.redact(text) : null;
        TextInfo subtext = offer.getSubtext();
        TextInfo textInfoRedact2 = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        LogoCtx logo_ctx = offer.getLogo_ctx();
        LogoCtx logoCtxRedact = logo_ctx != null ? LogoCtx.ADAPTER.redact(logo_ctx) : null;
        Timer timer = offer.getTimer();
        Timer timerRedact = timer != null ? Timer.ADAPTER.redact(timer) : null;
        TooltipInfo expiry_tool_tip = offer.getExpiry_tool_tip();
        TooltipInfo tooltipInfoRedact = expiry_tool_tip != null ? TooltipInfo.ADAPTER.redact(expiry_tool_tip) : null;
        PayAtRestaurantOffers.Offer.Header header_ = offer.getHeader_();
        PayAtRestaurantOffers.Offer.Header headerRedact = header_ != null ? PayAtRestaurantOffers.Offer.Header.ADAPTER.redact(header_) : null;
        PayAtRestaurantOffers.Offer.Style expired_style = offer.getExpired_style();
        return PayAtRestaurantOffers.Offer.a(offer, textInfoRedact, textInfoRedact2, logoCtxRedact, timerRedact, tooltipInfoRedact, headerRedact, expired_style != null ? PayAtRestaurantOffers.Offer.Style.ADAPTER.redact(expired_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers.Offer offer = (PayAtRestaurantOffers.Offer) obj;
        reverseProtoWriter.writeBytes(offer.unknownFields());
        if (offer.getExpired_style() != null) {
            PayAtRestaurantOffers.Offer.Style.ADAPTER.encodeWithTag(reverseProtoWriter, 8, offer.getExpired_style());
        }
        if (offer.getHeader_() != null) {
            PayAtRestaurantOffers.Offer.Header.ADAPTER.encodeWithTag(reverseProtoWriter, 7, offer.getHeader_());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 6, offer.getOffer_ids());
        if (offer.getExpiry_tool_tip() != null) {
            TooltipInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offer.getExpiry_tool_tip());
        }
        if (offer.getTimer() != null) {
            Timer.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offer.getTimer());
        }
        if (offer.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offer.getLogo_ctx());
        }
        if (offer.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, offer.getSubtext());
        }
        if (offer.getText() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offer.getText());
        }
    }
}
