package in.swiggy.android.searchresults;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u1 f64011a;

    public f(Context context, in.swiggy.android.apputils.h hVar) {
        context.getClass();
        hVar.getClass();
    }

    public final void a(Function0 function0, in.swiggy.android.analytics.interfaces.a aVar, String str, kotlinx.coroutines.d0 d0Var, boolean z) {
        aVar.getClass();
        str.getClass();
        d0Var.getClass();
        u1 u1Var = this.f64011a;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
        this.f64011a = kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.internal.m.f88127a, null, new NetworkStatusListener$doActionOnConnectionEstablished$1(z, aVar, str, function0, null), 2);
    }
}
