package in.swiggy.android.mvvm.home.viewmodel;

import in.swiggy.android.apputils.g0;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import in.swiggy.android.mvvm.home.z0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeActivityViewModel$subscribeAndSendLoginEvent$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        w wVar = (w) this.receiver;
        wVar.getClass();
        wVar.k4 = SkeletonTrigger.LOGIN_LOGOUT;
        wVar.W5(true);
        in.swiggy.android.tejas.oldapi.network.responses.f fVar = null;
        Object[] objArr = 0;
        if (((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).T()) {
            dagger.a aVar = wVar.O4;
            if (aVar == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            ((in.swiggy.android.analytics.impl.a) aVar.get()).w(g0.f30336i);
            wVar.C5(true);
            wVar.j4();
            wVar.R4().a(new z0());
            wVar.E5();
            wVar.A5();
        } else {
            wVar.i4();
            in.swiggy.android.feature.home.bookinghud.j jVarV4 = wVar.v4();
            jVarV4.f49025m = false;
            jVarV4.b();
            wVar.C5(true);
            in.swiggy.android.mvvm.viewmodels.a0 a0VarI5 = wVar.i5();
            a0VarI5.a().t(new in.swiggy.android.tejas.oldapi.network.responses.p(fVar, (in.swiggy.android.tejas.oldapi.network.responses.a0) (objArr == true ? 1 : 0), 7));
            a0VarI5.d().t(Boolean.FALSE);
            wVar.r4().c();
            ((in.swiggy.android.overlays.trackCrouton.store.b) wVar.f57863i.get()).reset();
            u1 u1Var = wVar.s2;
            if (u1Var != null) {
                u1Var.e(null);
            }
            u1 u1Var2 = wVar.r2;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar2 = wVar.b4;
        if (fVar2 != null) {
            fVar2.a().f(false);
        }
        return Unit.f87273a;
    }
}
