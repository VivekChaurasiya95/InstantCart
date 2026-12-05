package com.swiggy.presentation.food.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class va extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        ExpansionCta expansionCtaDecode = null;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RxDishGroupDynamicCollection(strDecode, strDecode6, arrayList, ctaDecode, strDecode2, strDecode3, analyticsDecode, strDecode4, strDecode5, expansionCtaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(AnyMessage.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 5:
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    expansionCtaDecode = ExpansionCta.ADAPTER.decode(protoReader);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RxDishGroupDynamicCollection rxDishGroupDynamicCollection = (RxDishGroupDynamicCollection) obj;
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, rxDishGroupDynamicCollection.getTitle());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, rxDishGroupDynamicCollection.getSub_title());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, rxDishGroupDynamicCollection.getCard());
        if (rxDishGroupDynamicCollection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 4, rxDishGroupDynamicCollection.getCta());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getHeader_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, rxDishGroupDynamicCollection.getHeader_image_id());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, rxDishGroupDynamicCollection.getId());
        }
        if (rxDishGroupDynamicCollection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, rxDishGroupDynamicCollection.getAnalytics());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, rxDishGroupDynamicCollection.getTheme());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, rxDishGroupDynamicCollection.getWidget_id());
        }
        if (rxDishGroupDynamicCollection.getExpansion_cta() != null) {
            ExpansionCta.ADAPTER.encodeWithTag(protoWriter, 11, rxDishGroupDynamicCollection.getExpansion_cta());
        }
        protoWriter.writeBytes(rxDishGroupDynamicCollection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RxDishGroupDynamicCollection rxDishGroupDynamicCollection = (RxDishGroupDynamicCollection) obj;
        int iE = rxDishGroupDynamicCollection.unknownFields().e();
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, rxDishGroupDynamicCollection.getTitle());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, rxDishGroupDynamicCollection.getSub_title());
        }
        int iEncodedSizeWithTag = AnyMessage.ADAPTER.asRepeated().encodedSizeWithTag(3, rxDishGroupDynamicCollection.getCard()) + iE;
        if (rxDishGroupDynamicCollection.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(4, rxDishGroupDynamicCollection.getCta());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getHeader_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, rxDishGroupDynamicCollection.getHeader_image_id());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, rxDishGroupDynamicCollection.getId());
        }
        if (rxDishGroupDynamicCollection.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(8, rxDishGroupDynamicCollection.getAnalytics());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getTheme(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, rxDishGroupDynamicCollection.getTheme());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(10, rxDishGroupDynamicCollection.getWidget_id());
        }
        return rxDishGroupDynamicCollection.getExpansion_cta() != null ? ExpansionCta.ADAPTER.encodedSizeWithTag(11, rxDishGroupDynamicCollection.getExpansion_cta()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RxDishGroupDynamicCollection rxDishGroupDynamicCollection = (RxDishGroupDynamicCollection) obj;
        List listM256redactElements = Internal.m256redactElements(rxDishGroupDynamicCollection.getCard(), AnyMessage.ADAPTER);
        Cta cta = rxDishGroupDynamicCollection.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = rxDishGroupDynamicCollection.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ExpansionCta expansion_cta = rxDishGroupDynamicCollection.getExpansion_cta();
        return RxDishGroupDynamicCollection.a(rxDishGroupDynamicCollection, listM256redactElements, ctaRedact, analyticsRedact, expansion_cta != null ? ExpansionCta.ADAPTER.redact(expansion_cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RxDishGroupDynamicCollection rxDishGroupDynamicCollection = (RxDishGroupDynamicCollection) obj;
        reverseProtoWriter.writeBytes(rxDishGroupDynamicCollection.unknownFields());
        if (rxDishGroupDynamicCollection.getExpansion_cta() != null) {
            ExpansionCta.ADAPTER.encodeWithTag(reverseProtoWriter, 11, rxDishGroupDynamicCollection.getExpansion_cta());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, rxDishGroupDynamicCollection.getWidget_id());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getTheme(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, rxDishGroupDynamicCollection.getTheme());
        }
        if (rxDishGroupDynamicCollection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, rxDishGroupDynamicCollection.getAnalytics());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, rxDishGroupDynamicCollection.getId());
        }
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getHeader_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, rxDishGroupDynamicCollection.getHeader_image_id());
        }
        if (rxDishGroupDynamicCollection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 4, rxDishGroupDynamicCollection.getCta());
        }
        AnyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, rxDishGroupDynamicCollection.getCard());
        if (!Intrinsics.e(rxDishGroupDynamicCollection.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, rxDishGroupDynamicCollection.getSub_title());
        }
        if (Intrinsics.e(rxDishGroupDynamicCollection.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, rxDishGroupDynamicCollection.getTitle());
    }
}
