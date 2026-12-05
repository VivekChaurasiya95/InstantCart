package in.swiggy.android.repositories.cart.services;

import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J;\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013¨\u0006%"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroRetainedState;", "", "scopeMetadata", "", "Lin/swiggy/android/repositories/cart/services/MroScopeMetadata;", "lastCheckoutScope", "", "lastInteractedContext", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", "cartAddressId", "<init>", "(Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/repositories/cart/services/MroCartContext;Ljava/lang/String;)V", "getScopeMetadata", "()Ljava/util/List;", "setScopeMetadata", "(Ljava/util/List;)V", "getLastCheckoutScope", "()Ljava/lang/String;", "setLastCheckoutScope", "(Ljava/lang/String;)V", "getLastInteractedContext", "()Lin/swiggy/android/repositories/cart/services/MroCartContext;", "setLastInteractedContext", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)V", "getCartAddressId", "setCartAddressId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroRetainedState {
    private String cartAddressId;

    @NotNull
    private String lastCheckoutScope;
    private MroCartContext lastInteractedContext;

    @NotNull
    private List<MroScopeMetadata> scopeMetadata;

    public /* synthetic */ MroRetainedState(List list, String str, MroCartContext mroCartContext, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new ArrayList() : list, (i2 & 2) != 0 ? CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE : str, (i2 & 4) != 0 ? null : mroCartContext, (i2 & 8) != 0 ? null : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MroRetainedState copy$default(MroRetainedState mroRetainedState, List list, String str, MroCartContext mroCartContext, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = mroRetainedState.scopeMetadata;
        }
        if ((i2 & 2) != 0) {
            str = mroRetainedState.lastCheckoutScope;
        }
        if ((i2 & 4) != 0) {
            mroCartContext = mroRetainedState.lastInteractedContext;
        }
        if ((i2 & 8) != 0) {
            str2 = mroRetainedState.cartAddressId;
        }
        return mroRetainedState.copy(list, str, mroCartContext, str2);
    }

    @NotNull
    public final List<MroScopeMetadata> component1() {
        return this.scopeMetadata;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastCheckoutScope() {
        return this.lastCheckoutScope;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MroCartContext getLastInteractedContext() {
        return this.lastInteractedContext;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCartAddressId() {
        return this.cartAddressId;
    }

    @NotNull
    public final MroRetainedState copy(@NotNull List<MroScopeMetadata> scopeMetadata, @NotNull String lastCheckoutScope, MroCartContext lastInteractedContext, String cartAddressId) {
        scopeMetadata.getClass();
        lastCheckoutScope.getClass();
        return new MroRetainedState(scopeMetadata, lastCheckoutScope, lastInteractedContext, cartAddressId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroRetainedState)) {
            return false;
        }
        MroRetainedState mroRetainedState = (MroRetainedState) other;
        return Intrinsics.e(this.scopeMetadata, mroRetainedState.scopeMetadata) && Intrinsics.e(this.lastCheckoutScope, mroRetainedState.lastCheckoutScope) && Intrinsics.e(this.lastInteractedContext, mroRetainedState.lastInteractedContext) && Intrinsics.e(this.cartAddressId, mroRetainedState.cartAddressId);
    }

    public final String getCartAddressId() {
        return this.cartAddressId;
    }

    @NotNull
    public final String getLastCheckoutScope() {
        return this.lastCheckoutScope;
    }

    public final MroCartContext getLastInteractedContext() {
        return this.lastInteractedContext;
    }

    @NotNull
    public final List<MroScopeMetadata> getScopeMetadata() {
        return this.scopeMetadata;
    }

    public int hashCode() {
        int iB = w.b(this.scopeMetadata.hashCode() * 31, 31, this.lastCheckoutScope);
        MroCartContext mroCartContext = this.lastInteractedContext;
        int iHashCode = (iB + (mroCartContext == null ? 0 : mroCartContext.hashCode())) * 31;
        String str = this.cartAddressId;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setCartAddressId(String str) {
        this.cartAddressId = str;
    }

    public final void setLastCheckoutScope(@NotNull String str) {
        str.getClass();
        this.lastCheckoutScope = str;
    }

    public final void setLastInteractedContext(MroCartContext mroCartContext) {
        this.lastInteractedContext = mroCartContext;
    }

    public final void setScopeMetadata(@NotNull List<MroScopeMetadata> list) {
        list.getClass();
        this.scopeMetadata = list;
    }

    @NotNull
    public String toString() {
        List<MroScopeMetadata> list = this.scopeMetadata;
        String str = this.lastCheckoutScope;
        MroCartContext mroCartContext = this.lastInteractedContext;
        String str2 = this.cartAddressId;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("MroRetainedState(scopeMetadata=", ", lastCheckoutScope=", str, list, ", lastInteractedContext=");
        sbK.append(mroCartContext);
        sbK.append(", cartAddressId=");
        sbK.append(str2);
        sbK.append(")");
        return sbK.toString();
    }

    public MroRetainedState(@NotNull List<MroScopeMetadata> list, @NotNull String str, MroCartContext mroCartContext, String str2) {
        list.getClass();
        str.getClass();
        this.scopeMetadata = list;
        this.lastCheckoutScope = str;
        this.lastInteractedContext = mroCartContext;
        this.cartAddressId = str2;
    }

    public MroRetainedState() {
        this(null, null, null, null, 15, null);
    }
}
