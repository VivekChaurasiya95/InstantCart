package com.swiggy.presentation.food.v2;

import com.google.type.Money;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/presentation/food/v2/Cart;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/Restaurant;", "restaurant", "", "Lcom/swiggy/presentation/food/v2/Dish;", "dishes", "Lcom/swiggy/presentation/food/v2/MarkerComms;", "explanation", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "accessibility", "", "items_count", "Lcom/google/type/Money;", "items_total_price", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/Restaurant;Ljava/util/List;Lcom/swiggy/presentation/food/v2/MarkerComms;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;ILcom/google/type/Money;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Restaurant;", "getRestaurant", "()Lcom/swiggy/presentation/food/v2/Restaurant;", "Lcom/swiggy/presentation/food/v2/MarkerComms;", "getExplanation", "()Lcom/swiggy/presentation/food/v2/MarkerComms;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "getAccessibility", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$Accessibility;", "I", "getItems_count", "()I", "Lcom/google/type/Money;", "getItems_total_price", "()Lcom/google/type/Money;", "Ljava/util/List;", "getDishes", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Cart extends Message {

    @NotNull
    public static final ProtoAdapter<Cart> ADAPTER = new t0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Cart.class), "type.googleapis.com/swiggy.presentation.food.v2.Cart", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/similar_cart_collection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$Accessibility#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ImageInfoLayoutCard.Accessibility accessibility;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Dish#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<Dish> dishes;

    @WireField(adapter = "com.swiggy.presentation.food.v2.MarkerComms#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final MarkerComms explanation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "itemsCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int items_count;

    @WireField(adapter = "com.google.type.Money#ADAPTER", jsonName = "itemsTotalPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Money items_total_price;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Restaurant#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Restaurant restaurant;

    public Cart(Restaurant restaurant, List list, MarkerComms markerComms, ImageInfoLayoutCard.Accessibility accessibility, int i2, Money money, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : restaurant, (i3 & 2) != 0 ? EmptyList.f87280a : list, (i3 & 4) != 0 ? null : markerComms, (i3 & 8) != 0 ? null : accessibility, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? null : money, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static Cart a(Cart cart, Restaurant restaurant, List list, MarkerComms markerComms, ImageInfoLayoutCard.Accessibility accessibility, Money money, ByteString byteString) {
        int i2 = cart.items_count;
        cart.getClass();
        return new Cart(restaurant, list, markerComms, accessibility, i2, money, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Cart)) {
            return false;
        }
        Cart cart = (Cart) obj;
        return Intrinsics.e(unknownFields(), cart.unknownFields()) && Intrinsics.e(this.restaurant, cart.restaurant) && Intrinsics.e(this.dishes, cart.dishes) && Intrinsics.e(this.explanation, cart.explanation) && Intrinsics.e(this.accessibility, cart.accessibility) && this.items_count == cart.items_count && Intrinsics.e(this.items_total_price, cart.items_total_price);
    }

    public final ImageInfoLayoutCard.Accessibility getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    public final List<Dish> getDishes() {
        return this.dishes;
    }

    public final MarkerComms getExplanation() {
        return this.explanation;
    }

    public final int getItems_count() {
        return this.items_count;
    }

    public final Money getItems_total_price() {
        return this.items_total_price;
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
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (restaurant != null ? restaurant.hashCode() : 0)) * 37, 37, this.dishes);
        MarkerComms markerComms = this.explanation;
        int iHashCode2 = (iD + (markerComms != null ? markerComms.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        int iB = androidx.camera.camera2.internal.l.b(this.items_count, (iHashCode2 + (accessibility != null ? accessibility.hashCode() : 0)) * 37, 37);
        Money money = this.items_total_price;
        int iHashCode3 = iB + (money != null ? money.hashCode() : 0);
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
        Restaurant restaurant = this.restaurant;
        if (restaurant != null) {
            arrayList.add("restaurant=" + restaurant);
        }
        if (!this.dishes.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dishes=", arrayList, this.dishes);
        }
        MarkerComms markerComms = this.explanation;
        if (markerComms != null) {
            arrayList.add("explanation=" + markerComms);
        }
        ImageInfoLayoutCard.Accessibility accessibility = this.accessibility;
        if (accessibility != null) {
            com.swiggy.gandalf.widgets.v2.h.y("accessibility=", accessibility, arrayList);
        }
        com.appsflyer.internal.k.q(this.items_count, "items_count=", arrayList);
        Money money = this.items_total_price;
        if (money != null) {
            com.google.android.gms.internal.ads.a.q("items_total_price=", money, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "Cart{", "}", null, 56);
    }

    public Cart() {
        this(null, null, null, null, 0, null, null, 127, null);
    }

    public Cart(Restaurant restaurant, @NotNull List<Dish> list, MarkerComms markerComms, ImageInfoLayoutCard.Accessibility accessibility, int i2, Money money, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.restaurant = restaurant;
        this.explanation = markerComms;
        this.accessibility = accessibility;
        this.items_count = i2;
        this.items_total_price = money;
        this.dishes = Internal.immutableCopyOf("dishes", list);
    }
}
