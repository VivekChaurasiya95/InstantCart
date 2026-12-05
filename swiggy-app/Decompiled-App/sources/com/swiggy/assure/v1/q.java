package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MultiCategoryCard.ViewType viewTypeDecode = MultiCategoryCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Analytics analyticsDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        InfoBanner infoBannerDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiCategoryCard(viewTypeDecode, arrayList, analyticsDecode, itemStyleDecode, infoBannerDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                try {
                    viewTypeDecode = MultiCategoryCard.ViewType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            } else if (iNextTag == 2) {
                arrayList.add(MultiCategoryCard.Entity.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                infoBannerDecode = InfoBanner.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiCategoryCard multiCategoryCard = (MultiCategoryCard) obj;
        if (!Intrinsics.e(multiCategoryCard.getView(), MultiCategoryCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            MultiCategoryCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 1, multiCategoryCard.getView());
        }
        MultiCategoryCard.Entity.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, multiCategoryCard.getEntities());
        if (multiCategoryCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, multiCategoryCard.getAnalytics());
        }
        if (multiCategoryCard.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 4, multiCategoryCard.getStyle());
        }
        if (multiCategoryCard.getInfo_banner() != null) {
            InfoBanner.ADAPTER.encodeWithTag(protoWriter, 5, multiCategoryCard.getInfo_banner());
        }
        protoWriter.writeBytes(multiCategoryCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiCategoryCard multiCategoryCard = (MultiCategoryCard) obj;
        int iE = multiCategoryCard.unknownFields().e();
        if (!Intrinsics.e(multiCategoryCard.getView(), MultiCategoryCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += MultiCategoryCard.ViewType.ADAPTER.encodedSizeWithTag(1, multiCategoryCard.getView());
        }
        int iEncodedSizeWithTag = MultiCategoryCard.Entity.ADAPTER.asRepeated().encodedSizeWithTag(2, multiCategoryCard.getEntities()) + iE;
        if (multiCategoryCard.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(3, multiCategoryCard.getAnalytics());
        }
        if (multiCategoryCard.getStyle() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(4, multiCategoryCard.getStyle());
        }
        return multiCategoryCard.getInfo_banner() != null ? InfoBanner.ADAPTER.encodedSizeWithTag(5, multiCategoryCard.getInfo_banner()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiCategoryCard multiCategoryCard = (MultiCategoryCard) obj;
        List listM256redactElements = Internal.m256redactElements(multiCategoryCard.getEntities(), MultiCategoryCard.Entity.ADAPTER);
        Analytics analytics = multiCategoryCard.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ImageInfoLayoutCard.ItemStyle style = multiCategoryCard.getStyle();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null;
        InfoBanner info_banner = multiCategoryCard.getInfo_banner();
        return MultiCategoryCard.a(multiCategoryCard, listM256redactElements, analyticsRedact, itemStyleRedact, info_banner != null ? InfoBanner.ADAPTER.redact(info_banner) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiCategoryCard multiCategoryCard = (MultiCategoryCard) obj;
        reverseProtoWriter.writeBytes(multiCategoryCard.unknownFields());
        if (multiCategoryCard.getInfo_banner() != null) {
            InfoBanner.ADAPTER.encodeWithTag(reverseProtoWriter, 5, multiCategoryCard.getInfo_banner());
        }
        if (multiCategoryCard.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, multiCategoryCard.getStyle());
        }
        if (multiCategoryCard.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, multiCategoryCard.getAnalytics());
        }
        MultiCategoryCard.Entity.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, multiCategoryCard.getEntities());
        if (Intrinsics.e(multiCategoryCard.getView(), MultiCategoryCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            return;
        }
        MultiCategoryCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, multiCategoryCard.getView());
    }
}
