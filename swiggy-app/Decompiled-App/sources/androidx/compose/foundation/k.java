package androidx.compose.foundation;

import android.view.SurfaceView;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroScopeMetadata;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3518a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ k(boolean z, int i2) {
        this.f3518a = i2;
        this.b = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3518a;
        float fS = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z = true;
        boolean z2 = this.b;
        switch (i2) {
            case 0:
                SurfaceView surfaceView = (SurfaceView) obj;
                if (androidx.compose.ui.unit.m.b(0L, 0L)) {
                    surfaceView.getHolder().setSizeFromLayout();
                } else {
                    surfaceView.getHolder().setFixedSize(0, 0);
                }
                surfaceView.getHolder().setFormat(z2 ? -1 : -3);
                surfaceView.setZOrderOnTop(false);
                surfaceView.setSecure(false);
                return Unit.f87273a;
            case 1:
                androidx.compose.ui.graphics.w0 w0Var = (androidx.compose.ui.graphics.w0) obj;
                w0Var.getClass();
                if (!z2) {
                    fS = 90.0f;
                }
                w0Var.m(fS);
                return Unit.f87273a;
            case 2:
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) obj;
                if (z2 && !kotlin.text.x.q(menuItemV2Entity.getData().getMenuItem().r(), MenuItem.VEG, true)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                androidx.compose.ui.graphics.w0 w0Var2 = (androidx.compose.ui.graphics.w0) obj;
                w0Var2.getClass();
                if (z2) {
                    fS = w0Var2.S(30.0f) - w0Var2.S(14.0f);
                }
                w0Var2.F(fS);
                return Unit.f87273a;
            case 4:
                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj;
                lVar.getClass();
                if (!z2) {
                    return new androidx.compose.animation.v(androidx.compose.animation.f0.b, androidx.compose.animation.g0.b);
                }
                androidx.compose.animation.v vVar = ((Number) lVar.a()).intValue() > ((Number) lVar.b()).intValue() ? new androidx.compose.animation.v(androidx.compose.animation.c0.q(new in.swiggy.android.dish.dishviewmodels.f0(9)), androidx.compose.animation.c0.t(new in.swiggy.android.dish.dishviewmodels.f0(10))) : new androidx.compose.animation.v(androidx.compose.animation.c0.q(new in.swiggy.android.dish.dishviewmodels.f0(11)), androidx.compose.animation.c0.t(new in.swiggy.android.dish.dishviewmodels.f0(12)));
                vVar.f2843d = androidx.compose.animation.f.c(2, true);
                return vVar;
            case 5:
                androidx.compose.animation.l lVar2 = (androidx.compose.animation.l) obj;
                lVar2.getClass();
                if (!z2) {
                    return new androidx.compose.animation.v(androidx.compose.animation.f0.b, androidx.compose.animation.g0.b);
                }
                androidx.compose.animation.v vVar2 = ((Number) lVar2.a()).intValue() > ((Number) lVar2.b()).intValue() ? new androidx.compose.animation.v(androidx.compose.animation.c0.p(androidx.compose.animation.core.c.i(100, 0, null, 6), new in.swiggy.android.dish.dishviewmodels.f0(17)), androidx.compose.animation.c0.s(androidx.compose.animation.core.c.i(100, 0, null, 6), new in.swiggy.android.dish.dishviewmodels.f0(18))) : new androidx.compose.animation.v(androidx.compose.animation.c0.p(androidx.compose.animation.core.c.i(100, 0, null, 6), new in.swiggy.android.dish.dishviewmodels.f0(19)), androidx.compose.animation.c0.s(androidx.compose.animation.core.c.i(100, 0, null, 6), new in.swiggy.android.dish.dishviewmodels.f0(20)));
                vVar2.f2843d = androidx.compose.animation.f.c(2, true);
                return vVar2;
            case 6:
                androidx.compose.ui.graphics.w0 w0Var3 = (androidx.compose.ui.graphics.w0) obj;
                w0Var3.getClass();
                w0Var3.o(z2 ? -1.0f : 1.0f);
                return Unit.f87273a;
            case 7:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, z2 ? "Close story" : "Menu");
                androidx.compose.ui.semantics.y.l(b0Var, 0);
                return Unit.f87273a;
            case 8:
                return MroCartService.retainShouldRefreshPageMetadata$lambda$0$0(z2, (MroScopeMetadata) obj);
            default:
                androidx.compose.ui.graphics.w0 w0Var4 = (androidx.compose.ui.graphics.w0) obj;
                w0Var4.getClass();
                if (z2) {
                    w0Var4.o(-1.0f);
                }
                return Unit.f87273a;
        }
    }
}
