package androidx.work;

import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f12351a = kotlin.jvm.internal.u.d(false);
    public final kotlinx.coroutines.scheduling.e b = o0.f88175a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f12352c = kotlin.jvm.internal.u.d(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f12353d = new s();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0 f12354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f12355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.appcompat.app.v f12356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.h f12357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.h f12358i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f12359j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f12360k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f12361l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f12362m;
    public final int n;
    public final boolean o;
    public final s p;

    public b(androidx.work.impl.model.j jVar) {
        h0 h0Var = (h0) jVar.f12629a;
        this.f12354e = h0Var == null ? i.f12394a : h0Var;
        this.f12355f = s.f12907a;
        this.f12356g = new androidx.appcompat.app.v(13);
        this.f12360k = 4;
        this.f12361l = Integer.MAX_VALUE;
        this.n = 20;
        this.f12357h = (in.swiggy.android.h) jVar.b;
        this.f12358i = (in.swiggy.android.h) jVar.f12630c;
        this.f12359j = (String) jVar.f12631d;
        this.f12362m = 8;
        this.o = true;
        this.p = new s();
    }
}
