package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.widget.ImageView;
import com.google.android.exoplayer2.ui.PlayerView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j1 implements q0, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f83854a;
    public final WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f83855c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.exoplayer2.r f83856d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commonsui.exoplayer.f f83857e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f83858f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f83859g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f83860h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h1 f83861i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f83862j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f83863k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f83864l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f83865m;
    public final i1 n;

    public j1(PlayerView playerView, ImageView imageView, e0 e0Var) {
        playerView.getClass();
        imageView.getClass();
        e0Var.getClass();
        this.f83854a = e0Var;
        this.b = new WeakReference(playerView);
        this.f83855c = new WeakReference(imageView);
        this.f83861i = f1.f83826a;
        this.n = new i1(this, 0);
    }

    public static final boolean a(j1 j1Var) {
        com.google.android.exoplayer2.x0 x0VarI;
        com.google.android.exoplayer2.r rVar = j1Var.f83856d;
        return Intrinsics.e((rVar == null || (x0VarI = rVar.i()) == null) ? null : x0VarI.f19913a, j1Var.f83854a.f83816a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    public final void b() {
        boolean z;
        if (!Intrinsics.e(this.f83861i, f1.f83826a) || this.f83864l) {
            return;
        }
        if (this.f83858f) {
            com.google.android.exoplayer2.r rVar = this.f83856d;
            z = rVar != null ? rVar.H() : true;
        }
        this.f83865m = z;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    public final void c() {
        boolean z;
        if (Intrinsics.e(this.f83861i, f1.f83826a)) {
            b();
            this.f83861i = g1.f83840a;
            if (this.f83864l) {
                z = this.f83865m;
            } else if (this.f83858f) {
                com.google.android.exoplayer2.r rVar = this.f83856d;
                if (rVar != null ? rVar.H() : true) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            this.f83862j = z;
            this.f83863k = z;
            com.google.android.exoplayer2.r rVar2 = this.f83856d;
            if (rVar2 != null) {
                rVar2.pause();
            }
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.z
    public final void d() {
        if (Intrinsics.e(this.f83861i, e1.f83824a)) {
            PlayerView playerView = (PlayerView) this.b.get();
            if (playerView == null || !playerView.isAttachedToWindow()) {
                return;
            }
            boolean z = this.f83863k;
            f1 f1Var = f1.f83826a;
            if (z && this.f83858f && this.f83856d != null && playerView.getPlayer() == this.f83856d) {
                this.f83861i = f1Var;
                this.f83862j = false;
                this.f83863k = false;
                this.f83865m = true;
                h();
                return;
            }
            if (this.f83856d != null) {
                releasePlayer();
            } else {
                playerView.setPlayer(null);
            }
            this.f83861i = f1Var;
            this.f83862j = false;
            this.f83863k = false;
            this.f83865m = false;
            this.f83858f = false;
        }
        if (this.f83858f) {
            return;
        }
        this.f83858f = true;
        if (Intrinsics.e(this.f83861i, g1.f83840a)) {
            this.f83862j = true;
            this.f83865m = true;
            return;
        }
        e0 e0Var = this.f83854a;
        if (((Boolean) e0Var.f83822h.invoke(MediaPlaybackIntent.AUTOMATIC)).booleanValue()) {
            r0 r0Var = e0Var.f83819e;
            if (r0Var != null) {
                r0Var.m(this, Priority.Default);
                return;
            }
            return;
        }
        ImageView imageView = (ImageView) this.f83855c.get();
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    public final void e() {
        b();
        this.f83864l = true;
        com.google.android.exoplayer2.r rVar = this.f83856d;
        if (rVar != null) {
            rVar.pause();
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.z
    public final void f() {
        this.f83858f = false;
        this.f83862j = false;
        this.f83863k = false;
        this.f83865m = false;
        releasePlayer();
        if (Intrinsics.e(this.f83861i, e1.f83824a)) {
            this.f83861i = f1.f83826a;
        }
    }

    public final void g() {
        if (Intrinsics.e(this.f83861i, g1.f83840a)) {
            this.f83861i = f1.f83826a;
            boolean z = this.f83862j;
            this.f83862j = false;
            this.f83863k = false;
            if (!z || !this.f83858f) {
                this.f83865m = false;
                return;
            }
            PlayerView playerView = (PlayerView) this.b.get();
            if (playerView == null || !playerView.isAttachedToWindow()) {
                this.f83861i = e1.f83824a;
            } else {
                h();
            }
        }
    }

    public final void h() {
        if (this.f83858f && Intrinsics.e(this.f83861i, f1.f83826a) && !this.f83864l && this.f83865m) {
            com.google.android.exoplayer2.r rVar = this.f83856d;
            if (rVar != null) {
                rVar.d0();
            } else {
                r0 r0Var = this.f83854a.f83819e;
                if (r0Var != null) {
                    r0Var.m(this, Priority.Default);
                }
            }
            this.f83865m = false;
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.q0
    public final void onPlayerAvailable(com.google.android.exoplayer2.r rVar) {
        this.f83856d = rVar;
        PlayerView playerView = (PlayerView) this.b.get();
        if (playerView == null || !this.f83858f || Intrinsics.e(this.f83861i, e1.f83824a)) {
            releasePlayer();
            return;
        }
        this.f83857e = new in.swiggy.android.commonsui.exoplayer.f(rVar, new in.swiggy.android.widget.restaurant.collection.header.compose.a(27, this, playerView.getContext().getApplicationContext()));
        kotlin.jvm.functions.c cVar = this.f83854a.b;
        Context context = playerView.getContext();
        context.getClass();
        com.google.android.exoplayer2.source.j0 j0Var = (com.google.android.exoplayer2.source.j0) cVar.invoke(context, Integer.valueOf(playerView.getWidth()), Integer.valueOf(playerView.getHeight()));
        if (j0Var != null) {
            rVar.o0(j0Var, true);
            rVar.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        rVar.W(this.n);
        playerView.setPlayer(rVar);
        rVar.v(Intrinsics.e(this.f83861i, f1.f83826a) && !this.f83864l);
        rVar.b();
    }

    @Override // in.swiggy.dls.im.componentkit.items.q0
    public final void releasePlayer() {
        com.google.android.exoplayer2.r rVar = this.f83856d;
        this.f83856d = null;
        this.f83863k = false;
        if (!this.f83858f) {
            this.f83865m = false;
        }
        in.swiggy.android.commonsui.exoplayer.f fVar = this.f83857e;
        if (fVar != null) {
            fVar.a();
        }
        this.f83857e = null;
        if (rVar != null) {
            rVar.l(this.n);
        }
        PlayerView playerView = (PlayerView) this.b.get();
        if (playerView != null) {
            playerView.setPlayer(null);
        }
        ImageView imageView = (ImageView) this.f83855c.get();
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        r0 r0Var = this.f83854a.f83819e;
        if (r0Var != null) {
            r0Var.n(this);
        }
    }
}
