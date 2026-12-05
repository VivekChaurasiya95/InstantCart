package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class n2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        PayAtRestaurantOffers.OrientationType orientationTypeDecode = PayAtRestaurantOffers.OrientationType.ORIENTATION_TYPE_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        DotScrollBar dotScrollBarDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PayAtRestaurantOffers.OfferList(textInfoDecode, arrayList, autoScrollConfigDecode, dotScrollBarDecode, orientationTypeDecode, arrayList2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(PayAtRestaurantOffers.Offer.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    dotScrollBarDecode = DotScrollBar.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    try {
                        orientationTypeDecode = PayAtRestaurantOffers.OrientationType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 6:
                    arrayList2.add(PayAtRestaurantOffers.Offer.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers.OfferList offerList = (PayAtRestaurantOffers.OfferList) obj;
        if (offerList.getHeader_() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, offerList.getHeader_());
        }
        ProtoAdapter<PayAtRestaurantOffers.Offer> protoAdapter = PayAtRestaurantOffers.Offer.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, offerList.getOffers());
        if (offerList.getScroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 3, offerList.getScroll_config());
        }
        if (offerList.getDot_scroll_bar() != null) {
            DotScrollBar.ADAPTER.encodeWithTag(protoWriter, 4, offerList.getDot_scroll_bar());
        }
        if (!Intrinsics.e(offerList.getOrientation(), PayAtRestaurantOffers.OrientationType.ORIENTATION_TYPE_INVALID.INSTANCE)) {
            PayAtRestaurantOffers.OrientationType.ADAPTER.encodeWithTag(protoWriter, 5, offerList.getOrientation());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, offerList.getNext_best_offers());
        protoWriter.writeBytes(offerList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PayAtRestaurantOffers.OfferList offerList = (PayAtRestaurantOffers.OfferList) obj;
        int iE = offerList.unknownFields().e();
        if (offerList.getHeader_() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, offerList.getHeader_());
        }
        ProtoAdapter<PayAtRestaurantOffers.Offer> protoAdapter = PayAtRestaurantOffers.Offer.ADAPTER;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(2, offerList.getOffers()) + iE;
        if (offerList.getScroll_config() != null) {
            iEncodedSizeWithTag += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(3, offerList.getScroll_config());
        }
        if (offerList.getDot_scroll_bar() != null) {
            iEncodedSizeWithTag += DotScrollBar.ADAPTER.encodedSizeWithTag(4, offerList.getDot_scroll_bar());
        }
        if (!Intrinsics.e(offerList.getOrientation(), PayAtRestaurantOffers.OrientationType.ORIENTATION_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += PayAtRestaurantOffers.OrientationType.ADAPTER.encodedSizeWithTag(5, offerList.getOrientation());
        }
        return protoAdapter.asRepeated().encodedSizeWithTag(6, offerList.getNext_best_offers()) + iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PayAtRestaurantOffers.OfferList offerList = (PayAtRestaurantOffers.OfferList) obj;
        TextInfo header_ = offerList.getHeader_();
        TextInfo textInfoRedact = header_ != null ? TextInfo.ADAPTER.redact(header_) : null;
        List<PayAtRestaurantOffers.Offer> offers = offerList.getOffers();
        ProtoAdapter<PayAtRestaurantOffers.Offer> protoAdapter = PayAtRestaurantOffers.Offer.ADAPTER;
        List listM256redactElements = Internal.m256redactElements(offers, protoAdapter);
        Layout.AutoScrollConfig scroll_config = offerList.getScroll_config();
        Layout.AutoScrollConfig autoScrollConfigRedact = scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(scroll_config) : null;
        DotScrollBar dot_scroll_bar = offerList.getDot_scroll_bar();
        return PayAtRestaurantOffers.OfferList.a(offerList, textInfoRedact, listM256redactElements, autoScrollConfigRedact, dot_scroll_bar != null ? DotScrollBar.ADAPTER.redact(dot_scroll_bar) : null, Internal.m256redactElements(offerList.getNext_best_offers(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PayAtRestaurantOffers.OfferList offerList = (PayAtRestaurantOffers.OfferList) obj;
        reverseProtoWriter.writeBytes(offerList.unknownFields());
        ProtoAdapter<PayAtRestaurantOffers.Offer> protoAdapter = PayAtRestaurantOffers.Offer.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, offerList.getNext_best_offers());
        if (!Intrinsics.e(offerList.getOrientation(), PayAtRestaurantOffers.OrientationType.ORIENTATION_TYPE_INVALID.INSTANCE)) {
            PayAtRestaurantOffers.OrientationType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offerList.getOrientation());
        }
        if (offerList.getDot_scroll_bar() != null) {
            DotScrollBar.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offerList.getDot_scroll_bar());
        }
        if (offerList.getScroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, offerList.getScroll_config());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, offerList.getOffers());
        if (offerList.getHeader_() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerList.getHeader_());
        }
    }
}
