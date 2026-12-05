package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.platform.shared.marketplace.v1.MarketPlace;
import com.swiggy.platform.shared.marketplace.v2.MarketPlaceContext;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        Analytics analyticsDecode = null;
        MarketPlace marketPlaceDecode = null;
        MarketPlaceContext marketPlaceContextDecode = null;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CategorySelection(strDecode, strDecode4, strDecode5, strDecode2, strDecode3, zBooleanValue, analyticsDecode, marketPlaceDecode, marketPlaceContextDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    marketPlaceDecode = MarketPlace.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    marketPlaceContextDecode = MarketPlaceContext.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CategorySelection categorySelection = (CategorySelection) obj;
        if (!Intrinsics.e(categorySelection.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, categorySelection.getId());
        }
        if (!Intrinsics.e(categorySelection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, categorySelection.getTitle());
        }
        if (!Intrinsics.e(categorySelection.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, categorySelection.getSubtitle());
        }
        if (!Intrinsics.e(categorySelection.getItem_count(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, categorySelection.getItem_count());
        }
        if (!Intrinsics.e(categorySelection.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, categorySelection.getImage_id());
        }
        if (categorySelection.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(categorySelection.getSelected()));
        }
        if (categorySelection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 7, categorySelection.getAnalytics());
        }
        if (categorySelection.getMarketplace() != null) {
            MarketPlace.ADAPTER.encodeWithTag(protoWriter, 8, categorySelection.getMarketplace());
        }
        if (categorySelection.getMarketplace_context() != null) {
            MarketPlaceContext.ADAPTER.encodeWithTag(protoWriter, 9, categorySelection.getMarketplace_context());
        }
        protoWriter.writeBytes(categorySelection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CategorySelection categorySelection = (CategorySelection) obj;
        int iE = categorySelection.unknownFields().e();
        if (!Intrinsics.e(categorySelection.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, categorySelection.getId());
        }
        if (!Intrinsics.e(categorySelection.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, categorySelection.getTitle());
        }
        if (!Intrinsics.e(categorySelection.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, categorySelection.getSubtitle());
        }
        if (!Intrinsics.e(categorySelection.getItem_count(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, categorySelection.getItem_count());
        }
        if (!Intrinsics.e(categorySelection.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, categorySelection.getImage_id());
        }
        if (categorySelection.getSelected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(categorySelection.getSelected()));
        }
        if (categorySelection.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(7, categorySelection.getAnalytics());
        }
        if (categorySelection.getMarketplace() != null) {
            iE += MarketPlace.ADAPTER.encodedSizeWithTag(8, categorySelection.getMarketplace());
        }
        return categorySelection.getMarketplace_context() != null ? MarketPlaceContext.ADAPTER.encodedSizeWithTag(9, categorySelection.getMarketplace_context()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CategorySelection categorySelection = (CategorySelection) obj;
        Analytics analytics = categorySelection.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        MarketPlace marketplace = categorySelection.getMarketplace();
        MarketPlace marketPlaceRedact = marketplace != null ? MarketPlace.ADAPTER.redact(marketplace) : null;
        MarketPlaceContext marketplace_context = categorySelection.getMarketplace_context();
        return CategorySelection.a(categorySelection, analyticsRedact, marketPlaceRedact, marketplace_context != null ? MarketPlaceContext.ADAPTER.redact(marketplace_context) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CategorySelection categorySelection = (CategorySelection) obj;
        reverseProtoWriter.writeBytes(categorySelection.unknownFields());
        if (categorySelection.getMarketplace_context() != null) {
            MarketPlaceContext.ADAPTER.encodeWithTag(reverseProtoWriter, 9, categorySelection.getMarketplace_context());
        }
        if (categorySelection.getMarketplace() != null) {
            MarketPlace.ADAPTER.encodeWithTag(reverseProtoWriter, 8, categorySelection.getMarketplace());
        }
        if (categorySelection.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 7, categorySelection.getAnalytics());
        }
        if (categorySelection.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(categorySelection.getSelected()));
        }
        if (!Intrinsics.e(categorySelection.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, categorySelection.getImage_id());
        }
        if (!Intrinsics.e(categorySelection.getItem_count(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, categorySelection.getItem_count());
        }
        if (!Intrinsics.e(categorySelection.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, categorySelection.getSubtitle());
        }
        if (!Intrinsics.e(categorySelection.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, categorySelection.getTitle());
        }
        if (Intrinsics.e(categorySelection.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, categorySelection.getId());
    }
}
