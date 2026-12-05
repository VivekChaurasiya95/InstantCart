package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b\u000b\u0010 R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0010\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b'\u0010\u001eR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/swiggy/presentation/food/v2/DishGroup;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/Restaurant;", "restaurant", "", "Lcom/swiggy/presentation/food/v2/Dish;", "dishes", "", "id", "", "is_menu_visitable", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "dish_srp_offer_variant_type", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "dish_group_view_type", "dish_group_title", "Lcom/swiggy/presentation/food/v2/Explore;", "explore", "Lcom/swiggy/presentation/food/v2/HeaderAction;", "header_action", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/Restaurant;Ljava/util/List;Ljava/lang/String;ZLcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;Lcom/swiggy/presentation/food/v2/DishGroupViewType;Ljava/lang/String;Lcom/swiggy/presentation/food/v2/Explore;Lcom/swiggy/presentation/food/v2/HeaderAction;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Restaurant;", "getRestaurant", "()Lcom/swiggy/presentation/food/v2/Restaurant;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Z", "()Z", "Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "getDish_srp_offer_variant_type", "()Lcom/swiggy/presentation/food/v2/DishSRPOfferVariantType;", "Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "getDish_group_view_type", "()Lcom/swiggy/presentation/food/v2/DishGroupViewType;", "getDish_group_title", "Lcom/swiggy/presentation/food/v2/Explore;", "getExplore", "()Lcom/swiggy/presentation/food/v2/Explore;", "Lcom/swiggy/presentation/food/v2/HeaderAction;", "getHeader_action", "()Lcom/swiggy/presentation/food/v2/HeaderAction;", "Ljava/util/List;", "getDishes", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DishGroup extends Message {

    @NotNull
    public static final ProtoAdapter<DishGroup> ADAPTER = new c3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DishGroup.class), "type.googleapis.com/swiggy.presentation.food.v2.DishGroup", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish_group.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dishGroupTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String dish_group_title;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishGroupViewType#ADAPTER", jsonName = "dishGroupViewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final DishGroupViewType dish_group_view_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishSRPOfferVariantType#ADAPTER", jsonName = "dishSrpOfferVariantType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final DishSRPOfferVariantType dish_srp_offer_variant_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Dish> dishes;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Explore#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Explore explore;

    @WireField(adapter = "com.swiggy.presentation.food.v2.HeaderAction#ADAPTER", jsonName = "headerAction", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final HeaderAction header_action;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isMenuVisitable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_menu_visitable;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Restaurant restaurant;

    public DishGroup(Restaurant restaurant, List list, String str, boolean z, DishSRPOfferVariantType dishSRPOfferVariantType, DishGroupViewType dishGroupViewType, String str2, Explore explore, HeaderAction headerAction, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : restaurant, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? DishSRPOfferVariantType.DISH_SRP_OFFER_VARIANT_TYPE_INVALID.INSTANCE : dishSRPOfferVariantType, (i2 & 32) != 0 ? DishGroupViewType.DISH_GROUP_VIEW_TYPE_INVALID.INSTANCE : dishGroupViewType, (i2 & 64) != 0 ? "" : str2, (i2 & 128) != 0 ? null : explore, (i2 & 256) != 0 ? null : headerAction, (i2 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static DishGroup a(DishGroup dishGroup, Restaurant restaurant, List list, Explore explore, HeaderAction headerAction, ByteString byteString) {
        String str = dishGroup.id;
        boolean z = dishGroup.is_menu_visitable;
        DishSRPOfferVariantType dishSRPOfferVariantType = dishGroup.dish_srp_offer_variant_type;
        DishGroupViewType dishGroupViewType = dishGroup.dish_group_view_type;
        String str2 = dishGroup.dish_group_title;
        dishGroup.getClass();
        return new DishGroup(restaurant, list, str, z, dishSRPOfferVariantType, dishGroupViewType, str2, explore, headerAction, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DishGroup)) {
            return false;
        }
        DishGroup dishGroup = (DishGroup) obj;
        return Intrinsics.e(unknownFields(), dishGroup.unknownFields()) && Intrinsics.e(this.restaurant, dishGroup.restaurant) && Intrinsics.e(this.dishes, dishGroup.dishes) && Intrinsics.e(this.id, dishGroup.id) && this.is_menu_visitable == dishGroup.is_menu_visitable && Intrinsics.e(this.dish_srp_offer_variant_type, dishGroup.dish_srp_offer_variant_type) && Intrinsics.e(this.dish_group_view_type, dishGroup.dish_group_view_type) && Intrinsics.e(this.dish_group_title, dishGroup.dish_group_title) && Intrinsics.e(this.explore, dishGroup.explore) && Intrinsics.e(this.header_action, dishGroup.header_action);
    }

    @NotNull
    public final String getDish_group_title() {
        return this.dish_group_title;
    }

    @NotNull
    public final DishGroupViewType getDish_group_view_type() {
        return this.dish_group_view_type;
    }

    @NotNull
    public final DishSRPOfferVariantType getDish_srp_offer_variant_type() {
        return this.dish_srp_offer_variant_type;
    }

    @NotNull
    public final List<Dish> getDishes() {
        return this.dishes;
    }

    public final Explore getExplore() {
        return this.explore;
    }

    public final HeaderAction getHeader_action() {
        return this.header_action;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Restaurant getRestaurant() {
        return this.restaurant;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Restaurant restaurant = this.restaurant;
        int iB = defpackage.w.b((this.dish_group_view_type.hashCode() + ((this.dish_srp_offer_variant_type.hashCode() + defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.d((iHashCode + (restaurant != null ? restaurant.hashCode() : 0)) * 37, 37, this.dishes), 37, this.id), 37, this.is_menu_visitable)) * 37)) * 37, 37, this.dish_group_title);
        Explore explore = this.explore;
        int iHashCode2 = (iB + (explore != null ? explore.hashCode() : 0)) * 37;
        HeaderAction headerAction = this.header_action;
        int iHashCode3 = iHashCode2 + (headerAction != null ? headerAction.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_menu_visitable, reason: from getter */
    public final boolean getIs_menu_visitable() {
        return this.is_menu_visitable;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        Restaurant restaurant = this.restaurant;
        if (restaurant != null) {
            arrayList.add("restaurant=" + restaurant);
        }
        if (!this.dishes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dishes=", arrayList, this.dishes);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.y("is_menu_visitable=", arrayList, this.is_menu_visitable);
        arrayList.add("dish_srp_offer_variant_type=" + this.dish_srp_offer_variant_type);
        arrayList.add("dish_group_view_type=" + this.dish_group_view_type);
        com.google.android.gms.internal.ads.a.v("dish_group_title=", Internal.sanitize(this.dish_group_title), arrayList);
        Explore explore = this.explore;
        if (explore != null) {
            arrayList.add("explore=" + explore);
        }
        HeaderAction headerAction = this.header_action;
        if (headerAction != null) {
            arrayList.add("header_action=" + headerAction);
        }
        return CollectionsKt.b0(arrayList, ", ", "DishGroup{", "}", null, 56);
    }

    public DishGroup() {
        this(null, null, null, false, null, null, null, null, null, null, 1023, null);
    }

    public DishGroup(Restaurant restaurant, @NotNull List<Dish> list, @NotNull String str, boolean z, @NotNull DishSRPOfferVariantType dishSRPOfferVariantType, @NotNull DishGroupViewType dishGroupViewType, @NotNull String str2, Explore explore, HeaderAction headerAction, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.restaurant = restaurant;
        this.id = str;
        this.is_menu_visitable = z;
        this.dish_srp_offer_variant_type = dishSRPOfferVariantType;
        this.dish_group_view_type = dishGroupViewType;
        this.dish_group_title = str2;
        this.explore = explore;
        this.header_action = headerAction;
        this.dishes = Internal.immutableCopyOf("dishes", list);
    }
}
