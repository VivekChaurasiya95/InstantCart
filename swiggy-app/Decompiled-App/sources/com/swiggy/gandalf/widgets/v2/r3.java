package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        GroupingInfo groupingInfoDecode = null;
        String strDecode8 = strDecode7;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode;
            if (iNextTag == -1) {
                return new Collection(str, strDecode8, strDecode2, arrayList, ctaDecode, strDecode3, strDecode4, strDecode5, analyticsDecode, groupingInfoDecode, strDecode6, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    arrayList.add(Card.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    groupingInfoDecode = GroupingInfo.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 12:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Collection collection = (Collection) obj;
        if (!Intrinsics.e(collection.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, collection.getImage());
        }
        if (!Intrinsics.e(collection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, collection.getTitle());
        }
        if (!Intrinsics.e(collection.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, collection.getSub_title());
        }
        Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, collection.getCards());
        if (collection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, collection.getCta());
        }
        if (!Intrinsics.e(collection.getTracking_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, collection.getTracking_id());
        }
        if (!Intrinsics.e(collection.getHeader_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, collection.getHeader_image_id());
        }
        if (!Intrinsics.e(collection.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, collection.getId());
        }
        if (collection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, collection.getAnalytics());
        }
        if (collection.getGroup_by() != null) {
            GroupingInfo.ADAPTER.encodeWithTag(protoWriter, 10, collection.getGroup_by());
        }
        if (!Intrinsics.e(collection.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, collection.getHighlight_pre_string());
        }
        if (!Intrinsics.e(collection.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, collection.getHighlight_post_string());
        }
        protoWriter.writeBytes(collection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Collection collection = (Collection) obj;
        int iE = collection.unknownFields().e();
        if (!Intrinsics.e(collection.getImage(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, collection.getImage());
        }
        if (!Intrinsics.e(collection.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, collection.getTitle());
        }
        if (!Intrinsics.e(collection.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, collection.getSub_title());
        }
        int iEncodedSizeWithTag = Card.ADAPTER.asRepeated().encodedSizeWithTag(4, collection.getCards()) + iE;
        if (collection.getCta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(5, collection.getCta());
        }
        if (!Intrinsics.e(collection.getTracking_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, collection.getTracking_id());
        }
        if (!Intrinsics.e(collection.getHeader_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, collection.getHeader_image_id());
        }
        if (!Intrinsics.e(collection.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, collection.getId());
        }
        if (collection.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(9, collection.getAnalytics());
        }
        if (collection.getGroup_by() != null) {
            iEncodedSizeWithTag += GroupingInfo.ADAPTER.encodedSizeWithTag(10, collection.getGroup_by());
        }
        if (!Intrinsics.e(collection.getHighlight_pre_string(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(11, collection.getHighlight_pre_string());
        }
        return !Intrinsics.e(collection.getHighlight_post_string(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(12, collection.getHighlight_post_string()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Collection collection = (Collection) obj;
        List listM256redactElements = Internal.m256redactElements(collection.getCards(), Card.ADAPTER);
        Cta cta = collection.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = collection.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        GroupingInfo group_by = collection.getGroup_by();
        return Collection.a(collection, listM256redactElements, ctaRedact, analyticsRedact, group_by != null ? GroupingInfo.ADAPTER.redact(group_by) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Collection collection = (Collection) obj;
        reverseProtoWriter.writeBytes(collection.unknownFields());
        if (!Intrinsics.e(collection.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, collection.getHighlight_post_string());
        }
        if (!Intrinsics.e(collection.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, collection.getHighlight_pre_string());
        }
        if (collection.getGroup_by() != null) {
            GroupingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 10, collection.getGroup_by());
        }
        if (collection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, collection.getAnalytics());
        }
        if (!Intrinsics.e(collection.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, collection.getId());
        }
        if (!Intrinsics.e(collection.getHeader_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, collection.getHeader_image_id());
        }
        if (!Intrinsics.e(collection.getTracking_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, collection.getTracking_id());
        }
        if (collection.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, collection.getCta());
        }
        Card.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, collection.getCards());
        if (!Intrinsics.e(collection.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, collection.getSub_title());
        }
        if (!Intrinsics.e(collection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, collection.getTitle());
        }
        if (Intrinsics.e(collection.getImage(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, collection.getImage());
    }
}
