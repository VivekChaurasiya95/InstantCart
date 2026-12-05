package in.swiggy.android.repositories.cart.services;

import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0013¨\u0006("}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", LogCategory.CONTEXT, "Lin/swiggy/android/repositories/cart/services/ICartService;", "cartService", "Lin/swiggy/android/repositories/cart/interfaces/cart/a;", "cart", "", "createdAt", "<init>", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Lin/swiggy/android/repositories/cart/services/ICartService;Lin/swiggy/android/repositories/cart/interfaces/cart/a;J)V", "component1", "()Lin/swiggy/android/repositories/cart/services/MroCartContext;", "component2", "()Lin/swiggy/android/repositories/cart/services/ICartService;", "component3", "()Lin/swiggy/android/repositories/cart/interfaces/cart/a;", "component4", "()J", "copy", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;Lin/swiggy/android/repositories/cart/services/ICartService;Lin/swiggy/android/repositories/cart/interfaces/cart/a;J)Lin/swiggy/android/repositories/cart/services/MroCartEntry;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", "getContext", "Lin/swiggy/android/repositories/cart/services/ICartService;", "getCartService", "Lin/swiggy/android/repositories/cart/interfaces/cart/a;", "getCart", "J", "getCreatedAt", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroCartEntry {

    @NotNull
    private final in.swiggy.android.repositories.cart.interfaces.cart.a cart;

    @NotNull
    private final ICartService cartService;

    @NotNull
    private final MroCartContext context;
    private final long createdAt;

    public MroCartEntry(@NotNull MroCartContext mroCartContext, @NotNull ICartService iCartService, @NotNull in.swiggy.android.repositories.cart.interfaces.cart.a aVar, long j2) {
        mroCartContext.getClass();
        iCartService.getClass();
        aVar.getClass();
        this.context = mroCartContext;
        this.cartService = iCartService;
        this.cart = aVar;
        this.createdAt = j2;
    }

    public static /* synthetic */ MroCartEntry copy$default(MroCartEntry mroCartEntry, MroCartContext mroCartContext, ICartService iCartService, in.swiggy.android.repositories.cart.interfaces.cart.a aVar, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mroCartContext = mroCartEntry.context;
        }
        if ((i2 & 2) != 0) {
            iCartService = mroCartEntry.cartService;
        }
        if ((i2 & 4) != 0) {
            aVar = mroCartEntry.cart;
        }
        if ((i2 & 8) != 0) {
            j2 = mroCartEntry.createdAt;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = aVar;
        return mroCartEntry.copy(mroCartContext, iCartService, aVar2, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MroCartContext getContext() {
        return this.context;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ICartService getCartService() {
        return this.cartService;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final in.swiggy.android.repositories.cart.interfaces.cart.a getCart() {
        return this.cart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final MroCartEntry copy(@NotNull MroCartContext context, @NotNull ICartService cartService, @NotNull in.swiggy.android.repositories.cart.interfaces.cart.a cart, long createdAt) {
        context.getClass();
        cartService.getClass();
        cart.getClass();
        return new MroCartEntry(context, cartService, cart, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroCartEntry)) {
            return false;
        }
        MroCartEntry mroCartEntry = (MroCartEntry) other;
        return Intrinsics.e(this.context, mroCartEntry.context) && Intrinsics.e(this.cartService, mroCartEntry.cartService) && Intrinsics.e(this.cart, mroCartEntry.cart) && this.createdAt == mroCartEntry.createdAt;
    }

    @NotNull
    public final in.swiggy.android.repositories.cart.interfaces.cart.a getCart() {
        return this.cart;
    }

    @NotNull
    public final ICartService getCartService() {
        return this.cartService;
    }

    @NotNull
    public final MroCartContext getContext() {
        return this.context;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public int hashCode() {
        return Long.hashCode(this.createdAt) + ((this.cart.hashCode() + ((this.cartService.hashCode() + (this.context.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "MroCartEntry(context=" + this.context + ", cartService=" + this.cartService + ", cart=" + this.cart + ", createdAt=" + this.createdAt + ")";
    }

    public /* synthetic */ MroCartEntry(MroCartContext mroCartContext, ICartService iCartService, in.swiggy.android.repositories.cart.interfaces.cart.a aVar, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mroCartContext, iCartService, aVar, (i2 & 8) != 0 ? 0L : j2);
    }
}
