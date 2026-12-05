package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        ItemCollectionCard.VariantTheme variantThemeDecode = null;
        float fFloatValue = 0.0f;
        float fFloatValue2 = 0.0f;
        float fFloatValue3 = 0.0f;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode;
            if (iNextTag == -1) {
                return new ItemCollectionCard.ThemedItemStyle(str, strDecode10, strDecode11, strDecode2, strDecode3, variantThemeDecode, strDecode4, strDecode5, fFloatValue, strDecode6, fFloatValue2, strDecode7, strDecode8, strDecode9, fFloatValue3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 2:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    variantThemeDecode = ItemCollectionCard.VariantTheme.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 10:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    fFloatValue2 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                case 12:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 13:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 14:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 15:
                    fFloatValue3 = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionCard.ThemedItemStyle themedItemStyle = (ItemCollectionCard.ThemedItemStyle) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!Intrinsics.e(themedItemStyle.getCta_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, themedItemStyle.getCta_background_color());
        }
        if (!Intrinsics.e(themedItemStyle.getCta_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, themedItemStyle.getCta_border_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_description_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, themedItemStyle.getItem_description_color());
        }
        if (!Intrinsics.e(themedItemStyle.getMrp_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, themedItemStyle.getMrp_color());
        }
        if (!Intrinsics.e(themedItemStyle.getOffer_price_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, themedItemStyle.getOffer_price_color());
        }
        if (themedItemStyle.getVariant_theme() != null) {
            ItemCollectionCard.VariantTheme.ADAPTER.encodeWithTag(protoWriter, 6, themedItemStyle.getVariant_theme());
        }
        if (!Intrinsics.e(themedItemStyle.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, themedItemStyle.getBackground_image());
        }
        if (!Intrinsics.e(themedItemStyle.getCta_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, themedItemStyle.getCta_icon_color());
        }
        if (!Float.valueOf(themedItemStyle.getCta_corner_radius()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 9, Float.valueOf(themedItemStyle.getCta_corner_radius()));
        }
        if (!Intrinsics.e(themedItemStyle.getItem_image_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, themedItemStyle.getItem_image_background_color());
        }
        if (!Float.valueOf(themedItemStyle.getItem_image_corner_radius()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 11, Float.valueOf(themedItemStyle.getItem_image_corner_radius()));
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, themedItemStyle.getItem_quantity_text_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, themedItemStyle.getItem_quantity_background_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_stroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, themedItemStyle.getItem_quantity_stroke_color());
        }
        if (!Float.valueOf(themedItemStyle.getItem_quantity_corner_radius()).equals(fValueOf)) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 15, Float.valueOf(themedItemStyle.getItem_quantity_corner_radius()));
        }
        protoWriter.writeBytes(themedItemStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionCard.ThemedItemStyle themedItemStyle = (ItemCollectionCard.ThemedItemStyle) obj;
        Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        int iE = themedItemStyle.unknownFields().e();
        if (!Intrinsics.e(themedItemStyle.getCta_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, themedItemStyle.getCta_background_color());
        }
        if (!Intrinsics.e(themedItemStyle.getCta_border_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, themedItemStyle.getCta_border_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_description_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, themedItemStyle.getItem_description_color());
        }
        if (!Intrinsics.e(themedItemStyle.getMrp_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, themedItemStyle.getMrp_color());
        }
        if (!Intrinsics.e(themedItemStyle.getOffer_price_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, themedItemStyle.getOffer_price_color());
        }
        if (themedItemStyle.getVariant_theme() != null) {
            iE += ItemCollectionCard.VariantTheme.ADAPTER.encodedSizeWithTag(6, themedItemStyle.getVariant_theme());
        }
        if (!Intrinsics.e(themedItemStyle.getBackground_image(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, themedItemStyle.getBackground_image());
        }
        if (!Intrinsics.e(themedItemStyle.getCta_icon_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, themedItemStyle.getCta_icon_color());
        }
        if (!Float.valueOf(themedItemStyle.getCta_corner_radius()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(9, Float.valueOf(themedItemStyle.getCta_corner_radius()));
        }
        if (!Intrinsics.e(themedItemStyle.getItem_image_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, themedItemStyle.getItem_image_background_color());
        }
        if (!Float.valueOf(themedItemStyle.getItem_image_corner_radius()).equals(fValueOf)) {
            iE += ProtoAdapter.FLOAT.encodedSizeWithTag(11, Float.valueOf(themedItemStyle.getItem_image_corner_radius()));
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(12, themedItemStyle.getItem_quantity_text_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_background_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(13, themedItemStyle.getItem_quantity_background_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_stroke_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(14, themedItemStyle.getItem_quantity_stroke_color());
        }
        return !Float.valueOf(themedItemStyle.getItem_quantity_corner_radius()).equals(fValueOf) ? ProtoAdapter.FLOAT.encodedSizeWithTag(15, Float.valueOf(themedItemStyle.getItem_quantity_corner_radius())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollectionCard.ThemedItemStyle themedItemStyle = (ItemCollectionCard.ThemedItemStyle) obj;
        ItemCollectionCard.VariantTheme variant_theme = themedItemStyle.getVariant_theme();
        return ItemCollectionCard.ThemedItemStyle.a(themedItemStyle, variant_theme != null ? ItemCollectionCard.VariantTheme.ADAPTER.redact(variant_theme) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard.ThemedItemStyle themedItemStyle = (ItemCollectionCard.ThemedItemStyle) obj;
        reverseProtoWriter.writeBytes(themedItemStyle.unknownFields());
        Float fValueOf = Float.valueOf(themedItemStyle.getItem_quantity_corner_radius());
        Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        if (!fValueOf.equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 15, Float.valueOf(themedItemStyle.getItem_quantity_corner_radius()));
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_stroke_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, themedItemStyle.getItem_quantity_stroke_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, themedItemStyle.getItem_quantity_background_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_quantity_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, themedItemStyle.getItem_quantity_text_color());
        }
        if (!Float.valueOf(themedItemStyle.getItem_image_corner_radius()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 11, Float.valueOf(themedItemStyle.getItem_image_corner_radius()));
        }
        if (!Intrinsics.e(themedItemStyle.getItem_image_background_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, themedItemStyle.getItem_image_background_color());
        }
        if (!Float.valueOf(themedItemStyle.getCta_corner_radius()).equals(fValueOf2)) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 9, Float.valueOf(themedItemStyle.getCta_corner_radius()));
        }
        if (!Intrinsics.e(themedItemStyle.getCta_icon_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, themedItemStyle.getCta_icon_color());
        }
        if (!Intrinsics.e(themedItemStyle.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, themedItemStyle.getBackground_image());
        }
        if (themedItemStyle.getVariant_theme() != null) {
            ItemCollectionCard.VariantTheme.ADAPTER.encodeWithTag(reverseProtoWriter, 6, themedItemStyle.getVariant_theme());
        }
        if (!Intrinsics.e(themedItemStyle.getOffer_price_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, themedItemStyle.getOffer_price_color());
        }
        if (!Intrinsics.e(themedItemStyle.getMrp_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, themedItemStyle.getMrp_color());
        }
        if (!Intrinsics.e(themedItemStyle.getItem_description_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, themedItemStyle.getItem_description_color());
        }
        if (!Intrinsics.e(themedItemStyle.getCta_border_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, themedItemStyle.getCta_border_color());
        }
        if (Intrinsics.e(themedItemStyle.getCta_background_color(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, themedItemStyle.getCta_background_color());
    }
}
