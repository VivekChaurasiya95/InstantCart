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
public final class p1 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26831a;

    public p1(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.BottomBar.Options", syntax, (Object) null, "swiggy/gandalf/widgets/v2/bottom_bar.proto");
        this.f26831a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(9));
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8861. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r46) {
        /*
            Method dump skipped, instruction units count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.gandalf.widgets.v2.p1.decode(com.squareup.wire.ProtoReader):java.lang.Object");
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        BottomBar.Options options = (BottomBar.Options) obj;
        if (!Intrinsics.e(options.getType(), BottomBar.Options.Type.TYPE_INVALID.INSTANCE)) {
            BottomBar.Options.Type.ADAPTER.encodeWithTag(protoWriter, 1, options.getType());
        }
        if (!Intrinsics.e(options.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, options.getTitle());
        }
        if (!Intrinsics.e(options.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, options.getSubtitle());
        }
        if (!Intrinsics.e(options.getSelected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, options.getSelected_text_color());
        }
        if (!Intrinsics.e(options.getUnselected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, options.getUnselected_text_color());
        }
        if (!Intrinsics.e(options.getSelected_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, options.getSelected_image_id());
        }
        if (!Intrinsics.e(options.getUnselected_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, options.getUnselected_image_id());
        }
        if (options.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 9, options.getCta());
        }
        BottomBar.Options.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, options.getItems());
        if (options.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(protoWriter, 11, options.getLayout());
        }
        if (!Intrinsics.e(options.getSelected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, options.getSelected_background_color());
        }
        if (!Intrinsics.e(options.getUnselected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, options.getUnselected_background_color());
        }
        if (!Intrinsics.e(options.getSelected_image_tint(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, options.getSelected_image_tint());
        }
        if (options.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 15, options.getAccessibility());
        }
        if (options.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 16, options.getAnalytics());
        }
        if (!Intrinsics.e(options.getSelected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, options.getSelected_asset_id());
        }
        if (!Intrinsics.e(options.getUnselected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, options.getUnselected_asset_id());
        }
        if (!Intrinsics.e(options.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(protoWriter, 19, options.getAsset_media_type());
        }
        if (!Intrinsics.e(options.getSelected_placeholder_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, options.getSelected_placeholder_image_id());
        }
        if (!Intrinsics.e(options.getUnselected_placeholder_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, options.getUnselected_placeholder_image_id());
        }
        if (options.getDefault_bl_option()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 22, Boolean.valueOf(options.getDefault_bl_option()));
        }
        if (options.getPre_selected_option()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 23, Boolean.valueOf(options.getPre_selected_option()));
        }
        if (options.getSelected_lotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 24, options.getSelected_lotte_style());
        }
        if (options.getUnselected_lotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 25, options.getUnselected_lotte_style());
        }
        if (options.getDark_theme() != null) {
            BottomBar.ThemeConfig.ADAPTER.encodeWithTag(protoWriter, 26, options.getDark_theme());
        }
        if (options.getLight_theme() != null) {
            BottomBar.ThemeConfig.ADAPTER.encodeWithTag(protoWriter, 27, options.getLight_theme());
        }
        if (options.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 28, options.getItem_style());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 29, options.getDynamic_info_v2());
        if (!Intrinsics.e(options.getSelected_text_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 30, options.getSelected_text_style());
        }
        if (!Intrinsics.e(options.getUnselected_text_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 31, options.getUnselected_text_style());
        }
        if (!Intrinsics.e(options.getBl_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 32, options.getBl_identifier());
        }
        if (!Intrinsics.e(options.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 33, options.getId());
        }
        if (!Intrinsics.e(options.getTransition_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 34, options.getTransition_asset_id());
        }
        if (options.getBottom_bar_theme() != null) {
            Layout.Theme.ThemeInfo.ADAPTER.encodeWithTag(protoWriter, 35, options.getBottom_bar_theme());
        }
        if (options.getOverlay() != null) {
            BottomBar.Overlay.ADAPTER.encodeWithTag(protoWriter, 36, options.getOverlay());
        }
        if (options.getTooltip_v2() != null) {
            TooltipV2.ADAPTER.encodeWithTag(protoWriter, 37, options.getTooltip_v2());
        }
        ((ProtoAdapter) this.f26831a.getF87262a()).encodeWithTag(protoWriter, 38, options.getBl_configs());
        protoWriter.writeBytes(options.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        BottomBar.Options options = (BottomBar.Options) obj;
        int iE = options.unknownFields().e();
        if (!Intrinsics.e(options.getType(), BottomBar.Options.Type.TYPE_INVALID.INSTANCE)) {
            iE += BottomBar.Options.Type.ADAPTER.encodedSizeWithTag(1, options.getType());
        }
        if (!Intrinsics.e(options.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, options.getTitle());
        }
        if (!Intrinsics.e(options.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, options.getSubtitle());
        }
        if (!Intrinsics.e(options.getSelected_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, options.getSelected_text_color());
        }
        if (!Intrinsics.e(options.getUnselected_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, options.getUnselected_text_color());
        }
        if (!Intrinsics.e(options.getSelected_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, options.getSelected_image_id());
        }
        if (!Intrinsics.e(options.getUnselected_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, options.getUnselected_image_id());
        }
        if (options.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(9, options.getCta());
        }
        int iEncodedSizeWithTag = BottomBar.Options.ADAPTER.asRepeated().encodedSizeWithTag(10, options.getItems()) + iE;
        if (options.getLayout() != null) {
            iEncodedSizeWithTag += Layout.ADAPTER.encodedSizeWithTag(11, options.getLayout());
        }
        if (!Intrinsics.e(options.getSelected_background_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(12, options.getSelected_background_color());
        }
        if (!Intrinsics.e(options.getUnselected_background_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(13, options.getUnselected_background_color());
        }
        if (!Intrinsics.e(options.getSelected_image_tint(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(14, options.getSelected_image_tint());
        }
        if (options.getAccessibility() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(15, options.getAccessibility());
        }
        if (options.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(16, options.getAnalytics());
        }
        if (!Intrinsics.e(options.getSelected_asset_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(17, options.getSelected_asset_id());
        }
        if (!Intrinsics.e(options.getUnselected_asset_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(18, options.getUnselected_asset_id());
        }
        if (!Intrinsics.e(options.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += CreativeType.ADAPTER.encodedSizeWithTag(19, options.getAsset_media_type());
        }
        if (!Intrinsics.e(options.getSelected_placeholder_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(20, options.getSelected_placeholder_image_id());
        }
        if (!Intrinsics.e(options.getUnselected_placeholder_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(21, options.getUnselected_placeholder_image_id());
        }
        if (options.getDefault_bl_option()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(22, Boolean.valueOf(options.getDefault_bl_option()));
        }
        if (options.getPre_selected_option()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(23, Boolean.valueOf(options.getPre_selected_option()));
        }
        if (options.getSelected_lotte_style() != null) {
            iEncodedSizeWithTag += LotteInfoLayoutCard.LotteStyle.ADAPTER.encodedSizeWithTag(24, options.getSelected_lotte_style());
        }
        if (options.getUnselected_lotte_style() != null) {
            iEncodedSizeWithTag += LotteInfoLayoutCard.LotteStyle.ADAPTER.encodedSizeWithTag(25, options.getUnselected_lotte_style());
        }
        if (options.getDark_theme() != null) {
            iEncodedSizeWithTag += BottomBar.ThemeConfig.ADAPTER.encodedSizeWithTag(26, options.getDark_theme());
        }
        if (options.getLight_theme() != null) {
            iEncodedSizeWithTag += BottomBar.ThemeConfig.ADAPTER.encodedSizeWithTag(27, options.getLight_theme());
        }
        if (options.getItem_style() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(28, options.getItem_style());
        }
        int iEncodedSizeWithTag2 = DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(29, options.getDynamic_info_v2()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(options.getSelected_text_style(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(30, options.getSelected_text_style());
        }
        if (!Intrinsics.e(options.getUnselected_text_style(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(31, options.getUnselected_text_style());
        }
        if (!Intrinsics.e(options.getBl_identifier(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(32, options.getBl_identifier());
        }
        if (!Intrinsics.e(options.getId(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(33, options.getId());
        }
        if (!Intrinsics.e(options.getTransition_asset_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(34, options.getTransition_asset_id());
        }
        if (options.getBottom_bar_theme() != null) {
            iEncodedSizeWithTag2 += Layout.Theme.ThemeInfo.ADAPTER.encodedSizeWithTag(35, options.getBottom_bar_theme());
        }
        if (options.getOverlay() != null) {
            iEncodedSizeWithTag2 += BottomBar.Overlay.ADAPTER.encodedSizeWithTag(36, options.getOverlay());
        }
        if (options.getTooltip_v2() != null) {
            iEncodedSizeWithTag2 += TooltipV2.ADAPTER.encodedSizeWithTag(37, options.getTooltip_v2());
        }
        return ((ProtoAdapter) this.f26831a.getF87262a()).encodedSizeWithTag(38, options.getBl_configs()) + iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        BottomBar.Options options = (BottomBar.Options) obj;
        Cta cta = options.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        List listM256redactElements = Internal.m256redactElements(options.getItems(), BottomBar.Options.ADAPTER);
        Layout layout = options.getLayout();
        Layout layoutRedact = layout != null ? Layout.ADAPTER.redact(layout) : null;
        ImageInfoLayoutCard.Accessibility accessibility = options.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        Analytics analytics = options.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        LotteInfoLayoutCard.LotteStyle selected_lotte_style = options.getSelected_lotte_style();
        LotteInfoLayoutCard.LotteStyle lotteStyleRedact = selected_lotte_style != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.redact(selected_lotte_style) : null;
        LotteInfoLayoutCard.LotteStyle unselected_lotte_style = options.getUnselected_lotte_style();
        LotteInfoLayoutCard.LotteStyle lotteStyleRedact2 = unselected_lotte_style != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.redact(unselected_lotte_style) : null;
        BottomBar.ThemeConfig dark_theme = options.getDark_theme();
        BottomBar.ThemeConfig themeConfigRedact = dark_theme != null ? BottomBar.ThemeConfig.ADAPTER.redact(dark_theme) : null;
        BottomBar.ThemeConfig light_theme = options.getLight_theme();
        BottomBar.ThemeConfig themeConfigRedact2 = light_theme != null ? BottomBar.ThemeConfig.ADAPTER.redact(light_theme) : null;
        ImageInfoLayoutCard.ItemStyle item_style = options.getItem_style();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null;
        List listM256redactElements2 = Internal.m256redactElements(options.getDynamic_info_v2(), DynamicInfoV2.ADAPTER);
        Layout.Theme.ThemeInfo bottom_bar_theme = options.getBottom_bar_theme();
        Layout.Theme.ThemeInfo themeInfoRedact = bottom_bar_theme != null ? Layout.Theme.ThemeInfo.ADAPTER.redact(bottom_bar_theme) : null;
        BottomBar.Overlay overlay = options.getOverlay();
        BottomBar.Overlay overlayRedact = overlay != null ? BottomBar.Overlay.ADAPTER.redact(overlay) : null;
        TooltipV2 tooltip_v2 = options.getTooltip_v2();
        return BottomBar.Options.a(options, ctaRedact, listM256redactElements, layoutRedact, accessibilityRedact, analyticsRedact, lotteStyleRedact, lotteStyleRedact2, themeConfigRedact, themeConfigRedact2, itemStyleRedact, listM256redactElements2, themeInfoRedact, overlayRedact, tooltip_v2 != null ? TooltipV2.ADAPTER.redact(tooltip_v2) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        BottomBar.Options options = (BottomBar.Options) obj;
        reverseProtoWriter.writeBytes(options.unknownFields());
        ((ProtoAdapter) this.f26831a.getF87262a()).encodeWithTag(reverseProtoWriter, 38, options.getBl_configs());
        if (options.getTooltip_v2() != null) {
            TooltipV2.ADAPTER.encodeWithTag(reverseProtoWriter, 37, options.getTooltip_v2());
        }
        if (options.getOverlay() != null) {
            BottomBar.Overlay.ADAPTER.encodeWithTag(reverseProtoWriter, 36, options.getOverlay());
        }
        if (options.getBottom_bar_theme() != null) {
            Layout.Theme.ThemeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 35, options.getBottom_bar_theme());
        }
        if (!Intrinsics.e(options.getTransition_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 34, options.getTransition_asset_id());
        }
        if (!Intrinsics.e(options.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 33, options.getId());
        }
        if (!Intrinsics.e(options.getBl_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 32, options.getBl_identifier());
        }
        if (!Intrinsics.e(options.getUnselected_text_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 31, options.getUnselected_text_style());
        }
        if (!Intrinsics.e(options.getSelected_text_style(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 30, options.getSelected_text_style());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 29, options.getDynamic_info_v2());
        if (options.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 28, options.getItem_style());
        }
        if (options.getLight_theme() != null) {
            BottomBar.ThemeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 27, options.getLight_theme());
        }
        if (options.getDark_theme() != null) {
            BottomBar.ThemeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 26, options.getDark_theme());
        }
        if (options.getUnselected_lotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 25, options.getUnselected_lotte_style());
        }
        if (options.getSelected_lotte_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 24, options.getSelected_lotte_style());
        }
        if (options.getPre_selected_option()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 23, Boolean.valueOf(options.getPre_selected_option()));
        }
        if (options.getDefault_bl_option()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 22, Boolean.valueOf(options.getDefault_bl_option()));
        }
        if (!Intrinsics.e(options.getUnselected_placeholder_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, options.getUnselected_placeholder_image_id());
        }
        if (!Intrinsics.e(options.getSelected_placeholder_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, options.getSelected_placeholder_image_id());
        }
        if (!Intrinsics.e(options.getAsset_media_type(), CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 19, options.getAsset_media_type());
        }
        if (!Intrinsics.e(options.getUnselected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, options.getUnselected_asset_id());
        }
        if (!Intrinsics.e(options.getSelected_asset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, options.getSelected_asset_id());
        }
        if (options.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 16, options.getAnalytics());
        }
        if (options.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 15, options.getAccessibility());
        }
        if (!Intrinsics.e(options.getSelected_image_tint(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, options.getSelected_image_tint());
        }
        if (!Intrinsics.e(options.getUnselected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, options.getUnselected_background_color());
        }
        if (!Intrinsics.e(options.getSelected_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, options.getSelected_background_color());
        }
        if (options.getLayout() != null) {
            Layout.ADAPTER.encodeWithTag(reverseProtoWriter, 11, options.getLayout());
        }
        BottomBar.Options.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 10, options.getItems());
        if (options.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 9, options.getCta());
        }
        if (!Intrinsics.e(options.getUnselected_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, options.getUnselected_image_id());
        }
        if (!Intrinsics.e(options.getSelected_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, options.getSelected_image_id());
        }
        if (!Intrinsics.e(options.getUnselected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, options.getUnselected_text_color());
        }
        if (!Intrinsics.e(options.getSelected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, options.getSelected_text_color());
        }
        if (!Intrinsics.e(options.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, options.getSubtitle());
        }
        if (!Intrinsics.e(options.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, options.getTitle());
        }
        if (Intrinsics.e(options.getType(), BottomBar.Options.Type.TYPE_INVALID.INSTANCE)) {
            return;
        }
        BottomBar.Options.Type.ADAPTER.encodeWithTag(reverseProtoWriter, 1, options.getType());
    }
}
