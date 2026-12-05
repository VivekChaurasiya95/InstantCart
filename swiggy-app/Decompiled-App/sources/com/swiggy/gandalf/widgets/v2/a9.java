package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
public final class a9 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0079. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontName;
        ArrayList arrayList;
        ArrayList arrayList2;
        SuggestionType suggestionTypeDecode = SuggestionType.SUGGESTION_TYPE_INVALID.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        SubCategoryIcon.SUB_CATEGORY_ICON_INVALID sub_category_icon_invalid = SubCategoryIcon.SUB_CATEGORY_ICON_INVALID.INSTANCE;
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        String strDecode13 = strDecode12;
        String strDecode14 = strDecode13;
        String strDecode15 = strDecode14;
        String strDecode16 = strDecode15;
        String strDecode17 = strDecode16;
        String strDecode18 = strDecode17;
        String strDecode19 = strDecode18;
        String strDecode20 = strDecode19;
        String strDecode21 = strDecode20;
        String strDecode22 = strDecode21;
        String strDecode23 = strDecode22;
        String strDecode24 = strDecode23;
        String strDecode25 = strDecode24;
        String strDecode26 = strDecode25;
        Cta ctaDecode = null;
        Orderability orderabilityDecode = null;
        OrderabilityCommunication orderabilityCommunicationDecode = null;
        GradientStyle gradientStyleDecode = null;
        Padding paddingDecode = null;
        Analytics analyticsDecode = null;
        Cta ctaDecode2 = null;
        Cta ctaDecode3 = null;
        TextInfo textInfoDecode = null;
        GlobalAutoSuggestion.InlineWidgets inlineWidgetsDecode = null;
        ContainerStyle containerStyleDecode = null;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        boolean zBooleanValue2 = false;
        FontName fontNameDecode = font_name_invalid;
        SubCategoryIcon subCategoryIconDecode = sub_category_icon_invalid;
        String strDecode27 = strDecode26;
        FontName fontNameDecode2 = fontNameDecode;
        while (true) {
            SuggestionType suggestionType = suggestionTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GlobalAutoSuggestion(suggestionType, strDecode27, strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, ctaDecode, strDecode11, zBooleanValue, orderabilityDecode, orderabilityCommunicationDecode, arrayList3, strDecode12, strDecode13, strDecode14, fontNameDecode2, strDecode15, strDecode16, fontNameDecode, strDecode17, subCategoryIconDecode, gradientStyleDecode, iIntValue, paddingDecode, analyticsDecode, arrayList4, strDecode18, strDecode19, strDecode20, strDecode21, ctaDecode2, ctaDecode3, textInfoDecode, strDecode22, inlineWidgetsDecode, zBooleanValue2, strDecode23, containerStyleDecode, arrayList5, strDecode24, strDecode25, strDecode26, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    fontName = fontNameDecode2;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    try {
                        suggestionTypeDecode = SuggestionType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        suggestionTypeDecode = suggestionType;
                    }
                    fontNameDecode2 = fontName;
                    break;
                case 2:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode27 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 3:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 4:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 5:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 6:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 7:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 8:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 9:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 10:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 11:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 12:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 13:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 14:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 15:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    suggestionTypeDecode = suggestionType;
                    break;
                case 16:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    orderabilityDecode = Orderability.ADAPTER.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 17:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    orderabilityCommunicationDecode = OrderabilityCommunication.ADAPTER.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 18:
                    fontName = fontNameDecode2;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    arrayList3.add(Offer.ADAPTER.decode(protoReader));
                    suggestionTypeDecode = suggestionType;
                    fontNameDecode2 = fontName;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 20:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 21:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 22:
                    fontName = fontNameDecode2;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                        suggestionTypeDecode = suggestionType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        suggestionTypeDecode = suggestionType;
                        fontNameDecode2 = fontName;
                    }
                    break;
                case 23:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 24:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case 25:
                    fontName = fontNameDecode2;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode2 = fontName;
                        suggestionTypeDecode = suggestionType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        suggestionTypeDecode = suggestionType;
                        fontNameDecode2 = fontName;
                    }
                    break;
                case 26:
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    suggestionTypeDecode = suggestionType;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    try {
                        subCategoryIconDecode = SubCategoryIcon.ADAPTER.decode(protoReader);
                        arrayList = arrayList4;
                        arrayList2 = arrayList5;
                        suggestionTypeDecode = suggestionType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        fontName = fontNameDecode2;
                        arrayList = arrayList4;
                        arrayList2 = arrayList5;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                        suggestionTypeDecode = suggestionType;
                        fontNameDecode2 = fontName;
                    }
                    break;
                case 28:
                    gradientStyleDecode = GradientStyle.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 29:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 30:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 31:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 32:
                    arrayList4.add(GlobalAutoSuggestion.ADAPTER.decode(protoReader));
                    fontName = fontNameDecode2;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    fontNameDecode2 = fontName;
                    break;
                case 33:
                    strDecode18 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 34:
                    strDecode19 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    strDecode20 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 36:
                    strDecode21 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 37:
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 38:
                    ctaDecode3 = Cta.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 39:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 40:
                    strDecode22 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    inlineWidgetsDecode = GlobalAutoSuggestion.InlineWidgets.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 42:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 43:
                    strDecode23 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 44:
                    containerStyleDecode = ContainerStyle.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 45:
                    arrayList5.add(GlobalAutoSuggestion.Badge.ADAPTER.decode(protoReader));
                    fontName = fontNameDecode2;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    fontNameDecode2 = fontName;
                    break;
                case 46:
                    strDecode24 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case 47:
                    strDecode25 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    strDecode26 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontName = fontNameDecode2;
                    arrayList = arrayList4;
                    arrayList2 = arrayList5;
                    suggestionTypeDecode = suggestionType;
                    fontNameDecode2 = fontName;
                    break;
            }
            arrayList4 = arrayList;
            arrayList5 = arrayList2;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GlobalAutoSuggestion globalAutoSuggestion = (GlobalAutoSuggestion) obj;
        if (!Intrinsics.e(globalAutoSuggestion.getSuggestion_type(), SuggestionType.SUGGESTION_TYPE_INVALID.INSTANCE)) {
            SuggestionType.ADAPTER.encodeWithTag(protoWriter, 1, globalAutoSuggestion.getSuggestion_type());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, globalAutoSuggestion.getSub_category());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, globalAutoSuggestion.getText());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlighted_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, globalAutoSuggestion.getHighlighted_text());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, globalAutoSuggestion.getHighlight_pre_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, globalAutoSuggestion.getHighlight_post_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getPrice(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, globalAutoSuggestion.getPrice());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getDiscount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, globalAutoSuggestion.getDiscount());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCloudinary_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, globalAutoSuggestion.getCloudinary_id());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getLocation(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, globalAutoSuggestion.getLocation());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRating(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, globalAutoSuggestion.getRating());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getAdditional_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, globalAutoSuggestion.getAdditional_info());
        }
        if (globalAutoSuggestion.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 13, globalAutoSuggestion.getCta());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getDistance(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, globalAutoSuggestion.getDistance());
        }
        if (globalAutoSuggestion.getIs_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(globalAutoSuggestion.getIs_disabled()));
        }
        if (globalAutoSuggestion.getOrderability() != null) {
            Orderability.ADAPTER.encodeWithTag(protoWriter, 16, globalAutoSuggestion.getOrderability());
        }
        if (globalAutoSuggestion.getOrderxability_communication() != null) {
            OrderabilityCommunication.ADAPTER.encodeWithTag(protoWriter, 17, globalAutoSuggestion.getOrderxability_communication());
        }
        Offer.ADAPTER.asRepeated().encodeWithTag(protoWriter, 18, globalAutoSuggestion.getOffers());
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, globalAutoSuggestion.getSub_category_color());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, globalAutoSuggestion.getCategory());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCategory_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, globalAutoSuggestion.getCategory_color());
        }
        FontName category_font = globalAutoSuggestion.getCategory_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(category_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 22, globalAutoSuggestion.getCategory_font());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 23, globalAutoSuggestion.getRestaurant_id());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRatings_count(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 24, globalAutoSuggestion.getRatings_count());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 25, globalAutoSuggestion.getSub_category_font());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getLeading_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 26, globalAutoSuggestion.getLeading_image_id());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category_icon(), SubCategoryIcon.SUB_CATEGORY_ICON_INVALID.INSTANCE)) {
            SubCategoryIcon.ADAPTER.encodeWithTag(protoWriter, 27, globalAutoSuggestion.getSub_category_icon());
        }
        if (globalAutoSuggestion.getGradient() != null) {
            GradientStyle.ADAPTER.encodeWithTag(protoWriter, 28, globalAutoSuggestion.getGradient());
        }
        if (globalAutoSuggestion.getCorner_radius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 29, Integer.valueOf(globalAutoSuggestion.getCorner_radius()));
        }
        if (globalAutoSuggestion.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 30, globalAutoSuggestion.getContainer_padding());
        }
        if (globalAutoSuggestion.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 31, globalAutoSuggestion.getAnalytics());
        }
        GlobalAutoSuggestion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 32, globalAutoSuggestion.getNested_suggestions());
        if (!Intrinsics.e(globalAutoSuggestion.getVariant_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 33, globalAutoSuggestion.getVariant_type());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 34, globalAutoSuggestion.getBackground_color());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getIntent_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 35, globalAutoSuggestion.getIntent_text());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getPlan_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 36, globalAutoSuggestion.getPlan_type());
        }
        if (globalAutoSuggestion.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 37, globalAutoSuggestion.getSecondary_cta());
        }
        if (globalAutoSuggestion.getTertiary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 38, globalAutoSuggestion.getTertiary_cta());
        }
        if (globalAutoSuggestion.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 39, globalAutoSuggestion.getSubtext());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 40, globalAutoSuggestion.getEntity_id());
        }
        if (globalAutoSuggestion.getInline_widgets() != null) {
            GlobalAutoSuggestion.InlineWidgets.ADAPTER.encodeWithTag(protoWriter, 41, globalAutoSuggestion.getInline_widgets());
        }
        if (globalAutoSuggestion.getIs_promoted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 42, Boolean.valueOf(globalAutoSuggestion.getIs_promoted()));
        }
        if (!Intrinsics.e(globalAutoSuggestion.getAd_tracking_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 43, globalAutoSuggestion.getAd_tracking_id());
        }
        if (globalAutoSuggestion.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(protoWriter, 44, globalAutoSuggestion.getContainer_style());
        }
        GlobalAutoSuggestion.Badge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 45, globalAutoSuggestion.getBadges());
        if (!Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 46, globalAutoSuggestion.getSpecial_highlight_pre_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 47, globalAutoSuggestion.getSpecial_highlight_post_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 48, globalAutoSuggestion.getSpecial_highlight_color());
        }
        protoWriter.writeBytes(globalAutoSuggestion.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GlobalAutoSuggestion globalAutoSuggestion = (GlobalAutoSuggestion) obj;
        int iE = globalAutoSuggestion.unknownFields().e();
        if (!Intrinsics.e(globalAutoSuggestion.getSuggestion_type(), SuggestionType.SUGGESTION_TYPE_INVALID.INSTANCE)) {
            iE += SuggestionType.ADAPTER.encodedSizeWithTag(1, globalAutoSuggestion.getSuggestion_type());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, globalAutoSuggestion.getSub_category());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, globalAutoSuggestion.getText());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlighted_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, globalAutoSuggestion.getHighlighted_text());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlight_pre_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, globalAutoSuggestion.getHighlight_pre_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlight_post_string(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, globalAutoSuggestion.getHighlight_post_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getPrice(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, globalAutoSuggestion.getPrice());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getDiscount(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, globalAutoSuggestion.getDiscount());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCloudinary_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, globalAutoSuggestion.getCloudinary_id());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getLocation(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, globalAutoSuggestion.getLocation());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRating(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, globalAutoSuggestion.getRating());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getAdditional_info(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, globalAutoSuggestion.getAdditional_info());
        }
        if (globalAutoSuggestion.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(13, globalAutoSuggestion.getCta());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getDistance(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, globalAutoSuggestion.getDistance());
        }
        if (globalAutoSuggestion.getIs_disabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(globalAutoSuggestion.getIs_disabled()));
        }
        if (globalAutoSuggestion.getOrderability() != null) {
            iE += Orderability.ADAPTER.encodedSizeWithTag(16, globalAutoSuggestion.getOrderability());
        }
        if (globalAutoSuggestion.getOrderxability_communication() != null) {
            iE += OrderabilityCommunication.ADAPTER.encodedSizeWithTag(17, globalAutoSuggestion.getOrderxability_communication());
        }
        int iEncodedSizeWithTag = Offer.ADAPTER.asRepeated().encodedSizeWithTag(18, globalAutoSuggestion.getOffers()) + iE;
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(19, globalAutoSuggestion.getSub_category_color());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCategory(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(20, globalAutoSuggestion.getCategory());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCategory_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(21, globalAutoSuggestion.getCategory_color());
        }
        FontName category_font = globalAutoSuggestion.getCategory_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(category_font, font_name_invalid)) {
            iEncodedSizeWithTag += FontName.ADAPTER.encodedSizeWithTag(22, globalAutoSuggestion.getCategory_font());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRestaurant_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(23, globalAutoSuggestion.getRestaurant_id());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRatings_count(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(24, globalAutoSuggestion.getRatings_count());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category_font(), font_name_invalid)) {
            iEncodedSizeWithTag += FontName.ADAPTER.encodedSizeWithTag(25, globalAutoSuggestion.getSub_category_font());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getLeading_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(26, globalAutoSuggestion.getLeading_image_id());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category_icon(), SubCategoryIcon.SUB_CATEGORY_ICON_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += SubCategoryIcon.ADAPTER.encodedSizeWithTag(27, globalAutoSuggestion.getSub_category_icon());
        }
        if (globalAutoSuggestion.getGradient() != null) {
            iEncodedSizeWithTag += GradientStyle.ADAPTER.encodedSizeWithTag(28, globalAutoSuggestion.getGradient());
        }
        if (globalAutoSuggestion.getCorner_radius() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(29, Integer.valueOf(globalAutoSuggestion.getCorner_radius()));
        }
        if (globalAutoSuggestion.getContainer_padding() != null) {
            iEncodedSizeWithTag += Padding.ADAPTER.encodedSizeWithTag(30, globalAutoSuggestion.getContainer_padding());
        }
        if (globalAutoSuggestion.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(31, globalAutoSuggestion.getAnalytics());
        }
        int iEncodedSizeWithTag2 = GlobalAutoSuggestion.ADAPTER.asRepeated().encodedSizeWithTag(32, globalAutoSuggestion.getNested_suggestions()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(globalAutoSuggestion.getVariant_type(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(33, globalAutoSuggestion.getVariant_type());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getBackground_color(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(34, globalAutoSuggestion.getBackground_color());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getIntent_text(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(35, globalAutoSuggestion.getIntent_text());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getPlan_type(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(36, globalAutoSuggestion.getPlan_type());
        }
        if (globalAutoSuggestion.getSecondary_cta() != null) {
            iEncodedSizeWithTag2 += Cta.ADAPTER.encodedSizeWithTag(37, globalAutoSuggestion.getSecondary_cta());
        }
        if (globalAutoSuggestion.getTertiary_cta() != null) {
            iEncodedSizeWithTag2 += Cta.ADAPTER.encodedSizeWithTag(38, globalAutoSuggestion.getTertiary_cta());
        }
        if (globalAutoSuggestion.getSubtext() != null) {
            iEncodedSizeWithTag2 += TextInfo.ADAPTER.encodedSizeWithTag(39, globalAutoSuggestion.getSubtext());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getEntity_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(40, globalAutoSuggestion.getEntity_id());
        }
        if (globalAutoSuggestion.getInline_widgets() != null) {
            iEncodedSizeWithTag2 += GlobalAutoSuggestion.InlineWidgets.ADAPTER.encodedSizeWithTag(41, globalAutoSuggestion.getInline_widgets());
        }
        if (globalAutoSuggestion.getIs_promoted()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(42, Boolean.valueOf(globalAutoSuggestion.getIs_promoted()));
        }
        if (!Intrinsics.e(globalAutoSuggestion.getAd_tracking_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(43, globalAutoSuggestion.getAd_tracking_id());
        }
        if (globalAutoSuggestion.getContainer_style() != null) {
            iEncodedSizeWithTag2 += ContainerStyle.ADAPTER.encodedSizeWithTag(44, globalAutoSuggestion.getContainer_style());
        }
        int iEncodedSizeWithTag3 = GlobalAutoSuggestion.Badge.ADAPTER.asRepeated().encodedSizeWithTag(45, globalAutoSuggestion.getBadges()) + iEncodedSizeWithTag2;
        if (!Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_pre_string(), "")) {
            iEncodedSizeWithTag3 += ProtoAdapter.STRING.encodedSizeWithTag(46, globalAutoSuggestion.getSpecial_highlight_pre_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_post_string(), "")) {
            iEncodedSizeWithTag3 += ProtoAdapter.STRING.encodedSizeWithTag(47, globalAutoSuggestion.getSpecial_highlight_post_string());
        }
        return !Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(48, globalAutoSuggestion.getSpecial_highlight_color()) + iEncodedSizeWithTag3 : iEncodedSizeWithTag3;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GlobalAutoSuggestion globalAutoSuggestion = (GlobalAutoSuggestion) obj;
        Cta cta = globalAutoSuggestion.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Orderability orderability = globalAutoSuggestion.getOrderability();
        Orderability orderabilityRedact = orderability != null ? Orderability.ADAPTER.redact(orderability) : null;
        OrderabilityCommunication orderxability_communication = globalAutoSuggestion.getOrderxability_communication();
        OrderabilityCommunication orderabilityCommunicationRedact = orderxability_communication != null ? OrderabilityCommunication.ADAPTER.redact(orderxability_communication) : null;
        List listM256redactElements = Internal.m256redactElements(globalAutoSuggestion.getOffers(), Offer.ADAPTER);
        GradientStyle gradient = globalAutoSuggestion.getGradient();
        GradientStyle gradientStyleRedact = gradient != null ? GradientStyle.ADAPTER.redact(gradient) : null;
        Padding container_padding = globalAutoSuggestion.getContainer_padding();
        Padding paddingRedact = container_padding != null ? Padding.ADAPTER.redact(container_padding) : null;
        Analytics analytics = globalAutoSuggestion.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        List listM256redactElements2 = Internal.m256redactElements(globalAutoSuggestion.getNested_suggestions(), GlobalAutoSuggestion.ADAPTER);
        Cta secondary_cta = globalAutoSuggestion.getSecondary_cta();
        Cta ctaRedact2 = secondary_cta != null ? Cta.ADAPTER.redact(secondary_cta) : null;
        Cta tertiary_cta = globalAutoSuggestion.getTertiary_cta();
        Cta ctaRedact3 = tertiary_cta != null ? Cta.ADAPTER.redact(tertiary_cta) : null;
        TextInfo subtext = globalAutoSuggestion.getSubtext();
        TextInfo textInfoRedact = subtext != null ? TextInfo.ADAPTER.redact(subtext) : null;
        GlobalAutoSuggestion.InlineWidgets inline_widgets = globalAutoSuggestion.getInline_widgets();
        GlobalAutoSuggestion.InlineWidgets inlineWidgetsRedact = inline_widgets != null ? GlobalAutoSuggestion.InlineWidgets.ADAPTER.redact(inline_widgets) : null;
        ContainerStyle container_style = globalAutoSuggestion.getContainer_style();
        return GlobalAutoSuggestion.a(globalAutoSuggestion, ctaRedact, orderabilityRedact, orderabilityCommunicationRedact, listM256redactElements, gradientStyleRedact, paddingRedact, analyticsRedact, listM256redactElements2, ctaRedact2, ctaRedact3, textInfoRedact, inlineWidgetsRedact, container_style != null ? ContainerStyle.ADAPTER.redact(container_style) : null, Internal.m256redactElements(globalAutoSuggestion.getBadges(), GlobalAutoSuggestion.Badge.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GlobalAutoSuggestion globalAutoSuggestion = (GlobalAutoSuggestion) obj;
        reverseProtoWriter.writeBytes(globalAutoSuggestion.unknownFields());
        if (!Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 48, globalAutoSuggestion.getSpecial_highlight_color());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 47, globalAutoSuggestion.getSpecial_highlight_post_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSpecial_highlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 46, globalAutoSuggestion.getSpecial_highlight_pre_string());
        }
        GlobalAutoSuggestion.Badge.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 45, globalAutoSuggestion.getBadges());
        if (globalAutoSuggestion.getContainer_style() != null) {
            ContainerStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 44, globalAutoSuggestion.getContainer_style());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getAd_tracking_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 43, globalAutoSuggestion.getAd_tracking_id());
        }
        if (globalAutoSuggestion.getIs_promoted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 42, Boolean.valueOf(globalAutoSuggestion.getIs_promoted()));
        }
        if (globalAutoSuggestion.getInline_widgets() != null) {
            GlobalAutoSuggestion.InlineWidgets.ADAPTER.encodeWithTag(reverseProtoWriter, 41, globalAutoSuggestion.getInline_widgets());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 40, globalAutoSuggestion.getEntity_id());
        }
        if (globalAutoSuggestion.getSubtext() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 39, globalAutoSuggestion.getSubtext());
        }
        if (globalAutoSuggestion.getTertiary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 38, globalAutoSuggestion.getTertiary_cta());
        }
        if (globalAutoSuggestion.getSecondary_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 37, globalAutoSuggestion.getSecondary_cta());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getPlan_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 36, globalAutoSuggestion.getPlan_type());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getIntent_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 35, globalAutoSuggestion.getIntent_text());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 34, globalAutoSuggestion.getBackground_color());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getVariant_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 33, globalAutoSuggestion.getVariant_type());
        }
        GlobalAutoSuggestion.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 32, globalAutoSuggestion.getNested_suggestions());
        if (globalAutoSuggestion.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 31, globalAutoSuggestion.getAnalytics());
        }
        if (globalAutoSuggestion.getContainer_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 30, globalAutoSuggestion.getContainer_padding());
        }
        if (globalAutoSuggestion.getCorner_radius() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 29, Integer.valueOf(globalAutoSuggestion.getCorner_radius()));
        }
        if (globalAutoSuggestion.getGradient() != null) {
            GradientStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 28, globalAutoSuggestion.getGradient());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category_icon(), SubCategoryIcon.SUB_CATEGORY_ICON_INVALID.INSTANCE)) {
            SubCategoryIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 27, globalAutoSuggestion.getSub_category_icon());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getLeading_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 26, globalAutoSuggestion.getLeading_image_id());
        }
        FontName sub_category_font = globalAutoSuggestion.getSub_category_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(sub_category_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 25, globalAutoSuggestion.getSub_category_font());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRatings_count(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 24, globalAutoSuggestion.getRatings_count());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 23, globalAutoSuggestion.getRestaurant_id());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCategory_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 22, globalAutoSuggestion.getCategory_font());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCategory_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, globalAutoSuggestion.getCategory_color());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCategory(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, globalAutoSuggestion.getCategory());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, globalAutoSuggestion.getSub_category_color());
        }
        Offer.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 18, globalAutoSuggestion.getOffers());
        if (globalAutoSuggestion.getOrderxability_communication() != null) {
            OrderabilityCommunication.ADAPTER.encodeWithTag(reverseProtoWriter, 17, globalAutoSuggestion.getOrderxability_communication());
        }
        if (globalAutoSuggestion.getOrderability() != null) {
            Orderability.ADAPTER.encodeWithTag(reverseProtoWriter, 16, globalAutoSuggestion.getOrderability());
        }
        if (globalAutoSuggestion.getIs_disabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(globalAutoSuggestion.getIs_disabled()));
        }
        if (!Intrinsics.e(globalAutoSuggestion.getDistance(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, globalAutoSuggestion.getDistance());
        }
        if (globalAutoSuggestion.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 13, globalAutoSuggestion.getCta());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getAdditional_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, globalAutoSuggestion.getAdditional_info());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getRating(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, globalAutoSuggestion.getRating());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getLocation(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, globalAutoSuggestion.getLocation());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getCloudinary_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, globalAutoSuggestion.getCloudinary_id());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getDiscount(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, globalAutoSuggestion.getDiscount());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getPrice(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, globalAutoSuggestion.getPrice());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlight_post_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, globalAutoSuggestion.getHighlight_post_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlight_pre_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, globalAutoSuggestion.getHighlight_pre_string());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getHighlighted_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, globalAutoSuggestion.getHighlighted_text());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, globalAutoSuggestion.getText());
        }
        if (!Intrinsics.e(globalAutoSuggestion.getSub_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, globalAutoSuggestion.getSub_category());
        }
        if (Intrinsics.e(globalAutoSuggestion.getSuggestion_type(), SuggestionType.SUGGESTION_TYPE_INVALID.INSTANCE)) {
            return;
        }
        SuggestionType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, globalAutoSuggestion.getSuggestion_type());
    }
}
