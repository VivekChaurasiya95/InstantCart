package in.swiggy.android.compose.screen.host;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.matchhours.viewmodel.b f35962a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f35963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f35964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f35965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.matchhours.ui.compose.a f35967g;

    public z5(in.swiggy.matchhours.viewmodel.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, v0 v0Var) {
        cVar.getClass();
        kVar.getClass();
        this.f35962a = bVar;
        this.b = cVar;
        this.f35963c = kVar;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.matchhours.ui.compose.i());
        this.f35964d = q0VarA;
        this.f35965e = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f35967g = new in.swiggy.matchhours.ui.compose.a(new LandingCollectionMatchHourCoordinator$callbacks$1(1, this, z5.class, "onImpression", "onImpression(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new LandingCollectionMatchHourCoordinator$callbacks$2(1, this, z5.class, "onClick", "onClick(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new LandingCollectionMatchHourCoordinator$callbacks$3(1, this, z5.class, "onDismiss", "onDismiss(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new LandingCollectionMatchHourCoordinator$callbacks$4(0, bVar, in.swiggy.matchhours.viewmodel.b.class, "onCountdownFinished", "onCountdownFinished()V", 0), new LandingCollectionMatchHourCoordinator$callbacks$5(0, bVar, in.swiggy.matchhours.viewmodel.b.class, "onTimesUpStateFinish", "onTimesUpStateFinish()V", 0), v0Var, new LandingCollectionMatchHourCoordinator$callbacks$6(0, this, z5.class, "onHidden", "onHidden()V", 0));
        bVar.i(new LandingCollectionMatchHourCoordinator$1(0, this, z5.class, "observeMatchState", "observeMatchState()V", 0));
    }

    public final String a(int i2, int i3, String str) {
        if (str == null || StringsKt.T(str)) {
            return "";
        }
        return in.swiggy.android.commons.utils.contextservice.c.l(this.b, i3, i2, str, BusinessLine.Food, 48);
    }

    public final void b() {
        kotlinx.coroutines.flow.q0 q0Var = this.f35964d;
        in.swiggy.matchhours.ui.compose.i iVarA = in.swiggy.matchhours.ui.compose.i.a((in.swiggy.matchhours.ui.compose.i) q0Var.getValue(), false, false, 61);
        q0Var.getClass();
        q0Var.l(null, iVarA);
    }

    public final void c() {
        this.f35962a.g(new in.swiggy.android.commonsui.ui.arch.b(26), new LandingCollectionMatchHourCoordinator$observeMatchState$2(1, this, z5.class, "show", "show(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new eg(this, 5));
    }
}
