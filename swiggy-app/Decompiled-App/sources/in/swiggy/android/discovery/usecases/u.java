package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MediatorLiveData;
import com.google.android.material.appbar.AppBarLayout;
import in.swiggy.android.mndutils.navigation.m4;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements com.google.android.material.appbar.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42977a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ u(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f42977a = i2;
        this.b = aVar;
    }

    @Override // com.google.android.material.appbar.f
    public final void a(AppBarLayout appBarLayout, int i2) {
        int i3 = this.f42977a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i3) {
            case 0:
                y yVar = (y) aVar;
                yVar.f4().i(appBarLayout, i2, in.swiggy.android.dish.dishviewmodels.s.O(yVar.f43012d));
                in.swiggy.android.clusterwidget.masthead.i iVar = yVar.f43020l;
                if (iVar.w.b) {
                    iVar.I = Math.abs(i2);
                    appBarLayout.getTotalScrollRange();
                    iVar.C();
                }
                yVar.j4(i2, appBarLayout.getTotalScrollRange());
                break;
            default:
                o0 o0Var = (o0) aVar;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                MediatorLiveData mediatorLiveData = o0Var.A;
                ObservableBoolean observableBoolean = o0Var.y3;
                q qVar = o0Var.f42908d;
                if (qVar.b()) {
                    String str = in.swiggy.android.dish.dishviewmodels.s.S(qVar) ? "hide_location_and_bottom_bar" : "default";
                    if (i2 == 0) {
                        if (!observableBoolean.b) {
                            observableBoolean.f(true);
                            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m4(str, 4, true, false)));
                        }
                        break;
                    } else if (Math.abs(i2) >= totalScrollRange && observableBoolean.b) {
                        observableBoolean.f(false);
                        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m4(str, 4, false, false)));
                        break;
                    }
                }
                break;
        }
    }
}
