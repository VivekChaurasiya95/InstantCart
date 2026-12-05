package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Constants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000f\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u0004\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0005\u0010\u001cR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010&\u001a\u0004\b)\u0010(R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b*\u0010(R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b+\u0010(R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010&\u001a\u0004\b,\u0010(R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b-\u0010(R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u00100R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010.\u001a\u0004\b1\u00100¨\u00062"}, d2 = {"Lcom/swiggy/presentation/food/v2/MenuVegFilterAndBadge;", "Lcom/squareup/wire/Message;", "", "", "is_pure_veg", "is_pure_non_veg", "Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "badges", "", "Lcom/swiggy/presentation/food/v2/RestaurantAttributes;", Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, "Lcom/swiggy/presentation/food/v2/VegOnlyDetails;", "veg_only_details", "Lcom/swiggy/presentation/food/v2/ImageViewToggle;", "image_view_toggle", "Lcom/swiggy/presentation/food/v2/Filter;", "offers_filter", "top_rated_filter", "kids_category_filter", "veg_filter", "nonveg_filter", "bolt", "bxgy_offers_filter", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZLcom/swiggy/presentation/food/v2/RestaurantBadges;Ljava/util/List;Lcom/swiggy/presentation/food/v2/VegOnlyDetails;Lcom/swiggy/presentation/food/v2/ImageViewToggle;Lcom/swiggy/presentation/food/v2/Filter;Lcom/swiggy/presentation/food/v2/Filter;Lcom/swiggy/presentation/food/v2/Filter;Lcom/swiggy/presentation/food/v2/Filter;Lcom/swiggy/presentation/food/v2/Filter;Lcom/swiggy/presentation/food/v2/Filter;Ljava/util/List;Lokio/ByteString;)V", "Z", "()Z", "Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "getBadges", "()Lcom/swiggy/presentation/food/v2/RestaurantBadges;", "Lcom/swiggy/presentation/food/v2/VegOnlyDetails;", "getVeg_only_details", "()Lcom/swiggy/presentation/food/v2/VegOnlyDetails;", "Lcom/swiggy/presentation/food/v2/ImageViewToggle;", "getImage_view_toggle", "()Lcom/swiggy/presentation/food/v2/ImageViewToggle;", "Lcom/swiggy/presentation/food/v2/Filter;", "getOffers_filter", "()Lcom/swiggy/presentation/food/v2/Filter;", "getTop_rated_filter", "getKids_category_filter", "getVeg_filter", "getNonveg_filter", "getBolt", "Ljava/util/List;", "getAttributes", "()Ljava/util/List;", "getBxgy_offers_filter", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MenuVegFilterAndBadge extends Message {

    @NotNull
    public static final ProtoAdapter<MenuVegFilterAndBadge> ADAPTER = new h7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MenuVegFilterAndBadge.class), "type.googleapis.com/swiggy.presentation.food.v2.MenuVegFilterAndBadge", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_veg_filter_and_badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantAttributes#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<RestaurantAttributes> attributes;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantBadges#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final RestaurantBadges badges;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Filter bolt;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter#ADAPTER", jsonName = "bxgyOffersFilter", label = WireField.Label.REPEATED, schemaIndex = 12, tag = 13)
    @NotNull
    private final List<Filter> bxgy_offers_filter;

    @WireField(adapter = "com.swiggy.presentation.food.v2.ImageViewToggle#ADAPTER", jsonName = "imageViewToggle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ImageViewToggle image_view_toggle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPureNonVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean is_pure_non_veg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPureVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_pure_veg;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter#ADAPTER", jsonName = "kidsCategoryFilter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Filter kids_category_filter;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter#ADAPTER", jsonName = "nonvegFilter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Filter nonveg_filter;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter#ADAPTER", jsonName = "offersFilter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Filter offers_filter;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter#ADAPTER", jsonName = "topRatedFilter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Filter top_rated_filter;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Filter#ADAPTER", jsonName = "vegFilter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Filter veg_filter;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VegOnlyDetails#ADAPTER", jsonName = "vegOnlyDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final VegOnlyDetails veg_only_details;

    public MenuVegFilterAndBadge(boolean z, boolean z2, RestaurantBadges restaurantBadges, List list, VegOnlyDetails vegOnlyDetails, ImageViewToggle imageViewToggle, Filter filter, Filter filter2, Filter filter3, Filter filter4, Filter filter5, Filter filter6, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) == 0 ? z2 : false, (i2 & 4) != 0 ? null : restaurantBadges, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? null : vegOnlyDetails, (i2 & 32) != 0 ? null : imageViewToggle, (i2 & 64) != 0 ? null : filter, (i2 & 128) != 0 ? null : filter2, (i2 & 256) != 0 ? null : filter3, (i2 & 512) != 0 ? null : filter4, (i2 & 1024) != 0 ? null : filter5, (i2 & Barcode.FORMAT_PDF417) == 0 ? filter6 : null, (i2 & 4096) != 0 ? EmptyList.f87280a : list2, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static MenuVegFilterAndBadge a(MenuVegFilterAndBadge menuVegFilterAndBadge, RestaurantBadges restaurantBadges, List list, VegOnlyDetails vegOnlyDetails, ImageViewToggle imageViewToggle, Filter filter, Filter filter2, Filter filter3, Filter filter4, Filter filter5, Filter filter6, List list2, ByteString byteString) {
        boolean z = menuVegFilterAndBadge.is_pure_veg;
        boolean z2 = menuVegFilterAndBadge.is_pure_non_veg;
        menuVegFilterAndBadge.getClass();
        return new MenuVegFilterAndBadge(z, z2, restaurantBadges, list, vegOnlyDetails, imageViewToggle, filter, filter2, filter3, filter4, filter5, filter6, list2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MenuVegFilterAndBadge)) {
            return false;
        }
        MenuVegFilterAndBadge menuVegFilterAndBadge = (MenuVegFilterAndBadge) obj;
        return Intrinsics.e(unknownFields(), menuVegFilterAndBadge.unknownFields()) && this.is_pure_veg == menuVegFilterAndBadge.is_pure_veg && this.is_pure_non_veg == menuVegFilterAndBadge.is_pure_non_veg && Intrinsics.e(this.badges, menuVegFilterAndBadge.badges) && Intrinsics.e(this.attributes, menuVegFilterAndBadge.attributes) && Intrinsics.e(this.veg_only_details, menuVegFilterAndBadge.veg_only_details) && Intrinsics.e(this.image_view_toggle, menuVegFilterAndBadge.image_view_toggle) && Intrinsics.e(this.offers_filter, menuVegFilterAndBadge.offers_filter) && Intrinsics.e(this.top_rated_filter, menuVegFilterAndBadge.top_rated_filter) && Intrinsics.e(this.kids_category_filter, menuVegFilterAndBadge.kids_category_filter) && Intrinsics.e(this.veg_filter, menuVegFilterAndBadge.veg_filter) && Intrinsics.e(this.nonveg_filter, menuVegFilterAndBadge.nonveg_filter) && Intrinsics.e(this.bolt, menuVegFilterAndBadge.bolt) && Intrinsics.e(this.bxgy_offers_filter, menuVegFilterAndBadge.bxgy_offers_filter);
    }

    @NotNull
    public final List<RestaurantAttributes> getAttributes() {
        return this.attributes;
    }

    public final RestaurantBadges getBadges() {
        return this.badges;
    }

    public final Filter getBolt() {
        return this.bolt;
    }

    @NotNull
    public final List<Filter> getBxgy_offers_filter() {
        return this.bxgy_offers_filter;
    }

    public final ImageViewToggle getImage_view_toggle() {
        return this.image_view_toggle;
    }

    public final Filter getKids_category_filter() {
        return this.kids_category_filter;
    }

    public final Filter getNonveg_filter() {
        return this.nonveg_filter;
    }

    public final Filter getOffers_filter() {
        return this.offers_filter;
    }

    public final Filter getTop_rated_filter() {
        return this.top_rated_filter;
    }

    public final Filter getVeg_filter() {
        return this.veg_filter;
    }

    public final VegOnlyDetails getVeg_only_details() {
        return this.veg_only_details;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = defpackage.w.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_pure_veg), 37, this.is_pure_non_veg);
        RestaurantBadges restaurantBadges = this.badges;
        int iD = androidx.camera.camera2.internal.l.d((iC + (restaurantBadges != null ? restaurantBadges.hashCode() : 0)) * 37, 37, this.attributes);
        VegOnlyDetails vegOnlyDetails = this.veg_only_details;
        int iHashCode = (iD + (vegOnlyDetails != null ? vegOnlyDetails.hashCode() : 0)) * 37;
        ImageViewToggle imageViewToggle = this.image_view_toggle;
        int iHashCode2 = (iHashCode + (imageViewToggle != null ? imageViewToggle.hashCode() : 0)) * 37;
        Filter filter = this.offers_filter;
        int iHashCode3 = (iHashCode2 + (filter != null ? filter.hashCode() : 0)) * 37;
        Filter filter2 = this.top_rated_filter;
        int iHashCode4 = (iHashCode3 + (filter2 != null ? filter2.hashCode() : 0)) * 37;
        Filter filter3 = this.kids_category_filter;
        int iHashCode5 = (iHashCode4 + (filter3 != null ? filter3.hashCode() : 0)) * 37;
        Filter filter4 = this.veg_filter;
        int iHashCode6 = (iHashCode5 + (filter4 != null ? filter4.hashCode() : 0)) * 37;
        Filter filter5 = this.nonveg_filter;
        int iHashCode7 = (iHashCode6 + (filter5 != null ? filter5.hashCode() : 0)) * 37;
        Filter filter6 = this.bolt;
        int iHashCode8 = this.bxgy_offers_filter.hashCode() + ((iHashCode7 + (filter6 != null ? filter6.hashCode() : 0)) * 37);
        this.hashCode = iHashCode8;
        return iHashCode8;
    }

    /* JADX INFO: renamed from: is_pure_non_veg, reason: from getter */
    public final boolean getIs_pure_non_veg() {
        return this.is_pure_non_veg;
    }

    /* JADX INFO: renamed from: is_pure_veg, reason: from getter */
    public final boolean getIs_pure_veg() {
        return this.is_pure_veg;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_pure_veg=", arrayList, this.is_pure_veg);
        com.appsflyer.internal.k.y("is_pure_non_veg=", arrayList, this.is_pure_non_veg);
        RestaurantBadges restaurantBadges = this.badges;
        if (restaurantBadges != null) {
            arrayList.add("badges=" + restaurantBadges);
        }
        if (!this.attributes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w(Constants.SessionReplay.URL_ATTRIBUTES_PARAM, arrayList, this.attributes);
        }
        VegOnlyDetails vegOnlyDetails = this.veg_only_details;
        if (vegOnlyDetails != null) {
            arrayList.add("veg_only_details=" + vegOnlyDetails);
        }
        ImageViewToggle imageViewToggle = this.image_view_toggle;
        if (imageViewToggle != null) {
            arrayList.add("image_view_toggle=" + imageViewToggle);
        }
        Filter filter = this.offers_filter;
        if (filter != null) {
            arrayList.add("offers_filter=" + filter);
        }
        Filter filter2 = this.top_rated_filter;
        if (filter2 != null) {
            arrayList.add("top_rated_filter=" + filter2);
        }
        Filter filter3 = this.kids_category_filter;
        if (filter3 != null) {
            arrayList.add("kids_category_filter=" + filter3);
        }
        Filter filter4 = this.veg_filter;
        if (filter4 != null) {
            arrayList.add("veg_filter=" + filter4);
        }
        Filter filter5 = this.nonveg_filter;
        if (filter5 != null) {
            arrayList.add("nonveg_filter=" + filter5);
        }
        Filter filter6 = this.bolt;
        if (filter6 != null) {
            arrayList.add("bolt=" + filter6);
        }
        if (!this.bxgy_offers_filter.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("bxgy_offers_filter=", arrayList, this.bxgy_offers_filter);
        }
        return CollectionsKt.b0(arrayList, ", ", "MenuVegFilterAndBadge{", "}", null, 56);
    }

    public MenuVegFilterAndBadge() {
        this(false, false, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public MenuVegFilterAndBadge(boolean z, boolean z2, RestaurantBadges restaurantBadges, @NotNull List<RestaurantAttributes> list, VegOnlyDetails vegOnlyDetails, ImageViewToggle imageViewToggle, Filter filter, Filter filter2, Filter filter3, Filter filter4, Filter filter5, Filter filter6, @NotNull List<Filter> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_pure_veg = z;
        this.is_pure_non_veg = z2;
        this.badges = restaurantBadges;
        this.veg_only_details = vegOnlyDetails;
        this.image_view_toggle = imageViewToggle;
        this.offers_filter = filter;
        this.top_rated_filter = filter2;
        this.kids_category_filter = filter3;
        this.veg_filter = filter4;
        this.nonveg_filter = filter5;
        this.bolt = filter6;
        this.attributes = Internal.immutableCopyOf(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES, list);
        this.bxgy_offers_filter = Internal.immutableCopyOf("bxgy_offers_filter", list2);
    }
}
