package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\tHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartScopeConfig;", "", AuthorizationResponseParser.SCOPE, "Lin/swiggy/android/repositories/cart/services/MroCartScope;", "scopeValue", "", "allowsMultiCart", "", "maxActiveCarts", "", "<init>", "(Lin/swiggy/android/repositories/cart/services/MroCartScope;Ljava/lang/String;ZI)V", "getScope", "()Lin/swiggy/android/repositories/cart/services/MroCartScope;", "getScopeValue", "()Ljava/lang/String;", "getAllowsMultiCart", "()Z", "getMaxActiveCarts", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroCartScopeConfig {
    private final boolean allowsMultiCart;
    private final int maxActiveCarts;

    @NotNull
    private final MroCartScope scope;

    @NotNull
    private final String scopeValue;

    public MroCartScopeConfig(@NotNull MroCartScope mroCartScope, @NotNull String str, boolean z, int i2) {
        mroCartScope.getClass();
        str.getClass();
        this.scope = mroCartScope;
        this.scopeValue = str;
        this.allowsMultiCart = z;
        this.maxActiveCarts = i2;
    }

    public static /* synthetic */ MroCartScopeConfig copy$default(MroCartScopeConfig mroCartScopeConfig, MroCartScope mroCartScope, String str, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mroCartScope = mroCartScopeConfig.scope;
        }
        if ((i3 & 2) != 0) {
            str = mroCartScopeConfig.scopeValue;
        }
        if ((i3 & 4) != 0) {
            z = mroCartScopeConfig.allowsMultiCart;
        }
        if ((i3 & 8) != 0) {
            i2 = mroCartScopeConfig.maxActiveCarts;
        }
        return mroCartScopeConfig.copy(mroCartScope, str, z, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MroCartScope getScope() {
        return this.scope;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScopeValue() {
        return this.scopeValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getAllowsMultiCart() {
        return this.allowsMultiCart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxActiveCarts() {
        return this.maxActiveCarts;
    }

    @NotNull
    public final MroCartScopeConfig copy(@NotNull MroCartScope scope, @NotNull String scopeValue, boolean allowsMultiCart, int maxActiveCarts) {
        scope.getClass();
        scopeValue.getClass();
        return new MroCartScopeConfig(scope, scopeValue, allowsMultiCart, maxActiveCarts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroCartScopeConfig)) {
            return false;
        }
        MroCartScopeConfig mroCartScopeConfig = (MroCartScopeConfig) other;
        return this.scope == mroCartScopeConfig.scope && Intrinsics.e(this.scopeValue, mroCartScopeConfig.scopeValue) && this.allowsMultiCart == mroCartScopeConfig.allowsMultiCart && this.maxActiveCarts == mroCartScopeConfig.maxActiveCarts;
    }

    public final boolean getAllowsMultiCart() {
        return this.allowsMultiCart;
    }

    public final int getMaxActiveCarts() {
        return this.maxActiveCarts;
    }

    @NotNull
    public final MroCartScope getScope() {
        return this.scope;
    }

    @NotNull
    public final String getScopeValue() {
        return this.scopeValue;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxActiveCarts) + w.c(w.b(this.scope.hashCode() * 31, 31, this.scopeValue), 31, this.allowsMultiCart);
    }

    @NotNull
    public String toString() {
        return "MroCartScopeConfig(scope=" + this.scope + ", scopeValue=" + this.scopeValue + ", allowsMultiCart=" + this.allowsMultiCart + ", maxActiveCarts=" + this.maxActiveCarts + ")";
    }
}
