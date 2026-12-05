package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID social_marker_type_invalid = SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = 0.0f;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        int iIntValue5 = 0;
        boolean zBooleanValue = false;
        DishAttribute dishAttributeDecode = null;
        AddonChoiceStaticInfo addonChoiceStaticInfoDecode = null;
        SocialMarkerType socialMarkerTypeDecode = social_marker_type_invalid;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AddonChoice(strDecode2, strDecode3, fFloatValue, iIntValue, iIntValue2, iIntValue3, iIntValue4, dishAttributeDecode, strDecode4, iIntValue5, strDecode, zBooleanValue, addonChoiceStaticInfoDecode, socialMarkerTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    continue;
                case 4:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 5:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 6:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 7:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 8:
                    dishAttributeDecode = DishAttribute.ADAPTER.decode(protoReader);
                    continue;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 10:
                    iIntValue5 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    continue;
                case 11:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 12:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                case 13:
                    addonChoiceStaticInfoDecode = AddonChoiceStaticInfo.ADAPTER.decode(protoReader);
                    continue;
                case 14:
                    try {
                        socialMarkerTypeDecode = SocialMarkerType.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        socialMarkerTypeDecode = socialMarkerTypeDecode;
                        strDecode2 = strDecode2;
                        strDecode3 = strDecode3;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            socialMarkerTypeDecode = socialMarkerTypeDecode;
            strDecode2 = strDecode2;
            strDecode3 = strDecode3;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AddonChoice addonChoice = (AddonChoice) obj;
        if (!Intrinsics.e(addonChoice.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addonChoice.getId());
        }
        if (!Intrinsics.e(addonChoice.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, addonChoice.getName());
        }
        if (!Float.valueOf(addonChoice.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 3, Float.valueOf(addonChoice.getPrice()));
        }
        if (addonChoice.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(addonChoice.getIn_stock()));
        }
        if (addonChoice.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(addonChoice.getIs_veg()));
        }
        if (addonChoice.getIs_enabled() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(addonChoice.getIs_enabled()));
        }
        if (addonChoice.getIs_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(addonChoice.getIs_selected()));
        }
        if (addonChoice.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(protoWriter, 8, addonChoice.getItem_attribute());
        }
        if (!Intrinsics.e(addonChoice.getSocial_marker_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, addonChoice.getSocial_marker_text());
        }
        if (addonChoice.getIs_pre_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 10, Integer.valueOf(addonChoice.getIs_pre_selected()));
        }
        if (!Intrinsics.e(addonChoice.getEdgecache_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, addonChoice.getEdgecache_id());
        }
        if (addonChoice.getHas_static_info()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 12, Boolean.valueOf(addonChoice.getHas_static_info()));
        }
        if (addonChoice.getInfo() != null) {
            AddonChoiceStaticInfo.ADAPTER.encodeWithTag(protoWriter, 13, addonChoice.getInfo());
        }
        if (!Intrinsics.e(addonChoice.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE)) {
            SocialMarkerType.ADAPTER.encodeWithTag(protoWriter, 14, addonChoice.getSocial_marker_type());
        }
        protoWriter.writeBytes(addonChoice.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AddonChoice addonChoice = (AddonChoice) obj;
        int iE = addonChoice.unknownFields().e();
        if (!Intrinsics.e(addonChoice.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, addonChoice.getId());
        }
        if (!Intrinsics.e(addonChoice.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, addonChoice.getName());
        }
        if (!Float.valueOf(addonChoice.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(3, Float.valueOf(addonChoice.getPrice()));
        }
        if (addonChoice.getIn_stock() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(addonChoice.getIn_stock()));
        }
        if (addonChoice.getIs_veg() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(addonChoice.getIs_veg()));
        }
        if (addonChoice.getIs_enabled() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(addonChoice.getIs_enabled()));
        }
        if (addonChoice.getIs_selected() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(addonChoice.getIs_selected()));
        }
        if (addonChoice.getItem_attribute() != null) {
            iE += DishAttribute.ADAPTER.encodedSizeWithTag(8, addonChoice.getItem_attribute());
        }
        if (!Intrinsics.e(addonChoice.getSocial_marker_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, addonChoice.getSocial_marker_text());
        }
        if (addonChoice.getIs_pre_selected() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(10, Integer.valueOf(addonChoice.getIs_pre_selected()));
        }
        if (!Intrinsics.e(addonChoice.getEdgecache_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, addonChoice.getEdgecache_id());
        }
        if (addonChoice.getHas_static_info()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(12, Boolean.valueOf(addonChoice.getHas_static_info()));
        }
        if (addonChoice.getInfo() != null) {
            iE += AddonChoiceStaticInfo.ADAPTER.encodedSizeWithTag(13, addonChoice.getInfo());
        }
        return !Intrinsics.e(addonChoice.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE) ? SocialMarkerType.ADAPTER.encodedSizeWithTag(14, addonChoice.getSocial_marker_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AddonChoice addonChoice = (AddonChoice) obj;
        DishAttribute item_attribute = addonChoice.getItem_attribute();
        DishAttribute dishAttributeRedact = item_attribute != null ? DishAttribute.ADAPTER.redact(item_attribute) : null;
        AddonChoiceStaticInfo info = addonChoice.getInfo();
        return AddonChoice.a(addonChoice, dishAttributeRedact, info != null ? AddonChoiceStaticInfo.ADAPTER.redact(info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AddonChoice addonChoice = (AddonChoice) obj;
        reverseProtoWriter.writeBytes(addonChoice.unknownFields());
        if (!Intrinsics.e(addonChoice.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE)) {
            SocialMarkerType.ADAPTER.encodeWithTag(reverseProtoWriter, 14, addonChoice.getSocial_marker_type());
        }
        if (addonChoice.getInfo() != null) {
            AddonChoiceStaticInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 13, addonChoice.getInfo());
        }
        if (addonChoice.getHas_static_info()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 12, Boolean.valueOf(addonChoice.getHas_static_info()));
        }
        if (!Intrinsics.e(addonChoice.getEdgecache_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, addonChoice.getEdgecache_id());
        }
        if (addonChoice.getIs_pre_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 10, Integer.valueOf(addonChoice.getIs_pre_selected()));
        }
        if (!Intrinsics.e(addonChoice.getSocial_marker_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, addonChoice.getSocial_marker_text());
        }
        if (addonChoice.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(reverseProtoWriter, 8, addonChoice.getItem_attribute());
        }
        if (addonChoice.getIs_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(addonChoice.getIs_selected()));
        }
        if (addonChoice.getIs_enabled() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(addonChoice.getIs_enabled()));
        }
        if (addonChoice.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(addonChoice.getIs_veg()));
        }
        if (addonChoice.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(addonChoice.getIn_stock()));
        }
        if (!Float.valueOf(addonChoice.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 3, Float.valueOf(addonChoice.getPrice()));
        }
        if (!Intrinsics.e(addonChoice.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, addonChoice.getName());
        }
        if (Intrinsics.e(addonChoice.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, addonChoice.getId());
    }
}
