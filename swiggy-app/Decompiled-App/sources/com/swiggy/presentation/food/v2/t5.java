package com.swiggy.presentation.food.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class t5 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x004a. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        WidgetType widgetType;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        CategoryType categoryTypeDecode = CategoryType.CATEGORY_TYPE_INVALID.INSTANCE;
        WidgetType.WIDGET_TYPE_INVALID widget_type_invalid = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        boolean zBooleanValue2 = false;
        Footer footerDecode = null;
        SuffixCallout suffixCalloutDecode = null;
        CategoryGridStyle categoryGridStyleDecode = null;
        Header.HeaderStyle headerStyleDecode = null;
        Layout.SeparatorConfig.SeparatorStyle separatorStyleDecode = null;
        ItemCategoryCreative itemCategoryCreativeDecode = null;
        ItemCategoryCreative itemCategoryCreativeDecode2 = null;
        OOSTile oOSTileDecode = null;
        Masthead mastheadDecode = null;
        Analytics analyticsDecode = null;
        DotScrollBar dotScrollBarDecode = null;
        ScrollAnchor scrollAnchorDecode = null;
        ItemCategory.TitleFont titleFontDecode = null;
        WidgetType widgetTypeDecode = widget_type_invalid;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        while (true) {
            CategoryType categoryType = categoryTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCategory(strDecode7, strDecode8, arrayList, zBooleanValue, arrayList2, categoryType, iIntValue, footerDecode, zBooleanValue2, suffixCalloutDecode, strDecode, strDecode2, strDecode3, strDecode4, widgetTypeDecode, categoryGridStyleDecode, headerStyleDecode, separatorStyleDecode, itemCategoryCreativeDecode, itemCategoryCreativeDecode2, strDecode5, oOSTileDecode, mastheadDecode, analyticsDecode, strDecode6, dotScrollBarDecode, scrollAnchorDecode, titleFontDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 3:
                    widgetType = widgetTypeDecode;
                    str = strDecode7;
                    str2 = strDecode8;
                    arrayList.add(ItemCategory.ItemCategoryItem.ADAPTER.decode(protoReader));
                    categoryTypeDecode = categoryType;
                    widgetTypeDecode = widgetType;
                    strDecode7 = str;
                    strDecode8 = str2;
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    categoryTypeDecode = categoryType;
                    break;
                case 5:
                    widgetType = widgetTypeDecode;
                    str = strDecode7;
                    str2 = strDecode8;
                    arrayList2.add(Card.ADAPTER.decode(protoReader));
                    categoryTypeDecode = categoryType;
                    widgetTypeDecode = widgetType;
                    strDecode7 = str;
                    strDecode8 = str2;
                    break;
                case 6:
                    widgetType = widgetTypeDecode;
                    str = strDecode7;
                    str2 = strDecode8;
                    try {
                        categoryTypeDecode = CategoryType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        categoryTypeDecode = categoryType;
                    }
                    widgetTypeDecode = widgetType;
                    strDecode7 = str;
                    strDecode8 = str2;
                    break;
                case 7:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    categoryTypeDecode = categoryType;
                    break;
                case 8:
                    footerDecode = Footer.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 9:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    categoryTypeDecode = categoryType;
                    break;
                case 10:
                    suffixCalloutDecode = SuffixCallout.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 11:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 12:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 15:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                        categoryTypeDecode = categoryType;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        widgetType = widgetTypeDecode;
                        str = strDecode7;
                        str2 = strDecode8;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        categoryTypeDecode = categoryType;
                        widgetTypeDecode = widgetType;
                        strDecode7 = str;
                        strDecode8 = str2;
                    }
                    break;
                case 16:
                    categoryGridStyleDecode = CategoryGridStyle.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 17:
                    headerStyleDecode = Header.HeaderStyle.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 18:
                    separatorStyleDecode = Layout.SeparatorConfig.SeparatorStyle.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    itemCategoryCreativeDecode = ItemCategoryCreative.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 20:
                    itemCategoryCreativeDecode2 = ItemCategoryCreative.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 21:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 22:
                    oOSTileDecode = OOSTile.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 23:
                    mastheadDecode = Masthead.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 24:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 25:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 26:
                    dotScrollBarDecode = DotScrollBar.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    scrollAnchorDecode = ScrollAnchor.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                case 28:
                    titleFontDecode = ItemCategory.TitleFont.ADAPTER.decode(protoReader);
                    categoryTypeDecode = categoryType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    widgetType = widgetTypeDecode;
                    str = strDecode7;
                    str2 = strDecode8;
                    categoryTypeDecode = categoryType;
                    widgetTypeDecode = widgetType;
                    strDecode7 = str;
                    strDecode8 = str2;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCategory itemCategory = (ItemCategory) obj;
        if (!Intrinsics.e(itemCategory.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemCategory.getTitle());
        }
        if (!Intrinsics.e(itemCategory.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, itemCategory.getSubtitle());
        }
        ItemCategory.ItemCategoryItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, itemCategory.getItems());
        if (itemCategory.getCollapse()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(itemCategory.getCollapse()));
        }
        Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, itemCategory.getItem_cards());
        if (!Intrinsics.e(itemCategory.getType(), CategoryType.CATEGORY_TYPE_INVALID.INSTANCE)) {
            CategoryType.ADAPTER.encodeWithTag(protoWriter, 6, itemCategory.getType());
        }
        if (itemCategory.getVisible_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(itemCategory.getVisible_item_count()));
        }
        if (itemCategory.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(protoWriter, 8, itemCategory.getFooter());
        }
        if (itemCategory.getShow_outside_panel()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(itemCategory.getShow_outside_panel()));
        }
        if (itemCategory.getSubtitle_suffix() != null) {
            SuffixCallout.ADAPTER.encodeWithTag(protoWriter, 10, itemCategory.getSubtitle_suffix());
        }
        if (!Intrinsics.e(itemCategory.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, itemCategory.getSubtitle_color());
        }
        if (!Intrinsics.e(itemCategory.getParent_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, itemCategory.getParent_type());
        }
        if (!Intrinsics.e(itemCategory.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, itemCategory.getImage());
        }
        if (!Intrinsics.e(itemCategory.getCategory_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, itemCategory.getCategory_id());
        }
        if (!Intrinsics.e(itemCategory.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 15, itemCategory.getWidget_type());
        }
        if (itemCategory.getCategory_style() != null) {
            CategoryGridStyle.ADAPTER.encodeWithTag(protoWriter, 16, itemCategory.getCategory_style());
        }
        if (itemCategory.getHeader_style() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(protoWriter, 17, itemCategory.getHeader_style());
        }
        if (itemCategory.getDivider_style() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(protoWriter, 18, itemCategory.getDivider_style());
        }
        if (itemCategory.getTitle_creative() != null) {
            ItemCategoryCreative.ADAPTER.encodeWithTag(protoWriter, 19, itemCategory.getTitle_creative());
        }
        if (itemCategory.getSubtitle_creative() != null) {
            ItemCategoryCreative.ADAPTER.encodeWithTag(protoWriter, 20, itemCategory.getSubtitle_creative());
        }
        if (!Intrinsics.e(itemCategory.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, itemCategory.getScroll_identifier());
        }
        if (itemCategory.getOos_tile() != null) {
            OOSTile.ADAPTER.encodeWithTag(protoWriter, 22, itemCategory.getOos_tile());
        }
        if (itemCategory.getMasthead() != null) {
            Masthead.ADAPTER.encodeWithTag(protoWriter, 23, itemCategory.getMasthead());
        }
        if (itemCategory.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 24, itemCategory.getAnalytics());
        }
        if (!Intrinsics.e(itemCategory.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 25, itemCategory.getDescription());
        }
        if (itemCategory.getDot_scroll_bar() != null) {
            DotScrollBar.ADAPTER.encodeWithTag(protoWriter, 26, itemCategory.getDot_scroll_bar());
        }
        if (itemCategory.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(protoWriter, 27, itemCategory.getScroll_anchor());
        }
        if (itemCategory.getTitle_font() != null) {
            ItemCategory.TitleFont.ADAPTER.encodeWithTag(protoWriter, 28, itemCategory.getTitle_font());
        }
        protoWriter.writeBytes(itemCategory.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCategory itemCategory = (ItemCategory) obj;
        int iE = itemCategory.unknownFields().e();
        if (!Intrinsics.e(itemCategory.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemCategory.getTitle());
        }
        if (!Intrinsics.e(itemCategory.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, itemCategory.getSubtitle());
        }
        int iEncodedSizeWithTag = ItemCategory.ItemCategoryItem.ADAPTER.asRepeated().encodedSizeWithTag(3, itemCategory.getItems()) + iE;
        if (itemCategory.getCollapse()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(itemCategory.getCollapse()));
        }
        int iEncodedSizeWithTag2 = Card.ADAPTER.asRepeated().encodedSizeWithTag(5, itemCategory.getItem_cards()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(itemCategory.getType(), CategoryType.CATEGORY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += CategoryType.ADAPTER.encodedSizeWithTag(6, itemCategory.getType());
        }
        if (itemCategory.getVisible_item_count() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(itemCategory.getVisible_item_count()));
        }
        if (itemCategory.getFooter() != null) {
            iEncodedSizeWithTag2 += Footer.ADAPTER.encodedSizeWithTag(8, itemCategory.getFooter());
        }
        if (itemCategory.getShow_outside_panel()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(itemCategory.getShow_outside_panel()));
        }
        if (itemCategory.getSubtitle_suffix() != null) {
            iEncodedSizeWithTag2 += SuffixCallout.ADAPTER.encodedSizeWithTag(10, itemCategory.getSubtitle_suffix());
        }
        if (!Intrinsics.e(itemCategory.getSubtitle_color(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(11, itemCategory.getSubtitle_color());
        }
        if (!Intrinsics.e(itemCategory.getParent_type(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(12, itemCategory.getParent_type());
        }
        if (!Intrinsics.e(itemCategory.getImage(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(13, itemCategory.getImage());
        }
        if (!Intrinsics.e(itemCategory.getCategory_id(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(14, itemCategory.getCategory_id());
        }
        if (!Intrinsics.e(itemCategory.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += WidgetType.ADAPTER.encodedSizeWithTag(15, itemCategory.getWidget_type());
        }
        if (itemCategory.getCategory_style() != null) {
            iEncodedSizeWithTag2 += CategoryGridStyle.ADAPTER.encodedSizeWithTag(16, itemCategory.getCategory_style());
        }
        if (itemCategory.getHeader_style() != null) {
            iEncodedSizeWithTag2 += Header.HeaderStyle.ADAPTER.encodedSizeWithTag(17, itemCategory.getHeader_style());
        }
        if (itemCategory.getDivider_style() != null) {
            iEncodedSizeWithTag2 += Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodedSizeWithTag(18, itemCategory.getDivider_style());
        }
        if (itemCategory.getTitle_creative() != null) {
            iEncodedSizeWithTag2 += ItemCategoryCreative.ADAPTER.encodedSizeWithTag(19, itemCategory.getTitle_creative());
        }
        if (itemCategory.getSubtitle_creative() != null) {
            iEncodedSizeWithTag2 += ItemCategoryCreative.ADAPTER.encodedSizeWithTag(20, itemCategory.getSubtitle_creative());
        }
        if (!Intrinsics.e(itemCategory.getScroll_identifier(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(21, itemCategory.getScroll_identifier());
        }
        if (itemCategory.getOos_tile() != null) {
            iEncodedSizeWithTag2 += OOSTile.ADAPTER.encodedSizeWithTag(22, itemCategory.getOos_tile());
        }
        if (itemCategory.getMasthead() != null) {
            iEncodedSizeWithTag2 += Masthead.ADAPTER.encodedSizeWithTag(23, itemCategory.getMasthead());
        }
        if (itemCategory.getAnalytics() != null) {
            iEncodedSizeWithTag2 += Analytics.ADAPTER.encodedSizeWithTag(24, itemCategory.getAnalytics());
        }
        if (!Intrinsics.e(itemCategory.getDescription(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(25, itemCategory.getDescription());
        }
        if (itemCategory.getDot_scroll_bar() != null) {
            iEncodedSizeWithTag2 += DotScrollBar.ADAPTER.encodedSizeWithTag(26, itemCategory.getDot_scroll_bar());
        }
        if (itemCategory.getScroll_anchor() != null) {
            iEncodedSizeWithTag2 += ScrollAnchor.ADAPTER.encodedSizeWithTag(27, itemCategory.getScroll_anchor());
        }
        return itemCategory.getTitle_font() != null ? ItemCategory.TitleFont.ADAPTER.encodedSizeWithTag(28, itemCategory.getTitle_font()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCategory itemCategory = (ItemCategory) obj;
        List listM256redactElements = Internal.m256redactElements(itemCategory.getItems(), ItemCategory.ItemCategoryItem.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(itemCategory.getItem_cards(), Card.ADAPTER);
        Footer footer = itemCategory.getFooter();
        Footer footerRedact = footer != null ? Footer.ADAPTER.redact(footer) : null;
        SuffixCallout subtitle_suffix = itemCategory.getSubtitle_suffix();
        SuffixCallout suffixCalloutRedact = subtitle_suffix != null ? SuffixCallout.ADAPTER.redact(subtitle_suffix) : null;
        CategoryGridStyle category_style = itemCategory.getCategory_style();
        CategoryGridStyle categoryGridStyleRedact = category_style != null ? CategoryGridStyle.ADAPTER.redact(category_style) : null;
        Header.HeaderStyle header_style = itemCategory.getHeader_style();
        Header.HeaderStyle headerStyleRedact = header_style != null ? Header.HeaderStyle.ADAPTER.redact(header_style) : null;
        Layout.SeparatorConfig.SeparatorStyle divider_style = itemCategory.getDivider_style();
        Layout.SeparatorConfig.SeparatorStyle separatorStyleRedact = divider_style != null ? Layout.SeparatorConfig.SeparatorStyle.ADAPTER.redact(divider_style) : null;
        ItemCategoryCreative title_creative = itemCategory.getTitle_creative();
        ItemCategoryCreative itemCategoryCreativeRedact = title_creative != null ? ItemCategoryCreative.ADAPTER.redact(title_creative) : null;
        ItemCategoryCreative subtitle_creative = itemCategory.getSubtitle_creative();
        ItemCategoryCreative itemCategoryCreativeRedact2 = subtitle_creative != null ? ItemCategoryCreative.ADAPTER.redact(subtitle_creative) : null;
        OOSTile oos_tile = itemCategory.getOos_tile();
        OOSTile oOSTileRedact = oos_tile != null ? OOSTile.ADAPTER.redact(oos_tile) : null;
        Masthead masthead = itemCategory.getMasthead();
        Masthead mastheadRedact = masthead != null ? Masthead.ADAPTER.redact(masthead) : null;
        Analytics analytics = itemCategory.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        DotScrollBar dot_scroll_bar = itemCategory.getDot_scroll_bar();
        DotScrollBar dotScrollBarRedact = dot_scroll_bar != null ? DotScrollBar.ADAPTER.redact(dot_scroll_bar) : null;
        ScrollAnchor scroll_anchor = itemCategory.getScroll_anchor();
        ScrollAnchor scrollAnchorRedact = scroll_anchor != null ? ScrollAnchor.ADAPTER.redact(scroll_anchor) : null;
        ItemCategory.TitleFont title_font = itemCategory.getTitle_font();
        return ItemCategory.a(itemCategory, listM256redactElements, listM256redactElements2, footerRedact, suffixCalloutRedact, categoryGridStyleRedact, headerStyleRedact, separatorStyleRedact, itemCategoryCreativeRedact, itemCategoryCreativeRedact2, oOSTileRedact, mastheadRedact, analyticsRedact, dotScrollBarRedact, scrollAnchorRedact, title_font != null ? ItemCategory.TitleFont.ADAPTER.redact(title_font) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCategory itemCategory = (ItemCategory) obj;
        reverseProtoWriter.writeBytes(itemCategory.unknownFields());
        if (itemCategory.getTitle_font() != null) {
            ItemCategory.TitleFont.ADAPTER.encodeWithTag(reverseProtoWriter, 28, itemCategory.getTitle_font());
        }
        if (itemCategory.getScroll_anchor() != null) {
            ScrollAnchor.ADAPTER.encodeWithTag(reverseProtoWriter, 27, itemCategory.getScroll_anchor());
        }
        if (itemCategory.getDot_scroll_bar() != null) {
            DotScrollBar.ADAPTER.encodeWithTag(reverseProtoWriter, 26, itemCategory.getDot_scroll_bar());
        }
        if (!Intrinsics.e(itemCategory.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 25, itemCategory.getDescription());
        }
        if (itemCategory.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 24, itemCategory.getAnalytics());
        }
        if (itemCategory.getMasthead() != null) {
            Masthead.ADAPTER.encodeWithTag(reverseProtoWriter, 23, itemCategory.getMasthead());
        }
        if (itemCategory.getOos_tile() != null) {
            OOSTile.ADAPTER.encodeWithTag(reverseProtoWriter, 22, itemCategory.getOos_tile());
        }
        if (!Intrinsics.e(itemCategory.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, itemCategory.getScroll_identifier());
        }
        if (itemCategory.getSubtitle_creative() != null) {
            ItemCategoryCreative.ADAPTER.encodeWithTag(reverseProtoWriter, 20, itemCategory.getSubtitle_creative());
        }
        if (itemCategory.getTitle_creative() != null) {
            ItemCategoryCreative.ADAPTER.encodeWithTag(reverseProtoWriter, 19, itemCategory.getTitle_creative());
        }
        if (itemCategory.getDivider_style() != null) {
            Layout.SeparatorConfig.SeparatorStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 18, itemCategory.getDivider_style());
        }
        if (itemCategory.getHeader_style() != null) {
            Header.HeaderStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 17, itemCategory.getHeader_style());
        }
        if (itemCategory.getCategory_style() != null) {
            CategoryGridStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 16, itemCategory.getCategory_style());
        }
        if (!Intrinsics.e(itemCategory.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 15, itemCategory.getWidget_type());
        }
        if (!Intrinsics.e(itemCategory.getCategory_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, itemCategory.getCategory_id());
        }
        if (!Intrinsics.e(itemCategory.getImage(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, itemCategory.getImage());
        }
        if (!Intrinsics.e(itemCategory.getParent_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, itemCategory.getParent_type());
        }
        if (!Intrinsics.e(itemCategory.getSubtitle_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, itemCategory.getSubtitle_color());
        }
        if (itemCategory.getSubtitle_suffix() != null) {
            SuffixCallout.ADAPTER.encodeWithTag(reverseProtoWriter, 10, itemCategory.getSubtitle_suffix());
        }
        if (itemCategory.getShow_outside_panel()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(itemCategory.getShow_outside_panel()));
        }
        if (itemCategory.getFooter() != null) {
            Footer.ADAPTER.encodeWithTag(reverseProtoWriter, 8, itemCategory.getFooter());
        }
        if (itemCategory.getVisible_item_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(itemCategory.getVisible_item_count()));
        }
        if (!Intrinsics.e(itemCategory.getType(), CategoryType.CATEGORY_TYPE_INVALID.INSTANCE)) {
            CategoryType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, itemCategory.getType());
        }
        Card.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, itemCategory.getItem_cards());
        if (itemCategory.getCollapse()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(itemCategory.getCollapse()));
        }
        ItemCategory.ItemCategoryItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, itemCategory.getItems());
        if (!Intrinsics.e(itemCategory.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, itemCategory.getSubtitle());
        }
        if (Intrinsics.e(itemCategory.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemCategory.getTitle());
    }
}
