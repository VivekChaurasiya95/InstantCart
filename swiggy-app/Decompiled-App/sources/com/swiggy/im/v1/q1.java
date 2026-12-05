package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.RefreshConfig;
import com.swiggy.gandalf.widgets.v2.ThemeType;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q1 extends ProtoAdapter {
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 3181. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.squareup.wire.ProtoAdapter
    public final java.lang.Object decode(com.squareup.wire.ProtoReader r21) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.im.v1.q1.decode(com.squareup.wire.ProtoReader):java.lang.Object");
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
        if (itemCollectionCard.getRefresh_config() != null) {
            RefreshConfig.ADAPTER.encodeWithTag(protoWriter, 11, itemCollectionCard.getRefresh_config());
        }
        if (itemCollectionCard.getCallout() != null) {
            ItemCollectionCard.Callout.ADAPTER.encodeWithTag(protoWriter, 12, itemCollectionCard.getCallout());
        }
        if (itemCollectionCard.getStyle_attributes() != null) {
            ItemCollectionCard.StyleAttributes.ADAPTER.encodeWithTag(protoWriter, 13, itemCollectionCard.getStyle_attributes());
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
        if (itemCollectionCard.getCta() != null) {
            iEncodedSizeWithTag2 += Cta.ADAPTER.encodedSizeWithTag(10, itemCollectionCard.getCta());
        }
        if (itemCollectionCard.getRefresh_config() != null) {
            iEncodedSizeWithTag2 += RefreshConfig.ADAPTER.encodedSizeWithTag(11, itemCollectionCard.getRefresh_config());
        }
        if (itemCollectionCard.getCallout() != null) {
            iEncodedSizeWithTag2 += ItemCollectionCard.Callout.ADAPTER.encodedSizeWithTag(12, itemCollectionCard.getCallout());
        }
        return itemCollectionCard.getStyle_attributes() != null ? ItemCollectionCard.StyleAttributes.ADAPTER.encodedSizeWithTag(13, itemCollectionCard.getStyle_attributes()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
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
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        RefreshConfig refresh_config = itemCollectionCard.getRefresh_config();
        RefreshConfig refreshConfigRedact = refresh_config != null ? RefreshConfig.ADAPTER.redact(refresh_config) : null;
        ItemCollectionCard.Callout callout = itemCollectionCard.getCallout();
        ItemCollectionCard.Callout calloutRedact = callout != null ? ItemCollectionCard.Callout.ADAPTER.redact(callout) : null;
        ItemCollectionCard.StyleAttributes style_attributes = itemCollectionCard.getStyle_attributes();
        return ItemCollectionCard.a(itemCollectionCard, listM256redactElements, itemStyleRedact, themedItemStyleRedact, variantAttributesInfoRedact, listM256redactElements2, anchorTagRedact, itemPlaceholderRedact, ctaRedact, refreshConfigRedact, calloutRedact, style_attributes != null ? ItemCollectionCard.StyleAttributes.ADAPTER.redact(style_attributes) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollectionCard itemCollectionCard = (ItemCollectionCard) obj;
        reverseProtoWriter.writeBytes(itemCollectionCard.unknownFields());
        if (itemCollectionCard.getStyle_attributes() != null) {
            ItemCollectionCard.StyleAttributes.ADAPTER.encodeWithTag(reverseProtoWriter, 13, itemCollectionCard.getStyle_attributes());
        }
        if (itemCollectionCard.getCallout() != null) {
            ItemCollectionCard.Callout.ADAPTER.encodeWithTag(reverseProtoWriter, 12, itemCollectionCard.getCallout());
        }
        if (itemCollectionCard.getRefresh_config() != null) {
            RefreshConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 11, itemCollectionCard.getRefresh_config());
        }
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
