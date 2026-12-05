package in.swiggy.android.nux.viewmodels.loginsignup;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.nux.services.LoginSignupServices;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements io.reactivex.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61058a;
    public final /* synthetic */ n b;

    public /* synthetic */ b(n nVar, int i2) {
        this.f61058a = i2;
        this.b = nVar;
    }

    @Override // io.reactivex.functions.a
    public final void run() {
        int i2 = this.f61058a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                nVar.I.P();
                break;
            default:
                ObservableBoolean observableBoolean = nVar.S;
                LoginSignupServices loginSignupServices = nVar.I;
                if (!observableBoolean.b) {
                    observableBoolean.f(true);
                    loginSignupServices.U();
                    in.swiggy.android.tejas.apiServices.f fVar = nVar.J;
                    String str = nVar.O;
                    in.swiggy.android.tejas.oldapi.c cVar = new in.swiggy.android.tejas.oldapi.c(new c(nVar, 1), new c(nVar, 2));
                    c cVar2 = new c(nVar, 3);
                    io.reactivex.d<in.swiggy.android.tejas.commons.api.models.b> dVarC = fVar.k() ? fVar.g().c(str) : null;
                    if (!fVar.k()) {
                        dVarC = fVar.g().c(str).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a());
                    }
                    io.reactivex.d dVarJ = fVar.j(dVarC);
                    in.swiggy.android.networkutils.e eVarI = fVar.i(cVar, cVar2, null);
                    dVarJ.a(eVarI);
                    fVar.b().b(eVarI);
                } else {
                    loginSignupServices.T("Please wait, we are trying to reach you!");
                }
                break;
        }
    }
}
