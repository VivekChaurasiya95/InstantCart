package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        boolean zBooleanValue = false;
        TabStyle tabStyleDecode = null;
        Analytics analyticsDecode = null;
        ItemCollectionWithBannerCard itemCollectionWithBannerCardDecode = null;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedItemCollectionWithBannerCard.Tab(strDecode, zBooleanValue, strDecode2, tabStyleDecode, strDecode3, analyticsDecode, itemCollectionWithBannerCardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    tabStyleDecode = TabStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    itemCollectionWithBannerCardDecode = ItemCollectionWithBannerCard.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedItemCollectionWithBannerCard.Tab tab = (StackedItemCollectionWithBannerCard.Tab) obj;
        if (!Intrinsics.e(tab.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tab.getId());
        }
        if (tab.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(tab.getSelected()));
        }
        if (!Intrinsics.e(tab.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tab.getName());
        }
        if (tab.getStyle() != null) {
            TabStyle.ADAPTER.encodeWithTag(protoWriter, 4, tab.getStyle());
        }
        if (!Intrinsics.e(tab.getDeep_link(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, tab.getDeep_link());
        }
        if (tab.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, tab.getAnalytics());
        }
        if (tab.getContent() != null) {
            ItemCollectionWithBannerCard.ADAPTER.encodeWithTag(protoWriter, 7, tab.getContent());
        }
        protoWriter.writeBytes(tab.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedItemCollectionWithBannerCard.Tab tab = (StackedItemCollectionWithBannerCard.Tab) obj;
        int iE = tab.unknownFields().e();
        if (!Intrinsics.e(tab.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tab.getId());
        }
        if (tab.getSelected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(tab.getSelected()));
        }
        if (!Intrinsics.e(tab.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tab.getName());
        }
        if (tab.getStyle() != null) {
            iE += TabStyle.ADAPTER.encodedSizeWithTag(4, tab.getStyle());
        }
        if (!Intrinsics.e(tab.getDeep_link(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, tab.getDeep_link());
        }
        if (tab.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, tab.getAnalytics());
        }
        return tab.getContent() != null ? ItemCollectionWithBannerCard.ADAPTER.encodedSizeWithTag(7, tab.getContent()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedItemCollectionWithBannerCard.Tab tab = (StackedItemCollectionWithBannerCard.Tab) obj;
        TabStyle style = tab.getStyle();
        TabStyle tabStyleRedact = style != null ? TabStyle.ADAPTER.redact(style) : null;
        Analytics analytics = tab.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ItemCollectionWithBannerCard content = tab.getContent();
        return StackedItemCollectionWithBannerCard.Tab.a(tab, tabStyleRedact, analyticsRedact, content != null ? ItemCollectionWithBannerCard.ADAPTER.redact(content) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedItemCollectionWithBannerCard.Tab tab = (StackedItemCollectionWithBannerCard.Tab) obj;
        reverseProtoWriter.writeBytes(tab.unknownFields());
        if (tab.getContent() != null) {
            ItemCollectionWithBannerCard.ADAPTER.encodeWithTag(reverseProtoWriter, 7, tab.getContent());
        }
        if (tab.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, tab.getAnalytics());
        }
        if (!Intrinsics.e(tab.getDeep_link(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, tab.getDeep_link());
        }
        if (tab.getStyle() != null) {
            TabStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, tab.getStyle());
        }
        if (!Intrinsics.e(tab.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, tab.getName());
        }
        if (tab.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(tab.getSelected()));
        }
        if (Intrinsics.e(tab.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, tab.getId());
    }
}
