package in.swiggy.android.menupage.viewmodel;

import android.os.Handler;
import androidx.databinding.ObservableInt;
import in.swiggy.android.menucommons.datamodel.e1;
import in.swiggy.android.menucommons.datamodel.l0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class w implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56942a;
    public final /* synthetic */ x b;

    public /* synthetic */ w(x xVar, int i2) {
        this.f56942a = i2;
        this.b = xVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f56942a;
        x xVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.menu.tabsection.a aVar = (in.swiggy.android.menu.tabsection.a) obj;
                aVar.getClass();
                int i3 = aVar.f56028g;
                ObservableInt observableInt = xVar.p;
                if (i3 == 0) {
                    observableInt.f(0);
                } else {
                    in.swiggy.android.mvvm.services.k kVar = xVar.s;
                    if (kVar == null) {
                        Intrinsics.l("resourcesService");
                        throw null;
                    }
                    observableInt.f(kVar.m(in.swiggy.android.commonsui.ui.g.dimen_20dp));
                }
                in.swiggy.android.menu.impl.a aVar2 = xVar.v;
                if (aVar2 == null) {
                    Intrinsics.l("menuClickNavigationService");
                    throw null;
                }
                String str = aVar.f56026e;
                str.getClass();
                aVar2.f56022a.setValue(new in.swiggy.android.commons.utils.l(new e1(str)));
                xVar.f56952m = true;
                xVar.q = aVar;
                xVar.f56948i.f(aVar.f56032k - 1);
                new Handler().postDelayed(new in.swiggy.android.imPdp.views.g(9, xVar, aVar), 700L);
                for (in.swiggy.android.mvvm.base.a aVar3 : xVar.f56946g) {
                    aVar3.getClass();
                    ((in.swiggy.android.menu.tabsection.a) aVar3).S3();
                }
                in.swiggy.android.menu.impl.a aVar4 = xVar.v;
                if (aVar4 != null) {
                    aVar4.f56022a.setValue(new in.swiggy.android.commons.utils.l(l0.f56076a));
                    return Unit.f87273a;
                }
                Intrinsics.l("menuClickNavigationService");
                throw null;
            default:
                xVar.U3(true);
                return Unit.f87273a;
        }
    }
}
