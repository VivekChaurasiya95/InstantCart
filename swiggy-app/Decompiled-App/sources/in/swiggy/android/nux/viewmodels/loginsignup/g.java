package in.swiggy.android.nux.viewmodels.loginsignup;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.network.interceptors.v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.tejas.oldapi.network.responses.handlers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f61064a;
    public final /* synthetic */ String b;

    public g(n nVar, String str) {
        this.f61064a = nVar;
        this.b = str;
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void b(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        n nVar = this.f61064a;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(nVar), null, null, new ForgotPasswordOTPViewModel$getSendOtpSignUpHandler$1$handleOnSuccess$1(nVar, bVar, null), 3);
        if (nVar.c1 == null) {
            Intrinsics.l("tidRecorder");
            throw null;
        }
        String tid = bVar.getTid();
        v.y(tid != null ? StringsKt.u0(tid).toString() : null, this.b, nVar.d4());
        nVar.I.W(new d(nVar, 5));
        nVar.K4(false);
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void c(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        this.f61064a.u4();
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void d(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        this.f61064a.u4();
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void e(in.swiggy.android.tejas.commons.api.models.b bVar) {
        String string;
        n nVar = this.f61064a;
        if (bVar == null || (string = bVar.getStatusMessage()) == null) {
            string = nVar.f4().getString(in.swiggy.android.nux_kit.c.verification_limit_exceeded_try_later);
        }
        nVar.C4(string, false);
    }

    @Override // in.swiggy.android.tejas.oldapi.network.responses.handlers.c
    public final void f(in.swiggy.android.tejas.commons.api.models.b bVar) {
        bVar.getClass();
        this.f61064a.u4();
    }
}
