package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¥\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\b\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b&\u0010%R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b'\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b)\u0010\u001eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b-\u0010\u001eR\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b.\u0010\u001eR\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0017\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010#\u001a\u0004\b2\u0010%R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SearchQueryList;", "Lcom/squareup/wire/Message;", "", "", "id", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "", "min_items_to_display", "max_items_to_display", "", "Lcom/swiggy/gandalf/widgets/v2/SearchItem;", "search_items", "subtitle", "highlight_pre_string", "highlight_post_string", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "leading_icon", "background_image", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "alignment", "row_count", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/WidgetType;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Alignment;ILokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/gandalf/widgets/v2/WidgetType;", "I", "getMin_items_to_display", "()I", "getMax_items_to_display", "getSubtitle", "getHighlight_pre_string", "getHighlight_post_string", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getLeading_icon", "getBackground_image", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/Alignment;", "getRow_count", "Ljava/util/List;", "getSearch_items", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SearchQueryList extends Message {

    @NotNull
    public static final ProtoAdapter<SearchQueryList> ADAPTER = new hl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SearchQueryList.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.SearchQueryList", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/search_query_list.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Alignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final Alignment alignment;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String highlight_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String highlight_pre_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leadingIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String leading_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxItemsToDisplay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int max_items_to_display;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minItemsToDisplay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int min_items_to_display;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "rowCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final int row_count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SearchItem#ADAPTER", jsonName = "searchItems", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<SearchItem> search_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final WidgetType widget_type;

    public SearchQueryList(String str, String str2, WidgetType widgetType, int i2, int i3, List list, String str3, String str4, String str5, Analytics analytics, String str6, String str7, Alignment alignment, int i4, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? "" : str2, (i5 & 4) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i5 & 8) != 0 ? 0 : i2, (i5 & 16) != 0 ? 0 : i3, (i5 & 32) != 0 ? EmptyList.f87280a : list, (i5 & 64) != 0 ? "" : str3, (i5 & 128) != 0 ? "" : str4, (i5 & 256) != 0 ? "" : str5, (i5 & 512) != 0 ? null : analytics, (i5 & 1024) != 0 ? "" : str6, (i5 & Barcode.FORMAT_PDF417) == 0 ? str7 : "", (i5 & 4096) != 0 ? Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i5 & 8192) == 0 ? i4 : 0, (i5 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static SearchQueryList a(SearchQueryList searchQueryList, List list, Analytics analytics, ByteString byteString) {
        String str = searchQueryList.id;
        String str2 = searchQueryList.title;
        WidgetType widgetType = searchQueryList.widget_type;
        int i2 = searchQueryList.min_items_to_display;
        int i3 = searchQueryList.max_items_to_display;
        String str3 = searchQueryList.subtitle;
        String str4 = searchQueryList.highlight_pre_string;
        String str5 = searchQueryList.highlight_post_string;
        String str6 = searchQueryList.leading_icon;
        String str7 = searchQueryList.background_image;
        Alignment alignment = searchQueryList.alignment;
        int i4 = searchQueryList.row_count;
        searchQueryList.getClass();
        return new SearchQueryList(str, str2, widgetType, i2, i3, list, str3, str4, str5, analytics, str6, str7, alignment, i4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SearchQueryList)) {
            return false;
        }
        SearchQueryList searchQueryList = (SearchQueryList) obj;
        return Intrinsics.e(unknownFields(), searchQueryList.unknownFields()) && Intrinsics.e(this.id, searchQueryList.id) && Intrinsics.e(this.title, searchQueryList.title) && Intrinsics.e(this.widget_type, searchQueryList.widget_type) && this.min_items_to_display == searchQueryList.min_items_to_display && this.max_items_to_display == searchQueryList.max_items_to_display && Intrinsics.e(this.search_items, searchQueryList.search_items) && Intrinsics.e(this.subtitle, searchQueryList.subtitle) && Intrinsics.e(this.highlight_pre_string, searchQueryList.highlight_pre_string) && Intrinsics.e(this.highlight_post_string, searchQueryList.highlight_post_string) && Intrinsics.e(this.analytics, searchQueryList.analytics) && Intrinsics.e(this.leading_icon, searchQueryList.leading_icon) && Intrinsics.e(this.background_image, searchQueryList.background_image) && Intrinsics.e(this.alignment, searchQueryList.alignment) && this.row_count == searchQueryList.row_count;
    }

    @NotNull
    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    @NotNull
    public final String getHighlight_post_string() {
        return this.highlight_post_string;
    }

    @NotNull
    public final String getHighlight_pre_string() {
        return this.highlight_pre_string;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLeading_icon() {
        return this.leading_icon;
    }

    public final int getMax_items_to_display() {
        return this.max_items_to_display;
    }

    public final int getMin_items_to_display() {
        return this.min_items_to_display;
    }

    public final int getRow_count() {
        return this.row_count;
    }

    @NotNull
    public final List<SearchItem> getSearch_items() {
        return this.search_items;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.max_items_to_display, androidx.camera.camera2.internal.l.b(this.min_items_to_display, (this.widget_type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.title)) * 37, 37), 37), 37, this.search_items), 37, this.subtitle), 37, this.highlight_pre_string), 37, this.highlight_post_string);
        Analytics analytics = this.analytics;
        int iHashCode = Integer.hashCode(this.row_count) + ((this.alignment.hashCode() + defpackage.w.b(defpackage.w.b((iB + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.leading_icon), 37, this.background_image)) * 37);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        arrayList.add("widget_type=" + this.widget_type);
        com.appsflyer.internal.k.q(this.min_items_to_display, "min_items_to_display=", arrayList);
        com.appsflyer.internal.k.q(this.max_items_to_display, "max_items_to_display=", arrayList);
        if (!this.search_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("search_items=", arrayList, this.search_items);
        }
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("highlight_pre_string=", Internal.sanitize(this.highlight_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("highlight_post_string=", Internal.sanitize(this.highlight_post_string), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("leading_icon=", Internal.sanitize(this.leading_icon), arrayList);
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        arrayList.add("alignment=" + this.alignment);
        com.appsflyer.internal.k.q(this.row_count, "row_count=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SearchQueryList{", "}", null, 56);
    }

    public SearchQueryList() {
        this(null, null, null, 0, 0, null, null, null, null, null, null, null, null, 0, null, 32767, null);
    }

    public SearchQueryList(@NotNull String str, @NotNull String str2, @NotNull WidgetType widgetType, int i2, int i3, @NotNull List<SearchItem> list, @NotNull String str3, @NotNull String str4, @NotNull String str5, Analytics analytics, @NotNull String str6, @NotNull String str7, @NotNull Alignment alignment, int i4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.title = str2;
        this.widget_type = widgetType;
        this.min_items_to_display = i2;
        this.max_items_to_display = i3;
        this.subtitle = str3;
        this.highlight_pre_string = str4;
        this.highlight_post_string = str5;
        this.analytics = analytics;
        this.leading_icon = str6;
        this.background_image = str7;
        this.alignment = alignment;
        this.row_count = i4;
        this.search_items = Internal.immutableCopyOf("search_items", list);
    }
}
