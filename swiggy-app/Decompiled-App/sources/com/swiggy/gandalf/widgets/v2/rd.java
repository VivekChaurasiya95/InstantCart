package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class rd extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26837a;

    public rd(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.LotteInfoLayoutCard.LotteCardInfo", syntax, (Object) null, "swiggy/gandalf/widgets/v2/lotte_info_layout_card.proto");
        this.f26837a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(15));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 9661. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r41) {
        /*
            Method dump skipped, instruction units count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.gandalf.widgets.v2.rd.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = (LotteInfoLayoutCard.LotteCardInfo) obj;
        if (!Intrinsics.e(lotteCardInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, lotteCardInfo.getId());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, lotteCardInfo.getLotte_url());
        }
        if (lotteCardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 3, lotteCardInfo.getAction());
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, lotteCardInfo.getEntity_type());
        }
        if (lotteCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(lotteCardInfo.getIs_frequency_capping_enabled()));
        }
        if (lotteCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, lotteCardInfo.getAnalytics());
        }
        if (lotteCardInfo.getLotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 7, lotteCardInfo.getLotte_style());
        }
        if (!Intrinsics.e(lotteCardInfo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, lotteCardInfo.getThumbnail());
        }
        if (lotteCardInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 9, lotteCardInfo.getAccessibility());
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, lotteCardInfo.getEntity_id());
        }
        if (lotteCardInfo.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 11, lotteCardInfo.getFrequency_capping());
        }
        if (lotteCardInfo.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, Boolean.valueOf(lotteCardInfo.getIs_manual_ads()));
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_fallback(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, lotteCardInfo.getLotte_fallback());
        }
        if (lotteCardInfo.getSla_details() != null) {
            LotteInfoLayoutCard.SlaDetails.ADAPTER.encodeWithTag(protoWriter, 14, lotteCardInfo.getSla_details());
        }
        if (lotteCardInfo.getExternal_marketing() != null) {
            ExternalMarketing.ADAPTER.encodeWithTag(protoWriter, 15, lotteCardInfo.getExternal_marketing());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_behaviour(), LotteInfoLayoutCard.LotteBehaviour.LOTTE_BEHAVIOUR_INVALID.INSTANCE)) {
            LotteInfoLayoutCard.LotteBehaviour.ADAPTER.encodeWithTag(protoWriter, 16, lotteCardInfo.getLotte_behaviour());
        }
        if (!Intrinsics.e(lotteCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 17, lotteCardInfo.getTheme_type());
        }
        if (!Intrinsics.e(lotteCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            AdProviderType.ADAPTER.encodeWithTag(protoWriter, 18, lotteCardInfo.getAd_provider_type());
        }
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 19, lotteCardInfo.getDynamic_info());
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 20, lotteCardInfo.getDynamic_info_v2());
        if (!Intrinsics.e(lotteCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, lotteCardInfo.getTitle());
        }
        if (!Intrinsics.e(lotteCardInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 22, lotteCardInfo.getSub_title());
        }
        if (!Intrinsics.e(lotteCardInfo.getTitle_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 23, lotteCardInfo.getTitle_icon());
        }
        if (lotteCardInfo.getAuto_scroll_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 24, Integer.valueOf(lotteCardInfo.getAuto_scroll_timer()));
        }
        if (lotteCardInfo.getOverlay() != null) {
            MediaInfoOverlay.ADAPTER.encodeWithTag(protoWriter, 25, lotteCardInfo.getOverlay());
        }
        if (lotteCardInfo.getDark_mode() != null) {
            LotteInfoLayoutCard.LotteCardInfo.DarkMode.ADAPTER.encodeWithTag(protoWriter, 26, lotteCardInfo.getDark_mode());
        }
        ((ProtoAdapter) this.f26837a.getF87262a()).encodeWithTag(protoWriter, 27, lotteCardInfo.getMeta_info());
        GradientStyle.ADAPTER.asRepeated().encodeWithTag(protoWriter, 28, lotteCardInfo.getGradient_config());
        if (lotteCardInfo.getFooter_overlay() != null) {
            FooterOverlay.ADAPTER.encodeWithTag(protoWriter, 29, lotteCardInfo.getFooter_overlay());
        }
        if (lotteCardInfo.getBanner_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 30, lotteCardInfo.getBanner_cta());
        }
        RiveEventAction.ADAPTER.asRepeated().encodeWithTag(protoWriter, 31, lotteCardInfo.getRive_event_actions());
        if (!Intrinsics.e(lotteCardInfo.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 32, lotteCardInfo.getPosition());
        }
        protoWriter.writeBytes(lotteCardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = (LotteInfoLayoutCard.LotteCardInfo) obj;
        int iE = lotteCardInfo.unknownFields().e();
        if (!Intrinsics.e(lotteCardInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, lotteCardInfo.getId());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, lotteCardInfo.getLotte_url());
        }
        if (lotteCardInfo.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(3, lotteCardInfo.getAction());
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, lotteCardInfo.getEntity_type());
        }
        if (lotteCardInfo.getIs_frequency_capping_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(lotteCardInfo.getIs_frequency_capping_enabled()));
        }
        if (lotteCardInfo.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, lotteCardInfo.getAnalytics());
        }
        if (lotteCardInfo.getLotte_style() != null) {
            iE += LotteInfoLayoutCard.LotteStyle.ADAPTER.encodedSizeWithTag(7, lotteCardInfo.getLotte_style());
        }
        if (!Intrinsics.e(lotteCardInfo.getThumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, lotteCardInfo.getThumbnail());
        }
        if (lotteCardInfo.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(9, lotteCardInfo.getAccessibility());
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, lotteCardInfo.getEntity_id());
        }
        if (lotteCardInfo.getFrequency_capping() != null) {
            iE += FrequencyCapping.ADAPTER.encodedSizeWithTag(11, lotteCardInfo.getFrequency_capping());
        }
        if (lotteCardInfo.getIs_manual_ads()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(12, Boolean.valueOf(lotteCardInfo.getIs_manual_ads()));
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_fallback(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, lotteCardInfo.getLotte_fallback());
        }
        if (lotteCardInfo.getSla_details() != null) {
            iE += LotteInfoLayoutCard.SlaDetails.ADAPTER.encodedSizeWithTag(14, lotteCardInfo.getSla_details());
        }
        if (lotteCardInfo.getExternal_marketing() != null) {
            iE += ExternalMarketing.ADAPTER.encodedSizeWithTag(15, lotteCardInfo.getExternal_marketing());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_behaviour(), LotteInfoLayoutCard.LotteBehaviour.LOTTE_BEHAVIOUR_INVALID.INSTANCE)) {
            iE += LotteInfoLayoutCard.LotteBehaviour.ADAPTER.encodedSizeWithTag(16, lotteCardInfo.getLotte_behaviour());
        }
        if (!Intrinsics.e(lotteCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iE += ThemeType.ADAPTER.encodedSizeWithTag(17, lotteCardInfo.getTheme_type());
        }
        if (!Intrinsics.e(lotteCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            iE += AdProviderType.ADAPTER.encodedSizeWithTag(18, lotteCardInfo.getAd_provider_type());
        }
        int iEncodedSizeWithTag = DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(20, lotteCardInfo.getDynamic_info_v2()) + DynamicInfo.ADAPTER.asRepeated().encodedSizeWithTag(19, lotteCardInfo.getDynamic_info()) + iE;
        if (!Intrinsics.e(lotteCardInfo.getTitle(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(21, lotteCardInfo.getTitle());
        }
        if (!Intrinsics.e(lotteCardInfo.getSub_title(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(22, lotteCardInfo.getSub_title());
        }
        if (!Intrinsics.e(lotteCardInfo.getTitle_icon(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(23, lotteCardInfo.getTitle_icon());
        }
        if (lotteCardInfo.getAuto_scroll_timer() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(24, Integer.valueOf(lotteCardInfo.getAuto_scroll_timer()));
        }
        if (lotteCardInfo.getOverlay() != null) {
            iEncodedSizeWithTag += MediaInfoOverlay.ADAPTER.encodedSizeWithTag(25, lotteCardInfo.getOverlay());
        }
        if (lotteCardInfo.getDark_mode() != null) {
            iEncodedSizeWithTag += LotteInfoLayoutCard.LotteCardInfo.DarkMode.ADAPTER.encodedSizeWithTag(26, lotteCardInfo.getDark_mode());
        }
        int iEncodedSizeWithTag2 = GradientStyle.ADAPTER.asRepeated().encodedSizeWithTag(28, lotteCardInfo.getGradient_config()) + ((ProtoAdapter) this.f26837a.getF87262a()).encodedSizeWithTag(27, lotteCardInfo.getMeta_info()) + iEncodedSizeWithTag;
        if (lotteCardInfo.getFooter_overlay() != null) {
            iEncodedSizeWithTag2 += FooterOverlay.ADAPTER.encodedSizeWithTag(29, lotteCardInfo.getFooter_overlay());
        }
        if (lotteCardInfo.getBanner_cta() != null) {
            iEncodedSizeWithTag2 += Cta.ADAPTER.encodedSizeWithTag(30, lotteCardInfo.getBanner_cta());
        }
        int iEncodedSizeWithTag3 = RiveEventAction.ADAPTER.asRepeated().encodedSizeWithTag(31, lotteCardInfo.getRive_event_actions()) + iEncodedSizeWithTag2;
        return !Intrinsics.e(lotteCardInfo.getPosition(), Position.POSITION_INVALID.INSTANCE) ? Position.ADAPTER.encodedSizeWithTag(32, lotteCardInfo.getPosition()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = (LotteInfoLayoutCard.LotteCardInfo) obj;
        Cta action = lotteCardInfo.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        Analytics analytics = lotteCardInfo.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        LotteInfoLayoutCard.LotteStyle lotte_style = lotteCardInfo.getLotte_style();
        LotteInfoLayoutCard.LotteStyle lotteStyleRedact = lotte_style != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.redact(lotte_style) : null;
        ImageInfoLayoutCard.Accessibility accessibility = lotteCardInfo.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        FrequencyCapping frequency_capping = lotteCardInfo.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        LotteInfoLayoutCard.SlaDetails sla_details = lotteCardInfo.getSla_details();
        LotteInfoLayoutCard.SlaDetails slaDetailsRedact = sla_details != null ? LotteInfoLayoutCard.SlaDetails.ADAPTER.redact(sla_details) : null;
        ExternalMarketing external_marketing = lotteCardInfo.getExternal_marketing();
        ExternalMarketing externalMarketingRedact = external_marketing != null ? ExternalMarketing.ADAPTER.redact(external_marketing) : null;
        List listM256redactElements = Internal.m256redactElements(lotteCardInfo.getDynamic_info(), DynamicInfo.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(lotteCardInfo.getDynamic_info_v2(), DynamicInfoV2.ADAPTER);
        MediaInfoOverlay overlay = lotteCardInfo.getOverlay();
        MediaInfoOverlay mediaInfoOverlayRedact = overlay != null ? MediaInfoOverlay.ADAPTER.redact(overlay) : null;
        LotteInfoLayoutCard.LotteCardInfo.DarkMode dark_mode = lotteCardInfo.getDark_mode();
        LotteInfoLayoutCard.LotteCardInfo.DarkMode darkModeRedact = dark_mode != null ? LotteInfoLayoutCard.LotteCardInfo.DarkMode.ADAPTER.redact(dark_mode) : null;
        List listM256redactElements3 = Internal.m256redactElements(lotteCardInfo.getGradient_config(), GradientStyle.ADAPTER);
        FooterOverlay footer_overlay = lotteCardInfo.getFooter_overlay();
        FooterOverlay footerOverlayRedact = footer_overlay != null ? FooterOverlay.ADAPTER.redact(footer_overlay) : null;
        Cta banner_cta = lotteCardInfo.getBanner_cta();
        return LotteInfoLayoutCard.LotteCardInfo.a(lotteCardInfo, ctaRedact, analyticsRedact, lotteStyleRedact, accessibilityRedact, frequencyCappingRedact, slaDetailsRedact, externalMarketingRedact, listM256redactElements, listM256redactElements2, mediaInfoOverlayRedact, darkModeRedact, listM256redactElements3, footerOverlayRedact, banner_cta != null ? Cta.ADAPTER.redact(banner_cta) : null, Internal.m256redactElements(lotteCardInfo.getRive_event_actions(), RiveEventAction.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfo = (LotteInfoLayoutCard.LotteCardInfo) obj;
        reverseProtoWriter.writeBytes(lotteCardInfo.unknownFields());
        if (!Intrinsics.e(lotteCardInfo.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 32, lotteCardInfo.getPosition());
        }
        RiveEventAction.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 31, lotteCardInfo.getRive_event_actions());
        if (lotteCardInfo.getBanner_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 30, lotteCardInfo.getBanner_cta());
        }
        if (lotteCardInfo.getFooter_overlay() != null) {
            FooterOverlay.ADAPTER.encodeWithTag(reverseProtoWriter, 29, lotteCardInfo.getFooter_overlay());
        }
        GradientStyle.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 28, lotteCardInfo.getGradient_config());
        ((ProtoAdapter) this.f26837a.getF87262a()).encodeWithTag(reverseProtoWriter, 27, lotteCardInfo.getMeta_info());
        if (lotteCardInfo.getDark_mode() != null) {
            LotteInfoLayoutCard.LotteCardInfo.DarkMode.ADAPTER.encodeWithTag(reverseProtoWriter, 26, lotteCardInfo.getDark_mode());
        }
        if (lotteCardInfo.getOverlay() != null) {
            MediaInfoOverlay.ADAPTER.encodeWithTag(reverseProtoWriter, 25, lotteCardInfo.getOverlay());
        }
        if (lotteCardInfo.getAuto_scroll_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 24, Integer.valueOf(lotteCardInfo.getAuto_scroll_timer()));
        }
        if (!Intrinsics.e(lotteCardInfo.getTitle_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 23, lotteCardInfo.getTitle_icon());
        }
        if (!Intrinsics.e(lotteCardInfo.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 22, lotteCardInfo.getSub_title());
        }
        if (!Intrinsics.e(lotteCardInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, lotteCardInfo.getTitle());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 20, lotteCardInfo.getDynamic_info_v2());
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 19, lotteCardInfo.getDynamic_info());
        if (!Intrinsics.e(lotteCardInfo.getAd_provider_type(), AdProviderType.AD_PROVIDER_TYPE_INVALID.INSTANCE)) {
            AdProviderType.ADAPTER.encodeWithTag(reverseProtoWriter, 18, lotteCardInfo.getAd_provider_type());
        }
        if (!Intrinsics.e(lotteCardInfo.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 17, lotteCardInfo.getTheme_type());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_behaviour(), LotteInfoLayoutCard.LotteBehaviour.LOTTE_BEHAVIOUR_INVALID.INSTANCE)) {
            LotteInfoLayoutCard.LotteBehaviour.ADAPTER.encodeWithTag(reverseProtoWriter, 16, lotteCardInfo.getLotte_behaviour());
        }
        if (lotteCardInfo.getExternal_marketing() != null) {
            ExternalMarketing.ADAPTER.encodeWithTag(reverseProtoWriter, 15, lotteCardInfo.getExternal_marketing());
        }
        if (lotteCardInfo.getSla_details() != null) {
            LotteInfoLayoutCard.SlaDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 14, lotteCardInfo.getSla_details());
        }
        if (!Intrinsics.e(lotteCardInfo.getLotte_fallback(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, lotteCardInfo.getLotte_fallback());
        }
        if (lotteCardInfo.getIs_manual_ads()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 12, Boolean.valueOf(lotteCardInfo.getIs_manual_ads()));
        }
        if (lotteCardInfo.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 11, lotteCardInfo.getFrequency_capping());
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, lotteCardInfo.getEntity_id());
        }
        if (lotteCardInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 9, lotteCardInfo.getAccessibility());
        }
        if (!Intrinsics.e(lotteCardInfo.getThumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, lotteCardInfo.getThumbnail());
        }
        if (lotteCardInfo.getLotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 7, lotteCardInfo.getLotte_style());
        }
        if (lotteCardInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, lotteCardInfo.getAnalytics());
        }
        if (lotteCardInfo.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(lotteCardInfo.getIs_frequency_capping_enabled()));
        }
        if (!Intrinsics.e(lotteCardInfo.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, lotteCardInfo.getEntity_type());
        }
        if (lotteCardInfo.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 3, lotteCardInfo.getAction());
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
