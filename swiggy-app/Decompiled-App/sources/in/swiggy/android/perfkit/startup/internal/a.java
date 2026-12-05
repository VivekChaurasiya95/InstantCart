package in.swiggy.android.perfkit.startup.internal;

import android.app.Activity;
import in.swiggy.android.perfkit.logging.PerfkitLogLevel;
import in.swiggy.android.perfkit.startup.internal.app_lifecycle.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f62054a;
    public final /* synthetic */ Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62056d;

    public /* synthetic */ a(b bVar, Activity activity, String str, String str2) {
        this.f62054a = bVar;
        this.b = activity;
        this.f62055c = str;
        this.f62056d = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.perfkit.startup.internal.data.c cVar = f.f62071d;
        if (cVar == null) {
            return Unit.f87273a;
        }
        f.f62071d = null;
        Long l2 = cVar.f62103c;
        b bVar = this.f62054a;
        if (l2 != null && l2.longValue() < 500) {
            in.swiggy.android.perfkit.utils.b bVar2 = bVar.f62074c;
            bVar2.getClass();
            bVar2.b(PerfkitLogLevel.DEBUG, "not a real launch");
            return Unit.f87273a;
        }
        long j2 = cVar.f62102a;
        d0 d0Var = (d0) bVar.b.getF87262a();
        e eVar = o0.f88175a;
        n.w(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new AppStartMeasureLifeCycleCallBacks$onAppLaunch$1(this.b, bVar, this.f62055c, this.f62056d, j2, null), 2);
        return Unit.f87273a;
    }
}
