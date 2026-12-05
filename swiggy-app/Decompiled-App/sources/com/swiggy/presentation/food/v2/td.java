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
public final class td extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        SocialMarkerType socialMarkerTypeDecode = SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        float fFloatValue = 0.0f;
        int iIntValue = 0;
        int iIntValue2 = 0;
        int iIntValue3 = 0;
        int iIntValue4 = 0;
        int iIntValue5 = 0;
        int iIntValue6 = 0;
        boolean zBooleanValue = false;
        DishAttribute dishAttributeDecode = null;
        VariantIdentifier variantIdentifierDecode = null;
        VariantVariationStaticInfo variantVariationStaticInfoDecode = null;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            SocialMarkerType socialMarkerType = socialMarkerTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new VariantVariation(strDecode2, fFloatValue, iIntValue, strDecode3, iIntValue2, iIntValue3, iIntValue4, iIntValue5, dishAttributeDecode, variantIdentifierDecode, strDecode4, iIntValue6, strDecode, zBooleanValue, variantVariationStaticInfoDecode, socialMarkerType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 2:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 5:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 6:
                    iIntValue3 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 7:
                    iIntValue4 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 8:
                    iIntValue5 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 9:
                    dishAttributeDecode = DishAttribute.ADAPTER.decode(protoReader);
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 10:
                    variantIdentifierDecode = VariantIdentifier.ADAPTER.decode(protoReader);
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 12:
                    iIntValue6 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 13:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 14:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 15:
                    variantVariationStaticInfoDecode = VariantVariationStaticInfo.ADAPTER.decode(protoReader);
                    socialMarkerTypeDecode = socialMarkerType;
                    break;
                case 16:
                    try {
                        socialMarkerTypeDecode = SocialMarkerType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        socialMarkerTypeDecode = socialMarkerType;
                        strDecode2 = strDecode2;
                        strDecode3 = strDecode3;
                        strDecode4 = strDecode4;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    socialMarkerTypeDecode = socialMarkerType;
                    strDecode2 = strDecode2;
                    strDecode3 = strDecode3;
                    strDecode4 = strDecode4;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        VariantVariation variantVariation = (VariantVariation) obj;
        if (!Intrinsics.e(variantVariation.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variantVariation.getName());
        }
        if (!Float.valueOf(variantVariation.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 2, Float.valueOf(variantVariation.getPrice()));
        }
        if (variantVariation.getDefault() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(variantVariation.getDefault()));
        }
        if (!Intrinsics.e(variantVariation.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, variantVariation.getId());
        }
        if (variantVariation.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(variantVariation.getIn_stock()));
        }
        if (variantVariation.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(variantVariation.getIs_veg()));
        }
        if (variantVariation.getIs_enabled() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(variantVariation.getIs_enabled()));
        }
        if (variantVariation.getIs_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(variantVariation.getIs_selected()));
        }
        if (variantVariation.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(protoWriter, 9, variantVariation.getItem_attribute());
        }
        if (variantVariation.getDependant_variation() != null) {
            VariantIdentifier.ADAPTER.encodeWithTag(protoWriter, 10, variantVariation.getDependant_variation());
        }
        if (!Intrinsics.e(variantVariation.getSocial_marker_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, variantVariation.getSocial_marker_text());
        }
        if (variantVariation.getIs_pre_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 12, Integer.valueOf(variantVariation.getIs_pre_selected()));
        }
        if (!Intrinsics.e(variantVariation.getEdgecache_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, variantVariation.getEdgecache_id());
        }
        if (variantVariation.getHas_static_info()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(variantVariation.getHas_static_info()));
        }
        if (variantVariation.getInfo() != null) {
            VariantVariationStaticInfo.ADAPTER.encodeWithTag(protoWriter, 15, variantVariation.getInfo());
        }
        if (!Intrinsics.e(variantVariation.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE)) {
            SocialMarkerType.ADAPTER.encodeWithTag(protoWriter, 16, variantVariation.getSocial_marker_type());
        }
        protoWriter.writeBytes(variantVariation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        VariantVariation variantVariation = (VariantVariation) obj;
        int iE = variantVariation.unknownFields().e();
        if (!Intrinsics.e(variantVariation.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variantVariation.getName());
        }
        if (!Float.valueOf(variantVariation.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(2, Float.valueOf(variantVariation.getPrice()));
        }
        if (variantVariation.getDefault() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(variantVariation.getDefault()));
        }
        if (!Intrinsics.e(variantVariation.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, variantVariation.getId());
        }
        if (variantVariation.getIn_stock() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(variantVariation.getIn_stock()));
        }
        if (variantVariation.getIs_veg() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(variantVariation.getIs_veg()));
        }
        if (variantVariation.getIs_enabled() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(variantVariation.getIs_enabled()));
        }
        if (variantVariation.getIs_selected() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(variantVariation.getIs_selected()));
        }
        if (variantVariation.getItem_attribute() != null) {
            iE += DishAttribute.ADAPTER.encodedSizeWithTag(9, variantVariation.getItem_attribute());
        }
        if (variantVariation.getDependant_variation() != null) {
            iE += VariantIdentifier.ADAPTER.encodedSizeWithTag(10, variantVariation.getDependant_variation());
        }
        if (!Intrinsics.e(variantVariation.getSocial_marker_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, variantVariation.getSocial_marker_text());
        }
        if (variantVariation.getIs_pre_selected() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(12, Integer.valueOf(variantVariation.getIs_pre_selected()));
        }
        if (!Intrinsics.e(variantVariation.getEdgecache_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, variantVariation.getEdgecache_id());
        }
        if (variantVariation.getHas_static_info()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(variantVariation.getHas_static_info()));
        }
        if (variantVariation.getInfo() != null) {
            iE += VariantVariationStaticInfo.ADAPTER.encodedSizeWithTag(15, variantVariation.getInfo());
        }
        return !Intrinsics.e(variantVariation.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE) ? SocialMarkerType.ADAPTER.encodedSizeWithTag(16, variantVariation.getSocial_marker_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        VariantVariation variantVariation = (VariantVariation) obj;
        DishAttribute item_attribute = variantVariation.getItem_attribute();
        DishAttribute dishAttributeRedact = item_attribute != null ? DishAttribute.ADAPTER.redact(item_attribute) : null;
        VariantIdentifier dependant_variation = variantVariation.getDependant_variation();
        VariantIdentifier variantIdentifierRedact = dependant_variation != null ? VariantIdentifier.ADAPTER.redact(dependant_variation) : null;
        VariantVariationStaticInfo info = variantVariation.getInfo();
        return VariantVariation.a(variantVariation, dishAttributeRedact, variantIdentifierRedact, info != null ? VariantVariationStaticInfo.ADAPTER.redact(info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        VariantVariation variantVariation = (VariantVariation) obj;
        reverseProtoWriter.writeBytes(variantVariation.unknownFields());
        if (!Intrinsics.e(variantVariation.getSocial_marker_type(), SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE)) {
            SocialMarkerType.ADAPTER.encodeWithTag(reverseProtoWriter, 16, variantVariation.getSocial_marker_type());
        }
        if (variantVariation.getInfo() != null) {
            VariantVariationStaticInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 15, variantVariation.getInfo());
        }
        if (variantVariation.getHas_static_info()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(variantVariation.getHas_static_info()));
        }
        if (!Intrinsics.e(variantVariation.getEdgecache_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, variantVariation.getEdgecache_id());
        }
        if (variantVariation.getIs_pre_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 12, Integer.valueOf(variantVariation.getIs_pre_selected()));
        }
        if (!Intrinsics.e(variantVariation.getSocial_marker_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, variantVariation.getSocial_marker_text());
        }
        if (variantVariation.getDependant_variation() != null) {
            VariantIdentifier.ADAPTER.encodeWithTag(reverseProtoWriter, 10, variantVariation.getDependant_variation());
        }
        if (variantVariation.getItem_attribute() != null) {
            DishAttribute.ADAPTER.encodeWithTag(reverseProtoWriter, 9, variantVariation.getItem_attribute());
        }
        if (variantVariation.getIs_selected() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(variantVariation.getIs_selected()));
        }
        if (variantVariation.getIs_enabled() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(variantVariation.getIs_enabled()));
        }
        if (variantVariation.getIs_veg() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(variantVariation.getIs_veg()));
        }
        if (variantVariation.getIn_stock() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(variantVariation.getIn_stock()));
        }
        if (!Intrinsics.e(variantVariation.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, variantVariation.getId());
        }
        if (variantVariation.getDefault() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(variantVariation.getDefault()));
        }
        if (!Float.valueOf(variantVariation.getPrice()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 2, Float.valueOf(variantVariation.getPrice()));
        }
        if (Intrinsics.e(variantVariation.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, variantVariation.getName());
    }
}
