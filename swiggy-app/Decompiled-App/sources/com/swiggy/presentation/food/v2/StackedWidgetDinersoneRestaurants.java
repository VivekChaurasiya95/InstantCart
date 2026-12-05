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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurants;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/StackedWidgetDinersoneRestaurant;", "restaurants", "", CollectionLinkProcessor.THEME, "Lcom/swiggy/presentation/food/v2/StackedWidgetWidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "collection_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/StackedWidgetWidgetType;Lcom/swiggy/presentation/food/v2/Style;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/StackedWidgetWidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/StackedWidgetWidgetType;", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "getCollection_id", "Ljava/util/List;", "getRestaurants", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetDinersoneRestaurants extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetDinersoneRestaurants> ADAPTER = new ac(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetDinersoneRestaurants.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetDinersoneRestaurants", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetDinersoneRestaurant#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<StackedWidgetDinersoneRestaurant> restaurants;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Style style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetWidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final StackedWidgetWidgetType widget_type;

    public StackedWidgetDinersoneRestaurants(List list, String str, StackedWidgetWidgetType stackedWidgetWidgetType, Style style, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? StackedWidgetWidgetType.STACKED_WIDGET_WIDGET_TYPE_INVALID.INSTANCE : stackedWidgetWidgetType, (i2 & 8) != 0 ? null : style, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedWidgetDinersoneRestaurants a(StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants, List list, Style style, ByteString byteString) {
        String str = stackedWidgetDinersoneRestaurants.theme;
        StackedWidgetWidgetType stackedWidgetWidgetType = stackedWidgetDinersoneRestaurants.widget_type;
        String str2 = stackedWidgetDinersoneRestaurants.collection_id;
        stackedWidgetDinersoneRestaurants.getClass();
        return new StackedWidgetDinersoneRestaurants(list, str, stackedWidgetWidgetType, style, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetDinersoneRestaurants)) {
            return false;
        }
        StackedWidgetDinersoneRestaurants stackedWidgetDinersoneRestaurants = (StackedWidgetDinersoneRestaurants) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetDinersoneRestaurants.unknownFields()) && Intrinsics.e(this.restaurants, stackedWidgetDinersoneRestaurants.restaurants) && Intrinsics.e(this.theme, stackedWidgetDinersoneRestaurants.theme) && Intrinsics.e(this.widget_type, stackedWidgetDinersoneRestaurants.widget_type) && Intrinsics.e(this.style, stackedWidgetDinersoneRestaurants.style) && Intrinsics.e(this.collection_id, stackedWidgetDinersoneRestaurants.collection_id);
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    @NotNull
    public final List<StackedWidgetDinersoneRestaurant> getRestaurants() {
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
    public final StackedWidgetWidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.widget_type.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.restaurants), 37, this.theme)) * 37;
        Style style = this.style;
        int iHashCode2 = this.collection_id.hashCode() + ((iHashCode + (style != null ? style.hashCode() : 0)) * 37);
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
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetDinersoneRestaurants{", "}", null, 56);
    }

    public StackedWidgetDinersoneRestaurants(@NotNull List<StackedWidgetDinersoneRestaurant> list, @NotNull String str, @NotNull StackedWidgetWidgetType stackedWidgetWidgetType, Style style, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme = str;
        this.widget_type = stackedWidgetWidgetType;
        this.style = style;
        this.collection_id = str2;
        this.restaurants = Internal.immutableCopyOf("restaurants", list);
    }

    public StackedWidgetDinersoneRestaurants() {
        this(null, null, null, null, null, null, 63, null);
    }
}
