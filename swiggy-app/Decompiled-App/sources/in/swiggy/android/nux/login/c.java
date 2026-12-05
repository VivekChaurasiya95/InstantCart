package in.swiggy.android.nux.login;

import in.swiggy.android.commons.utils.w;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements in.swiggy.android.tejas.oldapi.d, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60609a;
    public final /* synthetic */ f b;

    public /* synthetic */ c(f fVar, int i2) {
        this.f60609a = i2;
        this.b = fVar;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        f fVar = this.b;
        fVar.I.T(fVar.Y3().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again));
        fVar.Q.f(false);
        w.l("LoginControllerViewModel", (Throwable) obj);
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        int i2 = this.f60609a;
        f fVar = this.b;
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
        switch (i2) {
            case 0:
                aVar.getClass();
                fVar.w4(aVar);
                break;
            default:
                aVar.getClass();
                fVar.w4(aVar);
                break;
        }
    }
}
