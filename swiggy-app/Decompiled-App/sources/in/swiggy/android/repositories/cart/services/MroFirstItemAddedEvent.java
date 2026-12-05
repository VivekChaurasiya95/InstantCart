package in.swiggy.android.repositories.cart.services;

import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroFirstItemAddedEvent;", "", LogCategory.CONTEXT, "Lin/swiggy/android/repositories/cart/services/MroCartContext;", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "", "item", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItemInCart;", "<init>", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Ljava/lang/String;Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItemInCart;)V", "getContext", "()Lin/swiggy/android/repositories/cart/services/MroCartContext;", "getRestaurantId", "()Ljava/lang/String;", "getItem", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItemInCart;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroFirstItemAddedEvent {

    @NotNull
    private final MroCartContext context;

    @NotNull
    private final MenuItemInCart item;

    @NotNull
    private final String restaurantId;

    public MroFirstItemAddedEvent(@NotNull MroCartContext mroCartContext, @NotNull String str, @NotNull MenuItemInCart menuItemInCart) {
        mroCartContext.getClass();
        str.getClass();
        menuItemInCart.getClass();
        this.context = mroCartContext;
        this.restaurantId = str;
        this.item = menuItemInCart;
    }

    public static /* synthetic */ MroFirstItemAddedEvent copy$default(MroFirstItemAddedEvent mroFirstItemAddedEvent, MroCartContext mroCartContext, String str, MenuItemInCart menuItemInCart, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mroCartContext = mroFirstItemAddedEvent.context;
        }
        if ((i2 & 2) != 0) {
            str = mroFirstItemAddedEvent.restaurantId;
        }
        if ((i2 & 4) != 0) {
            menuItemInCart = mroFirstItemAddedEvent.item;
        }
        return mroFirstItemAddedEvent.copy(mroCartContext, str, menuItemInCart);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MroCartContext getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MenuItemInCart getItem() {
        return this.item;
    }

    @NotNull
    public final MroFirstItemAddedEvent copy(@NotNull MroCartContext context, @NotNull String restaurantId, @NotNull MenuItemInCart item) {
        context.getClass();
        restaurantId.getClass();
        item.getClass();
        return new MroFirstItemAddedEvent(context, restaurantId, item);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroFirstItemAddedEvent)) {
            return false;
        }
        MroFirstItemAddedEvent mroFirstItemAddedEvent = (MroFirstItemAddedEvent) other;
        return Intrinsics.e(this.context, mroFirstItemAddedEvent.context) && Intrinsics.e(this.restaurantId, mroFirstItemAddedEvent.restaurantId) && Intrinsics.e(this.item, mroFirstItemAddedEvent.item);
    }

    @NotNull
    public final MroCartContext getContext() {
        return this.context;
    }

    @NotNull
    public final MenuItemInCart getItem() {
        return this.item;
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    public int hashCode() {
        return this.item.hashCode() + w.b(this.context.hashCode() * 31, 31, this.restaurantId);
    }

    @NotNull
    public String toString() {
        return "MroFirstItemAddedEvent(context=" + this.context + ", restaurantId=" + this.restaurantId + ", item=" + this.item + ")";
    }
}
