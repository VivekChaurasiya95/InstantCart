package in.swiggy.android.cartkit;

import com.moengage.pushbase.internal.action.b;
import in.swiggy.android.repositories.cart.services.ICartService;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements in.swiggy.android.repositories.cart.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31047a;
    public final /* synthetic */ ICartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f31048c;

    public /* synthetic */ a(ICartService iCartService, Function0 function0, int i2) {
        this.f31047a = i2;
        this.b = iCartService;
        this.f31048c = function0;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        int i2 = this.f31047a;
        Function0 function0 = this.f31048c;
        ICartService iCartService = this.b;
        switch (i2) {
            case 0:
                iCartService.removeOnCartChangedListener(this);
                ((b) function0).invoke();
                break;
            default:
                iCartService.removeOnCartChangedListener(this);
                function0.invoke();
                break;
        }
    }
}
