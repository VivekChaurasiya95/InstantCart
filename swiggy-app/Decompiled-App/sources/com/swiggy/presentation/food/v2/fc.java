package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StackedWidgetLogoCtx stackedWidgetLogoCtxDecode = null;
        StackedWidgetOfferPresentation stackedWidgetOfferPresentationDecode = null;
        StackedWidgetOfferPresentation stackedWidgetOfferPresentationDecode2 = null;
        StackedWidgetOfferPresentation stackedWidgetOfferPresentationDecode3 = null;
        StackedWidgetOffersWrapper stackedWidgetOffersWrapperDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetOfferInfoV2(stackedWidgetLogoCtxDecode, stackedWidgetOfferPresentationDecode, stackedWidgetOfferPresentationDecode2, stackedWidgetOfferPresentationDecode3, stackedWidgetOffersWrapperDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stackedWidgetLogoCtxDecode = StackedWidgetLogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                stackedWidgetOfferPresentationDecode = StackedWidgetOfferPresentation.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                stackedWidgetOfferPresentationDecode2 = StackedWidgetOfferPresentation.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                stackedWidgetOfferPresentationDecode3 = StackedWidgetOfferPresentation.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                stackedWidgetOffersWrapperDecode = StackedWidgetOffersWrapper.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetOfferInfoV2 stackedWidgetOfferInfoV2 = (StackedWidgetOfferInfoV2) obj;
        if (stackedWidgetOfferInfoV2.getOne_exclusive() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, stackedWidgetOfferInfoV2.getOne_exclusive());
        }
        if (stackedWidgetOfferInfoV2.getVendor_offer() != null) {
            StackedWidgetOfferPresentation.ADAPTER.encodeWithTag(protoWriter, 2, stackedWidgetOfferInfoV2.getVendor_offer());
        }
        if (stackedWidgetOfferInfoV2.getExtra_offer() != null) {
            StackedWidgetOfferPresentation.ADAPTER.encodeWithTag(protoWriter, 3, stackedWidgetOfferInfoV2.getExtra_offer());
        }
        if (stackedWidgetOfferInfoV2.getCustomer_offer() != null) {
            StackedWidgetOfferPresentation.ADAPTER.encodeWithTag(protoWriter, 4, stackedWidgetOfferInfoV2.getCustomer_offer());
        }
        if (stackedWidgetOfferInfoV2.getOther_offers() != null) {
            StackedWidgetOffersWrapper.ADAPTER.encodeWithTag(protoWriter, 5, stackedWidgetOfferInfoV2.getOther_offers());
        }
        protoWriter.writeBytes(stackedWidgetOfferInfoV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetOfferInfoV2 stackedWidgetOfferInfoV2 = (StackedWidgetOfferInfoV2) obj;
        int iE = stackedWidgetOfferInfoV2.unknownFields().e();
        if (stackedWidgetOfferInfoV2.getOne_exclusive() != null) {
            iE += StackedWidgetLogoCtx.ADAPTER.encodedSizeWithTag(1, stackedWidgetOfferInfoV2.getOne_exclusive());
        }
        if (stackedWidgetOfferInfoV2.getVendor_offer() != null) {
            iE += StackedWidgetOfferPresentation.ADAPTER.encodedSizeWithTag(2, stackedWidgetOfferInfoV2.getVendor_offer());
        }
        if (stackedWidgetOfferInfoV2.getExtra_offer() != null) {
            iE += StackedWidgetOfferPresentation.ADAPTER.encodedSizeWithTag(3, stackedWidgetOfferInfoV2.getExtra_offer());
        }
        if (stackedWidgetOfferInfoV2.getCustomer_offer() != null) {
            iE += StackedWidgetOfferPresentation.ADAPTER.encodedSizeWithTag(4, stackedWidgetOfferInfoV2.getCustomer_offer());
        }
        return stackedWidgetOfferInfoV2.getOther_offers() != null ? StackedWidgetOffersWrapper.ADAPTER.encodedSizeWithTag(5, stackedWidgetOfferInfoV2.getOther_offers()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetOfferInfoV2 stackedWidgetOfferInfoV2 = (StackedWidgetOfferInfoV2) obj;
        StackedWidgetLogoCtx one_exclusive = stackedWidgetOfferInfoV2.getOne_exclusive();
        StackedWidgetLogoCtx stackedWidgetLogoCtxRedact = one_exclusive != null ? StackedWidgetLogoCtx.ADAPTER.redact(one_exclusive) : null;
        StackedWidgetOfferPresentation vendor_offer = stackedWidgetOfferInfoV2.getVendor_offer();
        StackedWidgetOfferPresentation stackedWidgetOfferPresentationRedact = vendor_offer != null ? StackedWidgetOfferPresentation.ADAPTER.redact(vendor_offer) : null;
        StackedWidgetOfferPresentation extra_offer = stackedWidgetOfferInfoV2.getExtra_offer();
        StackedWidgetOfferPresentation stackedWidgetOfferPresentationRedact2 = extra_offer != null ? StackedWidgetOfferPresentation.ADAPTER.redact(extra_offer) : null;
        StackedWidgetOfferPresentation customer_offer = stackedWidgetOfferInfoV2.getCustomer_offer();
        StackedWidgetOfferPresentation stackedWidgetOfferPresentationRedact3 = customer_offer != null ? StackedWidgetOfferPresentation.ADAPTER.redact(customer_offer) : null;
        StackedWidgetOffersWrapper other_offers = stackedWidgetOfferInfoV2.getOther_offers();
        return new StackedWidgetOfferInfoV2(stackedWidgetLogoCtxRedact, stackedWidgetOfferPresentationRedact, stackedWidgetOfferPresentationRedact2, stackedWidgetOfferPresentationRedact3, other_offers != null ? StackedWidgetOffersWrapper.ADAPTER.redact(other_offers) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetOfferInfoV2 stackedWidgetOfferInfoV2 = (StackedWidgetOfferInfoV2) obj;
        reverseProtoWriter.writeBytes(stackedWidgetOfferInfoV2.unknownFields());
        if (stackedWidgetOfferInfoV2.getOther_offers() != null) {
            StackedWidgetOffersWrapper.ADAPTER.encodeWithTag(reverseProtoWriter, 5, stackedWidgetOfferInfoV2.getOther_offers());
        }
        if (stackedWidgetOfferInfoV2.getCustomer_offer() != null) {
            StackedWidgetOfferPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedWidgetOfferInfoV2.getCustomer_offer());
        }
        if (stackedWidgetOfferInfoV2.getExtra_offer() != null) {
            StackedWidgetOfferPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedWidgetOfferInfoV2.getExtra_offer());
        }
        if (stackedWidgetOfferInfoV2.getVendor_offer() != null) {
            StackedWidgetOfferPresentation.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stackedWidgetOfferInfoV2.getVendor_offer());
        }
        if (stackedWidgetOfferInfoV2.getOne_exclusive() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackedWidgetOfferInfoV2.getOne_exclusive());
        }
    }
}
