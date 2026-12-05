package com.swiggy.gandalf.widgets.v2;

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

/* JADX INFO: loaded from: classes5.dex */
public final class m2 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002f. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        CPPopupWidget.BannerType bannerType;
        String str;
        String str2;
        PopUpWidget.CrossButtonPosition crossButtonPositionDecode = PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        CPPopupWidget.BannerType.BANNER_TYPE_INVALID banner_type_invalid = CPPopupWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE;
        CPPopupWidget.CardSize.CARD_SIZE_INVALID card_size_invalid = CPPopupWidget.CardSize.CARD_SIZE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        CPPopupWidget.CPPopupFrequencyCapping cPPopupFrequencyCappingDecode = null;
        CPPopupWidget.BLInfo bLInfoDecode = null;
        CPPopupWidget.CrossButtonInfo crossButtonInfoDecode = null;
        int iIntValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        float fFloatValue = 0.0f;
        String strDecode = "";
        String strDecode2 = strDecode;
        Layout.AutoScrollConfig autoScrollConfigDecode = null;
        CPPopupWidget.CardSize cardSizeDecode = card_size_invalid;
        CPPopupWidget.BannerType bannerTypeDecode = banner_type_invalid;
        while (true) {
            PopUpWidget.CrossButtonPosition crossButtonPosition = crossButtonPositionDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CPPopupWidget(strDecode, crossButtonPosition, autoScrollConfigDecode, arrayList, cPPopupFrequencyCappingDecode, strDecode2, iIntValue, bLInfoDecode, bannerTypeDecode, cardSizeDecode, zBooleanValue, zBooleanValue2, crossButtonInfoDecode, zBooleanValue3, fFloatValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 2:
                    bannerType = bannerTypeDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    try {
                        crossButtonPositionDecode = PopUpWidget.CrossButtonPosition.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        crossButtonPositionDecode = crossButtonPosition;
                    }
                    bannerTypeDecode = bannerType;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 3:
                    autoScrollConfigDecode = Layout.AutoScrollConfig.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 4:
                    bannerType = bannerTypeDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    arrayList.add(CPPopupWidget.MultiTypeCreative.ADAPTER.decode(protoReader));
                    crossButtonPositionDecode = crossButtonPosition;
                    bannerTypeDecode = bannerType;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
                case 5:
                    cPPopupFrequencyCappingDecode = CPPopupWidget.CPPopupFrequencyCapping.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 7:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 8:
                    bLInfoDecode = CPPopupWidget.BLInfo.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 9:
                    bannerType = bannerTypeDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    try {
                        bannerTypeDecode = CPPopupWidget.BannerType.ADAPTER.decode(protoReader);
                        strDecode = str;
                        strDecode2 = str2;
                        crossButtonPositionDecode = crossButtonPosition;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        crossButtonPositionDecode = crossButtonPosition;
                        bannerTypeDecode = bannerType;
                        strDecode = str;
                        strDecode2 = str2;
                    }
                    break;
                case 10:
                    try {
                        cardSizeDecode = CPPopupWidget.CardSize.ADAPTER.decode(protoReader);
                        crossButtonPositionDecode = crossButtonPosition;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        bannerType = bannerTypeDecode;
                        str = strDecode;
                        str2 = strDecode2;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        crossButtonPositionDecode = crossButtonPosition;
                        bannerTypeDecode = bannerType;
                        strDecode = str;
                        strDecode2 = str2;
                    }
                    break;
                case 11:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 12:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 13:
                    crossButtonInfoDecode = CPPopupWidget.CrossButtonInfo.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 14:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 15:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    bannerType = bannerTypeDecode;
                    str = strDecode;
                    str2 = strDecode2;
                    crossButtonPositionDecode = crossButtonPosition;
                    bannerTypeDecode = bannerType;
                    strDecode = str;
                    strDecode2 = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CPPopupWidget cPPopupWidget = (CPPopupWidget) obj;
        if (!Intrinsics.e(cPPopupWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, cPPopupWidget.getId());
        }
        if (!Intrinsics.e(cPPopupWidget.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            PopUpWidget.CrossButtonPosition.ADAPTER.encodeWithTag(protoWriter, 2, cPPopupWidget.getPosition());
        }
        if (cPPopupWidget.getScroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(protoWriter, 3, cPPopupWidget.getScroll_config());
        }
        CPPopupWidget.MultiTypeCreative.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, cPPopupWidget.getInfo());
        if (cPPopupWidget.getCp_popup_frequency_capping() != null) {
            CPPopupWidget.CPPopupFrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 5, cPPopupWidget.getCp_popup_frequency_capping());
        }
        if (!Intrinsics.e(cPPopupWidget.getBackground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, cPPopupWidget.getBackground_colour());
        }
        if (cPPopupWidget.getAuto_close_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(cPPopupWidget.getAuto_close_time()));
        }
        if (cPPopupWidget.getBl_info() != null) {
            CPPopupWidget.BLInfo.ADAPTER.encodeWithTag(protoWriter, 8, cPPopupWidget.getBl_info());
        }
        if (!Intrinsics.e(cPPopupWidget.getBanner_type(), CPPopupWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE)) {
            CPPopupWidget.BannerType.ADAPTER.encodeWithTag(protoWriter, 9, cPPopupWidget.getBanner_type());
        }
        if (!Intrinsics.e(cPPopupWidget.getCard_size(), CPPopupWidget.CardSize.CARD_SIZE_INVALID.INSTANCE)) {
            CPPopupWidget.CardSize.ADAPTER.encodeWithTag(protoWriter, 10, cPPopupWidget.getCard_size());
        }
        if (cPPopupWidget.getDisabled_business_line_check()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(cPPopupWidget.getDisabled_business_line_check()));
        }
        if (cPPopupWidget.getDisabled_frequency_capping()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, Boolean.valueOf(cPPopupWidget.getDisabled_frequency_capping()));
        }
        if (cPPopupWidget.getCross_button_info() != null) {
            CPPopupWidget.CrossButtonInfo.ADAPTER.encodeWithTag(protoWriter, 13, cPPopupWidget.getCross_button_info());
        }
        if (cPPopupWidget.getIs_sticky()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(cPPopupWidget.getIs_sticky()));
        }
        if (!Float.valueOf(cPPopupWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 15, Float.valueOf(cPPopupWidget.getAspect_ratio()));
        }
        protoWriter.writeBytes(cPPopupWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CPPopupWidget cPPopupWidget = (CPPopupWidget) obj;
        int iE = cPPopupWidget.unknownFields().e();
        if (!Intrinsics.e(cPPopupWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, cPPopupWidget.getId());
        }
        if (!Intrinsics.e(cPPopupWidget.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            iE += PopUpWidget.CrossButtonPosition.ADAPTER.encodedSizeWithTag(2, cPPopupWidget.getPosition());
        }
        if (cPPopupWidget.getScroll_config() != null) {
            iE += Layout.AutoScrollConfig.ADAPTER.encodedSizeWithTag(3, cPPopupWidget.getScroll_config());
        }
        int iEncodedSizeWithTag = CPPopupWidget.MultiTypeCreative.ADAPTER.asRepeated().encodedSizeWithTag(4, cPPopupWidget.getInfo()) + iE;
        if (cPPopupWidget.getCp_popup_frequency_capping() != null) {
            iEncodedSizeWithTag += CPPopupWidget.CPPopupFrequencyCapping.ADAPTER.encodedSizeWithTag(5, cPPopupWidget.getCp_popup_frequency_capping());
        }
        if (!Intrinsics.e(cPPopupWidget.getBackground_colour(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, cPPopupWidget.getBackground_colour());
        }
        if (cPPopupWidget.getAuto_close_time() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(cPPopupWidget.getAuto_close_time()));
        }
        if (cPPopupWidget.getBl_info() != null) {
            iEncodedSizeWithTag += CPPopupWidget.BLInfo.ADAPTER.encodedSizeWithTag(8, cPPopupWidget.getBl_info());
        }
        if (!Intrinsics.e(cPPopupWidget.getBanner_type(), CPPopupWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += CPPopupWidget.BannerType.ADAPTER.encodedSizeWithTag(9, cPPopupWidget.getBanner_type());
        }
        if (!Intrinsics.e(cPPopupWidget.getCard_size(), CPPopupWidget.CardSize.CARD_SIZE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += CPPopupWidget.CardSize.ADAPTER.encodedSizeWithTag(10, cPPopupWidget.getCard_size());
        }
        if (cPPopupWidget.getDisabled_business_line_check()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(cPPopupWidget.getDisabled_business_line_check()));
        }
        if (cPPopupWidget.getDisabled_frequency_capping()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(12, Boolean.valueOf(cPPopupWidget.getDisabled_frequency_capping()));
        }
        if (cPPopupWidget.getCross_button_info() != null) {
            iEncodedSizeWithTag += CPPopupWidget.CrossButtonInfo.ADAPTER.encodedSizeWithTag(13, cPPopupWidget.getCross_button_info());
        }
        if (cPPopupWidget.getIs_sticky()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(cPPopupWidget.getIs_sticky()));
        }
        return !Float.valueOf(cPPopupWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) ? ProtoAdapter.FLOAT.encodedSizeWithTag(15, Float.valueOf(cPPopupWidget.getAspect_ratio())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CPPopupWidget cPPopupWidget = (CPPopupWidget) obj;
        Layout.AutoScrollConfig scroll_config = cPPopupWidget.getScroll_config();
        Layout.AutoScrollConfig autoScrollConfigRedact = scroll_config != null ? Layout.AutoScrollConfig.ADAPTER.redact(scroll_config) : null;
        List listM256redactElements = Internal.m256redactElements(cPPopupWidget.getInfo(), CPPopupWidget.MultiTypeCreative.ADAPTER);
        CPPopupWidget.CPPopupFrequencyCapping cp_popup_frequency_capping = cPPopupWidget.getCp_popup_frequency_capping();
        CPPopupWidget.CPPopupFrequencyCapping cPPopupFrequencyCappingRedact = cp_popup_frequency_capping != null ? CPPopupWidget.CPPopupFrequencyCapping.ADAPTER.redact(cp_popup_frequency_capping) : null;
        CPPopupWidget.BLInfo bl_info = cPPopupWidget.getBl_info();
        CPPopupWidget.BLInfo bLInfoRedact = bl_info != null ? CPPopupWidget.BLInfo.ADAPTER.redact(bl_info) : null;
        CPPopupWidget.CrossButtonInfo cross_button_info = cPPopupWidget.getCross_button_info();
        return CPPopupWidget.a(cPPopupWidget, autoScrollConfigRedact, listM256redactElements, cPPopupFrequencyCappingRedact, bLInfoRedact, cross_button_info != null ? CPPopupWidget.CrossButtonInfo.ADAPTER.redact(cross_button_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CPPopupWidget cPPopupWidget = (CPPopupWidget) obj;
        reverseProtoWriter.writeBytes(cPPopupWidget.unknownFields());
        if (!Float.valueOf(cPPopupWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 15, Float.valueOf(cPPopupWidget.getAspect_ratio()));
        }
        if (cPPopupWidget.getIs_sticky()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(cPPopupWidget.getIs_sticky()));
        }
        if (cPPopupWidget.getCross_button_info() != null) {
            CPPopupWidget.CrossButtonInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 13, cPPopupWidget.getCross_button_info());
        }
        if (cPPopupWidget.getDisabled_frequency_capping()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 12, Boolean.valueOf(cPPopupWidget.getDisabled_frequency_capping()));
        }
        if (cPPopupWidget.getDisabled_business_line_check()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(cPPopupWidget.getDisabled_business_line_check()));
        }
        if (!Intrinsics.e(cPPopupWidget.getCard_size(), CPPopupWidget.CardSize.CARD_SIZE_INVALID.INSTANCE)) {
            CPPopupWidget.CardSize.ADAPTER.encodeWithTag(reverseProtoWriter, 10, cPPopupWidget.getCard_size());
        }
        if (!Intrinsics.e(cPPopupWidget.getBanner_type(), CPPopupWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE)) {
            CPPopupWidget.BannerType.ADAPTER.encodeWithTag(reverseProtoWriter, 9, cPPopupWidget.getBanner_type());
        }
        if (cPPopupWidget.getBl_info() != null) {
            CPPopupWidget.BLInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, cPPopupWidget.getBl_info());
        }
        if (cPPopupWidget.getAuto_close_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(cPPopupWidget.getAuto_close_time()));
        }
        if (!Intrinsics.e(cPPopupWidget.getBackground_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, cPPopupWidget.getBackground_colour());
        }
        if (cPPopupWidget.getCp_popup_frequency_capping() != null) {
            CPPopupWidget.CPPopupFrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 5, cPPopupWidget.getCp_popup_frequency_capping());
        }
        CPPopupWidget.MultiTypeCreative.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, cPPopupWidget.getInfo());
        if (cPPopupWidget.getScroll_config() != null) {
            Layout.AutoScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 3, cPPopupWidget.getScroll_config());
        }
        if (!Intrinsics.e(cPPopupWidget.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            PopUpWidget.CrossButtonPosition.ADAPTER.encodeWithTag(reverseProtoWriter, 2, cPPopupWidget.getPosition());
        }
        if (Intrinsics.e(cPPopupWidget.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, cPPopupWidget.getId());
    }
}
