package in.swiggy.android.dish.customisation.viewmodels;

import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class z implements in.swiggy.android.commons.utils.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43506a;
    public final /* synthetic */ b0 b;

    public /* synthetic */ z(b0 b0Var, int i2) {
        this.f43506a = i2;
        this.b = b0Var;
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        String str;
        int i2 = this.f43506a;
        b0 b0Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.analytics.interfaces.a aVar = b0Var.f43406l;
                MenuItem menuItem = b0Var.f43400f;
                a0 a0Var = b0Var.f43401g;
                if (a0Var != null && menuItem != null) {
                    if (b0Var.f43404j.b) {
                        a0Var.z0();
                        str = "click-use-suggested";
                    } else {
                        a0Var.E1();
                        str = "click-repeat-last";
                    }
                    aVar.d(aVar.t("customization", str, menuItem.mId, 9999));
                    break;
                }
                break;
            default:
                in.swiggy.android.analytics.interfaces.a aVar2 = b0Var.f43406l;
                a0 a0Var2 = b0Var.f43401g;
                if (a0Var2 != null) {
                    a0Var2.H();
                    MenuItem menuItem2 = b0Var.f43400f;
                    if (menuItem2 != null) {
                        aVar2.d(aVar2.t("customization", "click-i-will-choose", menuItem2.mId, 9999));
                    }
                }
                break;
        }
    }
}
