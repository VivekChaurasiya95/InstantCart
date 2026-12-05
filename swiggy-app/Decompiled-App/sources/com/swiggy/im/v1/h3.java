package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemCollectionCard.ViewType.VIEW_TYPE_INVALID view_type_invalid = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        ItemCollectionCard itemCollectionCardDecode = null;
        Analytics analyticsDecode = null;
        int iIntValue = 0;
        ItemCollectionCard.ViewType viewTypeDecode = view_type_invalid;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OOSItemCollectionCard(strDecode2, strDecode3, strDecode, itemCollectionCardDecode, iIntValue, analyticsDecode, viewTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    itemCollectionCardDecode = ItemCollectionCard.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    try {
                        viewTypeDecode = ItemCollectionCard.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OOSItemCollectionCard oOSItemCollectionCard = (OOSItemCollectionCard) obj;
        if (!Intrinsics.e(oOSItemCollectionCard.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, oOSItemCollectionCard.getTitle());
        }
        if (!Intrinsics.e(oOSItemCollectionCard.getAction_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, oOSItemCollectionCard.getAction_text());
        }
        if (!Intrinsics.e(oOSItemCollectionCard.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, oOSItemCollectionCard.getBackground_image());
        }
        if (oOSItemCollectionCard.getItems() != null) {
            ItemCollectionCard.ADAPTER.encodeWithTag(protoWriter, 4, oOSItemCollectionCard.getItems());
        }
        if (oOSItemCollectionCard.getScrollable_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(oOSItemCollectionCard.getScrollable_item_count()));
        }
        if (oOSItemCollectionCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, oOSItemCollectionCard.getAnalytics());
        }
        if (!Intrinsics.e(oOSItemCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 7, oOSItemCollectionCard.getView_type());
        }
        protoWriter.writeBytes(oOSItemCollectionCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OOSItemCollectionCard oOSItemCollectionCard = (OOSItemCollectionCard) obj;
        int iE = oOSItemCollectionCard.unknownFields().e();
        if (!Intrinsics.e(oOSItemCollectionCard.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, oOSItemCollectionCard.getTitle());
        }
        if (!Intrinsics.e(oOSItemCollectionCard.getAction_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, oOSItemCollectionCard.getAction_text());
        }
        if (!Intrinsics.e(oOSItemCollectionCard.getBackground_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, oOSItemCollectionCard.getBackground_image());
        }
        if (oOSItemCollectionCard.getItems() != null) {
            iE += ItemCollectionCard.ADAPTER.encodedSizeWithTag(4, oOSItemCollectionCard.getItems());
        }
        if (oOSItemCollectionCard.getScrollable_item_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(oOSItemCollectionCard.getScrollable_item_count()));
        }
        if (oOSItemCollectionCard.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, oOSItemCollectionCard.getAnalytics());
        }
        return !Intrinsics.e(oOSItemCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE) ? ItemCollectionCard.ViewType.ADAPTER.encodedSizeWithTag(7, oOSItemCollectionCard.getView_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OOSItemCollectionCard oOSItemCollectionCard = (OOSItemCollectionCard) obj;
        ItemCollectionCard items = oOSItemCollectionCard.getItems();
        ItemCollectionCard itemCollectionCardRedact = items != null ? ItemCollectionCard.ADAPTER.redact(items) : null;
        Analytics analytics = oOSItemCollectionCard.getAnalytics();
        return OOSItemCollectionCard.a(oOSItemCollectionCard, itemCollectionCardRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OOSItemCollectionCard oOSItemCollectionCard = (OOSItemCollectionCard) obj;
        reverseProtoWriter.writeBytes(oOSItemCollectionCard.unknownFields());
        if (!Intrinsics.e(oOSItemCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, oOSItemCollectionCard.getView_type());
        }
        if (oOSItemCollectionCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, oOSItemCollectionCard.getAnalytics());
        }
        if (oOSItemCollectionCard.getScrollable_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(oOSItemCollectionCard.getScrollable_item_count()));
        }
        if (oOSItemCollectionCard.getItems() != null) {
            ItemCollectionCard.ADAPTER.encodeWithTag(reverseProtoWriter, 4, oOSItemCollectionCard.getItems());
        }
        if (!Intrinsics.e(oOSItemCollectionCard.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, oOSItemCollectionCard.getBackground_image());
        }
        if (!Intrinsics.e(oOSItemCollectionCard.getAction_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, oOSItemCollectionCard.getAction_text());
        }
        if (Intrinsics.e(oOSItemCollectionCard.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, oOSItemCollectionCard.getTitle());
    }
}
