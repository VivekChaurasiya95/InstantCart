package com.swiggy.presentation.food.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bH\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002yzBÏ\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010,\u001a\u00020\u0003\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101\u0012\b\b\u0002\u00104\u001a\u000203¢\u0006\u0004\b5\u00106R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00107\u001a\u0004\b8\u00109R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00107\u001a\u0004\b:\u00109R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\u0013\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010;\u001a\u0004\bG\u0010=R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010H\u001a\u0004\bI\u0010JR\u001a\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00107\u001a\u0004\bK\u00109R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00107\u001a\u0004\bL\u00109R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00107\u001a\u0004\bM\u00109R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00107\u001a\u0004\bN\u00109R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010O\u001a\u0004\bP\u0010QR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010R\u001a\u0004\bS\u0010TR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010U\u001a\u0004\bV\u0010WR\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010X\u001a\u0004\bY\u0010ZR\u001c\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010[\u001a\u0004\b\\\u0010]R\u001c\u0010$\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010[\u001a\u0004\b^\u0010]R\u001a\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u00107\u001a\u0004\b_\u00109R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010f\u001a\u0004\bg\u0010hR\u001a\u0010,\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u00107\u001a\u0004\bi\u00109R\u001c\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010j\u001a\u0004\bk\u0010lR\u001c\u00100\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010m\u001a\u0004\bn\u0010oR\u001c\u00102\u001a\u0004\u0018\u0001018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010p\u001a\u0004\bq\u0010rR&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010s\u0012\u0004\bv\u0010w\u001a\u0004\bt\u0010uR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010s\u001a\u0004\bx\u0010u¨\u0006{"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategory;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "", "Lcom/swiggy/presentation/food/v2/ItemCategory$ItemCategoryItem;", FirebaseAnalytics.Param.ITEMS, "", "collapse", "Lcom/swiggy/gandalf/widgets/v2/Card;", "item_cards", "Lcom/swiggy/presentation/food/v2/CategoryType;", "type", "", "visible_item_count", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "footer", "show_outside_panel", "Lcom/swiggy/presentation/food/v2/SuffixCallout;", "subtitle_suffix", "subtitle_color", "parent_type", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "category_id", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "category_style", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "header_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "divider_style", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative;", "title_creative", "subtitle_creative", "scroll_identifier", "Lcom/swiggy/presentation/food/v2/OOSTile;", "oos_tile", "Lcom/swiggy/presentation/food/v2/Masthead;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "dot_scroll_bar", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;", "title_font", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;Lcom/swiggy/presentation/food/v2/CategoryType;ILcom/swiggy/gandalf/widgets/v2/Footer;ZLcom/swiggy/presentation/food/v2/SuffixCallout;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/WidgetType;Lcom/swiggy/presentation/food/v2/CategoryGridStyle;Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;Lcom/swiggy/presentation/food/v2/ItemCategoryCreative;Lcom/swiggy/presentation/food/v2/ItemCategoryCreative;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/OOSTile;Lcom/swiggy/presentation/food/v2/Masthead;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "Z", "getCollapse", "()Z", "Lcom/swiggy/presentation/food/v2/CategoryType;", "getType", "()Lcom/swiggy/presentation/food/v2/CategoryType;", "I", "getVisible_item_count", "()I", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "getFooter", "()Lcom/swiggy/gandalf/widgets/v2/Footer;", "getShow_outside_panel", "Lcom/swiggy/presentation/food/v2/SuffixCallout;", "getSubtitle_suffix", "()Lcom/swiggy/presentation/food/v2/SuffixCallout;", "getSubtitle_color", "getParent_type", "getImage", "getCategory_id", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "getCategory_style", "()Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "getHeader_style", "()Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "getDivider_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "Lcom/swiggy/presentation/food/v2/ItemCategoryCreative;", "getTitle_creative", "()Lcom/swiggy/presentation/food/v2/ItemCategoryCreative;", "getSubtitle_creative", "getScroll_identifier", "Lcom/swiggy/presentation/food/v2/OOSTile;", "getOos_tile", "()Lcom/swiggy/presentation/food/v2/OOSTile;", "Lcom/swiggy/presentation/food/v2/Masthead;", "getMasthead", "()Lcom/swiggy/presentation/food/v2/Masthead;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "getDot_scroll_bar", "()Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;", "getTitle_font", "()Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "()V", "getItem_cards", "ItemCategoryItem", "TitleFont", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemCategory extends Message {

    @NotNull
    public static final ProtoAdapter<ItemCategory> ADAPTER = new t5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemCategory.class), "type.googleapis.com/swiggy.presentation.food.v2.ItemCategory", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "categoryId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String category_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CategoryGridStyle#ADAPTER", jsonName = "categoryStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final CategoryGridStyle category_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean collapse;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig$SeparatorStyle#ADAPTER", jsonName = "dividerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final Layout.SeparatorConfig.SeparatorStyle divider_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DotScrollBar#ADAPTER", jsonName = "dotScrollBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
    private final DotScrollBar dot_scroll_bar;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Footer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Footer footer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header$HeaderStyle#ADAPTER", jsonName = "headerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final Header.HeaderStyle header_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String image;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Card#ADAPTER", jsonName = "itemCards", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<Card> item_cards;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemCategory$ItemCategoryItem#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<ItemCategoryItem> items;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Masthead#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    private final Masthead masthead;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OOSTile#ADAPTER", jsonName = "oosTile", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final OOSTile oos_tile;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String parent_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrollIdentifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String scroll_identifier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showOutsidePanel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean show_outside_panel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String subtitle_color;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemCategoryCreative#ADAPTER", jsonName = "subtitleCreative", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final ItemCategoryCreative subtitle_creative;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SuffixCallout#ADAPTER", jsonName = "subtitleSuffix", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final SuffixCallout subtitle_suffix;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemCategoryCreative#ADAPTER", jsonName = "titleCreative", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final ItemCategoryCreative title_creative;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemCategory$TitleFont#ADAPTER", jsonName = "titleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
    private final TitleFont title_font;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CategoryType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final CategoryType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "visibleItemCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int visible_item_count;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final WidgetType widget_type;

    public ItemCategory(String str, String str2, List list, boolean z, List list2, CategoryType categoryType, int i2, Footer footer, boolean z2, SuffixCallout suffixCallout, String str3, String str4, String str5, String str6, WidgetType widgetType, CategoryGridStyle categoryGridStyle, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, ItemCategoryCreative itemCategoryCreative, ItemCategoryCreative itemCategoryCreative2, String str7, OOSTile oOSTile, Masthead masthead, Analytics analytics, String str8, DotScrollBar dotScrollBar, ScrollAnchor scrollAnchor, TitleFont titleFont, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? EmptyList.f87280a : list, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? EmptyList.f87280a : list2, (i3 & 32) != 0 ? CategoryType.CATEGORY_TYPE_INVALID.INSTANCE : categoryType, (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? null : footer, (i3 & 256) == 0 ? z2 : false, (i3 & 512) != 0 ? null : suffixCallout, (i3 & 1024) != 0 ? "" : str3, (i3 & Barcode.FORMAT_PDF417) != 0 ? "" : str4, (i3 & 4096) != 0 ? "" : str5, (i3 & 8192) != 0 ? "" : str6, (i3 & 16384) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : categoryGridStyle, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : headerStyle, (i3 & 131072) != 0 ? null : separatorStyle, (i3 & 262144) != 0 ? null : itemCategoryCreative, (i3 & 524288) != 0 ? null : itemCategoryCreative2, (i3 & 1048576) != 0 ? "" : str7, (i3 & 2097152) != 0 ? null : oOSTile, (i3 & 4194304) != 0 ? null : masthead, (i3 & 8388608) != 0 ? null : analytics, (i3 & 16777216) == 0 ? str8 : "", (i3 & 33554432) != 0 ? null : dotScrollBar, (i3 & 67108864) != 0 ? null : scrollAnchor, (i3 & 134217728) != 0 ? null : titleFont, (i3 & 268435456) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemCategory a(ItemCategory itemCategory, List list, List list2, Footer footer, SuffixCallout suffixCallout, CategoryGridStyle categoryGridStyle, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, ItemCategoryCreative itemCategoryCreative, ItemCategoryCreative itemCategoryCreative2, OOSTile oOSTile, Masthead masthead, Analytics analytics, DotScrollBar dotScrollBar, ScrollAnchor scrollAnchor, TitleFont titleFont, ByteString byteString) {
        String str = itemCategory.title;
        String str2 = itemCategory.subtitle;
        boolean z = itemCategory.collapse;
        CategoryType categoryType = itemCategory.type;
        int i2 = itemCategory.visible_item_count;
        boolean z2 = itemCategory.show_outside_panel;
        String str3 = itemCategory.subtitle_color;
        String str4 = itemCategory.parent_type;
        String str5 = itemCategory.image;
        String str6 = itemCategory.category_id;
        WidgetType widgetType = itemCategory.widget_type;
        String str7 = itemCategory.scroll_identifier;
        String str8 = itemCategory.description;
        itemCategory.getClass();
        return new ItemCategory(str, str2, list, z, list2, categoryType, i2, footer, z2, suffixCallout, str3, str4, str5, str6, widgetType, categoryGridStyle, headerStyle, separatorStyle, itemCategoryCreative, itemCategoryCreative2, str7, oOSTile, masthead, analytics, str8, dotScrollBar, scrollAnchor, titleFont, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getItems$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCategory)) {
            return false;
        }
        ItemCategory itemCategory = (ItemCategory) obj;
        return Intrinsics.e(unknownFields(), itemCategory.unknownFields()) && Intrinsics.e(this.title, itemCategory.title) && Intrinsics.e(this.subtitle, itemCategory.subtitle) && Intrinsics.e(this.items, itemCategory.items) && this.collapse == itemCategory.collapse && Intrinsics.e(this.item_cards, itemCategory.item_cards) && Intrinsics.e(this.type, itemCategory.type) && this.visible_item_count == itemCategory.visible_item_count && Intrinsics.e(this.footer, itemCategory.footer) && this.show_outside_panel == itemCategory.show_outside_panel && Intrinsics.e(this.subtitle_suffix, itemCategory.subtitle_suffix) && Intrinsics.e(this.subtitle_color, itemCategory.subtitle_color) && Intrinsics.e(this.parent_type, itemCategory.parent_type) && Intrinsics.e(this.image, itemCategory.image) && Intrinsics.e(this.category_id, itemCategory.category_id) && Intrinsics.e(this.widget_type, itemCategory.widget_type) && Intrinsics.e(this.category_style, itemCategory.category_style) && Intrinsics.e(this.header_style, itemCategory.header_style) && Intrinsics.e(this.divider_style, itemCategory.divider_style) && Intrinsics.e(this.title_creative, itemCategory.title_creative) && Intrinsics.e(this.subtitle_creative, itemCategory.subtitle_creative) && Intrinsics.e(this.scroll_identifier, itemCategory.scroll_identifier) && Intrinsics.e(this.oos_tile, itemCategory.oos_tile) && Intrinsics.e(this.masthead, itemCategory.masthead) && Intrinsics.e(this.analytics, itemCategory.analytics) && Intrinsics.e(this.description, itemCategory.description) && Intrinsics.e(this.dot_scroll_bar, itemCategory.dot_scroll_bar) && Intrinsics.e(this.scroll_anchor, itemCategory.scroll_anchor) && Intrinsics.e(this.title_font, itemCategory.title_font);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getCategory_id() {
        return this.category_id;
    }

    public final CategoryGridStyle getCategory_style() {
        return this.category_style;
    }

    public final boolean getCollapse() {
        return this.collapse;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final Layout.SeparatorConfig.SeparatorStyle getDivider_style() {
        return this.divider_style;
    }

    public final DotScrollBar getDot_scroll_bar() {
        return this.dot_scroll_bar;
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final Header.HeaderStyle getHeader_style() {
        return this.header_style;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final List<Card> getItem_cards() {
        return this.item_cards;
    }

    @NotNull
    public final List<ItemCategoryItem> getItems() {
        return this.items;
    }

    public final Masthead getMasthead() {
        return this.masthead;
    }

    public final OOSTile getOos_tile() {
        return this.oos_tile;
    }

    @NotNull
    public final String getParent_type() {
        return this.parent_type;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    @NotNull
    public final String getScroll_identifier() {
        return this.scroll_identifier;
    }

    public final boolean getShow_outside_panel() {
        return this.show_outside_panel;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getSubtitle_color() {
        return this.subtitle_color;
    }

    public final ItemCategoryCreative getSubtitle_creative() {
        return this.subtitle_creative;
    }

    public final SuffixCallout getSubtitle_suffix() {
        return this.subtitle_suffix;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final ItemCategoryCreative getTitle_creative() {
        return this.title_creative;
    }

    public final TitleFont getTitle_font() {
        return this.title_font;
    }

    @NotNull
    public final CategoryType getType() {
        return this.type;
    }

    public final int getVisible_item_count() {
        return this.visible_item_count;
    }

    @NotNull
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.visible_item_count, (this.type.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle), 37, this.items), 37, this.collapse), 37, this.item_cards)) * 37, 37);
        Footer footer = this.footer;
        int iC = defpackage.w.c((iB + (footer != null ? footer.hashCode() : 0)) * 37, 37, this.show_outside_panel);
        SuffixCallout suffixCallout = this.subtitle_suffix;
        int iHashCode = (this.widget_type.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((iC + (suffixCallout != null ? suffixCallout.hashCode() : 0)) * 37, 37, this.subtitle_color), 37, this.parent_type), 37, this.image), 37, this.category_id)) * 37;
        CategoryGridStyle categoryGridStyle = this.category_style;
        int iHashCode2 = (iHashCode + (categoryGridStyle != null ? categoryGridStyle.hashCode() : 0)) * 37;
        Header.HeaderStyle headerStyle = this.header_style;
        int iHashCode3 = (iHashCode2 + (headerStyle != null ? headerStyle.hashCode() : 0)) * 37;
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = this.divider_style;
        int iHashCode4 = (iHashCode3 + (separatorStyle != null ? separatorStyle.hashCode() : 0)) * 37;
        ItemCategoryCreative itemCategoryCreative = this.title_creative;
        int iHashCode5 = (iHashCode4 + (itemCategoryCreative != null ? itemCategoryCreative.hashCode() : 0)) * 37;
        ItemCategoryCreative itemCategoryCreative2 = this.subtitle_creative;
        int iB2 = defpackage.w.b((iHashCode5 + (itemCategoryCreative2 != null ? itemCategoryCreative2.hashCode() : 0)) * 37, 37, this.scroll_identifier);
        OOSTile oOSTile = this.oos_tile;
        int iHashCode6 = (iB2 + (oOSTile != null ? oOSTile.hashCode() : 0)) * 37;
        Masthead masthead = this.masthead;
        int iHashCode7 = (iHashCode6 + (masthead != null ? masthead.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iB3 = defpackage.w.b((iHashCode7 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.description);
        DotScrollBar dotScrollBar = this.dot_scroll_bar;
        int iHashCode8 = (iB3 + (dotScrollBar != null ? dotScrollBar.hashCode() : 0)) * 37;
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode9 = (iHashCode8 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        TitleFont titleFont = this.title_font;
        int iHashCode10 = iHashCode9 + (titleFont != null ? titleFont.hashCode() : 0);
        this.hashCode = iHashCode10;
        return iHashCode10;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        com.appsflyer.internal.k.y("collapse=", arrayList, this.collapse);
        if (!this.item_cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item_cards=", arrayList, this.item_cards);
        }
        arrayList.add("type=" + this.type);
        com.appsflyer.internal.k.q(this.visible_item_count, "visible_item_count=", arrayList);
        Footer footer = this.footer;
        if (footer != null) {
            arrayList.add("footer=" + footer);
        }
        com.appsflyer.internal.k.y("show_outside_panel=", arrayList, this.show_outside_panel);
        SuffixCallout suffixCallout = this.subtitle_suffix;
        if (suffixCallout != null) {
            arrayList.add("subtitle_suffix=" + suffixCallout);
        }
        com.google.android.gms.internal.ads.a.v("subtitle_color=", Internal.sanitize(this.subtitle_color), arrayList);
        com.google.android.gms.internal.ads.a.v("parent_type=", Internal.sanitize(this.parent_type), arrayList);
        com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
        com.google.android.gms.internal.ads.a.v("category_id=", Internal.sanitize(this.category_id), arrayList);
        arrayList.add("widget_type=" + this.widget_type);
        CategoryGridStyle categoryGridStyle = this.category_style;
        if (categoryGridStyle != null) {
            arrayList.add("category_style=" + categoryGridStyle);
        }
        Header.HeaderStyle headerStyle = this.header_style;
        if (headerStyle != null) {
            arrayList.add("header_style=" + headerStyle);
        }
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = this.divider_style;
        if (separatorStyle != null) {
            arrayList.add("divider_style=" + separatorStyle);
        }
        ItemCategoryCreative itemCategoryCreative = this.title_creative;
        if (itemCategoryCreative != null) {
            arrayList.add("title_creative=" + itemCategoryCreative);
        }
        ItemCategoryCreative itemCategoryCreative2 = this.subtitle_creative;
        if (itemCategoryCreative2 != null) {
            arrayList.add("subtitle_creative=" + itemCategoryCreative2);
        }
        com.google.android.gms.internal.ads.a.v("scroll_identifier=", Internal.sanitize(this.scroll_identifier), arrayList);
        OOSTile oOSTile = this.oos_tile;
        if (oOSTile != null) {
            arrayList.add("oos_tile=" + oOSTile);
        }
        Masthead masthead = this.masthead;
        if (masthead != null) {
            arrayList.add("masthead=" + masthead);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        DotScrollBar dotScrollBar = this.dot_scroll_bar;
        if (dotScrollBar != null) {
            arrayList.add("dot_scroll_bar=" + dotScrollBar);
        }
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        TitleFont titleFont = this.title_font;
        if (titleFont != null) {
            arrayList.add("title_font=" + titleFont);
        }
        return CollectionsKt.b0(arrayList, ", ", "ItemCategory{", "}", null, 56);
    }

    public ItemCategory() {
        this(null, null, null, false, null, null, 0, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 536870911, null);
    }

    public ItemCategory(@NotNull String str, @NotNull String str2, @NotNull List<ItemCategoryItem> list, boolean z, @NotNull List<Card> list2, @NotNull CategoryType categoryType, int i2, Footer footer, boolean z2, SuffixCallout suffixCallout, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull WidgetType widgetType, CategoryGridStyle categoryGridStyle, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, ItemCategoryCreative itemCategoryCreative, ItemCategoryCreative itemCategoryCreative2, @NotNull String str7, OOSTile oOSTile, Masthead masthead, Analytics analytics, @NotNull String str8, DotScrollBar dotScrollBar, ScrollAnchor scrollAnchor, TitleFont titleFont, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subtitle = str2;
        this.collapse = z;
        this.type = categoryType;
        this.visible_item_count = i2;
        this.footer = footer;
        this.show_outside_panel = z2;
        this.subtitle_suffix = suffixCallout;
        this.subtitle_color = str3;
        this.parent_type = str4;
        this.image = str5;
        this.category_id = str6;
        this.widget_type = widgetType;
        this.category_style = categoryGridStyle;
        this.header_style = headerStyle;
        this.divider_style = separatorStyle;
        this.title_creative = itemCategoryCreative;
        this.subtitle_creative = itemCategoryCreative2;
        this.scroll_identifier = str7;
        this.oos_tile = oOSTile;
        this.masthead = masthead;
        this.analytics = analytics;
        this.description = str8;
        this.dot_scroll_bar = dotScrollBar;
        this.scroll_anchor = scrollAnchor;
        this.title_font = titleFont;
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list);
        this.item_cards = Internal.immutableCopyOf("item_cards", list2);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;", "Lcom/squareup/wire/Message;", "", "", "font_image_url", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getFont_image_url", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TitleFont extends Message {

        @NotNull
        public static final ProtoAdapter<TitleFont> ADAPTER = new v5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TitleFont.class), "type.googleapis.com/swiggy.presentation.food.v2.ItemCategory.TitleFont", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final ContainerStyle container_style;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "fontImageUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String font_image_url;

        public /* synthetic */ TitleFont(String str, ContainerStyle containerStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : containerStyle, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static TitleFont a(TitleFont titleFont, ContainerStyle containerStyle, ByteString byteString) {
            String str = titleFont.font_image_url;
            titleFont.getClass();
            return new TitleFont(str, containerStyle, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TitleFont)) {
                return false;
            }
            TitleFont titleFont = (TitleFont) obj;
            return Intrinsics.e(unknownFields(), titleFont.unknownFields()) && Intrinsics.e(this.font_image_url, titleFont.font_image_url) && Intrinsics.e(this.container_style, titleFont.container_style);
        }

        public final ContainerStyle getContainer_style() {
            return this.container_style;
        }

        @NotNull
        public final String getFont_image_url() {
            return this.font_image_url;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.font_image_url);
            ContainerStyle containerStyle = this.container_style;
            int iHashCode = iB + (containerStyle != null ? containerStyle.hashCode() : 0);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.google.android.gms.internal.ads.a.v("font_image_url=", Internal.sanitize(this.font_image_url), arrayList);
            ContainerStyle containerStyle = this.container_style;
            if (containerStyle != null) {
                com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "TitleFont{", "}", null, 56);
        }

        public TitleFont() {
            this(null, null, null, 7, null);
        }

        public TitleFont(@NotNull String str, ContainerStyle containerStyle, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.font_image_url = str;
            this.container_style = containerStyle;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCategory$ItemCategoryItem;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/MenuItem;", "dish", "Lcom/swiggy/presentation/food/v2/Dish;", "regular_dish", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/MenuItem;Lcom/swiggy/presentation/food/v2/Dish;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/MenuItem;", "getDish", "()Lcom/swiggy/presentation/food/v2/MenuItem;", "Lcom/swiggy/presentation/food/v2/Dish;", "getRegular_dish", "()Lcom/swiggy/presentation/food/v2/Dish;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ItemCategoryItem extends Message {

        @NotNull
        public static final ProtoAdapter<ItemCategoryItem> ADAPTER = new u5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemCategoryItem.class), "type.googleapis.com/swiggy.presentation.food.v2.ItemCategory.ItemCategoryItem", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.MenuItem#ADAPTER", oneofName = "cards", schemaIndex = 0, tag = 1)
        private final MenuItem dish;

        @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", jsonName = "regularDish", oneofName = "cards", schemaIndex = 1, tag = 2)
        private final Dish regular_dish;

        public ItemCategoryItem(MenuItem menuItem, Dish dish, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.dish = menuItem;
            this.regular_dish = dish;
            if (Internal.countNonNull(menuItem, dish) <= 1) {
                return;
            }
            com.google.gson.internal.c.t("At most one of dish, regular_dish may be non-null");
            throw null;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ItemCategoryItem)) {
                return false;
            }
            ItemCategoryItem itemCategoryItem = (ItemCategoryItem) obj;
            return Intrinsics.e(unknownFields(), itemCategoryItem.unknownFields()) && Intrinsics.e(this.dish, itemCategoryItem.dish) && Intrinsics.e(this.regular_dish, itemCategoryItem.regular_dish);
        }

        public final MenuItem getDish() {
            return this.dish;
        }

        public final Dish getRegular_dish() {
            return this.regular_dish;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            MenuItem menuItem = this.dish;
            int iHashCode2 = (iHashCode + (menuItem != null ? menuItem.hashCode() : 0)) * 37;
            Dish dish = this.regular_dish;
            int iHashCode3 = iHashCode2 + (dish != null ? dish.hashCode() : 0);
            this.hashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            MenuItem menuItem = this.dish;
            if (menuItem != null) {
                arrayList.add("dish=" + menuItem);
            }
            Dish dish = this.regular_dish;
            if (dish != null) {
                arrayList.add("regular_dish=" + dish);
            }
            return CollectionsKt.b0(arrayList, ", ", "ItemCategoryItem{", "}", null, 56);
        }

        public /* synthetic */ ItemCategoryItem(MenuItem menuItem, Dish dish, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : menuItem, (i2 & 2) != 0 ? null : dish, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public ItemCategoryItem() {
            this(null, null, null, 7, null);
        }
    }
}
