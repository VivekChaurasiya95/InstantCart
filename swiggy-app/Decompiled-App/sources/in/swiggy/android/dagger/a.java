package in.swiggy.android.dagger;

import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39297a;

    public a(String str) {
        this.f39297a = str;
    }

    public final CartServiceProviderContext a(CartServiceProviderContext cartServiceProviderContext) {
        cartServiceProviderContext.getClass();
        MroCartScope.Companion companion = MroCartScope.INSTANCE;
        String strNormalizeScopeValue = companion.normalizeScopeValue(cartServiceProviderContext.getScope());
        String str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        if (!Intrinsics.e(strNormalizeScopeValue, CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE)) {
            return CartServiceProviderContext.copy$default(cartServiceProviderContext, null, strNormalizeScopeValue, 1, null);
        }
        String strNormalizeScopeValueOrNull = companion.normalizeScopeValueOrNull(this.f39297a);
        if (strNormalizeScopeValueOrNull != null) {
            str = strNormalizeScopeValueOrNull;
        }
        return CartServiceProviderContext.copy$default(cartServiceProviderContext, null, str, 1, null);
    }

    public final String b(String str) {
        str.getClass();
        MroCartScope.Companion companion = MroCartScope.INSTANCE;
        String strNormalizeScopeValueOrNull = companion.normalizeScopeValueOrNull(this.f39297a);
        if (strNormalizeScopeValueOrNull == null) {
            strNormalizeScopeValueOrNull = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        String strNormalizeScopeValue = companion.normalizeScopeValue(str);
        if (Intrinsics.e(strNormalizeScopeValue, CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE)) {
            strNormalizeScopeValue = null;
        }
        return strNormalizeScopeValue == null ? strNormalizeScopeValueOrNull : strNormalizeScopeValue;
    }
}
