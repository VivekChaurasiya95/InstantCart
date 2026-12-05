package com.swiggy.just.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0024. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ImageInfoLayoutCard.ItemStyle itemStyleDecode;
        ItemCollectionCard.ViewType.VIEW_TYPE_INVALID view_type_invalid = ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        ThemeType.THEME_TYPE_INVALID theme_type_invalid = ThemeType.THEME_TYPE_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyle = null;
        ItemCollectionCard.ThemedItemStyle themedItemStyleDecode = null;
        VariantAttributesInfo variantAttributesInfoDecode = null;
        AnchorTag anchorTagDecode = null;
        ItemCollectionCard.ItemPlaceholder itemPlaceholderDecode = null;
        Cta ctaDecode = null;
        ThemeType themeTypeDecode = theme_type_invalid;
        ItemCollectionCard.ViewType viewTypeDecode = view_type_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollectionCard(viewTypeDecode, arrayList, itemStyle, themedItemStyleDecode, themeTypeDecode, variantAttributesInfoDecode, arrayList2, anchorTagDecode, itemPlaceholderDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    themeTypeDecode = themeTypeDecode;
                    itemStyle = itemStyle;
                    try {
                        viewTypeDecode = ItemCollectionCard.ViewType.ADAPTER.decode(protoReader);
                        themeTypeDecode = themeTypeDecode;
                        itemStyleDecode = itemStyle;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        viewTypeDecode = viewTypeDecode;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        itemStyleDecode = itemStyle;
                        viewTypeDecode = viewTypeDecode;
                        themeTypeDecode = themeTypeDecode;
                    }
                    break;
                case 2:
                    arrayList.add(Item.ADAPTER.decode(protoReader));
                    itemStyleDecode = itemStyle;
                    viewTypeDecode = viewTypeDecode;
                    themeTypeDecode = themeTypeDecode;
                    break;
                case 3:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    arrayList = arrayList;
                    break;
                case 4:
                    itemStyle = itemStyle;
                    themedItemStyleDecode = ItemCollectionCard.ThemedItemStyle.ADAPTER.decode(protoReader);
                    itemStyleDecode = itemStyle;
                    break;
                case 5:
                    try {
                        themeTypeDecode = ThemeType.ADAPTER.decode(protoReader);
                        itemStyleDecode = itemStyle;
                        arrayList = arrayList;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        itemStyleDecode = itemStyle;
                        viewTypeDecode = viewTypeDecode;
                        themeTypeDecode = themeTypeDecode;
                    }
                    break;
                case 6:
                    variantAttributesInfoDecode = VariantAttributesInfo.ADAPTER.decode(protoReader);
                    itemStyleDecode = itemStyle;
                    arrayList = arrayList;
                    break;
                case 7:
                    arrayList2.add(Macro.ADAPTER.decode(protoReader));
                    themeTypeDecode = themeTypeDecode;
                    itemStyle = itemStyle;
                    itemStyleDecode = itemStyle;
                    viewTypeDecode = viewTypeDecode;
                    themeTypeDecode = themeTypeDecode;
                    break;
                case 8:
                    anchorTagDecode = AnchorTag.ADAPTER.decode(protoReader);
                    itemStyleDecode = itemStyle;
                    arrayList = arrayList;
                    break;
                case 9:
                    itemPlaceholderDecode = ItemCollectionCard.ItemPlaceholder.ADAPTER.decode(protoReader);
                    itemStyleDecode = itemStyle;
                    arrayList = arrayList;
                    break;
                case 10:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    itemStyleDecode = itemStyle;
                    arrayList = arrayList;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    themeTypeDecode = themeTypeDecode;
                    itemStyle = itemStyle;
                    itemStyleDecode = itemStyle;
                    viewTypeDecode = viewTypeDecode;
                    themeTypeDecode = themeTypeDecode;
                    break;
            }
            arrayList = arrayList;
            itemStyle = itemStyleDecode;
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
        Macro.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, itemCollectionCard.getMacro());
        if (itemCollectionCard.getAnchor_tag() != null) {
            AnchorTag.ADAPTER.encodeWithTag(protoWriter, 8, itemCollectionCard.getAnchor_tag());
        }
        if (itemCollectionCard.getItem_placeholder() != null) {
            ItemCollectionCard.ItemPlaceholder.ADAPTER.encodeWithTag(protoWriter, 9, itemCollectionCard.getItem_placeholder());
        }
        if (itemCollectionCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 10, itemCollectionCard.getCta());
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
        if (itemCollectionCard.getVariant_attributes() != null) {
            iEncodedSizeWithTag += VariantAttributesInfo.ADAPTER.encodedSizeWithTag(6, itemCollectionCard.getVariant_attributes());
        }
        int iEncodedSizeWithTag2 = Macro.ADAPTER.asRepeated().encodedSizeWithTag(7, itemCollectionCard.getMacro()) + iEncodedSizeWithTag;
        if (itemCollectionCard.getAnchor_tag() != null) {
            iEncodedSizeWithTag2 += AnchorTag.ADAPTER.encodedSizeWithTag(8, itemCollectionCard.getAnchor_tag());
        }
        if (itemCollectionCard.getItem_placeholder() != null) {
            iEncodedSizeWithTag2 += ItemCollectionCard.ItemPlaceholder.ADAPTER.encodedSizeWithTag(9, itemCollectionCard.getItem_placeholder());
        }
        return itemCollectionCard.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(10, itemCollectionCard.getCta()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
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
        VariantAttributesInfo variantAttributesInfoRedact = variant_attributes != null ? VariantAttributesInfo.ADAPTER.redact(variant_attributes) : null;
        List listM256redactElements2 = Internal.m256redactElements(itemCollectionCard.getMacro(), Macro.ADAPTER);
        AnchorTag anchor_tag = itemCollectionCard.getAnchor_tag();
        AnchorTag anchorTagRedact = anchor_tag != null ? AnchorTag.ADAPTER.redact(anchor_tag) : null;
        ItemCollectionCard.ItemPlaceholder item_placeholder = itemCollectionCard.getItem_placeholder();
        ItemCollectionCard.ItemPlaceholder itemPlaceholderRedact = item_placeholder != null ? ItemCollectionCard.ItemPlaceholder.ADAPTER.redact(item_placeholder) : null;
        Cta cta = itemCollectionCard.getCta();
        return ItemCollectionCard.a(itemCollectionCard, listM256redactElements, itemStyleRedact, themedItemStyleRedact, variantAttributesInfoRedact, listM256redactElements2, anchorTagRedact, itemPlaceholderRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard itemCollectionCard = (ItemCollectionCard) obj;
        reverseProtoWriter.writeBytes(itemCollectionCard.unknownFields());
        if (itemCollectionCard.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 10, itemCollectionCard.getCta());
        }
        if (itemCollectionCard.getItem_placeholder() != null) {
            ItemCollectionCard.ItemPlaceholder.ADAPTER.encodeWithTag(reverseProtoWriter, 9, itemCollectionCard.getItem_placeholder());
        }
        if (itemCollectionCard.getAnchor_tag() != null) {
            AnchorTag.ADAPTER.encodeWithTag(reverseProtoWriter, 8, itemCollectionCard.getAnchor_tag());
        }
        Macro.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, itemCollectionCard.getMacro());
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
