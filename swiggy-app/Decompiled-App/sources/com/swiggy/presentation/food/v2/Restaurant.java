package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00011Bo\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b'\u0010(R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010)\u0012\u0004\b,\u0010-\u001a\u0004\b*\u0010+R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010.\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/swiggy/presentation/food/v2/Restaurant;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/RestaurantInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/presentation/food/v2/RestaurantCtaWithParams;", "cta_with_params", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/presentation/food/v2/GroupCartInfo;", "group_cart_info", "Lcom/swiggy/presentation/food/v2/Restaurant$DishStyle;", "dish_style", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/RestaurantInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/RestaurantCtaWithParams;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/GroupCartInfo;Lcom/swiggy/presentation/food/v2/Restaurant$DishStyle;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/RestaurantInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/RestaurantInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/food/v2/RestaurantCtaWithParams;", "getCta_with_params", "()Lcom/swiggy/presentation/food/v2/RestaurantCtaWithParams;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/GroupCartInfo;", "getGroup_cart_info", "()Lcom/swiggy/presentation/food/v2/GroupCartInfo;", "Lcom/swiggy/presentation/food/v2/Restaurant$DishStyle;", "getDish_style", "()Lcom/swiggy/presentation/food/v2/Restaurant$DishStyle;", "getDish_style$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "DishStyle", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Restaurant extends Message {

    @NotNull
    public static final ProtoAdapter<Restaurant> ADAPTER = new q9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Restaurant.class), "type.googleapis.com/swiggy.presentation.food.v2.Restaurant", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantCtaWithParams#ADAPTER", jsonName = "ctaWithParams", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final RestaurantCtaWithParams cta_with_params;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant$DishStyle#ADAPTER", jsonName = "dishStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final DishStyle dish_style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.GroupCartInfo#ADAPTER", jsonName = "groupCartInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final GroupCartInfo group_cart_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final RestaurantInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Layout.Theme widget_theme;

    public /* synthetic */ Restaurant(RestaurantInfo restaurantInfo, Analytics analytics, Cta cta, RestaurantCtaWithParams restaurantCtaWithParams, String str, GroupCartInfo groupCartInfo, DishStyle dishStyle, Layout.Theme theme, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : restaurantInfo, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : restaurantCtaWithParams, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? null : groupCartInfo, (i2 & 64) != 0 ? null : dishStyle, (i2 & 128) != 0 ? null : theme, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static Restaurant a(Restaurant restaurant, RestaurantInfo restaurantInfo, Analytics analytics, Cta cta, RestaurantCtaWithParams restaurantCtaWithParams, GroupCartInfo groupCartInfo, DishStyle dishStyle, Layout.Theme theme, ByteString byteString) {
        String str = restaurant.widget_id;
        restaurant.getClass();
        return new Restaurant(restaurantInfo, analytics, cta, restaurantCtaWithParams, str, groupCartInfo, dishStyle, theme, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getDish_style$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Restaurant)) {
            return false;
        }
        Restaurant restaurant = (Restaurant) obj;
        return Intrinsics.e(unknownFields(), restaurant.unknownFields()) && Intrinsics.e(this.info, restaurant.info) && Intrinsics.e(this.analytics, restaurant.analytics) && Intrinsics.e(this.cta, restaurant.cta) && Intrinsics.e(this.cta_with_params, restaurant.cta_with_params) && Intrinsics.e(this.widget_id, restaurant.widget_id) && Intrinsics.e(this.group_cart_info, restaurant.group_cart_info) && Intrinsics.e(this.dish_style, restaurant.dish_style) && Intrinsics.e(this.widget_theme, restaurant.widget_theme);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final RestaurantCtaWithParams getCta_with_params() {
        return this.cta_with_params;
    }

    public final DishStyle getDish_style() {
        return this.dish_style;
    }

    public final GroupCartInfo getGroup_cart_info() {
        return this.group_cart_info;
    }

    public final RestaurantInfo getInfo() {
        return this.info;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final Layout.Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        RestaurantInfo restaurantInfo = this.info;
        int iHashCode2 = (iHashCode + (restaurantInfo != null ? restaurantInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = (iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37;
        RestaurantCtaWithParams restaurantCtaWithParams = this.cta_with_params;
        int iB = defpackage.w.b((iHashCode4 + (restaurantCtaWithParams != null ? restaurantCtaWithParams.hashCode() : 0)) * 37, 37, this.widget_id);
        GroupCartInfo groupCartInfo = this.group_cart_info;
        int iHashCode5 = (iB + (groupCartInfo != null ? groupCartInfo.hashCode() : 0)) * 37;
        DishStyle dishStyle = this.dish_style;
        int iHashCode6 = (iHashCode5 + (dishStyle != null ? dishStyle.hashCode() : 0)) * 37;
        Layout.Theme theme = this.widget_theme;
        int iHashCode7 = iHashCode6 + (theme != null ? theme.hashCode() : 0);
        this.hashCode = iHashCode7;
        return iHashCode7;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        RestaurantInfo restaurantInfo = this.info;
        if (restaurantInfo != null) {
            arrayList.add("info=" + restaurantInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        RestaurantCtaWithParams restaurantCtaWithParams = this.cta_with_params;
        if (restaurantCtaWithParams != null) {
            arrayList.add("cta_with_params=" + restaurantCtaWithParams);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        GroupCartInfo groupCartInfo = this.group_cart_info;
        if (groupCartInfo != null) {
            arrayList.add("group_cart_info=" + groupCartInfo);
        }
        DishStyle dishStyle = this.dish_style;
        if (dishStyle != null) {
            arrayList.add("dish_style=" + dishStyle);
        }
        Layout.Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        return CollectionsKt.b0(arrayList, ", ", "Restaurant{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/Restaurant$DishStyle;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/Restaurant$DishStyle$SocialMarkerStyle;", "social_marker_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getSocial_marker_style", "()Ljava/util/List;", "SocialMarkerStyle", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DishStyle extends Message {

        @NotNull
        public static final ProtoAdapter<DishStyle> ADAPTER = new r9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.Restaurant.DishStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant$DishStyle$SocialMarkerStyle#ADAPTER", jsonName = "socialMarkerStyle", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<SocialMarkerStyle> social_marker_style;

        public DishStyle(List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DishStyle)) {
                return false;
            }
            DishStyle dishStyle = (DishStyle) obj;
            return Intrinsics.e(unknownFields(), dishStyle.unknownFields()) && Intrinsics.e(this.social_marker_style, dishStyle.social_marker_style);
        }

        @NotNull
        public final List<SocialMarkerStyle> getSocial_marker_style() {
            return this.social_marker_style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.social_marker_style.hashCode() + (unknownFields().hashCode() * 37);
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
            if (!this.social_marker_style.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("social_marker_style=", arrayList, this.social_marker_style);
            }
            return CollectionsKt.b0(arrayList, ", ", "DishStyle{", "}", null, 56);
        }

        public DishStyle() {
            this(null, null, 3, null);
        }

        public DishStyle(@NotNull List<SocialMarkerStyle> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.social_marker_style = Internal.immutableCopyOf("social_marker_style", list);
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/Restaurant$DishStyle$SocialMarkerStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "social_marker_type", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "gradient", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "text_style", "text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/SocialMarkerType;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LinearGradient;Lcom/swiggy/gandalf/widgets/v2/FontName;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "getSocial_marker_type", "()Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "getGradient", "()Lcom/swiggy/gandalf/widgets/v2/LinearGradient;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getText_style", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getText_color", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class SocialMarkerStyle extends Message {

            @NotNull
            public static final ProtoAdapter<SocialMarkerStyle> ADAPTER = new s9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SocialMarkerStyle.class), "type.googleapis.com/swiggy.presentation.food.v2.Restaurant.DishStyle.SocialMarkerStyle", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LinearGradient#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final LinearGradient gradient;

            @WireField(adapter = "com.swiggy.presentation.food.v2.SocialMarkerType#ADAPTER", jsonName = "socialMarkerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final SocialMarkerType social_marker_type;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            @NotNull
            private final String text_color;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "textStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final FontName text_style;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            @NotNull
            private final String title;

            public /* synthetic */ SocialMarkerStyle(SocialMarkerType socialMarkerType, String str, LinearGradient linearGradient, FontName fontName, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE : socialMarkerType, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : linearGradient, (i2 & 8) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i2 & 16) != 0 ? "" : str2, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
            }

            public static SocialMarkerStyle a(SocialMarkerStyle socialMarkerStyle, LinearGradient linearGradient, ByteString byteString) {
                SocialMarkerType socialMarkerType = socialMarkerStyle.social_marker_type;
                String str = socialMarkerStyle.title;
                FontName fontName = socialMarkerStyle.text_style;
                String str2 = socialMarkerStyle.text_color;
                socialMarkerStyle.getClass();
                return new SocialMarkerStyle(socialMarkerType, str, linearGradient, fontName, str2, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SocialMarkerStyle)) {
                    return false;
                }
                SocialMarkerStyle socialMarkerStyle = (SocialMarkerStyle) obj;
                return Intrinsics.e(unknownFields(), socialMarkerStyle.unknownFields()) && Intrinsics.e(this.social_marker_type, socialMarkerStyle.social_marker_type) && Intrinsics.e(this.title, socialMarkerStyle.title) && Intrinsics.e(this.gradient, socialMarkerStyle.gradient) && Intrinsics.e(this.text_style, socialMarkerStyle.text_style) && Intrinsics.e(this.text_color, socialMarkerStyle.text_color);
            }

            public final LinearGradient getGradient() {
                return this.gradient;
            }

            @NotNull
            public final SocialMarkerType getSocial_marker_type() {
                return this.social_marker_type;
            }

            @NotNull
            public final String getText_color() {
                return this.text_color;
            }

            @NotNull
            public final FontName getText_style() {
                return this.text_style;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iB = defpackage.w.b((this.social_marker_type.hashCode() + (unknownFields().hashCode() * 37)) * 37, 37, this.title);
                LinearGradient linearGradient = this.gradient;
                int iHashCode = this.text_color.hashCode() + com.swiggy.assure.v1.x0.a(this.text_style, (iB + (linearGradient != null ? linearGradient.hashCode() : 0)) * 37, 37);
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
                arrayList.add("social_marker_type=" + this.social_marker_type);
                com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
                LinearGradient linearGradient = this.gradient;
                if (linearGradient != null) {
                    com.appsflyer.internal.k.w("gradient=", linearGradient, arrayList);
                }
                com.google.android.gms.internal.ads.a.s("text_style=", this.text_style, arrayList);
                com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "SocialMarkerStyle{", "}", null, 56);
            }

            public SocialMarkerStyle() {
                this(null, null, null, null, null, null, 63, null);
            }

            public SocialMarkerStyle(@NotNull SocialMarkerType socialMarkerType, @NotNull String str, LinearGradient linearGradient, @NotNull FontName fontName, @NotNull String str2, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.social_marker_type = socialMarkerType;
                this.title = str;
                this.gradient = linearGradient;
                this.text_style = fontName;
                this.text_color = str2;
            }
        }
    }

    public Restaurant() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public Restaurant(RestaurantInfo restaurantInfo, Analytics analytics, Cta cta, RestaurantCtaWithParams restaurantCtaWithParams, @NotNull String str, GroupCartInfo groupCartInfo, DishStyle dishStyle, Layout.Theme theme, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = restaurantInfo;
        this.analytics = analytics;
        this.cta = cta;
        this.cta_with_params = restaurantCtaWithParams;
        this.widget_id = str;
        this.group_cart_info = groupCartInfo;
        this.dish_style = dishStyle;
        this.widget_theme = theme;
    }
}
