package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class oo extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0028. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        Position position;
        RichText richText;
        Cta cta;
        TextBannerDisplayType textBannerDisplayTypeDecode = TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_INVALID.INSTANCE;
        Position.POSITION_INVALID position_invalid = Position.POSITION_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        LeftToRightLinearGradient leftToRightLinearGradientDecode = null;
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        PopUpEntity popUpEntityDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        Position positionDecode = position_invalid;
        RichText richTextDecode = null;
        Cta ctaDecode = null;
        while (true) {
            TextBannerDisplayType textBannerDisplayType = textBannerDisplayTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TextBanner(richTextDecode, ctaDecode, strDecode, strDecode2, strDecode3, leftToRightLinearGradientDecode, textBannerDisplayType, itemStyleDecode, strDecode4, strDecode5, accessibilityDecode, popUpEntityDecode, positionDecode, zBooleanValue, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    richTextDecode = RichText.ADAPTER.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 2:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 6:
                    leftToRightLinearGradientDecode = LeftToRightLinearGradient.ADAPTER.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 7:
                    position = positionDecode;
                    richText = richTextDecode;
                    cta = ctaDecode;
                    try {
                        textBannerDisplayTypeDecode = TextBannerDisplayType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        textBannerDisplayTypeDecode = textBannerDisplayType;
                    }
                    positionDecode = position;
                    richTextDecode = richText;
                    ctaDecode = cta;
                    break;
                case 8:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 10:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 11:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 12:
                    popUpEntityDecode = PopUpEntity.ADAPTER.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 13:
                    try {
                        positionDecode = Position.ADAPTER.decode(protoReader);
                        textBannerDisplayTypeDecode = textBannerDisplayType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        position = positionDecode;
                        richText = richTextDecode;
                        cta = ctaDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        textBannerDisplayTypeDecode = textBannerDisplayType;
                        positionDecode = position;
                        richTextDecode = richText;
                        ctaDecode = cta;
                    }
                    break;
                case 14:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                case 15:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    position = positionDecode;
                    richText = richTextDecode;
                    cta = ctaDecode;
                    textBannerDisplayTypeDecode = textBannerDisplayType;
                    positionDecode = position;
                    richTextDecode = richText;
                    ctaDecode = cta;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TextBanner textBanner = (TextBanner) obj;
        if (textBanner.getText() != null) {
            RichText.ADAPTER.encodeWithTag(protoWriter, 1, textBanner.getText());
        }
        if (textBanner.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, textBanner.getAction());
        }
        if (!Intrinsics.e(textBanner.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, textBanner.getBg_colour());
        }
        if (!Intrinsics.e(textBanner.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, textBanner.getIcon_url());
        }
        if (!Intrinsics.e(textBanner.getBorder_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, textBanner.getBorder_colour());
        }
        if (textBanner.getBackground_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(protoWriter, 6, textBanner.getBackground_gradient());
        }
        if (!Intrinsics.e(textBanner.getDisplay_type(), TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_INVALID.INSTANCE)) {
            TextBannerDisplayType.ADAPTER.encodeWithTag(protoWriter, 7, textBanner.getDisplay_type());
        }
        if (textBanner.getIcon_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 8, textBanner.getIcon_style());
        }
        if (!Intrinsics.e(textBanner.getSubtitle_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, textBanner.getSubtitle_background_color());
        }
        if (!Intrinsics.e(textBanner.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, textBanner.getWidget_id());
        }
        if (textBanner.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 11, textBanner.getAccessibility());
        }
        if (textBanner.getPop_up() != null) {
            PopUpEntity.ADAPTER.encodeWithTag(protoWriter, 12, textBanner.getPop_up());
        }
        if (!Intrinsics.e(textBanner.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(protoWriter, 13, textBanner.getPosition());
        }
        if (textBanner.getHide_chevron()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(textBanner.getHide_chevron()));
        }
        if (textBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 15, textBanner.getAnalytics());
        }
        protoWriter.writeBytes(textBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TextBanner textBanner = (TextBanner) obj;
        int iE = textBanner.unknownFields().e();
        if (textBanner.getText() != null) {
            iE += RichText.ADAPTER.encodedSizeWithTag(1, textBanner.getText());
        }
        if (textBanner.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, textBanner.getAction());
        }
        if (!Intrinsics.e(textBanner.getBg_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, textBanner.getBg_colour());
        }
        if (!Intrinsics.e(textBanner.getIcon_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, textBanner.getIcon_url());
        }
        if (!Intrinsics.e(textBanner.getBorder_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, textBanner.getBorder_colour());
        }
        if (textBanner.getBackground_gradient() != null) {
            iE += LeftToRightLinearGradient.ADAPTER.encodedSizeWithTag(6, textBanner.getBackground_gradient());
        }
        if (!Intrinsics.e(textBanner.getDisplay_type(), TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_INVALID.INSTANCE)) {
            iE += TextBannerDisplayType.ADAPTER.encodedSizeWithTag(7, textBanner.getDisplay_type());
        }
        if (textBanner.getIcon_style() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(8, textBanner.getIcon_style());
        }
        if (!Intrinsics.e(textBanner.getSubtitle_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, textBanner.getSubtitle_background_color());
        }
        if (!Intrinsics.e(textBanner.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, textBanner.getWidget_id());
        }
        if (textBanner.getAccessibility() != null) {
            iE += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(11, textBanner.getAccessibility());
        }
        if (textBanner.getPop_up() != null) {
            iE += PopUpEntity.ADAPTER.encodedSizeWithTag(12, textBanner.getPop_up());
        }
        if (!Intrinsics.e(textBanner.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            iE += Position.ADAPTER.encodedSizeWithTag(13, textBanner.getPosition());
        }
        if (textBanner.getHide_chevron()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(textBanner.getHide_chevron()));
        }
        return textBanner.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(15, textBanner.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TextBanner textBanner = (TextBanner) obj;
        RichText text = textBanner.getText();
        RichText richTextRedact = text != null ? RichText.ADAPTER.redact(text) : null;
        Cta action = textBanner.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        LeftToRightLinearGradient background_gradient = textBanner.getBackground_gradient();
        LeftToRightLinearGradient leftToRightLinearGradientRedact = background_gradient != null ? LeftToRightLinearGradient.ADAPTER.redact(background_gradient) : null;
        ImageInfoLayoutCard.ItemStyle icon_style = textBanner.getIcon_style();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = icon_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(icon_style) : null;
        ImageInfoLayoutCard.Accessibility accessibility = textBanner.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        PopUpEntity pop_up = textBanner.getPop_up();
        PopUpEntity popUpEntityRedact = pop_up != null ? PopUpEntity.ADAPTER.redact(pop_up) : null;
        Analytics analytics = textBanner.getAnalytics();
        return TextBanner.a(textBanner, richTextRedact, ctaRedact, leftToRightLinearGradientRedact, itemStyleRedact, accessibilityRedact, popUpEntityRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TextBanner textBanner = (TextBanner) obj;
        reverseProtoWriter.writeBytes(textBanner.unknownFields());
        if (textBanner.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 15, textBanner.getAnalytics());
        }
        if (textBanner.getHide_chevron()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(textBanner.getHide_chevron()));
        }
        if (!Intrinsics.e(textBanner.getPosition(), Position.POSITION_INVALID.INSTANCE)) {
            Position.ADAPTER.encodeWithTag(reverseProtoWriter, 13, textBanner.getPosition());
        }
        if (textBanner.getPop_up() != null) {
            PopUpEntity.ADAPTER.encodeWithTag(reverseProtoWriter, 12, textBanner.getPop_up());
        }
        if (textBanner.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 11, textBanner.getAccessibility());
        }
        if (!Intrinsics.e(textBanner.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, textBanner.getWidget_id());
        }
        if (!Intrinsics.e(textBanner.getSubtitle_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, textBanner.getSubtitle_background_color());
        }
        if (textBanner.getIcon_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 8, textBanner.getIcon_style());
        }
        if (!Intrinsics.e(textBanner.getDisplay_type(), TextBannerDisplayType.TEXT_BANNER_DISPLAY_TYPE_INVALID.INSTANCE)) {
            TextBannerDisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, textBanner.getDisplay_type());
        }
        if (textBanner.getBackground_gradient() != null) {
            LeftToRightLinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 6, textBanner.getBackground_gradient());
        }
        if (!Intrinsics.e(textBanner.getBorder_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, textBanner.getBorder_colour());
        }
        if (!Intrinsics.e(textBanner.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, textBanner.getIcon_url());
        }
        if (!Intrinsics.e(textBanner.getBg_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, textBanner.getBg_colour());
        }
        if (textBanner.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, textBanner.getAction());
        }
        if (textBanner.getText() != null) {
            RichText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, textBanner.getText());
        }
    }
}
