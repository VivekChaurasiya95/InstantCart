package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ld extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        LotteCardInfo.LotteStyle lotteStyleDecode = null;
        Analytics analyticsDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        boolean zBooleanValue = false;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LotteCardInfo(strDecode, strDecode4, lotteStyleDecode, strDecode5, analyticsDecode, accessibilityDecode, strDecode2, zBooleanValue, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    lotteStyleDecode = LotteCardInfo.LotteStyle.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LotteCardInfo lotteCardInfo = (LotteCardInfo) obj;
        if (!Intrinsics.e(lotteCardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, lotteCardInfo.getId());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, lotteCardInfo.getLotte_url());
        }
        if (lotteCardInfo.getLotte_style() != null) {
            LotteCardInfo.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 3, lotteCardInfo.getLotte_style());
        }
        if (!Intrinsics.e(lotteCardInfo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, lotteCardInfo.getThumbnail());
        }
        if (lotteCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, lotteCardInfo.getAnalytics());
        }
        if (lotteCardInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 6, lotteCardInfo.getAccessibility());
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, lotteCardInfo.getEntity_type());
        }
        if (lotteCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(lotteCardInfo.getIs_frequency_capping_enabled()));
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_fallback(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, lotteCardInfo.getLotte_fallback());
        }
        protoWriter.writeBytes(lotteCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LotteCardInfo lotteCardInfo = (LotteCardInfo) obj;
        int iE = lotteCardInfo.unknownFields().e();
        if (!Intrinsics.e(lotteCardInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, lotteCardInfo.getId());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, lotteCardInfo.getLotte_url());
        }
        if (lotteCardInfo.getLotte_style() != null) {
            iE += LotteCardInfo.LotteStyle.ADAPTER.encodedSizeWithTag(3, lotteCardInfo.getLotte_style());
        }
        if (!Intrinsics.e(lotteCardInfo.getThumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, lotteCardInfo.getThumbnail());
        }
        if (lotteCardInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(5, lotteCardInfo.getAnalytics());
        }
        if (lotteCardInfo.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(6, lotteCardInfo.getAccessibility());
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, lotteCardInfo.getEntity_type());
        }
        if (lotteCardInfo.getIs_frequency_capping_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(lotteCardInfo.getIs_frequency_capping_enabled()));
        }
        return !Intrinsics.e(lotteCardInfo.getLotte_fallback(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, lotteCardInfo.getLotte_fallback()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LotteCardInfo lotteCardInfo = (LotteCardInfo) obj;
        LotteCardInfo.LotteStyle lotte_style = lotteCardInfo.getLotte_style();
        LotteCardInfo.LotteStyle lotteStyleRedact = lotte_style != null ? LotteCardInfo.LotteStyle.ADAPTER.redact(lotte_style) : null;
        Analytics analytics = lotteCardInfo.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ImageInfoLayoutCard.Accessibility accessibility = lotteCardInfo.getAccessibility();
        return LotteCardInfo.a(lotteCardInfo, lotteStyleRedact, analyticsRedact, accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LotteCardInfo lotteCardInfo = (LotteCardInfo) obj;
        reverseProtoWriter.writeBytes(lotteCardInfo.unknownFields());
        if (!Intrinsics.e(lotteCardInfo.getLotte_fallback(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, lotteCardInfo.getLotte_fallback());
        }
        if (lotteCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(lotteCardInfo.getIs_frequency_capping_enabled()));
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, lotteCardInfo.getEntity_type());
        }
        if (lotteCardInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 6, lotteCardInfo.getAccessibility());
        }
        if (lotteCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, lotteCardInfo.getAnalytics());
        }
        if (!Intrinsics.e(lotteCardInfo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, lotteCardInfo.getThumbnail());
        }
        if (lotteCardInfo.getLotte_style() != null) {
            LotteCardInfo.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, lotteCardInfo.getLotte_style());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, lotteCardInfo.getLotte_url());
        }
        if (Intrinsics.e(lotteCardInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, lotteCardInfo.getId());
    }
}
