package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        ItemCollectionCard itemCollectionCardDecode = null;
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        ItemDetail itemDetailDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedDiscoveryEntity(strDecode, strDecode3, strDecode2, itemCollectionCardDecode, ctaDecode, analyticsDecode, itemDetailDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    itemCollectionCardDecode = ItemCollectionCard.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    itemDetailDecode = ItemDetail.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedDiscoveryEntity stackedDiscoveryEntity = (StackedDiscoveryEntity) obj;
        if (!Intrinsics.e(stackedDiscoveryEntity.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedDiscoveryEntity.getEntity_id());
        }
        if (!Intrinsics.e(stackedDiscoveryEntity.getEntity_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedDiscoveryEntity.getEntity_asset_id());
        }
        if (!Intrinsics.e(stackedDiscoveryEntity.getEntity_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stackedDiscoveryEntity.getEntity_title());
        }
        if (stackedDiscoveryEntity.getItems() != null) {
            ItemCollectionCard.ADAPTER.encodeWithTag(protoWriter, 4, stackedDiscoveryEntity.getItems());
        }
        if (stackedDiscoveryEntity.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, stackedDiscoveryEntity.getCta());
        }
        if (stackedDiscoveryEntity.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, stackedDiscoveryEntity.getAnalytics());
        }
        if (stackedDiscoveryEntity.getItem_details() != null) {
            ItemDetail.ADAPTER.encodeWithTag(protoWriter, 7, stackedDiscoveryEntity.getItem_details());
        }
        protoWriter.writeBytes(stackedDiscoveryEntity.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedDiscoveryEntity stackedDiscoveryEntity = (StackedDiscoveryEntity) obj;
        int iE = stackedDiscoveryEntity.unknownFields().e();
        if (!Intrinsics.e(stackedDiscoveryEntity.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedDiscoveryEntity.getEntity_id());
        }
        if (!Intrinsics.e(stackedDiscoveryEntity.getEntity_asset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedDiscoveryEntity.getEntity_asset_id());
        }
        if (!Intrinsics.e(stackedDiscoveryEntity.getEntity_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, stackedDiscoveryEntity.getEntity_title());
        }
        if (stackedDiscoveryEntity.getItems() != null) {
            iE += ItemCollectionCard.ADAPTER.encodedSizeWithTag(4, stackedDiscoveryEntity.getItems());
        }
        if (stackedDiscoveryEntity.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, stackedDiscoveryEntity.getCta());
        }
        if (stackedDiscoveryEntity.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, stackedDiscoveryEntity.getAnalytics());
        }
        return stackedDiscoveryEntity.getItem_details() != null ? ItemDetail.ADAPTER.encodedSizeWithTag(7, stackedDiscoveryEntity.getItem_details()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedDiscoveryEntity stackedDiscoveryEntity = (StackedDiscoveryEntity) obj;
        ItemCollectionCard items = stackedDiscoveryEntity.getItems();
        ItemCollectionCard itemCollectionCardRedact = items != null ? ItemCollectionCard.ADAPTER.redact(items) : null;
        Cta cta = stackedDiscoveryEntity.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = stackedDiscoveryEntity.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ItemDetail item_details = stackedDiscoveryEntity.getItem_details();
        return StackedDiscoveryEntity.a(stackedDiscoveryEntity, itemCollectionCardRedact, ctaRedact, analyticsRedact, item_details != null ? ItemDetail.ADAPTER.redact(item_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedDiscoveryEntity stackedDiscoveryEntity = (StackedDiscoveryEntity) obj;
        reverseProtoWriter.writeBytes(stackedDiscoveryEntity.unknownFields());
        if (stackedDiscoveryEntity.getItem_details() != null) {
            ItemDetail.ADAPTER.encodeWithTag(reverseProtoWriter, 7, stackedDiscoveryEntity.getItem_details());
        }
        if (stackedDiscoveryEntity.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, stackedDiscoveryEntity.getAnalytics());
        }
        if (stackedDiscoveryEntity.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, stackedDiscoveryEntity.getCta());
        }
        if (stackedDiscoveryEntity.getItems() != null) {
            ItemCollectionCard.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedDiscoveryEntity.getItems());
        }
        if (!Intrinsics.e(stackedDiscoveryEntity.getEntity_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stackedDiscoveryEntity.getEntity_title());
        }
        if (!Intrinsics.e(stackedDiscoveryEntity.getEntity_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedDiscoveryEntity.getEntity_asset_id());
        }
        if (Intrinsics.e(stackedDiscoveryEntity.getEntity_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedDiscoveryEntity.getEntity_id());
    }
}
