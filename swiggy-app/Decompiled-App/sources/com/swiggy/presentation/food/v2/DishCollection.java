package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u000f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b!\u0010\u0019R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishCollection;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Dish;", "dishes", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "", CollectionLinkProcessor.THEME, "collection_id", "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "type", "scroll_identifier", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/presentation/food/v2/WidgetType;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Style;Lcom/swiggy/presentation/food/v2/DishCollectionType;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "getCollection_id", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "Lcom/swiggy/presentation/food/v2/DishCollectionType;", "getType", "()Lcom/swiggy/presentation/food/v2/DishCollectionType;", "getScroll_identifier", "Ljava/util/List;", "getDishes", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishCollection extends Message {

    @NotNull
    public static final ProtoAdapter<DishCollection> ADAPTER = new z2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishCollection.class), "type.googleapis.com/swiggy.presentation.food.v2.DishCollection", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish_collection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Dish> dishes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "scrollIdentifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String scroll_identifier;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Style style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishCollectionType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final DishCollectionType type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final WidgetType widget_type;

    public DishCollection(List list, WidgetType widgetType, String str, String str2, Style style, DishCollectionType dishCollectionType, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? null : style, (i2 & 32) != 0 ? DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE : dishCollectionType, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static DishCollection a(DishCollection dishCollection, List list, Style style, ByteString byteString) {
        WidgetType widgetType = dishCollection.widget_type;
        String str = dishCollection.theme;
        String str2 = dishCollection.collection_id;
        DishCollectionType dishCollectionType = dishCollection.type;
        String str3 = dishCollection.scroll_identifier;
        dishCollection.getClass();
        return new DishCollection(list, widgetType, str, str2, style, dishCollectionType, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DishCollection)) {
            return false;
        }
        DishCollection dishCollection = (DishCollection) obj;
        return Intrinsics.e(unknownFields(), dishCollection.unknownFields()) && Intrinsics.e(this.dishes, dishCollection.dishes) && Intrinsics.e(this.widget_type, dishCollection.widget_type) && Intrinsics.e(this.theme, dishCollection.theme) && Intrinsics.e(this.collection_id, dishCollection.collection_id) && Intrinsics.e(this.style, dishCollection.style) && Intrinsics.e(this.type, dishCollection.type) && Intrinsics.e(this.scroll_identifier, dishCollection.scroll_identifier);
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    @NotNull
    public final List<Dish> getDishes() {
        return this.dishes;
    }

    @NotNull
    public final String getScroll_identifier() {
        return this.scroll_identifier;
    }

    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final DishCollectionType getType() {
        return this.type;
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
        int iB = defpackage.w.b(defpackage.w.b((this.widget_type.hashCode() + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.dishes)) * 37, 37, this.theme), 37, this.collection_id);
        Style style = this.style;
        int iHashCode = this.scroll_identifier.hashCode() + ((this.type.hashCode() + ((iB + (style != null ? style.hashCode() : 0)) * 37)) * 37);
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
        if (!this.dishes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dishes=", arrayList, this.dishes);
        }
        arrayList.add("widget_type=" + this.widget_type);
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.v("scroll_identifier=", Internal.sanitize(this.scroll_identifier), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DishCollection{", "}", null, 56);
    }

    public DishCollection() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public DishCollection(@NotNull List<Dish> list, @NotNull WidgetType widgetType, @NotNull String str, @NotNull String str2, Style style, @NotNull DishCollectionType dishCollectionType, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_type = widgetType;
        this.theme = str;
        this.collection_id = str2;
        this.style = style;
        this.type = dishCollectionType;
        this.scroll_identifier = str3;
        this.dishes = Internal.immutableCopyOf("dishes", list);
    }
}
