package in.swiggy.android.repositories.cart.services;

import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/repositories/cart/services/ICartScopeChangeObserver;", "", "", AuthorizationResponseParser.SCOPE, "", "emitInitial", "Lio/reactivex/d;", "Lin/swiggy/android/repositories/cart/services/MroCartScopeSnapshot;", "subscribeCartChangesForScope", "(Ljava/lang/String;Z)Lio/reactivex/d;", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ICartScopeChangeObserver {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
    }

    static /* synthetic */ io.reactivex.d subscribeCartChangesForScope$default(ICartScopeChangeObserver iCartScopeChangeObserver, String str, boolean z, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: subscribeCartChangesForScope");
            return null;
        }
        if ((i2 & 1) != 0) {
            str = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        return iCartScopeChangeObserver.subscribeCartChangesForScope(str, z);
    }

    @NotNull
    io.reactivex.d<MroCartScopeSnapshot> subscribeCartChangesForScope(@NotNull String scope, boolean emitInitial);
}
