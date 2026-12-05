package in.swiggy.dls.im.componentkit.items.viewholder;

import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.dls.databinding.h;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import in.swiggy.dls.im.componentkit.items.Priority;
import in.swiggy.dls.im.componentkit.items.e0;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.r0;
import in.swiggy.dls.im.componentkit.items.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends w1 implements q0, z {
    public in.swiggy.android.commonsui.exoplayer.f A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final in.swiggy.android.mxn.feature.home.video.e E;
    public final h u;
    public final Function1 v;
    public r w;
    public e0 x;
    public boolean y;
    public j0 z;

    public g(h hVar, Function1 function1) {
        super((FrameLayout) hVar.f44995d);
        this.u = hVar;
        this.v = function1;
        this.E = new in.swiggy.android.mxn.feature.home.video.e(this, 2);
    }

    public static final boolean Q(g gVar) {
        String str;
        x0 x0VarI;
        e0 e0Var = gVar.x;
        if (e0Var == null || (str = e0Var.f83816a) == null) {
            return false;
        }
        r rVar = gVar.w;
        return Intrinsics.e((rVar == null || (x0VarI = rVar.i()) == null) ? null : x0VarI.f19913a, str);
    }

    public final void R() {
        this.B = false;
        Function1 function1 = this.v;
        if (function1 != null) {
            function1.invoke(null);
        }
    }

    public final void S(MediaPlaybackIntent mediaPlaybackIntent, Priority priority) {
        e0 e0Var = this.x;
        if (e0Var == null) {
            return;
        }
        if (!((Boolean) e0Var.f83822h.invoke(mediaPlaybackIntent)).booleanValue()) {
            if (mediaPlaybackIntent == MediaPlaybackIntent.AUTOMATIC) {
                this.y = true;
            }
            ((in.swiggy.android.blpathways.databinding.g) this.u.f44996e).f30562c.setVisibility(0);
            T(false);
            return;
        }
        r rVar = this.w;
        if (rVar != null) {
            rVar.d0();
        } else {
            e0Var.f83819e.m(this, priority);
        }
    }

    public final void T(boolean z) {
        e0 e0Var;
        boolean z2 = this.y;
        h hVar = this.u;
        if (!z2 || (e0Var = this.x) == null || !e0Var.f83823i) {
            ((ImageButton) hVar.b).setVisibility(8);
        } else {
            ((ImageButton) hVar.b).setImageResource(z ? in.swiggy.dls.im.componentkit.c.ic_reel_pause_button : in.swiggy.dls.im.componentkit.c.ic_reel_play_button);
            ((ImageButton) hVar.b).setVisibility(0);
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.z
    public final void d() {
        if (this.B) {
            return;
        }
        this.B = true;
        S(MediaPlaybackIntent.AUTOMATIC, Priority.Default);
    }

    @Override // in.swiggy.dls.im.componentkit.items.z
    public final void f() {
        this.B = false;
        releasePlayer();
    }

    @Override // in.swiggy.dls.im.componentkit.items.q0
    public final void onPlayerAvailable(r rVar) {
        this.w = rVar;
        this.A = this.x != null ? new in.swiggy.android.commonsui.exoplayer.f(rVar, new in.swiggy.android.widget.grid.dish.first.compose.j0(this, 28)) : null;
        j0 j0Var = this.z;
        if (j0Var != null) {
            rVar.o0(j0Var, true);
            rVar.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        rVar.W(this.E);
        ((PlayerView) this.u.f44994c).setPlayer(rVar);
        rVar.v(true);
        rVar.b();
        T(false);
    }

    @Override // in.swiggy.dls.im.componentkit.items.q0
    public final void releasePlayer() {
        r0 r0Var;
        h hVar = this.u;
        ((in.swiggy.android.blpathways.databinding.g) hVar.f44996e).f30562c.setVisibility(0);
        T(false);
        in.swiggy.android.commonsui.exoplayer.f fVar = this.A;
        if (fVar != null) {
            fVar.a();
        }
        this.A = null;
        r rVar = this.w;
        if (rVar != null) {
            rVar.l(this.E);
        }
        e0 e0Var = this.x;
        if (e0Var != null && (r0Var = e0Var.f83819e) != null) {
            r0Var.n(this);
        }
        ((PlayerView) hVar.f44994c).setPlayer(null);
        this.w = null;
    }
}
