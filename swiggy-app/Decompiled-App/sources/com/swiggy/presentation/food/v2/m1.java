package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        Cta ctaDecode = null;
        Media mediaDecode = null;
        com.swiggy.gandalf.widgets.v2.Icon iconDecode = null;
        Analytics analyticsDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ContentBanner(strDecode, strDecode5, textInfoDecode, textInfoDecode2, ctaDecode, mediaDecode, strDecode2, iconDecode, analyticsDecode, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    mediaDecode = Media.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    iconDecode = com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ContentBanner contentBanner = (ContentBanner) obj;
        if (!Intrinsics.e(contentBanner.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, contentBanner.getId());
        }
        if (!Intrinsics.e(contentBanner.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, contentBanner.getType());
        }
        if (contentBanner.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, contentBanner.getTitle());
        }
        if (contentBanner.getSecondary_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, contentBanner.getSecondary_info());
        }
        if (contentBanner.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, contentBanner.getCta());
        }
        if (contentBanner.getMedia() != null) {
            Media.ADAPTER.encodeWithTag(protoWriter, 6, contentBanner.getMedia());
        }
        if (!Intrinsics.e(contentBanner.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, contentBanner.getBackground_color());
        }
        if (contentBanner.getBrand_logo() != null) {
            com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.encodeWithTag(protoWriter, 8, contentBanner.getBrand_logo());
        }
        if (contentBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 9, contentBanner.getAnalytics());
        }
        if (!Intrinsics.e(contentBanner.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, contentBanner.getEntity_id());
        }
        if (!Intrinsics.e(contentBanner.getBrand_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, contentBanner.getBrand_id());
        }
        protoWriter.writeBytes(contentBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ContentBanner contentBanner = (ContentBanner) obj;
        int iE = contentBanner.unknownFields().e();
        if (!Intrinsics.e(contentBanner.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, contentBanner.getId());
        }
        if (!Intrinsics.e(contentBanner.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, contentBanner.getType());
        }
        if (contentBanner.getTitle() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, contentBanner.getTitle());
        }
        if (contentBanner.getSecondary_info() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(4, contentBanner.getSecondary_info());
        }
        if (contentBanner.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(5, contentBanner.getCta());
        }
        if (contentBanner.getMedia() != null) {
            iE += Media.ADAPTER.encodedSizeWithTag(6, contentBanner.getMedia());
        }
        if (!Intrinsics.e(contentBanner.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, contentBanner.getBackground_color());
        }
        if (contentBanner.getBrand_logo() != null) {
            iE += com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.encodedSizeWithTag(8, contentBanner.getBrand_logo());
        }
        if (contentBanner.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(9, contentBanner.getAnalytics());
        }
        if (!Intrinsics.e(contentBanner.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, contentBanner.getEntity_id());
        }
        return !Intrinsics.e(contentBanner.getBrand_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(11, contentBanner.getBrand_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ContentBanner contentBanner = (ContentBanner) obj;
        TextInfo title = contentBanner.getTitle();
        TextInfo textInfoRedact = title != null ? TextInfo.ADAPTER.redact(title) : null;
        TextInfo secondary_info = contentBanner.getSecondary_info();
        TextInfo textInfoRedact2 = secondary_info != null ? TextInfo.ADAPTER.redact(secondary_info) : null;
        Cta cta = contentBanner.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Media media = contentBanner.getMedia();
        Media mediaRedact = media != null ? Media.ADAPTER.redact(media) : null;
        com.swiggy.gandalf.widgets.v2.Icon brand_logo = contentBanner.getBrand_logo();
        com.swiggy.gandalf.widgets.v2.Icon iconRedact = brand_logo != null ? com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.redact(brand_logo) : null;
        Analytics analytics = contentBanner.getAnalytics();
        return ContentBanner.a(contentBanner, textInfoRedact, textInfoRedact2, ctaRedact, mediaRedact, iconRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ContentBanner contentBanner = (ContentBanner) obj;
        reverseProtoWriter.writeBytes(contentBanner.unknownFields());
        if (!Intrinsics.e(contentBanner.getBrand_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, contentBanner.getBrand_id());
        }
        if (!Intrinsics.e(contentBanner.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, contentBanner.getEntity_id());
        }
        if (contentBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 9, contentBanner.getAnalytics());
        }
        if (contentBanner.getBrand_logo() != null) {
            com.swiggy.gandalf.widgets.v2.Icon.ADAPTER.encodeWithTag(reverseProtoWriter, 8, contentBanner.getBrand_logo());
        }
        if (!Intrinsics.e(contentBanner.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, contentBanner.getBackground_color());
        }
        if (contentBanner.getMedia() != null) {
            Media.ADAPTER.encodeWithTag(reverseProtoWriter, 6, contentBanner.getMedia());
        }
        if (contentBanner.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, contentBanner.getCta());
        }
        if (contentBanner.getSecondary_info() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, contentBanner.getSecondary_info());
        }
        if (contentBanner.getTitle() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, contentBanner.getTitle());
        }
        if (!Intrinsics.e(contentBanner.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, contentBanner.getType());
        }
        if (Intrinsics.e(contentBanner.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, contentBanner.getId());
    }
}
