package com.swiggy.assure.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemCollectionCard.ViewType viewTypeDecode = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ThemeType themeTypeDecode = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        ItemCollectionCard.ThemedItemStyle themedItemStyleDecode = null;
        VariantAttributesInfo variantAttributesInfoDecode = null;
        while (true) {
            ThemeType themeType = themeTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ItemCollectionCard(viewTypeDecode, arrayList, itemStyleDecode, themedItemStyleDecode, themeType, variantAttributesInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        try {
                            viewTypeDecode = ItemCollectionCard.ViewType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 2:
                        arrayList.add(Item.ADAPTER.decode(protoReader));
                        break;
                    case 3:
                        itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                        break;
                    case 4:
                        themedItemStyleDecode = ItemCollectionCard.ThemedItemStyle.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        try {
                            themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    case 6:
                        variantAttributesInfoDecode = VariantAttributesInfo.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollectionCard itemCollectionCard = (ItemCollectionCard) obj;
        if (!Intrinsics.e(itemCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 1, itemCollectionCard.getView_type());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, itemCollectionCard.getItems());
        if (itemCollectionCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, itemCollectionCard.getItem_style());
        }
        if (itemCollectionCard.getThemed_item_style() != null) {
            ItemCollectionCard.ThemedItemStyle.ADAPTER.encodeWithTag(protoWriter, 4, itemCollectionCard.getThemed_item_style());
        }
        if (!Intrinsics.e(itemCollectionCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(protoWriter, 5, itemCollectionCard.getTheme_type());
        }
        if (itemCollectionCard.getVariant_attributes() != null) {
            VariantAttributesInfo.ADAPTER.encodeWithTag(protoWriter, 6, itemCollectionCard.getVariant_attributes());
        }
        protoWriter.writeBytes(itemCollectionCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollectionCard itemCollectionCard = (ItemCollectionCard) obj;
        int iE = itemCollectionCard.unknownFields().e();
        if (!Intrinsics.e(itemCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            iE += ItemCollectionCard.ViewType.ADAPTER.encodedSizeWithTag(1, itemCollectionCard.getView_type());
        }
        int iEncodedSizeWithTag = Item.ADAPTER.asRepeated().encodedSizeWithTag(2, itemCollectionCard.getItems()) + iE;
        if (itemCollectionCard.getItem_style() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, itemCollectionCard.getItem_style());
        }
        if (itemCollectionCard.getThemed_item_style() != null) {
            iEncodedSizeWithTag += ItemCollectionCard.ThemedItemStyle.ADAPTER.encodedSizeWithTag(4, itemCollectionCard.getThemed_item_style());
        }
        if (!Intrinsics.e(itemCollectionCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ThemeType.ADAPTER.encodedSizeWithTag(5, itemCollectionCard.getTheme_type());
        }
        return itemCollectionCard.getVariant_attributes() != null ? VariantAttributesInfo.ADAPTER.encodedSizeWithTag(6, itemCollectionCard.getVariant_attributes()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollectionCard itemCollectionCard = (ItemCollectionCard) obj;
        List listM256redactElements = Internal.m256redactElements(itemCollectionCard.getItems(), Item.ADAPTER);
        ImageInfoLayoutCard.ItemStyle item_style = itemCollectionCard.getItem_style();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = item_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(item_style) : null;
        ItemCollectionCard.ThemedItemStyle themed_item_style = itemCollectionCard.getThemed_item_style();
        ItemCollectionCard.ThemedItemStyle themedItemStyleRedact = themed_item_style != null ? ItemCollectionCard.ThemedItemStyle.ADAPTER.redact(themed_item_style) : null;
        VariantAttributesInfo variant_attributes = itemCollectionCard.getVariant_attributes();
        return ItemCollectionCard.a(itemCollectionCard, listM256redactElements, itemStyleRedact, themedItemStyleRedact, variant_attributes != null ? VariantAttributesInfo.ADAPTER.redact(variant_attributes) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard itemCollectionCard = (ItemCollectionCard) obj;
        reverseProtoWriter.writeBytes(itemCollectionCard.unknownFields());
        if (itemCollectionCard.getVariant_attributes() != null) {
            VariantAttributesInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, itemCollectionCard.getVariant_attributes());
        }
        if (!Intrinsics.e(itemCollectionCard.getTheme_type(), ThemeType.THEME_TYPE_INVALID.INSTANCE)) {
            ThemeType.ADAPTER.encodeWithTag(reverseProtoWriter, 5, itemCollectionCard.getTheme_type());
        }
        if (itemCollectionCard.getThemed_item_style() != null) {
            ItemCollectionCard.ThemedItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, itemCollectionCard.getThemed_item_style());
        }
        if (itemCollectionCard.getItem_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemCollectionCard.getItem_style());
        }
        Item.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, itemCollectionCard.getItems());
        if (Intrinsics.e(itemCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            return;
        }
        ItemCollectionCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemCollectionCard.getView_type());
    }
}
