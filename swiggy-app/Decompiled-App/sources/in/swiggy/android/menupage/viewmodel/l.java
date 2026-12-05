package in.swiggy.android.menupage.viewmodel;

import android.os.Bundle;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56923a;
    public final /* synthetic */ s b;

    public /* synthetic */ l(s sVar, int i2) {
        this.f56923a = i2;
        this.b = sVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String string;
        int i2 = this.f56923a;
        s sVar = this.b;
        switch (i2) {
            case 0:
                sVar.T4().l();
                return Unit.f87273a;
            case 1:
                sVar.Y4().g();
                return Unit.f87273a;
            case 2:
                ICartServiceProvider.clearAllFoodCarts$default(sVar.S, null, 1, null);
                in.swiggy.android.menu.impl.a aVarY4 = sVar.Y4();
                String str = sVar.l4;
                aVarY4.b(str != null ? str : "", new l(sVar, 4));
                return Unit.f87273a;
            case 3:
                sVar.Y4().g();
                return Unit.f87273a;
            case 4:
                sVar.Y4().g();
                return Unit.f87273a;
            case 5:
                sVar.Y4().g();
                return Unit.f87273a;
            case 6:
                sVar.Y4().f();
                return Unit.f87273a;
            case 7:
                String value = sVar.J4().getValue("disable_menu_optimisations_v2");
                if (value == null) {
                    value = "true";
                }
                return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
            case 8:
                Bundle bundle = sVar.f57508a;
                return (bundle == null || (string = bundle.getString("menu_scroll_identifier_id")) == null) ? "" : string;
            default:
                sVar.K2.f(true);
                return Unit.f87273a;
        }
    }
}
