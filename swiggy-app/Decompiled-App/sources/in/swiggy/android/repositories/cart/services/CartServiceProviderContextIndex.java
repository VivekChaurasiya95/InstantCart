package in.swiggy.android.repositories.cart.services;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/repositories/cart/services/CartServiceProviderContextIndex;", "", "contexts", "", "Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;", "<init>", "(Ljava/util/List;)V", "getContexts", "()Ljava/util/List;", "setContexts", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CartServiceProviderContextIndex {

    @NotNull
    private List<CartServiceProviderContext> contexts;

    public /* synthetic */ CartServiceProviderContextIndex(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new ArrayList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CartServiceProviderContextIndex copy$default(CartServiceProviderContextIndex cartServiceProviderContextIndex, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = cartServiceProviderContextIndex.contexts;
        }
        return cartServiceProviderContextIndex.copy(list);
    }

    @NotNull
    public final List<CartServiceProviderContext> component1() {
        return this.contexts;
    }

    @NotNull
    public final CartServiceProviderContextIndex copy(@NotNull List<CartServiceProviderContext> contexts) {
        contexts.getClass();
        return new CartServiceProviderContextIndex(contexts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CartServiceProviderContextIndex) && Intrinsics.e(this.contexts, ((CartServiceProviderContextIndex) other).contexts);
    }

    @NotNull
    public final List<CartServiceProviderContext> getContexts() {
        return this.contexts;
    }

    public int hashCode() {
        return this.contexts.hashCode();
    }

    public final void setContexts(@NotNull List<CartServiceProviderContext> list) {
        list.getClass();
        this.contexts = list;
    }

    @NotNull
    public String toString() {
        return androidx.activity.a.k("CartServiceProviderContextIndex(contexts=", ")", this.contexts);
    }

    public CartServiceProviderContextIndex(@NotNull List<CartServiceProviderContext> list) {
        list.getClass();
        this.contexts = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CartServiceProviderContextIndex() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
