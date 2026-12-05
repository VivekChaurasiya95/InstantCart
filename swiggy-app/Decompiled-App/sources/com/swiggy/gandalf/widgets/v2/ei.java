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
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class ei extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0046. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        PopUpWidget.CardType cardType;
        PopUpWidget.PopupSource popupSource;
        boolean z;
        PopUpWidget.CrossButtonPosition crossButtonPositionDecode = PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE;
        PopUpWidget.CardType.CARD_TYPE_INVALID card_type_invalid = PopUpWidget.CardType.CARD_TYPE_INVALID.INSTANCE;
        PopUpWidget.BannerType.BANNER_TYPE_INVALID banner_type_invalid = PopUpWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        PopUpWidget.PopupSource.POPUP_SOURCE_INVALID popup_source_invalid = PopUpWidget.PopupSource.POPUP_SOURCE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        int iIntValue2 = 0;
        boolean zBooleanValue3 = false;
        float fFloatValue = 0.0f;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        Cta ctaDecode = null;
        FrequencyCapping frequencyCappingDecode = null;
        PopUpOnboardingLotteStyle popUpOnboardingLotteStyleDecode = null;
        PeriodicFrequencyCappingConfig periodicFrequencyCappingConfigDecode = null;
        PopupBackground popupBackgroundDecode = null;
        PopUpWidget.PopupSource popupSourceDecode = popup_source_invalid;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        int iIntValue3 = 0;
        PopUpWidget.BannerType bannerTypeDecode = banner_type_invalid;
        PopUpWidget.CardType cardTypeDecode = card_type_invalid;
        while (true) {
            PopUpWidget.CrossButtonPosition crossButtonPosition = crossButtonPositionDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PopUpWidget(zBooleanValue4, zBooleanValue5, crossButtonPosition, cardTypeDecode, bannerTypeDecode, iIntValue3, fFloatValue, strDecode, iIntValue, ctaDecode, zBooleanValue, strDecode2, strDecode3, zBooleanValue2, iIntValue2, arrayList, frequencyCappingDecode, zBooleanValue3, popUpOnboardingLotteStyleDecode, periodicFrequencyCappingConfigDecode, arrayList2, popupSourceDecode, popupBackgroundDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 2:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 3:
                    cardType = cardTypeDecode;
                    popupSource = popupSourceDecode;
                    z = zBooleanValue4;
                    try {
                        crossButtonPositionDecode = PopUpWidget.CrossButtonPosition.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        crossButtonPositionDecode = crossButtonPosition;
                    }
                    cardTypeDecode = cardType;
                    zBooleanValue4 = z;
                    popupSourceDecode = popupSource;
                    break;
                case 4:
                    cardType = cardTypeDecode;
                    popupSource = popupSourceDecode;
                    z = zBooleanValue4;
                    try {
                        cardTypeDecode = PopUpWidget.CardType.ADAPTER.decode(protoReader);
                        zBooleanValue4 = z;
                        popupSourceDecode = popupSource;
                        crossButtonPositionDecode = crossButtonPosition;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        crossButtonPositionDecode = crossButtonPosition;
                        cardTypeDecode = cardType;
                        zBooleanValue4 = z;
                        popupSourceDecode = popupSource;
                    }
                    break;
                case 5:
                    cardType = cardTypeDecode;
                    popupSource = popupSourceDecode;
                    z = zBooleanValue4;
                    try {
                        bannerTypeDecode = PopUpWidget.BannerType.ADAPTER.decode(protoReader);
                        cardTypeDecode = cardType;
                        zBooleanValue4 = z;
                        popupSourceDecode = popupSource;
                        crossButtonPositionDecode = crossButtonPosition;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        crossButtonPositionDecode = crossButtonPosition;
                        cardTypeDecode = cardType;
                        zBooleanValue4 = z;
                        popupSourceDecode = popupSource;
                    }
                    break;
                case 6:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 7:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 8:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 9:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 10:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 11:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 12:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 14:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 15:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 16:
                    cardType = cardTypeDecode;
                    popupSource = popupSourceDecode;
                    z = zBooleanValue4;
                    arrayList.add(DynamicInfo.ADAPTER.decode(protoReader));
                    crossButtonPositionDecode = crossButtonPosition;
                    cardTypeDecode = cardType;
                    zBooleanValue4 = z;
                    popupSourceDecode = popupSource;
                    break;
                case 17:
                    frequencyCappingDecode = FrequencyCapping.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 18:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    popUpOnboardingLotteStyleDecode = PopUpOnboardingLotteStyle.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 20:
                    periodicFrequencyCappingConfigDecode = PeriodicFrequencyCappingConfig.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                case 21:
                    cardType = cardTypeDecode;
                    popupSource = popupSourceDecode;
                    z = zBooleanValue4;
                    arrayList2.add(DynamicInfoV2.ADAPTER.decode(protoReader));
                    crossButtonPositionDecode = crossButtonPosition;
                    cardTypeDecode = cardType;
                    zBooleanValue4 = z;
                    popupSourceDecode = popupSource;
                    break;
                case 22:
                    try {
                        popupSourceDecode = PopUpWidget.PopupSource.ADAPTER.decode(protoReader);
                        crossButtonPositionDecode = crossButtonPosition;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        cardType = cardTypeDecode;
                        popupSource = popupSourceDecode;
                        z = zBooleanValue4;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                        crossButtonPositionDecode = crossButtonPosition;
                        cardTypeDecode = cardType;
                        zBooleanValue4 = z;
                        popupSourceDecode = popupSource;
                    }
                    break;
                case 23:
                    popupBackgroundDecode = PopupBackground.ADAPTER.decode(protoReader);
                    crossButtonPositionDecode = crossButtonPosition;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    cardType = cardTypeDecode;
                    popupSource = popupSourceDecode;
                    z = zBooleanValue4;
                    crossButtonPositionDecode = crossButtonPosition;
                    cardTypeDecode = cardType;
                    zBooleanValue4 = z;
                    popupSourceDecode = popupSource;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PopUpWidget popUpWidget = (PopUpWidget) obj;
        if (popUpWidget.getBackground_transparency()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(popUpWidget.getBackground_transparency()));
        }
        if (popUpWidget.getAutodismiss()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(popUpWidget.getAutodismiss()));
        }
        if (!Intrinsics.e(popUpWidget.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            PopUpWidget.CrossButtonPosition.ADAPTER.encodeWithTag(protoWriter, 3, popUpWidget.getPosition());
        }
        if (!Intrinsics.e(popUpWidget.getCard_type(), PopUpWidget.CardType.CARD_TYPE_INVALID.INSTANCE)) {
            PopUpWidget.CardType.ADAPTER.encodeWithTag(protoWriter, 4, popUpWidget.getCard_type());
        }
        if (!Intrinsics.e(popUpWidget.getBanner_type(), PopUpWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE)) {
            PopUpWidget.BannerType.ADAPTER.encodeWithTag(protoWriter, 5, popUpWidget.getBanner_type());
        }
        if (popUpWidget.getHorizontal_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(popUpWidget.getHorizontal_margin()));
        }
        if (!Float.valueOf(popUpWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 7, Float.valueOf(popUpWidget.getAspect_ratio()));
        }
        if (!Intrinsics.e(popUpWidget.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, popUpWidget.getUrl());
        }
        if (popUpWidget.getMax_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 9, Integer.valueOf(popUpWidget.getMax_count()));
        }
        if (popUpWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 10, popUpWidget.getCta());
        }
        if (popUpWidget.getDismissible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 11, Boolean.valueOf(popUpWidget.getDismissible()));
        }
        if (!Intrinsics.e(popUpWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, popUpWidget.getEntity_id());
        }
        if (!Intrinsics.e(popUpWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, popUpWidget.getEntity_type());
        }
        if (popUpWidget.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(popUpWidget.getIs_frequency_capping_enabled()));
        }
        if (popUpWidget.getAuto_close_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 15, Integer.valueOf(popUpWidget.getAuto_close_time()));
        }
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 16, popUpWidget.getDynamic_info());
        if (popUpWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(protoWriter, 17, popUpWidget.getFrequency_capping());
        }
        if (popUpWidget.getWidget_background_transparency()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 18, Boolean.valueOf(popUpWidget.getWidget_background_transparency()));
        }
        if (popUpWidget.getLotte_style() != null) {
            PopUpOnboardingLotteStyle.ADAPTER.encodeWithTag(protoWriter, 19, popUpWidget.getLotte_style());
        }
        if (popUpWidget.getPeriodic_frequency_capping_config() != null) {
            PeriodicFrequencyCappingConfig.ADAPTER.encodeWithTag(protoWriter, 20, popUpWidget.getPeriodic_frequency_capping_config());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 21, popUpWidget.getDynamic_info_v2());
        if (!Intrinsics.e(popUpWidget.getSource(), PopUpWidget.PopupSource.POPUP_SOURCE_INVALID.INSTANCE)) {
            PopUpWidget.PopupSource.ADAPTER.encodeWithTag(protoWriter, 22, popUpWidget.getSource());
        }
        if (popUpWidget.getBackground() != null) {
            PopupBackground.ADAPTER.encodeWithTag(protoWriter, 23, popUpWidget.getBackground());
        }
        protoWriter.writeBytes(popUpWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PopUpWidget popUpWidget = (PopUpWidget) obj;
        int iE = popUpWidget.unknownFields().e();
        if (popUpWidget.getBackground_transparency()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(popUpWidget.getBackground_transparency()));
        }
        if (popUpWidget.getAutodismiss()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(popUpWidget.getAutodismiss()));
        }
        if (!Intrinsics.e(popUpWidget.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            iE += PopUpWidget.CrossButtonPosition.ADAPTER.encodedSizeWithTag(3, popUpWidget.getPosition());
        }
        if (!Intrinsics.e(popUpWidget.getCard_type(), PopUpWidget.CardType.CARD_TYPE_INVALID.INSTANCE)) {
            iE += PopUpWidget.CardType.ADAPTER.encodedSizeWithTag(4, popUpWidget.getCard_type());
        }
        if (!Intrinsics.e(popUpWidget.getBanner_type(), PopUpWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE)) {
            iE += PopUpWidget.BannerType.ADAPTER.encodedSizeWithTag(5, popUpWidget.getBanner_type());
        }
        if (popUpWidget.getHorizontal_margin() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(popUpWidget.getHorizontal_margin()));
        }
        if (!Float.valueOf(popUpWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(7, Float.valueOf(popUpWidget.getAspect_ratio()));
        }
        if (!Intrinsics.e(popUpWidget.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, popUpWidget.getUrl());
        }
        if (popUpWidget.getMax_count() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(9, Integer.valueOf(popUpWidget.getMax_count()));
        }
        if (popUpWidget.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(10, popUpWidget.getCta());
        }
        if (popUpWidget.getDismissible()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(11, Boolean.valueOf(popUpWidget.getDismissible()));
        }
        if (!Intrinsics.e(popUpWidget.getEntity_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, popUpWidget.getEntity_id());
        }
        if (!Intrinsics.e(popUpWidget.getEntity_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, popUpWidget.getEntity_type());
        }
        if (popUpWidget.getIs_frequency_capping_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(popUpWidget.getIs_frequency_capping_enabled()));
        }
        if (popUpWidget.getAuto_close_time() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(15, Integer.valueOf(popUpWidget.getAuto_close_time()));
        }
        int iEncodedSizeWithTag = DynamicInfo.ADAPTER.asRepeated().encodedSizeWithTag(16, popUpWidget.getDynamic_info()) + iE;
        if (popUpWidget.getFrequency_capping() != null) {
            iEncodedSizeWithTag += FrequencyCapping.ADAPTER.encodedSizeWithTag(17, popUpWidget.getFrequency_capping());
        }
        if (popUpWidget.getWidget_background_transparency()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(18, Boolean.valueOf(popUpWidget.getWidget_background_transparency()));
        }
        if (popUpWidget.getLotte_style() != null) {
            iEncodedSizeWithTag += PopUpOnboardingLotteStyle.ADAPTER.encodedSizeWithTag(19, popUpWidget.getLotte_style());
        }
        if (popUpWidget.getPeriodic_frequency_capping_config() != null) {
            iEncodedSizeWithTag += PeriodicFrequencyCappingConfig.ADAPTER.encodedSizeWithTag(20, popUpWidget.getPeriodic_frequency_capping_config());
        }
        int iEncodedSizeWithTag2 = DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(21, popUpWidget.getDynamic_info_v2()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(popUpWidget.getSource(), PopUpWidget.PopupSource.POPUP_SOURCE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += PopUpWidget.PopupSource.ADAPTER.encodedSizeWithTag(22, popUpWidget.getSource());
        }
        return popUpWidget.getBackground() != null ? PopupBackground.ADAPTER.encodedSizeWithTag(23, popUpWidget.getBackground()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PopUpWidget popUpWidget = (PopUpWidget) obj;
        Cta cta = popUpWidget.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        List listM256redactElements = Internal.m256redactElements(popUpWidget.getDynamic_info(), DynamicInfo.ADAPTER);
        FrequencyCapping frequency_capping = popUpWidget.getFrequency_capping();
        FrequencyCapping frequencyCappingRedact = frequency_capping != null ? FrequencyCapping.ADAPTER.redact(frequency_capping) : null;
        PopUpOnboardingLotteStyle lotte_style = popUpWidget.getLotte_style();
        PopUpOnboardingLotteStyle popUpOnboardingLotteStyleRedact = lotte_style != null ? PopUpOnboardingLotteStyle.ADAPTER.redact(lotte_style) : null;
        PeriodicFrequencyCappingConfig periodic_frequency_capping_config = popUpWidget.getPeriodic_frequency_capping_config();
        PeriodicFrequencyCappingConfig periodicFrequencyCappingConfigRedact = periodic_frequency_capping_config != null ? PeriodicFrequencyCappingConfig.ADAPTER.redact(periodic_frequency_capping_config) : null;
        List listM256redactElements2 = Internal.m256redactElements(popUpWidget.getDynamic_info_v2(), DynamicInfoV2.ADAPTER);
        PopupBackground background = popUpWidget.getBackground();
        return PopUpWidget.a(popUpWidget, ctaRedact, listM256redactElements, frequencyCappingRedact, popUpOnboardingLotteStyleRedact, periodicFrequencyCappingConfigRedact, listM256redactElements2, background != null ? PopupBackground.ADAPTER.redact(background) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PopUpWidget popUpWidget = (PopUpWidget) obj;
        reverseProtoWriter.writeBytes(popUpWidget.unknownFields());
        if (popUpWidget.getBackground() != null) {
            PopupBackground.ADAPTER.encodeWithTag(reverseProtoWriter, 23, popUpWidget.getBackground());
        }
        if (!Intrinsics.e(popUpWidget.getSource(), PopUpWidget.PopupSource.POPUP_SOURCE_INVALID.INSTANCE)) {
            PopUpWidget.PopupSource.ADAPTER.encodeWithTag(reverseProtoWriter, 22, popUpWidget.getSource());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 21, popUpWidget.getDynamic_info_v2());
        if (popUpWidget.getPeriodic_frequency_capping_config() != null) {
            PeriodicFrequencyCappingConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 20, popUpWidget.getPeriodic_frequency_capping_config());
        }
        if (popUpWidget.getLotte_style() != null) {
            PopUpOnboardingLotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 19, popUpWidget.getLotte_style());
        }
        if (popUpWidget.getWidget_background_transparency()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 18, Boolean.valueOf(popUpWidget.getWidget_background_transparency()));
        }
        if (popUpWidget.getFrequency_capping() != null) {
            FrequencyCapping.ADAPTER.encodeWithTag(reverseProtoWriter, 17, popUpWidget.getFrequency_capping());
        }
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 16, popUpWidget.getDynamic_info());
        if (popUpWidget.getAuto_close_time() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 15, Integer.valueOf(popUpWidget.getAuto_close_time()));
        }
        if (popUpWidget.getIs_frequency_capping_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(popUpWidget.getIs_frequency_capping_enabled()));
        }
        if (!Intrinsics.e(popUpWidget.getEntity_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, popUpWidget.getEntity_type());
        }
        if (!Intrinsics.e(popUpWidget.getEntity_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, popUpWidget.getEntity_id());
        }
        if (popUpWidget.getDismissible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 11, Boolean.valueOf(popUpWidget.getDismissible()));
        }
        if (popUpWidget.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 10, popUpWidget.getCta());
        }
        if (popUpWidget.getMax_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 9, Integer.valueOf(popUpWidget.getMax_count()));
        }
        if (!Intrinsics.e(popUpWidget.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, popUpWidget.getUrl());
        }
        if (!Float.valueOf(popUpWidget.getAspect_ratio()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 7, Float.valueOf(popUpWidget.getAspect_ratio()));
        }
        if (popUpWidget.getHorizontal_margin() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(popUpWidget.getHorizontal_margin()));
        }
        if (!Intrinsics.e(popUpWidget.getBanner_type(), PopUpWidget.BannerType.BANNER_TYPE_INVALID.INSTANCE)) {
            PopUpWidget.BannerType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, popUpWidget.getBanner_type());
        }
        if (!Intrinsics.e(popUpWidget.getCard_type(), PopUpWidget.CardType.CARD_TYPE_INVALID.INSTANCE)) {
            PopUpWidget.CardType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, popUpWidget.getCard_type());
        }
        if (!Intrinsics.e(popUpWidget.getPosition(), PopUpWidget.CrossButtonPosition.CROSS_BUTTON_POSITION_INVALID.INSTANCE)) {
            PopUpWidget.CrossButtonPosition.ADAPTER.encodeWithTag(reverseProtoWriter, 3, popUpWidget.getPosition());
        }
        if (popUpWidget.getAutodismiss()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(popUpWidget.getAutodismiss()));
        }
        if (popUpWidget.getBackground_transparency()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(popUpWidget.getBackground_transparency()));
        }
    }
}
