package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        BannerCardInfoWithStyle.Accessibility accessibilityDecode = null;
        DynamicInfo dynamicInfoDecode = null;
        boolean zBooleanValue = false;
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new BannerCardInfoWithStyle.BannerCardInfo(strDecode, strDecode2, ctaDecode, strDecode3, zBooleanValue, analyticsDecode, accessibilityDecode, dynamicInfoDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    accessibilityDecode = BannerCardInfoWithStyle.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    dynamicInfoDecode = DynamicInfo.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    arrayList.add(DynamicInfo.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BannerCardInfoWithStyle.BannerCardInfo bannerCardInfo = (BannerCardInfoWithStyle.BannerCardInfo) obj;
        if (!Intrinsics.e(bannerCardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, bannerCardInfo.getId());
        }
        if (!Intrinsics.e(bannerCardInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, bannerCardInfo.getImage_id());
        }
        if (bannerCardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, bannerCardInfo.getAction());
        }
        if (!Intrinsics.e(bannerCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, bannerCardInfo.getEntity_type());
        }
        if (bannerCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(bannerCardInfo.getIs_frequency_capping_enabled()));
        }
        if (bannerCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, bannerCardInfo.getAnalytics());
        }
        if (bannerCardInfo.getAccessibility() != null) {
            BannerCardInfoWithStyle.Accessibility.ADAPTER.encodeWithTag(protoWriter, 7, bannerCardInfo.getAccessibility());
        }
        if (bannerCardInfo.getDynamic_info() != null) {
            DynamicInfo.ADAPTER.encodeWithTag(protoWriter, 8, bannerCardInfo.getDynamic_info());
        }
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, bannerCardInfo.getDynamic_info_v2());
        protoWriter.writeBytes(bannerCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BannerCardInfoWithStyle.BannerCardInfo bannerCardInfo = (BannerCardInfoWithStyle.BannerCardInfo) obj;
        int iE = bannerCardInfo.unknownFields().e();
        if (!Intrinsics.e(bannerCardInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, bannerCardInfo.getId());
        }
        if (!Intrinsics.e(bannerCardInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, bannerCardInfo.getImage_id());
        }
        if (bannerCardInfo.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, bannerCardInfo.getAction());
        }
        if (!Intrinsics.e(bannerCardInfo.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, bannerCardInfo.getEntity_type());
        }
        if (bannerCardInfo.getIs_frequency_capping_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(bannerCardInfo.getIs_frequency_capping_enabled()));
        }
        if (bannerCardInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, bannerCardInfo.getAnalytics());
        }
        if (bannerCardInfo.getAccessibility() != null) {
            iE += BannerCardInfoWithStyle.Accessibility.ADAPTER.encodedSizeWithTag(7, bannerCardInfo.getAccessibility());
        }
        if (bannerCardInfo.getDynamic_info() != null) {
            iE += DynamicInfo.ADAPTER.encodedSizeWithTag(8, bannerCardInfo.getDynamic_info());
        }
        return DynamicInfo.ADAPTER.asRepeated().encodedSizeWithTag(9, bannerCardInfo.getDynamic_info_v2()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BannerCardInfoWithStyle.BannerCardInfo bannerCardInfo = (BannerCardInfoWithStyle.BannerCardInfo) obj;
        Cta action = bannerCardInfo.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        Analytics analytics = bannerCardInfo.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        BannerCardInfoWithStyle.Accessibility accessibility = bannerCardInfo.getAccessibility();
        BannerCardInfoWithStyle.Accessibility accessibilityRedact = accessibility != null ? BannerCardInfoWithStyle.Accessibility.ADAPTER.redact(accessibility) : null;
        DynamicInfo dynamic_info = bannerCardInfo.getDynamic_info();
        return BannerCardInfoWithStyle.BannerCardInfo.a(bannerCardInfo, ctaRedact, analyticsRedact, accessibilityRedact, dynamic_info != null ? DynamicInfo.ADAPTER.redact(dynamic_info) : null, Internal.m256redactElements(bannerCardInfo.getDynamic_info_v2(), DynamicInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BannerCardInfoWithStyle.BannerCardInfo bannerCardInfo = (BannerCardInfoWithStyle.BannerCardInfo) obj;
        reverseProtoWriter.writeBytes(bannerCardInfo.unknownFields());
        ProtoAdapter<DynamicInfo> protoAdapter = DynamicInfo.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 9, bannerCardInfo.getDynamic_info_v2());
        if (bannerCardInfo.getDynamic_info() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, bannerCardInfo.getDynamic_info());
        }
        if (bannerCardInfo.getAccessibility() != null) {
            BannerCardInfoWithStyle.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 7, bannerCardInfo.getAccessibility());
        }
        if (bannerCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, bannerCardInfo.getAnalytics());
        }
        if (bannerCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(bannerCardInfo.getIs_frequency_capping_enabled()));
        }
        if (!Intrinsics.e(bannerCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, bannerCardInfo.getEntity_type());
        }
        if (bannerCardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, bannerCardInfo.getAction());
        }
        if (!Intrinsics.e(bannerCardInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, bannerCardInfo.getImage_id());
        }
        if (Intrinsics.e(bannerCardInfo.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, bannerCardInfo.getId());
    }
}
