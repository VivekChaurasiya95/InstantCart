package in.swiggy.android.dish.dishviewmodels;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43723a;
    public final /* synthetic */ c0 b;

    public /* synthetic */ z(int i2, c0 c0Var) {
        this.f43723a = i2;
        this.b = c0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f43723a;
        c0 c0Var = this.b;
        switch (i2) {
            case 0:
                c0Var.W3();
                synchronized (c0Var) {
                    try {
                        int i3 = c0Var.y;
                        if (c0Var.l2 || (i3 == 1 && c0Var.R3().c0(c0Var.f43692j) == 0)) {
                            in.swiggy.android.listingkit.handlers.a aVar = c0Var.M.f43524d;
                            if (aVar != null) {
                                aVar.Q0(c0Var.L);
                            }
                            in.swiggy.android.dish.impl.a aVarB = c0Var.M.f43522a.b();
                            MenuItemV2Entity menuItemV2Entity = c0Var.L;
                            menuItemV2Entity.getClass();
                            aVarB.f43725a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dishkit.o(menuItemV2Entity)));
                        }
                        if (c0Var.y != c0Var.R3().c0(c0Var.f43692j)) {
                            c0Var.y = c0Var.R3().c0(c0Var.f43692j);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return Unit.f87273a;
            default:
                c0Var.s4();
                return Unit.f87273a;
        }
    }
}
