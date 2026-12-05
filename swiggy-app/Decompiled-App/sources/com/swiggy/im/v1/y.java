package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ItemCollectionCard.ViewType viewTypeDecode = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        Analytics analyticsDecode = null;
        Layout layoutDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CrossSellWidget(strDecode3, analyticsDecode, arrayList, arrayList2, strDecode, viewTypeDecode, layoutDecode, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    arrayList.add(CrossSellWidget.Category.ADAPTER.decode(protoReader));
                    break;
                case 4:
                    arrayList2.add(Item.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    try {
                        viewTypeDecode = ItemCollectionCard.ViewType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                case 7:
                    layoutDecode = Layout.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CrossSellWidget crossSellWidget = (CrossSellWidget) obj;
        if (!Intrinsics.e(crossSellWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, crossSellWidget.getTitle());
        }
        if (crossSellWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, crossSellWidget.getAnalytics());
        }
        CrossSellWidget.Category.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, crossSellWidget.getCategories());
        Item.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, crossSellWidget.getItems());
        if (!Intrinsics.e(crossSellWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, crossSellWidget.getWidget_id());
        }
        if (!Intrinsics.e(crossSellWidget.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 6, crossSellWidget.getView_type());
        }
        if (crossSellWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 7, crossSellWidget.getLayout());
        }
        if (!Intrinsics.e(crossSellWidget.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, crossSellWidget.getCollection_id());
        }
        protoWriter.writeBytes(crossSellWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CrossSellWidget crossSellWidget = (CrossSellWidget) obj;
        int iE = crossSellWidget.unknownFields().e();
        if (!Intrinsics.e(crossSellWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, crossSellWidget.getTitle());
        }
        if (crossSellWidget.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(2, crossSellWidget.getAnalytics());
        }
        int iEncodedSizeWithTag = Item.ADAPTER.asRepeated().encodedSizeWithTag(4, crossSellWidget.getItems()) + CrossSellWidget.Category.ADAPTER.asRepeated().encodedSizeWithTag(3, crossSellWidget.getCategories()) + iE;
        if (!Intrinsics.e(crossSellWidget.getWidget_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, crossSellWidget.getWidget_id());
        }
        if (!Intrinsics.e(crossSellWidget.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ItemCollectionCard.ViewType.ADAPTER.encodedSizeWithTag(6, crossSellWidget.getView_type());
        }
        if (crossSellWidget.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(7, crossSellWidget.getLayout());
        }
        return !Intrinsics.e(crossSellWidget.getCollection_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, crossSellWidget.getCollection_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CrossSellWidget crossSellWidget = (CrossSellWidget) obj;
        Analytics analytics = crossSellWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        List listM256redactElements = Internal.m256redactElements(crossSellWidget.getCategories(), CrossSellWidget.Category.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(crossSellWidget.getItems(), Item.ADAPTER);
        Layout layout = crossSellWidget.getLayout();
        return CrossSellWidget.a(crossSellWidget, analyticsRedact, listM256redactElements, listM256redactElements2, layout != null ? Layout.ADAPTER.redact(layout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CrossSellWidget crossSellWidget = (CrossSellWidget) obj;
        reverseProtoWriter.writeBytes(crossSellWidget.unknownFields());
        if (!Intrinsics.e(crossSellWidget.getCollection_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, crossSellWidget.getCollection_id());
        }
        if (crossSellWidget.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 7, crossSellWidget.getLayout());
        }
        if (!Intrinsics.e(crossSellWidget.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, crossSellWidget.getView_type());
        }
        if (!Intrinsics.e(crossSellWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, crossSellWidget.getWidget_id());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, crossSellWidget.getItems());
        CrossSellWidget.Category.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, crossSellWidget.getCategories());
        if (crossSellWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, crossSellWidget.getAnalytics());
        }
        if (Intrinsics.e(crossSellWidget.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, crossSellWidget.getTitle());
    }
}
