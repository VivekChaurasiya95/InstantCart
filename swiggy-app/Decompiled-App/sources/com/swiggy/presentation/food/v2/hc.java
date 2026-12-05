package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_INVALID stacked_widget_availability_invalid = StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        StackedWidgetLogoCtx stackedWidgetLogoCtxDecode = null;
        StackedWidgetLogoCtx stackedWidgetLogoCtxDecode2 = null;
        StackedWidgetAvailability stackedWidgetAvailabilityDecode = stacked_widget_availability_invalid;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetOfferPresentation(strDecode6, stackedWidgetLogoCtxDecode, strDecode, strDecode2, stackedWidgetAvailabilityDecode, stackedWidgetLogoCtxDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    stackedWidgetLogoCtxDecode = StackedWidgetLogoCtx.ADAPTER.decode(protoReader);
                    continue;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 5:
                    try {
                        stackedWidgetAvailabilityDecode = StackedWidgetAvailability.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        strDecode6 = strDecode6;
                        stackedWidgetAvailabilityDecode = stackedWidgetAvailabilityDecode;
                    }
                    break;
                case 6:
                    stackedWidgetLogoCtxDecode2 = StackedWidgetLogoCtx.ADAPTER.decode(protoReader);
                    continue;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode6 = strDecode6;
            stackedWidgetAvailabilityDecode = stackedWidgetAvailabilityDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation = (StackedWidgetOfferPresentation) obj;
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetOfferPresentation.getHeader_());
        }
        if (stackedWidgetOfferPresentation.getOffer_logo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(protoWriter, 2, stackedWidgetOfferPresentation.getOffer_logo());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stackedWidgetOfferPresentation.getType());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getSub_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, stackedWidgetOfferPresentation.getSub_type());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getAvailability(), StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_INVALID.INSTANCE)) {
            StackedWidgetAvailability.ADAPTER.encodeWithTag(protoWriter, 5, stackedWidgetOfferPresentation.getAvailability());
        }
        if (stackedWidgetOfferPresentation.getOther_offer_logo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(protoWriter, 6, stackedWidgetOfferPresentation.getOther_offer_logo());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, stackedWidgetOfferPresentation.getDeal_category());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getAdditional_offer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, stackedWidgetOfferPresentation.getAdditional_offer());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getAvailability_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, stackedWidgetOfferPresentation.getAvailability_description());
        }
        protoWriter.writeBytes(stackedWidgetOfferPresentation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation = (StackedWidgetOfferPresentation) obj;
        int iE = stackedWidgetOfferPresentation.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetOfferPresentation.getHeader_());
        }
        if (stackedWidgetOfferPresentation.getOffer_logo() != null) {
            iE += StackedWidgetLogoCtx.ADAPTER.encodedSizeWithTag(2, stackedWidgetOfferPresentation.getOffer_logo());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, stackedWidgetOfferPresentation.getType());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getSub_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, stackedWidgetOfferPresentation.getSub_type());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getAvailability(), StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_INVALID.INSTANCE)) {
            iE += StackedWidgetAvailability.ADAPTER.encodedSizeWithTag(5, stackedWidgetOfferPresentation.getAvailability());
        }
        if (stackedWidgetOfferPresentation.getOther_offer_logo() != null) {
            iE += StackedWidgetLogoCtx.ADAPTER.encodedSizeWithTag(6, stackedWidgetOfferPresentation.getOther_offer_logo());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getDeal_category(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, stackedWidgetOfferPresentation.getDeal_category());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getAdditional_offer(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, stackedWidgetOfferPresentation.getAdditional_offer());
        }
        return !Intrinsics.e(stackedWidgetOfferPresentation.getAvailability_description(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, stackedWidgetOfferPresentation.getAvailability_description()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation = (StackedWidgetOfferPresentation) obj;
        StackedWidgetLogoCtx offer_logo = stackedWidgetOfferPresentation.getOffer_logo();
        StackedWidgetLogoCtx stackedWidgetLogoCtxRedact = offer_logo != null ? StackedWidgetLogoCtx.ADAPTER.redact(offer_logo) : null;
        StackedWidgetLogoCtx other_offer_logo = stackedWidgetOfferPresentation.getOther_offer_logo();
        return StackedWidgetOfferPresentation.a(stackedWidgetOfferPresentation, stackedWidgetLogoCtxRedact, other_offer_logo != null ? StackedWidgetLogoCtx.ADAPTER.redact(other_offer_logo) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetOfferPresentation stackedWidgetOfferPresentation = (StackedWidgetOfferPresentation) obj;
        reverseProtoWriter.writeBytes(stackedWidgetOfferPresentation.unknownFields());
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getAvailability_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, stackedWidgetOfferPresentation.getAvailability_description());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getAdditional_offer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, stackedWidgetOfferPresentation.getAdditional_offer());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getDeal_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, stackedWidgetOfferPresentation.getDeal_category());
        }
        if (stackedWidgetOfferPresentation.getOther_offer_logo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 6, stackedWidgetOfferPresentation.getOther_offer_logo());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getAvailability(), StackedWidgetAvailability.STACKED_WIDGET_AVAILABILITY_INVALID.INSTANCE)) {
            StackedWidgetAvailability.ADAPTER.encodeWithTag(reverseProtoWriter, 5, stackedWidgetOfferPresentation.getAvailability());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getSub_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, stackedWidgetOfferPresentation.getSub_type());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentation.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stackedWidgetOfferPresentation.getType());
        }
        if (stackedWidgetOfferPresentation.getOffer_logo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stackedWidgetOfferPresentation.getOffer_logo());
        }
        if (Intrinsics.e(stackedWidgetOfferPresentation.getHeader_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedWidgetOfferPresentation.getHeader_());
    }
}
