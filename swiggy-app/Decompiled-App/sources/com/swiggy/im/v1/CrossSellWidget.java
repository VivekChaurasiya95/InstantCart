package com.swiggy.im.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Layout;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(Bq\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b#\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b'\u0010&¨\u0006)"}, d2 = {"Lcom/swiggy/im/v1/CrossSellWidget;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "Lcom/swiggy/im/v1/CrossSellWidget$Category;", in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, "Lcom/swiggy/im/v1/Item;", FirebaseAnalytics.Param.ITEMS, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "view_type", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "collection_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;Lcom/swiggy/gandalf/widgets/v2/Layout;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getWidget_id", "Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/ItemCollectionCard$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "getCollection_id", "Ljava/util/List;", "getCategories", "()Ljava/util/List;", "getItems", "Category", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CrossSellWidget extends Message {

    @NotNull
    public static final ProtoAdapter<CrossSellWidget> ADAPTER = new y(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CrossSellWidget.class), "type.googleapis.com/swiggy.im.v1.CrossSellWidget", Syntax.PROTO_3, null, "swiggy/im/v1/cross_sell_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.im.v1.CrossSellWidget$Category#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<Category> categories;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.im.v1.Item#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<Item> items;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Layout layout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.im.v1.ItemCollectionCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final ItemCollectionCard.ViewType view_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String widget_id;

    public CrossSellWidget(String str, Analytics analytics, List list, List list2, String str2, ItemCollectionCard.ViewType viewType, Layout layout, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? EmptyList.f87280a : list2, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 64) != 0 ? null : layout, (i2 & 128) != 0 ? "" : str3, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static CrossSellWidget a(CrossSellWidget crossSellWidget, Analytics analytics, List list, List list2, Layout layout, ByteString byteString) {
        String str = crossSellWidget.title;
        String str2 = crossSellWidget.widget_id;
        ItemCollectionCard.ViewType viewType = crossSellWidget.view_type;
        String str3 = crossSellWidget.collection_id;
        crossSellWidget.getClass();
        return new CrossSellWidget(str, analytics, list, list2, str2, viewType, layout, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CrossSellWidget)) {
            return false;
        }
        CrossSellWidget crossSellWidget = (CrossSellWidget) obj;
        return Intrinsics.e(unknownFields(), crossSellWidget.unknownFields()) && Intrinsics.e(this.title, crossSellWidget.title) && Intrinsics.e(this.analytics, crossSellWidget.analytics) && Intrinsics.e(this.categories, crossSellWidget.categories) && Intrinsics.e(this.items, crossSellWidget.items) && Intrinsics.e(this.widget_id, crossSellWidget.widget_id) && Intrinsics.e(this.view_type, crossSellWidget.view_type) && Intrinsics.e(this.layout, crossSellWidget.layout) && Intrinsics.e(this.collection_id, crossSellWidget.collection_id);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<Category> getCategories() {
        return this.categories;
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    @NotNull
    public final List<Item> getItems() {
        return this.items;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ItemCollectionCard.ViewType getView_type() {
        return this.view_type;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title);
        Analytics analytics = this.analytics;
        int iHashCode = (this.view_type.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iB + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.categories), 37, this.items), 37, this.widget_id)) * 37;
        Layout layout = this.layout;
        int iHashCode2 = this.collection_id.hashCode() + ((iHashCode + (layout != null ? layout.hashCode() : 0)) * 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        if (!this.categories.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("categories=", arrayList, this.categories);
        }
        if (!this.items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("items=", arrayList, this.items);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        arrayList.add("view_type=" + this.view_type);
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "CrossSellWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/CrossSellWidget$Category;", "Lcom/squareup/wire/Message;", "", "", "category", "image_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getCategory", "()Ljava/lang/String;", "getImage_id", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Category extends Message {

        @NotNull
        public static final ProtoAdapter<Category> ADAPTER = new x(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Category.class), "type.googleapis.com/swiggy.im.v1.CrossSellWidget.Category", Syntax.PROTO_3, null, "swiggy/im/v1/cross_sell_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String category;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String image_id;

        public /* synthetic */ Category(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Category a(Category category, ByteString byteString) {
            String str = category.category;
            String str2 = category.image_id;
            category.getClass();
            return new Category(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Category)) {
                return false;
            }
            Category category = (Category) obj;
            return Intrinsics.e(unknownFields(), category.unknownFields()) && Intrinsics.e(this.category, category.category) && Intrinsics.e(this.image_id, category.image_id);
        }

        @NotNull
        public final String getCategory() {
            return this.category;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.image_id.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.category);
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
            com.google.android.gms.internal.ads.a.v("category=", Internal.sanitize(this.category), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Category{", "}", null, 56);
        }

        public Category() {
            this(null, null, null, 7, null);
        }

        public Category(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.category = str;
            this.image_id = str2;
        }
    }

    public CrossSellWidget() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public CrossSellWidget(@NotNull String str, Analytics analytics, @NotNull List<Category> list, @NotNull List<Item> list2, @NotNull String str2, @NotNull ItemCollectionCard.ViewType viewType, Layout layout, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.analytics = analytics;
        this.widget_id = str2;
        this.view_type = viewType;
        this.layout = layout;
        this.collection_id = str3;
        this.categories = Internal.immutableCopyOf(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, list);
        this.items = Internal.immutableCopyOf(FirebaseAnalytics.Param.ITEMS, list2);
    }
}
