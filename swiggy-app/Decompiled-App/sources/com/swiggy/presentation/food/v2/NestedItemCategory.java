package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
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
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÙ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b,\u0010+R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b-\u0010'R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b.\u0010'R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b/\u0010'R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00100\u001a\u0004\b1\u00102R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b6\u0010'R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00107\u001a\u0004\b8\u00109R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b@\u0010'R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010A\u001a\u0004\bB\u0010CR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010D\u001a\u0004\bE\u0010FR\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010G\u001a\u0004\bH\u0010IR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010J\u001a\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/swiggy/presentation/food/v2/NestedItemCategory;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "", "Lcom/swiggy/presentation/food/v2/ItemCategory;", in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, "", "collapse", "show_outside_panel", "parent_type", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "category_id", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "header_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "divider_style", "scroll_identifier", "Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "category_style", "Lcom/swiggy/presentation/food/v2/Masthead;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE_MASTHEAD, "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;", "title_font", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/CategoryGridStyle;Lcom/swiggy/presentation/food/v2/Masthead;Lcom/swiggy/presentation/food/v2/WidgetType;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "Z", "getCollapse", "()Z", "getShow_outside_panel", "getParent_type", "getImage", "getCategory_id", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "getHeader_style", "()Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "getDivider_style", "()Lcom/swiggy/gandalf/widgets/v2/Layout$SeparatorConfig$SeparatorStyle;", "getScroll_identifier", "Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "getCategory_style", "()Lcom/swiggy/presentation/food/v2/CategoryGridStyle;", "Lcom/swiggy/presentation/food/v2/Masthead;", "getMasthead", "()Lcom/swiggy/presentation/food/v2/Masthead;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;", "getTitle_font", "()Lcom/swiggy/presentation/food/v2/ItemCategory$TitleFont;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NestedItemCategory extends Message {

    @NotNull
    public static final ProtoAdapter<NestedItemCategory> ADAPTER = new n7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NestedItemCategory.class), "type.googleapis.com/swiggy.presentation.food.v2.NestedItemCategory", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/item_category.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemCategory#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<ItemCategory> categories;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "categoryId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String category_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CategoryGridStyle#ADAPTER", jsonName = "categoryStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final CategoryGridStyle category_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean collapse;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$SeparatorConfig$SeparatorStyle#ADAPTER", jsonName = "dividerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Layout.SeparatorConfig.SeparatorStyle divider_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header$HeaderStyle#ADAPTER", jsonName = "headerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Header.HeaderStyle header_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String image;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Masthead#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final Masthead masthead;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String parent_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrollIdentifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String scroll_identifier;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showOutsidePanel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean show_outside_panel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemCategory$TitleFont#ADAPTER", jsonName = "titleFont", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final ItemCategory.TitleFont title_font;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final WidgetType widget_type;

    public NestedItemCategory(String str, String str2, List list, boolean z, boolean z2, String str3, String str4, String str5, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, String str6, CategoryGridStyle categoryGridStyle, Masthead masthead, WidgetType widgetType, String str7, ScrollAnchor scrollAnchor, ItemCategory.TitleFont titleFont, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? false : z, (i2 & 16) == 0 ? z2 : false, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? null : headerStyle, (i2 & 512) != 0 ? null : separatorStyle, (i2 & 1024) != 0 ? "" : str6, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : categoryGridStyle, (i2 & 4096) != 0 ? null : masthead, (i2 & 8192) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 16384) == 0 ? str7 : "", (32768 & i2) != 0 ? null : scrollAnchor, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : titleFont, (i2 & 131072) != 0 ? null : analytics, (i2 & 262144) != 0 ? ByteString.f88811d : byteString);
    }

    public static NestedItemCategory a(NestedItemCategory nestedItemCategory, List list, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, CategoryGridStyle categoryGridStyle, Masthead masthead, ScrollAnchor scrollAnchor, ItemCategory.TitleFont titleFont, Analytics analytics, ByteString byteString) {
        String str = nestedItemCategory.title;
        String str2 = nestedItemCategory.subtitle;
        boolean z = nestedItemCategory.collapse;
        boolean z2 = nestedItemCategory.show_outside_panel;
        String str3 = nestedItemCategory.parent_type;
        String str4 = nestedItemCategory.image;
        String str5 = nestedItemCategory.category_id;
        String str6 = nestedItemCategory.scroll_identifier;
        WidgetType widgetType = nestedItemCategory.widget_type;
        String str7 = nestedItemCategory.description;
        nestedItemCategory.getClass();
        return new NestedItemCategory(str, str2, list, z, z2, str3, str4, str5, headerStyle, separatorStyle, str6, categoryGridStyle, masthead, widgetType, str7, scrollAnchor, titleFont, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NestedItemCategory)) {
            return false;
        }
        NestedItemCategory nestedItemCategory = (NestedItemCategory) obj;
        return Intrinsics.e(unknownFields(), nestedItemCategory.unknownFields()) && Intrinsics.e(this.title, nestedItemCategory.title) && Intrinsics.e(this.subtitle, nestedItemCategory.subtitle) && Intrinsics.e(this.categories, nestedItemCategory.categories) && this.collapse == nestedItemCategory.collapse && this.show_outside_panel == nestedItemCategory.show_outside_panel && Intrinsics.e(this.parent_type, nestedItemCategory.parent_type) && Intrinsics.e(this.image, nestedItemCategory.image) && Intrinsics.e(this.category_id, nestedItemCategory.category_id) && Intrinsics.e(this.header_style, nestedItemCategory.header_style) && Intrinsics.e(this.divider_style, nestedItemCategory.divider_style) && Intrinsics.e(this.scroll_identifier, nestedItemCategory.scroll_identifier) && Intrinsics.e(this.category_style, nestedItemCategory.category_style) && Intrinsics.e(this.masthead, nestedItemCategory.masthead) && Intrinsics.e(this.widget_type, nestedItemCategory.widget_type) && Intrinsics.e(this.description, nestedItemCategory.description) && Intrinsics.e(this.scroll_anchor, nestedItemCategory.scroll_anchor) && Intrinsics.e(this.title_font, nestedItemCategory.title_font) && Intrinsics.e(this.analytics, nestedItemCategory.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<ItemCategory> getCategories() {
        return this.categories;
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

    public final Header.HeaderStyle getHeader_style() {
        return this.header_style;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    public final Masthead getMasthead() {
        return this.masthead;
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
    public final String getTitle() {
        return this.title;
    }

    public final ItemCategory.TitleFont getTitle_font() {
        return this.title_font;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle), 37, this.categories), 37, this.collapse), 37, this.show_outside_panel), 37, this.parent_type), 37, this.image), 37, this.category_id);
        Header.HeaderStyle headerStyle = this.header_style;
        int iHashCode = (iB + (headerStyle != null ? headerStyle.hashCode() : 0)) * 37;
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = this.divider_style;
        int iB2 = defpackage.w.b((iHashCode + (separatorStyle != null ? separatorStyle.hashCode() : 0)) * 37, 37, this.scroll_identifier);
        CategoryGridStyle categoryGridStyle = this.category_style;
        int iHashCode2 = (iB2 + (categoryGridStyle != null ? categoryGridStyle.hashCode() : 0)) * 37;
        Masthead masthead = this.masthead;
        int iB3 = defpackage.w.b((this.widget_type.hashCode() + ((iHashCode2 + (masthead != null ? masthead.hashCode() : 0)) * 37)) * 37, 37, this.description);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode3 = (iB3 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        ItemCategory.TitleFont titleFont = this.title_font;
        int iHashCode4 = (iHashCode3 + (titleFont != null ? titleFont.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode5 = iHashCode4 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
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
        if (!this.categories.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("categories=", arrayList, this.categories);
        }
        com.appsflyer.internal.k.y("collapse=", arrayList, this.collapse);
        com.appsflyer.internal.k.y("show_outside_panel=", arrayList, this.show_outside_panel);
        com.google.android.gms.internal.ads.a.v("parent_type=", Internal.sanitize(this.parent_type), arrayList);
        com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
        com.google.android.gms.internal.ads.a.v("category_id=", Internal.sanitize(this.category_id), arrayList);
        Header.HeaderStyle headerStyle = this.header_style;
        if (headerStyle != null) {
            arrayList.add("header_style=" + headerStyle);
        }
        Layout.SeparatorConfig.SeparatorStyle separatorStyle = this.divider_style;
        if (separatorStyle != null) {
            arrayList.add("divider_style=" + separatorStyle);
        }
        com.google.android.gms.internal.ads.a.v("scroll_identifier=", Internal.sanitize(this.scroll_identifier), arrayList);
        CategoryGridStyle categoryGridStyle = this.category_style;
        if (categoryGridStyle != null) {
            arrayList.add("category_style=" + categoryGridStyle);
        }
        Masthead masthead = this.masthead;
        if (masthead != null) {
            arrayList.add("masthead=" + masthead);
        }
        arrayList.add("widget_type=" + this.widget_type);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        ItemCategory.TitleFont titleFont = this.title_font;
        if (titleFont != null) {
            arrayList.add("title_font=" + titleFont);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "NestedItemCategory{", "}", null, 56);
    }

    public NestedItemCategory() {
        this(null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 524287, null);
    }

    public NestedItemCategory(@NotNull String str, @NotNull String str2, @NotNull List<ItemCategory> list, boolean z, boolean z2, @NotNull String str3, @NotNull String str4, @NotNull String str5, Header.HeaderStyle headerStyle, Layout.SeparatorConfig.SeparatorStyle separatorStyle, @NotNull String str6, CategoryGridStyle categoryGridStyle, Masthead masthead, @NotNull WidgetType widgetType, @NotNull String str7, ScrollAnchor scrollAnchor, ItemCategory.TitleFont titleFont, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subtitle = str2;
        this.collapse = z;
        this.show_outside_panel = z2;
        this.parent_type = str3;
        this.image = str4;
        this.category_id = str5;
        this.header_style = headerStyle;
        this.divider_style = separatorStyle;
        this.scroll_identifier = str6;
        this.category_style = categoryGridStyle;
        this.masthead = masthead;
        this.widget_type = widgetType;
        this.description = str7;
        this.scroll_anchor = scrollAnchor;
        this.title_font = titleFont;
        this.analytics = analytics;
        this.categories = Internal.immutableCopyOf(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, list);
    }
}
