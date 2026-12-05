package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0089\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\"\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b#\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0010\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b*\u0010&R\u001a\u0010\u0011\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b+\u0010&R\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010/\u001a\u0004\b0\u00101R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/swiggy/presentation/food/v2/ItemCollectionWidget;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "Lcom/swiggy/presentation/food/v2/ItemCollection;", "item_collection", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget;", "facet_widget", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "collection_id", "", "collapse_threshold", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "total_restaurant_count", "total_dish_count", "", "cross_sell_enabled", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget;Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/presentation/food/v2/WidgetType;IIZLcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget;", "getFacet_widget", "()Lcom/swiggy/gandalf/widgets/v2/InlineViewFilterSortWidget;", "getFacet_widget$annotations", "()V", "getWidget_id", "getCollection_id", "I", "getCollapse_threshold", "()I", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "getTotal_restaurant_count", "getTotal_dish_count", "Z", "getCross_sell_enabled", "()Z", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Ljava/util/List;", "getItem_collection", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemCollectionWidget extends Message {

    @NotNull
    public static final ProtoAdapter<ItemCollectionWidget> ADAPTER = new z5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemCollectionWidget.class), "type.googleapis.com/swiggy.presentation.food.v2.ItemCollectionWidget", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant_item_collection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "collapseThreshold", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int collapse_threshold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "crossSellEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean cross_sell_enabled;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget#ADAPTER", jsonName = "facetWidget", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final InlineViewFilterSortWidget facet_widget;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ItemCollection#ADAPTER", jsonName = "itemCollection", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<ItemCollection> item_collection;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final ImageInfoLayoutCard.ItemStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "totalDishCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final int total_dish_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "totalRestaurantCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int total_restaurant_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final WidgetType widget_type;

    public ItemCollectionWidget(String str, List list, InlineViewFilterSortWidget inlineViewFilterSortWidget, String str2, String str3, int i2, WidgetType widgetType, int i3, int i4, boolean z, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? EmptyList.f87280a : list, (i5 & 4) != 0 ? null : inlineViewFilterSortWidget, (i5 & 8) != 0 ? "" : str2, (i5 & 16) == 0 ? str3 : "", (i5 & 32) != 0 ? 0 : i2, (i5 & 64) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i5 & 128) != 0 ? 0 : i3, (i5 & 256) != 0 ? 0 : i4, (i5 & 512) == 0 ? z : false, (i5 & 1024) == 0 ? itemStyle : null, (i5 & Barcode.FORMAT_PDF417) != 0 ? ByteString.f88811d : byteString);
    }

    public static ItemCollectionWidget a(ItemCollectionWidget itemCollectionWidget, List list, InlineViewFilterSortWidget inlineViewFilterSortWidget, ImageInfoLayoutCard.ItemStyle itemStyle, ByteString byteString) {
        String str = itemCollectionWidget.title;
        String str2 = itemCollectionWidget.widget_id;
        String str3 = itemCollectionWidget.collection_id;
        int i2 = itemCollectionWidget.collapse_threshold;
        WidgetType widgetType = itemCollectionWidget.widget_type;
        int i3 = itemCollectionWidget.total_restaurant_count;
        int i4 = itemCollectionWidget.total_dish_count;
        boolean z = itemCollectionWidget.cross_sell_enabled;
        itemCollectionWidget.getClass();
        return new ItemCollectionWidget(str, list, inlineViewFilterSortWidget, str2, str3, i2, widgetType, i3, i4, z, itemStyle, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getFacet_widget$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCollectionWidget)) {
            return false;
        }
        ItemCollectionWidget itemCollectionWidget = (ItemCollectionWidget) obj;
        return Intrinsics.e(unknownFields(), itemCollectionWidget.unknownFields()) && Intrinsics.e(this.title, itemCollectionWidget.title) && Intrinsics.e(this.item_collection, itemCollectionWidget.item_collection) && Intrinsics.e(this.facet_widget, itemCollectionWidget.facet_widget) && Intrinsics.e(this.widget_id, itemCollectionWidget.widget_id) && Intrinsics.e(this.collection_id, itemCollectionWidget.collection_id) && this.collapse_threshold == itemCollectionWidget.collapse_threshold && Intrinsics.e(this.widget_type, itemCollectionWidget.widget_type) && this.total_restaurant_count == itemCollectionWidget.total_restaurant_count && this.total_dish_count == itemCollectionWidget.total_dish_count && this.cross_sell_enabled == itemCollectionWidget.cross_sell_enabled && Intrinsics.e(this.style, itemCollectionWidget.style);
    }

    public final int getCollapse_threshold() {
        return this.collapse_threshold;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    public final boolean getCross_sell_enabled() {
        return this.cross_sell_enabled;
    }

    public final InlineViewFilterSortWidget getFacet_widget() {
        return this.facet_widget;
    }

    @NotNull
    public final List<ItemCollection> getItem_collection() {
        return this.item_collection;
    }

    public final ImageInfoLayoutCard.ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getTotal_dish_count() {
        return this.total_dish_count;
    }

    public final int getTotal_restaurant_count() {
        return this.total_restaurant_count;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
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
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.item_collection);
        InlineViewFilterSortWidget inlineViewFilterSortWidget = this.facet_widget;
        int iC = defpackage.w.c(androidx.camera.camera2.internal.l.b(this.total_dish_count, androidx.camera.camera2.internal.l.b(this.total_restaurant_count, (this.widget_type.hashCode() + androidx.camera.camera2.internal.l.b(this.collapse_threshold, defpackage.w.b(defpackage.w.b((iD + (inlineViewFilterSortWidget != null ? inlineViewFilterSortWidget.hashCode() : 0)) * 37, 37, this.widget_id), 37, this.collection_id), 37)) * 37, 37), 37), 37, this.cross_sell_enabled);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        int iHashCode = iC + (itemStyle != null ? itemStyle.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        if (!this.item_collection.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item_collection=", arrayList, this.item_collection);
        }
        InlineViewFilterSortWidget inlineViewFilterSortWidget = this.facet_widget;
        if (inlineViewFilterSortWidget != null) {
            arrayList.add("facet_widget=" + inlineViewFilterSortWidget);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        com.appsflyer.internal.k.q(this.collapse_threshold, "collapse_threshold=", arrayList);
        arrayList.add("widget_type=" + this.widget_type);
        com.appsflyer.internal.k.q(this.total_restaurant_count, "total_restaurant_count=", arrayList);
        com.appsflyer.internal.k.q(this.total_dish_count, "total_dish_count=", arrayList);
        com.appsflyer.internal.k.y("cross_sell_enabled=", arrayList, this.cross_sell_enabled);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ItemCollectionWidget{", "}", null, 56);
    }

    public ItemCollectionWidget() {
        this(null, null, null, null, null, 0, null, 0, 0, false, null, null, 4095, null);
    }

    public ItemCollectionWidget(@NotNull String str, @NotNull List<ItemCollection> list, InlineViewFilterSortWidget inlineViewFilterSortWidget, @NotNull String str2, @NotNull String str3, int i2, @NotNull WidgetType widgetType, int i3, int i4, boolean z, ImageInfoLayoutCard.ItemStyle itemStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.facet_widget = inlineViewFilterSortWidget;
        this.widget_id = str2;
        this.collection_id = str3;
        this.collapse_threshold = i2;
        this.widget_type = widgetType;
        this.total_restaurant_count = i3;
        this.total_dish_count = i4;
        this.cross_sell_enabled = z;
        this.style = itemStyle;
        this.item_collection = Internal.immutableCopyOf("item_collection", list);
    }
}
