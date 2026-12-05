package in.swiggy.android.partialcart;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.f f61696a;
    public final ICartServiceProvider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IMroCartService f61697c;

    public o(in.swiggy.android.repositories.cart.interfaces.f fVar, ICartServiceProvider iCartServiceProvider, IMroCartService iMroCartService) {
        fVar.getClass();
        iCartServiceProvider.getClass();
        iMroCartService.getClass();
        this.f61696a = fVar;
        this.b = iCartServiceProvider;
        this.f61697c = iMroCartService;
    }

    public final void a(LifecycleOwner lifecycleOwner, String str, Function1 function1) {
        lifecycleOwner.getClass();
        str.getClass();
        if (MroCartScope.INSTANCE.fromScopeValue(str) != MroCartScope.AIP) {
            function1.invoke(null);
        } else {
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new AipRestaurantClosingPillCoordinator$observe$1(lifecycleOwner, this, str, function1, null), 3);
        }
    }
}
