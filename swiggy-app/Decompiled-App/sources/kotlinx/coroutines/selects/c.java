package kotlinx.coroutines.selects;

import com.google.android.play.core.appupdate.internal.l;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.internal.r;
import kotlinx.coroutines.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f88243a;
    public final kotlin.jvm.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f88244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f88245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SuspendLambda f88246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlin.jvm.functions.c f88247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f88248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f88249h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f88250i;

    public c(d dVar, Object obj, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, l lVar, SuspendLambda suspendLambda, kotlin.jvm.functions.c cVar3) {
        this.f88250i = dVar;
        this.f88243a = obj;
        this.b = cVar;
        this.f88244c = cVar2;
        this.f88245d = lVar;
        this.f88246e = suspendLambda;
        this.f88247f = cVar3;
    }

    public final void a() {
        Object obj = this.f88248g;
        if (obj instanceof r) {
            ((r) obj).h(this.f88249h, this.f88250i.f88252a);
            return;
        }
        q0 q0Var = obj instanceof q0 ? (q0) obj : null;
        if (q0Var != null) {
            q0Var.dispose();
        }
    }
}
