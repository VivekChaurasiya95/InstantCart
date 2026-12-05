package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.presentation.food.v2.Style;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B_\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/SimilarDinersoneRestaurants;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/dinersone/v1/DinersoneRestaurant;", "restaurants", "", CollectionLinkProcessor.THEME, "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "collection_id", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "reference_restaurant_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/WidgetType;Lcom/swiggy/presentation/food/v2/Style;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "getCollection_id", "getWidget_id", "getReference_restaurant_id", "Ljava/util/List;", "getRestaurants", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SimilarDinersoneRestaurants extends Message {

    @NotNull
    public static final ProtoAdapter<SimilarDinersoneRestaurants> ADAPTER = new g3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SimilarDinersoneRestaurants.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.SimilarDinersoneRestaurants", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "referenceRestaurantId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String reference_restaurant_id;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DinersoneRestaurant#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<DinersoneRestaurant> restaurants;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Style style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final WidgetType widget_type;

    public SimilarDinersoneRestaurants(List list, String str, WidgetType widgetType, Style style, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 8) != 0 ? null : style, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static SimilarDinersoneRestaurants a(SimilarDinersoneRestaurants similarDinersoneRestaurants, List list, Style style, ByteString byteString) {
        String str = similarDinersoneRestaurants.theme;
        WidgetType widgetType = similarDinersoneRestaurants.widget_type;
        String str2 = similarDinersoneRestaurants.collection_id;
        String str3 = similarDinersoneRestaurants.widget_id;
        String str4 = similarDinersoneRestaurants.reference_restaurant_id;
        similarDinersoneRestaurants.getClass();
        return new SimilarDinersoneRestaurants(list, str, widgetType, style, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SimilarDinersoneRestaurants)) {
            return false;
        }
        SimilarDinersoneRestaurants similarDinersoneRestaurants = (SimilarDinersoneRestaurants) obj;
        return Intrinsics.e(unknownFields(), similarDinersoneRestaurants.unknownFields()) && Intrinsics.e(this.restaurants, similarDinersoneRestaurants.restaurants) && Intrinsics.e(this.theme, similarDinersoneRestaurants.theme) && Intrinsics.e(this.widget_type, similarDinersoneRestaurants.widget_type) && Intrinsics.e(this.style, similarDinersoneRestaurants.style) && Intrinsics.e(this.collection_id, similarDinersoneRestaurants.collection_id) && Intrinsics.e(this.widget_id, similarDinersoneRestaurants.widget_id) && Intrinsics.e(this.reference_restaurant_id, similarDinersoneRestaurants.reference_restaurant_id);
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    @NotNull
    public final String getReference_restaurant_id() {
        return this.reference_restaurant_id;
    }

    @NotNull
    public final List<DinersoneRestaurant> getRestaurants() {
        return this.restaurants;
    }

    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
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
        int iHashCode = (this.widget_type.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.restaurants), 37, this.theme)) * 37;
        Style style = this.style;
        int iHashCode2 = this.reference_restaurant_id.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode + (style != null ? style.hashCode() : 0)) * 37, 37, this.collection_id), 37, this.widget_id);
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
        if (!this.restaurants.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("restaurants=", arrayList, this.restaurants);
        }
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        arrayList.add("widget_type=" + this.widget_type);
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        com.google.android.gms.internal.ads.a.v("reference_restaurant_id=", Internal.sanitize(this.reference_restaurant_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "SimilarDinersoneRestaurants{", "}", null, 56);
    }

    public SimilarDinersoneRestaurants() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public SimilarDinersoneRestaurants(@NotNull List<DinersoneRestaurant> list, @NotNull String str, @NotNull WidgetType widgetType, Style style, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme = str;
        this.widget_type = widgetType;
        this.style = style;
        this.collection_id = str2;
        this.widget_id = str3;
        this.reference_restaurant_id = str4;
        this.restaurants = Internal.immutableCopyOf("restaurants", list);
    }
}
