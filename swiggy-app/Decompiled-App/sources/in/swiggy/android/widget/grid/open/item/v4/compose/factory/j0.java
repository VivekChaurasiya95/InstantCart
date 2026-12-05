package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.content.Context;
import android.view.Surface;
import com.google.android.exoplayer2.x0;
import in.swiggy.dls.im.componentkit.items.Priority;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.r0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.im.componentkit.items.e0 f72536a;
    public final w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f72537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f72538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f72539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f72540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f72541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.exoplayer2.r f72542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f72543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.exoplayer.f f72544j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f72545k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f72546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f72547m;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public h0 n = f0.f72519a;
    public final i0 t = new i0(this);

    public j0(in.swiggy.dls.im.componentkit.items.e0 e0Var, w wVar, w wVar2) {
        this.f72536a = e0Var;
        this.b = wVar;
        this.f72537c = wVar2;
    }

    public static final boolean a(j0 j0Var) {
        x0 x0VarI;
        com.google.android.exoplayer2.r rVar = j0Var.f72542h;
        return Intrinsics.e((rVar == null || (x0VarI = rVar.i()) == null) ? null : x0VarI.f19913a, j0Var.f72536a.f83816a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public final void b() {
        boolean z;
        if (!this.n.equals(f0.f72519a) || this.q) {
            return;
        }
        if (this.f72545k) {
            com.google.android.exoplayer2.r rVar = this.f72542h;
            z = rVar != null ? rVar.H() : true;
        }
        this.r = z;
    }

    public final void c() {
        boolean z = this.f72545k;
        e0 e0Var = e0.f72517a;
        if (z || this.f72542h != null || this.f72543i || this.n.equals(e0Var)) {
            this.f72545k = false;
            this.o = false;
            this.p = false;
            this.r = false;
            releasePlayer();
            if (this.n.equals(e0Var)) {
                this.n = f0.f72519a;
            }
        }
    }

    public final void d() {
        if (this.f72545k && this.n.equals(f0.f72519a) && !this.q && this.r) {
            com.google.android.exoplayer2.r rVar = this.f72542h;
            if (rVar != null) {
                rVar.d0();
            } else {
                this.f72543i = true;
                r0 r0Var = this.f72536a.f83819e;
                if (r0Var != null) {
                    r0Var.m(this, Priority.Default);
                }
            }
            this.r = false;
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.q0
    public final void onPlayerAvailable(com.google.android.exoplayer2.r rVar) {
        int i2;
        this.f72542h = rVar;
        Surface surface = this.f72539e;
        Context context = this.f72538d;
        if (surface == null || !surface.isValid() || context == null || !this.f72545k || this.n.equals(e0.f72517a)) {
            releasePlayer();
            return;
        }
        this.f72544j = new in.swiggy.android.commonsui.exoplayer.f(rVar, new in.swiggy.android.widget.grid.dish.first.compose.e0(10, this, context));
        rVar.o0((com.google.android.exoplayer2.source.j0) this.f72536a.b.invoke(context, Integer.valueOf(this.f72540f), Integer.valueOf(this.f72541g)), true);
        rVar.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        rVar.W(this.t);
        rVar.d(surface);
        rVar.v(this.n.equals(f0.f72519a) && !this.q);
        rVar.b();
        com.google.android.exoplayer2.video.u uVarN = rVar.N();
        uVarN.getClass();
        int i3 = uVarN.f19906a;
        if (i3 == 0 || (i2 = uVarN.b) == 0) {
            return;
        }
        this.f72537c.invoke(new in.swiggy.android.widget.grid.open.item.v4.compose.kit.c0(uVarN.f19908d, i3, i2, uVarN.f19907c));
    }

    @Override // in.swiggy.dls.im.componentkit.items.q0
    public final void releasePlayer() {
        r0 r0Var;
        com.google.android.exoplayer2.r rVar = this.f72542h;
        this.f72542h = null;
        this.p = false;
        if (!this.f72545k) {
            this.r = false;
        }
        in.swiggy.android.commonsui.exoplayer.f fVar = this.f72544j;
        if (fVar != null) {
            fVar.a();
        }
        this.f72544j = null;
        if (rVar != null) {
            rVar.l(this.t);
        }
        if (rVar != null) {
            rVar.S();
        }
        this.b.invoke(Boolean.TRUE);
        boolean z = this.f72543i || rVar != null;
        this.f72543i = false;
        if (!z || (r0Var = this.f72536a.f83819e) == null) {
            return;
        }
        r0Var.n(this);
    }
}
