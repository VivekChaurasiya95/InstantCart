package in.swiggy.android.foodcart.plugins;

import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51231a;
    public final /* synthetic */ UpdateLocalCartRequestPayload b;

    public /* synthetic */ e(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, int i2) {
        this.f51231a = i2;
        this.b = updateLocalCartRequestPayload;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f51231a;
        UpdateLocalCartRequestPayload updateLocalCartRequestPayload = this.b;
        switch (i2) {
            case 0:
                break;
        }
        return in.swiggy.android.instamart_widgets.di.a.D(updateLocalCartRequestPayload);
    }
}
