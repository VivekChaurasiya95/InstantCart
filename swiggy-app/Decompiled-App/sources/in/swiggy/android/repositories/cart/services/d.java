package in.swiggy.android.repositories.cart.services;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62779a;
    public final /* synthetic */ CartServiceProvider b;

    public /* synthetic */ d(CartServiceProvider cartServiceProvider, int i2) {
        this.f62779a = i2;
        this.b = cartServiceProvider;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f62779a;
        CartServiceProvider cartServiceProvider = this.b;
        Unit unit = (Unit) obj;
        switch (i2) {
            case 0:
                return CartServiceProvider.subscribeActiveCartEntries$lambda$0(cartServiceProvider, unit);
            default:
                return CartServiceProvider.subscribeAllActiveCartEntries$lambda$0(cartServiceProvider, unit);
        }
    }
}
