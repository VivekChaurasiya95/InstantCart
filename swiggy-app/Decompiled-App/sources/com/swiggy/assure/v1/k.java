package com.swiggy.assure.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        ItemCollectionCard.VariantTheme variantThemeDecode = null;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionCard.ThemedItemStyle(strDecode, strDecode5, strDecode2, strDecode3, strDecode4, variantThemeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    variantThemeDecode = ItemCollectionCard.VariantTheme.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionCard.ThemedItemStyle themedItemStyle = (ItemCollectionCard.ThemedItemStyle) obj;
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
        protoWriter.writeBytes(themedItemStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionCard.ThemedItemStyle themedItemStyle = (ItemCollectionCard.ThemedItemStyle) obj;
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
        return themedItemStyle.getVariant_theme() != null ? ItemCollectionCard.VariantTheme.ADAPTER.encodedSizeWithTag(6, themedItemStyle.getVariant_theme()) + iE : iE;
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
