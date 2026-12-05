package com.swiggy.gandalf.widgets.v2;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class co extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0065. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        FontName fontName;
        FontName fontName2;
        FontName fontName3;
        FontName fontNameDecode;
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ThemeType.THEME_TYPE_INVALID theme_type_invalid = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        FontName fontName4 = font_name_invalid;
        FontName fontNameDecode2 = fontName4;
        FontName fontNameDecode3 = fontNameDecode2;
        FontName fontNameDecode4 = fontNameDecode3;
        ThemeType themeTypeDecode = theme_type_invalid;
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
        String strDecode27 = strDecode26;
        boolean zBooleanValue = false;
        Analytics analyticsDecode = null;
        Tab.MediaDetails mediaDetailsDecode = null;
        Tab.MediaDetails mediaDetailsDecode2 = null;
        Tab.Badge badgeDecode = null;
        Container.ContainerSize containerSizeDecode = null;
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        FontName fontNameDecode5 = fontNameDecode4;
        FontName fontNameDecode6 = fontNameDecode5;
        FontName fontNameDecode7 = fontNameDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Tab(strDecode, strDecode2, strDecode3, zBooleanValue, strDecode4, analyticsDecode, strDecode5, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, strDecode11, strDecode12, strDecode13, strDecode14, strDecode15, strDecode16, strDecode17, strDecode18, strDecode19, mediaDetailsDecode, mediaDetailsDecode2, fontName4, fontNameDecode5, fontNameDecode6, fontNameDecode7, strDecode20, strDecode21, strDecode22, fontNameDecode2, fontNameDecode3, fontNameDecode4, strDecode23, arrayList, strDecode24, strDecode25, themeTypeDecode, strDecode26, badgeDecode, containerSizeDecode, strDecode27, autoScrollConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName4;
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 8:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 9:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 10:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 11:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 12:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 13:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 14:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 15:
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 16:
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 17:
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 18:
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 20:
                    strDecode18 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 21:
                    strDecode19 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 22:
                    mediaDetailsDecode = Tab.MediaDetails.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 23:
                    mediaDetailsDecode2 = Tab.MediaDetails.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 24:
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fontNameDecode = fontName4;
                    }
                    fontNameDecode5 = fontName;
                    fontNameDecode6 = fontName2;
                    fontNameDecode7 = fontName3;
                    break;
                case 25:
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    try {
                        fontNameDecode5 = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                        fontNameDecode = fontName4;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        fontNameDecode = fontName4;
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                    }
                    break;
                case 26:
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    try {
                        fontNameDecode6 = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode5 = fontName;
                        fontNameDecode7 = fontName3;
                        fontNameDecode = fontName4;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        fontNameDecode = fontName4;
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                    }
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    try {
                        fontNameDecode7 = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode = fontName4;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                        fontNameDecode = fontName4;
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                    }
                    break;
                case 28:
                    strDecode20 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 29:
                    strDecode21 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 30:
                    strDecode22 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 31:
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    try {
                        fontNameDecode2 = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                        fontNameDecode = fontName4;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e6) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e6.value));
                        fontNameDecode = fontName4;
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                    }
                    break;
                case 32:
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    try {
                        fontNameDecode3 = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                        fontNameDecode = fontName4;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e7) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e7.value));
                        fontNameDecode = fontName4;
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                    }
                    break;
                case 33:
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    try {
                        fontNameDecode4 = FontName.ADAPTER.decode(protoReader);
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                        fontNameDecode = fontName4;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e8) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e8.value));
                        fontNameDecode = fontName4;
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                    }
                    break;
                case 34:
                    strDecode23 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    fontNameDecode = fontName4;
                    fontNameDecode5 = fontName;
                    fontNameDecode6 = fontName2;
                    fontNameDecode7 = fontName3;
                    break;
                case 36:
                    strDecode24 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 37:
                    strDecode25 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 38:
                    try {
                        themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
                        fontNameDecode = fontName4;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e9) {
                        fontName = fontNameDecode5;
                        fontName2 = fontNameDecode6;
                        fontName3 = fontNameDecode7;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e9.value));
                        fontNameDecode = fontName4;
                        fontNameDecode5 = fontName;
                        fontNameDecode6 = fontName2;
                        fontNameDecode7 = fontName3;
                    }
                    break;
                case 39:
                    strDecode26 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 40:
                    badgeDecode = Tab.Badge.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    containerSizeDecode = Container.ContainerSize.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 42:
                    strDecode27 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                case 43:
                    autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName4;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontName = fontNameDecode5;
                    fontName2 = fontNameDecode6;
                    fontName3 = fontNameDecode7;
                    fontNameDecode = fontName4;
                    fontNameDecode5 = fontName;
                    fontNameDecode6 = fontName2;
                    fontNameDecode7 = fontName3;
                    break;
            }
            fontName4 = fontNameDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Tab tab = (Tab) obj;
        if (!Intrinsics.e(tab.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, tab.getId());
        }
        if (!Intrinsics.e(tab.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tab.getTitle());
        }
        if (!Intrinsics.e(tab.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, tab.getImage_id());
        }
        if (tab.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(tab.getSelected()));
        }
        if (!Intrinsics.e(tab.getIdentifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, tab.getIdentifier());
        }
        if (tab.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, tab.getAnalytics());
        }
        if (!Intrinsics.e(tab.getSelected_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, tab.getSelected_image());
        }
        if (!Intrinsics.e(tab.getUnselected_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, tab.getUnselected_image());
        }
        if (!Intrinsics.e(tab.getTag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, tab.getTag());
        }
        if (!Intrinsics.e(tab.getSelected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, tab.getSelected_bg_color());
        }
        if (!Intrinsics.e(tab.getUnselected_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, tab.getUnselected_bg_color());
        }
        if (!Intrinsics.e(tab.getSelected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, tab.getSelected_text_color());
        }
        if (!Intrinsics.e(tab.getUnselected_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, tab.getUnselected_text_color());
        }
        if (!Intrinsics.e(tab.getSelected_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, tab.getSelected_border_color());
        }
        if (!Intrinsics.e(tab.getUnselected_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 15, tab.getUnselected_border_color());
        }
        if (!Intrinsics.e(tab.getCta(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, tab.getCta());
        }
        if (!Intrinsics.e(tab.getSelected_title_font(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, tab.getSelected_title_font());
        }
        if (!Intrinsics.e(tab.getUnselected_title_font(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 18, tab.getUnselected_title_font());
        }
        if (!Intrinsics.e(tab.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 19, tab.getSub_title());
        }
        if (!Intrinsics.e(tab.getSelected_sub_title_font(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, tab.getSelected_sub_title_font());
        }
        if (!Intrinsics.e(tab.getUnselected_sub_title_font(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, tab.getUnselected_sub_title_font());
        }
        if (tab.getSelected_media_details() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(protoWriter, 22, tab.getSelected_media_details());
        }
        if (tab.getUnselected_media_details() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(protoWriter, 23, tab.getUnselected_media_details());
        }
        FontName select_title_font = tab.getSelect_title_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(select_title_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 24, tab.getSelect_title_font());
        }
        if (!Intrinsics.e(tab.getUnselect_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 25, tab.getUnselect_title_font());
        }
        if (!Intrinsics.e(tab.getSelect_sub_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 26, tab.getSelect_sub_title_font());
        }
        if (!Intrinsics.e(tab.getUnselect_sub_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 27, tab.getUnselect_sub_title_font());
        }
        if (!Intrinsics.e(tab.getDisabled_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 28, tab.getDisabled_image());
        }
        if (!Intrinsics.e(tab.getDisabled_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 29, tab.getDisabled_text_color());
        }
        if (!Intrinsics.e(tab.getDisabled_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 30, tab.getDisabled_border_color());
        }
        if (!Intrinsics.e(tab.getDisabled_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 31, tab.getDisabled_title_font());
        }
        if (!Intrinsics.e(tab.getDisabled_sub_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 32, tab.getDisabled_sub_title_font());
        }
        if (!Intrinsics.e(tab.getSingle_tab_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 33, tab.getSingle_tab_title_font());
        }
        if (!Intrinsics.e(tab.getSingle_tab_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 34, tab.getSingle_tab_bg_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 35, tab.getColor_gradient());
        if (!Intrinsics.e(tab.getSlider_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 36, tab.getSlider_color());
        }
        if (!Intrinsics.e(tab.getMasthead_background(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 37, tab.getMasthead_background());
        }
        if (!Intrinsics.e(tab.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 38, tab.getTheme_type());
        }
        if (!Intrinsics.e(tab.getParent_bg_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 39, tab.getParent_bg_color());
        }
        if (tab.getBadge() != null) {
            Tab.Badge.ADAPTER.encodeWithTag(protoWriter, 40, tab.getBadge());
        }
        if (tab.getImage_size() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(protoWriter, 41, tab.getImage_size());
        }
        if (!Intrinsics.e(tab.getTab_meta_info(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 42, tab.getTab_meta_info());
        }
        if (tab.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 43, tab.getAuto_scroll_config());
        }
        protoWriter.writeBytes(tab.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Tab tab = (Tab) obj;
        int iE = tab.unknownFields().e();
        if (!Intrinsics.e(tab.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, tab.getId());
        }
        if (!Intrinsics.e(tab.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, tab.getTitle());
        }
        if (!Intrinsics.e(tab.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, tab.getImage_id());
        }
        if (tab.getSelected()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(tab.getSelected()));
        }
        if (!Intrinsics.e(tab.getIdentifier(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, tab.getIdentifier());
        }
        if (tab.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(6, tab.getAnalytics());
        }
        if (!Intrinsics.e(tab.getSelected_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, tab.getSelected_image());
        }
        if (!Intrinsics.e(tab.getUnselected_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, tab.getUnselected_image());
        }
        if (!Intrinsics.e(tab.getTag(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, tab.getTag());
        }
        if (!Intrinsics.e(tab.getSelected_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, tab.getSelected_bg_color());
        }
        if (!Intrinsics.e(tab.getUnselected_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, tab.getUnselected_bg_color());
        }
        if (!Intrinsics.e(tab.getSelected_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, tab.getSelected_text_color());
        }
        if (!Intrinsics.e(tab.getUnselected_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, tab.getUnselected_text_color());
        }
        if (!Intrinsics.e(tab.getSelected_border_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, tab.getSelected_border_color());
        }
        if (!Intrinsics.e(tab.getUnselected_border_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(15, tab.getUnselected_border_color());
        }
        if (!Intrinsics.e(tab.getCta(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(16, tab.getCta());
        }
        if (!Intrinsics.e(tab.getSelected_title_font(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(17, tab.getSelected_title_font());
        }
        if (!Intrinsics.e(tab.getUnselected_title_font(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(18, tab.getUnselected_title_font());
        }
        if (!Intrinsics.e(tab.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(19, tab.getSub_title());
        }
        if (!Intrinsics.e(tab.getSelected_sub_title_font(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(20, tab.getSelected_sub_title_font());
        }
        if (!Intrinsics.e(tab.getUnselected_sub_title_font(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(21, tab.getUnselected_sub_title_font());
        }
        if (tab.getSelected_media_details() != null) {
            iE += Tab.MediaDetails.ADAPTER.encodedSizeWithTag(22, tab.getSelected_media_details());
        }
        if (tab.getUnselected_media_details() != null) {
            iE += Tab.MediaDetails.ADAPTER.encodedSizeWithTag(23, tab.getUnselected_media_details());
        }
        FontName select_title_font = tab.getSelect_title_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(select_title_font, font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(24, tab.getSelect_title_font());
        }
        if (!Intrinsics.e(tab.getUnselect_title_font(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(25, tab.getUnselect_title_font());
        }
        if (!Intrinsics.e(tab.getSelect_sub_title_font(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(26, tab.getSelect_sub_title_font());
        }
        if (!Intrinsics.e(tab.getUnselect_sub_title_font(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(27, tab.getUnselect_sub_title_font());
        }
        if (!Intrinsics.e(tab.getDisabled_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(28, tab.getDisabled_image());
        }
        if (!Intrinsics.e(tab.getDisabled_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(29, tab.getDisabled_text_color());
        }
        if (!Intrinsics.e(tab.getDisabled_border_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(30, tab.getDisabled_border_color());
        }
        if (!Intrinsics.e(tab.getDisabled_title_font(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(31, tab.getDisabled_title_font());
        }
        if (!Intrinsics.e(tab.getDisabled_sub_title_font(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(32, tab.getDisabled_sub_title_font());
        }
        if (!Intrinsics.e(tab.getSingle_tab_title_font(), font_name_invalid)) {
            iE += FontName.ADAPTER.encodedSizeWithTag(33, tab.getSingle_tab_title_font());
        }
        if (!Intrinsics.e(tab.getSingle_tab_bg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(34, tab.getSingle_tab_bg_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(35, tab.getColor_gradient()) + iE;
        if (!Intrinsics.e(tab.getSlider_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(36, tab.getSlider_color());
        }
        if (!Intrinsics.e(tab.getMasthead_background(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(37, tab.getMasthead_background());
        }
        if (!Intrinsics.e(tab.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ThemeType.ADAPTER.encodedSizeWithTag(38, tab.getTheme_type());
        }
        if (!Intrinsics.e(tab.getParent_bg_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(39, tab.getParent_bg_color());
        }
        if (tab.getBadge() != null) {
            iEncodedSizeWithTag += Tab.Badge.ADAPTER.encodedSizeWithTag(40, tab.getBadge());
        }
        if (tab.getImage_size() != null) {
            iEncodedSizeWithTag += Container.ContainerSize.ADAPTER.encodedSizeWithTag(41, tab.getImage_size());
        }
        if (!Intrinsics.e(tab.getTab_meta_info(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(42, tab.getTab_meta_info());
        }
        return tab.getAuto_scroll_config() != null ? Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(43, tab.getAuto_scroll_config()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Tab tab = (Tab) obj;
        Analytics analytics = tab.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Tab.MediaDetails selected_media_details = tab.getSelected_media_details();
        Tab.MediaDetails mediaDetailsRedact = selected_media_details != null ? Tab.MediaDetails.ADAPTER.redact(selected_media_details) : null;
        Tab.MediaDetails unselected_media_details = tab.getUnselected_media_details();
        Tab.MediaDetails mediaDetailsRedact2 = unselected_media_details != null ? Tab.MediaDetails.ADAPTER.redact(unselected_media_details) : null;
        Tab.Badge badge = tab.getBadge();
        Tab.Badge badgeRedact = badge != null ? Tab.Badge.ADAPTER.redact(badge) : null;
        Container.ContainerSize image_size = tab.getImage_size();
        Container.ContainerSize containerSizeRedact = image_size != null ? Container.ContainerSize.ADAPTER.redact(image_size) : null;
        Layout.AutoScrollConfig auto_scroll_config = tab.getAuto_scroll_config();
        return Tab.a(tab, analyticsRedact, mediaDetailsRedact, mediaDetailsRedact2, badgeRedact, containerSizeRedact, auto_scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(auto_scroll_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Tab tab = (Tab) obj;
        reverseProtoWriter.writeBytes(tab.unknownFields());
        if (tab.getAuto_scroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 43, tab.getAuto_scroll_config());
        }
        if (!Intrinsics.e(tab.getTab_meta_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 42, tab.getTab_meta_info());
        }
        if (tab.getImage_size() != null) {
            Container.ContainerSize.ADAPTER.encodeWithTag(reverseProtoWriter, 41, tab.getImage_size());
        }
        if (tab.getBadge() != null) {
            Tab.Badge.ADAPTER.encodeWithTag(reverseProtoWriter, 40, tab.getBadge());
        }
        if (!Intrinsics.e(tab.getParent_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 39, tab.getParent_bg_color());
        }
        if (!Intrinsics.e(tab.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 38, tab.getTheme_type());
        }
        if (!Intrinsics.e(tab.getMasthead_background(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 37, tab.getMasthead_background());
        }
        if (!Intrinsics.e(tab.getSlider_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 36, tab.getSlider_color());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 35, tab.getColor_gradient());
        if (!Intrinsics.e(tab.getSingle_tab_bg_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 34, tab.getSingle_tab_bg_color());
        }
        FontName single_tab_title_font = tab.getSingle_tab_title_font();
        FontName.FONT_NAME_INVALID font_name_invalid = FontName.FONT_NAME_INVALID.INSTANCE;
        if (!Intrinsics.e(single_tab_title_font, font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 33, tab.getSingle_tab_title_font());
        }
        if (!Intrinsics.e(tab.getDisabled_sub_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 32, tab.getDisabled_sub_title_font());
        }
        if (!Intrinsics.e(tab.getDisabled_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 31, tab.getDisabled_title_font());
        }
        if (!Intrinsics.e(tab.getDisabled_border_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 30, tab.getDisabled_border_color());
        }
        if (!Intrinsics.e(tab.getDisabled_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 29, tab.getDisabled_text_color());
        }
        if (!Intrinsics.e(tab.getDisabled_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 28, tab.getDisabled_image());
        }
        if (!Intrinsics.e(tab.getUnselect_sub_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 27, tab.getUnselect_sub_title_font());
        }
        if (!Intrinsics.e(tab.getSelect_sub_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 26, tab.getSelect_sub_title_font());
        }
        if (!Intrinsics.e(tab.getUnselect_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 25, tab.getUnselect_title_font());
        }
        if (!Intrinsics.e(tab.getSelect_title_font(), font_name_invalid)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 24, tab.getSelect_title_font());
        }
        if (tab.getUnselected_media_details() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 23, tab.getUnselected_media_details());
        }
        if (tab.getSelected_media_details() != null) {
            Tab.MediaDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 22, tab.getSelected_media_details());
        }
        if (!Intrinsics.e(tab.getUnselected_sub_title_font(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 21, tab.getUnselected_sub_title_font());
        }
        if (!Intrinsics.e(tab.getSelected_sub_title_font(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 20, tab.getSelected_sub_title_font());
        }
        if (!Intrinsics.e(tab.getSub_title(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 19, tab.getSub_title());
        }
        if (!Intrinsics.e(tab.getUnselected_title_font(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 18, tab.getUnselected_title_font());
        }
        if (!Intrinsics.e(tab.getSelected_title_font(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 17, tab.getSelected_title_font());
        }
        if (!Intrinsics.e(tab.getCta(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 16, tab.getCta());
        }
        if (!Intrinsics.e(tab.getUnselected_border_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 15, tab.getUnselected_border_color());
        }
        if (!Intrinsics.e(tab.getSelected_border_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 14, tab.getSelected_border_color());
        }
        if (!Intrinsics.e(tab.getUnselected_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 13, tab.getUnselected_text_color());
        }
        if (!Intrinsics.e(tab.getSelected_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 12, tab.getSelected_text_color());
        }
        if (!Intrinsics.e(tab.getUnselected_bg_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, tab.getUnselected_bg_color());
        }
        if (!Intrinsics.e(tab.getSelected_bg_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, tab.getSelected_bg_color());
        }
        if (!Intrinsics.e(tab.getTag(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, tab.getTag());
        }
        if (!Intrinsics.e(tab.getUnselected_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, tab.getUnselected_image());
        }
        if (!Intrinsics.e(tab.getSelected_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, tab.getSelected_image());
        }
        if (tab.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, tab.getAnalytics());
        }
        if (!Intrinsics.e(tab.getIdentifier(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, tab.getIdentifier());
        }
        if (tab.getSelected()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(tab.getSelected()));
        }
        if (!Intrinsics.e(tab.getImage_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, tab.getImage_id());
        }
        if (!Intrinsics.e(tab.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, tab.getTitle());
        }
        if (Intrinsics.e(tab.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, tab.getId());
    }
}
