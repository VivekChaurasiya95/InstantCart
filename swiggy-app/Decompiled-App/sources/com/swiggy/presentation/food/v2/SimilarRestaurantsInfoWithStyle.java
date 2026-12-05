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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\f\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010!R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/swiggy/presentation/food/v2/SimilarRestaurantsInfoWithStyle;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Restaurant;", "restaurants", "", CollectionLinkProcessor.THEME, "collection_id", "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lcom/swiggy/presentation/food/v2/CreativeStyles;", "creative_styles", "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/WidgetType;Lcom/swiggy/presentation/food/v2/CreativeStyles;Lcom/swiggy/presentation/food/v2/Style;Lokio/ByteString;)V", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "getCollection_id", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "Lcom/swiggy/presentation/food/v2/CreativeStyles;", "getCreative_styles", "()Lcom/swiggy/presentation/food/v2/CreativeStyles;", "getCreative_styles$annotations", "()V", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "Ljava/util/List;", "getRestaurants", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SimilarRestaurantsInfoWithStyle extends Message {

    @NotNull
    public static final ProtoAdapter<SimilarRestaurantsInfoWithStyle> ADAPTER = new gb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SimilarRestaurantsInfoWithStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.SimilarRestaurantsInfoWithStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CreativeStyles#ADAPTER", jsonName = "creativeStyles", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final CreativeStyles creative_styles;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Restaurant> restaurants;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Style style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final WidgetType widget_type;

    public SimilarRestaurantsInfoWithStyle(List list, String str, String str2, WidgetType widgetType, CreativeStyles creativeStyles, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 16) != 0 ? null : creativeStyles, (i2 & 32) != 0 ? null : style, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static SimilarRestaurantsInfoWithStyle a(SimilarRestaurantsInfoWithStyle similarRestaurantsInfoWithStyle, List list, CreativeStyles creativeStyles, Style style, ByteString byteString) {
        String str = similarRestaurantsInfoWithStyle.theme;
        String str2 = similarRestaurantsInfoWithStyle.collection_id;
        WidgetType widgetType = similarRestaurantsInfoWithStyle.widget_type;
        similarRestaurantsInfoWithStyle.getClass();
        return new SimilarRestaurantsInfoWithStyle(list, str, str2, widgetType, creativeStyles, style, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getCreative_styles$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SimilarRestaurantsInfoWithStyle)) {
            return false;
        }
        SimilarRestaurantsInfoWithStyle similarRestaurantsInfoWithStyle = (SimilarRestaurantsInfoWithStyle) obj;
        return Intrinsics.e(unknownFields(), similarRestaurantsInfoWithStyle.unknownFields()) && Intrinsics.e(this.restaurants, similarRestaurantsInfoWithStyle.restaurants) && Intrinsics.e(this.theme, similarRestaurantsInfoWithStyle.theme) && Intrinsics.e(this.collection_id, similarRestaurantsInfoWithStyle.collection_id) && Intrinsics.e(this.widget_type, similarRestaurantsInfoWithStyle.widget_type) && Intrinsics.e(this.creative_styles, similarRestaurantsInfoWithStyle.creative_styles) && Intrinsics.e(this.style, similarRestaurantsInfoWithStyle.style);
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    public final CreativeStyles getCreative_styles() {
        return this.creative_styles;
    }

    @NotNull
    public final List<Restaurant> getRestaurants() {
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
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.widget_type.hashCode() + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.restaurants), 37, this.theme), 37, this.collection_id)) * 37;
        CreativeStyles creativeStyles = this.creative_styles;
        int iHashCode2 = (iHashCode + (creativeStyles != null ? creativeStyles.hashCode() : 0)) * 37;
        Style style = this.style;
        int iHashCode3 = iHashCode2 + (style != null ? style.hashCode() : 0);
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
        if (!this.restaurants.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("restaurants=", arrayList, this.restaurants);
        }
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        arrayList.add("widget_type=" + this.widget_type);
        CreativeStyles creativeStyles = this.creative_styles;
        if (creativeStyles != null) {
            arrayList.add("creative_styles=" + creativeStyles);
        }
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        return CollectionsKt.b0(arrayList, ", ", "SimilarRestaurantsInfoWithStyle{", "}", null, 56);
    }

    public SimilarRestaurantsInfoWithStyle() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public SimilarRestaurantsInfoWithStyle(@NotNull List<Restaurant> list, @NotNull String str, @NotNull String str2, @NotNull WidgetType widgetType, CreativeStyles creativeStyles, Style style, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme = str;
        this.collection_id = str2;
        this.widget_type = widgetType;
        this.creative_styles = creativeStyles;
        this.style = style;
        this.restaurants = Internal.immutableCopyOf("restaurants", list);
    }
}
