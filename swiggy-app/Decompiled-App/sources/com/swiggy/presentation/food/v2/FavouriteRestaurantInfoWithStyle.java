package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*Bc\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R\"\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Restaurant;", "restaurants", "", CollectionLinkProcessor.THEME, "Lcom/swiggy/presentation/food/v2/WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "collection_id", "Lcom/swiggy/presentation/food/v2/CreativeStyles;", "creative_styles", "Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle$Explore;", "explore", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/WidgetType;Lcom/swiggy/presentation/food/v2/Style;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/CreativeStyles;Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle$Explore;Lokio/ByteString;)V", "Ljava/lang/String;", "getTheme", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/WidgetType;", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "getCollection_id", "Lcom/swiggy/presentation/food/v2/CreativeStyles;", "getCreative_styles", "()Lcom/swiggy/presentation/food/v2/CreativeStyles;", "getCreative_styles$annotations", "()V", "Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle$Explore;", "getExplore", "()Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle$Explore;", "Ljava/util/List;", "getRestaurants", "()Ljava/util/List;", "Explore", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FavouriteRestaurantInfoWithStyle extends Message {

    @NotNull
    public static final ProtoAdapter<FavouriteRestaurantInfoWithStyle> ADAPTER = new f4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FavouriteRestaurantInfoWithStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.FavouriteRestaurantInfoWithStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collectionId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String collection_id;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CreativeStyles#ADAPTER", jsonName = "creativeStyles", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final CreativeStyles creative_styles;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FavouriteRestaurantInfoWithStyle$Explore#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Explore explore;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Restaurant> restaurants;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Style style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.swiggy.presentation.food.v2.WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final WidgetType widget_type;

    public FavouriteRestaurantInfoWithStyle(List list, String str, WidgetType widgetType, Style style, String str2, CreativeStyles creativeStyles, Explore explore, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 8) != 0 ? null : style, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? null : creativeStyles, (i2 & 64) != 0 ? null : explore, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static FavouriteRestaurantInfoWithStyle a(FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle, List list, Style style, CreativeStyles creativeStyles, Explore explore, ByteString byteString) {
        String str = favouriteRestaurantInfoWithStyle.theme;
        WidgetType widgetType = favouriteRestaurantInfoWithStyle.widget_type;
        String str2 = favouriteRestaurantInfoWithStyle.collection_id;
        favouriteRestaurantInfoWithStyle.getClass();
        return new FavouriteRestaurantInfoWithStyle(list, str, widgetType, style, str2, creativeStyles, explore, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getCreative_styles$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FavouriteRestaurantInfoWithStyle)) {
            return false;
        }
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle = (FavouriteRestaurantInfoWithStyle) obj;
        return Intrinsics.e(unknownFields(), favouriteRestaurantInfoWithStyle.unknownFields()) && Intrinsics.e(this.restaurants, favouriteRestaurantInfoWithStyle.restaurants) && Intrinsics.e(this.theme, favouriteRestaurantInfoWithStyle.theme) && Intrinsics.e(this.widget_type, favouriteRestaurantInfoWithStyle.widget_type) && Intrinsics.e(this.style, favouriteRestaurantInfoWithStyle.style) && Intrinsics.e(this.collection_id, favouriteRestaurantInfoWithStyle.collection_id) && Intrinsics.e(this.creative_styles, favouriteRestaurantInfoWithStyle.creative_styles) && Intrinsics.e(this.explore, favouriteRestaurantInfoWithStyle.explore);
    }

    @NotNull
    public final String getCollection_id() {
        return this.collection_id;
    }

    public final CreativeStyles getCreative_styles() {
        return this.creative_styles;
    }

    public final Explore getExplore() {
        return this.explore;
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
        int iHashCode = (this.widget_type.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.restaurants), 37, this.theme)) * 37;
        Style style = this.style;
        int iB = defpackage.w.b((iHashCode + (style != null ? style.hashCode() : 0)) * 37, 37, this.collection_id);
        CreativeStyles creativeStyles = this.creative_styles;
        int iHashCode2 = (iB + (creativeStyles != null ? creativeStyles.hashCode() : 0)) * 37;
        Explore explore = this.explore;
        int iHashCode3 = iHashCode2 + (explore != null ? explore.hashCode() : 0);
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
        arrayList.add("widget_type=" + this.widget_type);
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        com.google.android.gms.internal.ads.a.v("collection_id=", Internal.sanitize(this.collection_id), arrayList);
        CreativeStyles creativeStyles = this.creative_styles;
        if (creativeStyles != null) {
            arrayList.add("creative_styles=" + creativeStyles);
        }
        Explore explore = this.explore;
        if (explore != null) {
            arrayList.add("explore=" + explore);
        }
        return CollectionsKt.b0(arrayList, ", ", "FavouriteRestaurantInfoWithStyle{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/FavouriteRestaurantInfoWithStyle$Explore;", "Lcom/squareup/wire/Message;", "", "", "", "image_ids", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/util/List;", "getImage_ids", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Explore extends Message {

        @NotNull
        public static final ProtoAdapter<Explore> ADAPTER = new g4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Explore.class), "type.googleapis.com/swiggy.presentation.food.v2.FavouriteRestaurantInfoWithStyle.Explore", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta cta;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageIds", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<String> image_ids;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String text;

        public Explore(List list, String str, Cta cta, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public static Explore a(Explore explore, Cta cta, ByteString byteString) {
            List<String> list = explore.image_ids;
            String str = explore.text;
            explore.getClass();
            return new Explore(list, str, cta, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Explore)) {
                return false;
            }
            Explore explore = (Explore) obj;
            return Intrinsics.e(unknownFields(), explore.unknownFields()) && Intrinsics.e(this.image_ids, explore.image_ids) && Intrinsics.e(this.text, explore.text) && Intrinsics.e(this.cta, explore.cta);
        }

        public final Cta getCta() {
            return this.cta;
        }

        @NotNull
        public final List<String> getImage_ids() {
            return this.image_ids;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.image_ids), 37, this.text);
            Cta cta = this.cta;
            int iHashCode = iB + (cta != null ? cta.hashCode() : 0);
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
            if (!this.image_ids.isEmpty()) {
                com.google.android.gms.internal.ads.a.v("image_ids=", Internal.sanitize(this.image_ids), arrayList);
            }
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            Cta cta = this.cta;
            if (cta != null) {
                com.appsflyer.internal.k.u("cta=", cta, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "Explore{", "}", null, 56);
        }

        public Explore() {
            this(null, null, null, null, 15, null);
        }

        public Explore(@NotNull List<String> list, @NotNull String str, Cta cta, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.cta = cta;
            this.image_ids = Internal.immutableCopyOf("image_ids", list);
        }
    }

    public FavouriteRestaurantInfoWithStyle() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public FavouriteRestaurantInfoWithStyle(@NotNull List<Restaurant> list, @NotNull String str, @NotNull WidgetType widgetType, Style style, @NotNull String str2, CreativeStyles creativeStyles, Explore explore, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme = str;
        this.widget_type = widgetType;
        this.style = style;
        this.collection_id = str2;
        this.creative_styles = creativeStyles;
        this.explore = explore;
        this.restaurants = Internal.immutableCopyOf("restaurants", list);
    }
}
