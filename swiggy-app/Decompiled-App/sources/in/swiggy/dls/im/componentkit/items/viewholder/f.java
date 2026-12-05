package in.swiggy.dls.im.componentkit.items.viewholder;

import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.e0;
import com.google.android.exoplayer2.q;
import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.ui.DefaultTimeBar;
import com.google.android.exoplayer2.ui.PlayerView;
import com.google.android.exoplayer2.x0;
import in.swiggy.android.dls.i;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import in.swiggy.dls.im.componentkit.items.i1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends w1 {
    public in.swiggy.android.commonsui.exoplayer.f A;
    public boolean B;
    public boolean C;
    public boolean D;
    public in.swiggy.android.clusterwidget.databinding.g E;
    public boolean F;
    public final i1 G;
    public final in.swiggy.android.dls.databinding.e u;
    public final Function1 v;
    public final int w;
    public e0 x;
    public in.swiggy.dls.im.componentkit.items.e0 y;
    public j0 z;

    public f(in.swiggy.android.dls.databinding.e eVar, Function1 function1, int i2) {
        super((ConstraintLayout) eVar.b);
        this.u = eVar;
        this.v = function1;
        this.w = i2;
        this.G = new i1(this, 1);
    }

    public static final boolean Q(f fVar) {
        String str;
        x0 x0VarI;
        in.swiggy.dls.im.componentkit.items.e0 e0Var = fVar.y;
        if (e0Var == null || (str = e0Var.f83816a) == null) {
            return false;
        }
        e0 e0Var2 = fVar.x;
        return Intrinsics.e((e0Var2 == null || (x0VarI = e0Var2.i()) == null) ? null : x0VarI.f19913a, str);
    }

    public final void R() {
        e0 e0Var;
        int i2 = 1;
        if (this.x == null) {
            in.swiggy.android.dls.databinding.e eVar = this.u;
            ConstraintLayout constraintLayout = (ConstraintLayout) eVar.b;
            PlayerView playerView = (PlayerView) eVar.f44984c;
            e0 e0VarA = new q(constraintLayout.getContext()).a();
            this.x = e0VarA;
            playerView.setPlayer(e0VarA);
            e0 e0Var2 = this.x;
            if (e0Var2 != null) {
                e0Var2.W(this.G);
            }
            if (this.y != null && (e0Var = this.x) != null) {
                this.A = new in.swiggy.android.commonsui.exoplayer.f(e0Var, new in.swiggy.android.widget.grid.dish.first.compose.j0(this, 27));
            }
            int i3 = in.swiggy.dls.im.componentkit.d.exo_mute;
            ImageButton imageButton = (ImageButton) com.facebook.appevents.c.u(playerView, i3);
            if (imageButton != null) {
                i3 = in.swiggy.dls.im.componentkit.d.exo_play_pause;
                ImageButton imageButton2 = (ImageButton) com.facebook.appevents.c.u(playerView, i3);
                if (imageButton2 != null) {
                    i3 = in.swiggy.dls.im.componentkit.d.exo_progress;
                    if (((DefaultTimeBar) com.facebook.appevents.c.u(playerView, i3)) != null) {
                        this.E = new in.swiggy.android.clusterwidget.databinding.g(playerView, imageButton, imageButton2, 11);
                        imageButton2.setOnClickListener(new d(this, i2));
                        in.swiggy.android.clusterwidget.databinding.g gVar = this.E;
                        if (gVar == null) {
                            Intrinsics.l("controlsBinding");
                            throw null;
                        }
                        ((ImageButton) gVar.f31141c).setOnClickListener(new d(this, 2));
                        e0 e0Var3 = this.x;
                        if (e0Var3 != null) {
                            e0Var3.T(1.0f);
                        }
                        U();
                    }
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(playerView.getResources().getResourceName(i3)));
            return;
        }
        j0 j0Var = this.z;
        if (j0Var != null) {
            e0 e0Var4 = this.x;
            if (e0Var4 != null) {
                e0Var4.k(j0Var);
            }
            e0 e0Var5 = this.x;
            if (e0Var5 != null) {
                e0Var5.b();
            }
            e0 e0Var6 = this.x;
            if (e0Var6 != null) {
                e0Var6.v(true);
            }
        }
        this.F = false;
        W();
    }

    public final void S() {
        in.swiggy.android.dls.databinding.e eVar = this.u;
        ((in.swiggy.android.blpathways.databinding.g) eVar.f44986e).f30562c.setVisibility(0);
        ((ImageButton) eVar.f44987f).setVisibility(0);
        in.swiggy.android.commonsui.exoplayer.f fVar = this.A;
        if (fVar != null) {
            fVar.a();
        }
        this.A = null;
        e0 e0Var = this.x;
        if (e0Var != null) {
            e0Var.l(this.G);
        }
        ((PlayerView) eVar.f44984c).setPlayer(null);
        e0 e0Var2 = this.x;
        if (e0Var2 != null) {
            e0Var2.release();
        }
        this.x = null;
        this.F = false;
    }

    public final void T(MediaPlaybackIntent mediaPlaybackIntent) {
        in.swiggy.dls.im.componentkit.items.e0 e0Var = this.y;
        if (e0Var != null && ((Boolean) e0Var.f83822h.invoke(mediaPlaybackIntent)).booleanValue()) {
            R();
            return;
        }
        in.swiggy.android.dls.databinding.e eVar = this.u;
        ((in.swiggy.android.blpathways.databinding.g) eVar.f44986e).f30562c.setVisibility(0);
        ((ImageButton) eVar.f44987f).setVisibility(0);
    }

    public final void U() {
        Float fValueOf;
        e0 e0Var = this.x;
        if (e0Var != null) {
            e0Var.Y0();
            fValueOf = Float.valueOf(e0Var.c0);
        } else {
            fValueOf = null;
        }
        boolean zC = Intrinsics.c(fValueOf, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        e0 e0Var2 = this.x;
        if (zC) {
            if (e0Var2 != null) {
                e0Var2.T(1.0f);
            }
            in.swiggy.android.clusterwidget.databinding.g gVar = this.E;
            if (gVar != null) {
                ((ImageButton) gVar.f31141c).setImageResource(i.dls_ic_mute_20dp);
                return;
            } else {
                Intrinsics.l("controlsBinding");
                throw null;
            }
        }
        if (e0Var2 != null) {
            e0Var2.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        in.swiggy.android.clusterwidget.databinding.g gVar2 = this.E;
        if (gVar2 != null) {
            ((ImageButton) gVar2.f31141c).setImageResource(i.dls_ic_unmute_20dp);
        } else {
            Intrinsics.l("controlsBinding");
            throw null;
        }
    }

    public final void V() {
        in.swiggy.dls.im.componentkit.items.e0 e0Var = this.y;
        if (e0Var == null || !((Boolean) e0Var.f83822h.invoke(MediaPlaybackIntent.USER_INITIATED)).booleanValue()) {
            return;
        }
        if (this.x == null) {
            R();
        }
        in.swiggy.android.dls.databinding.e eVar = this.u;
        ((ImageButton) eVar.f44987f).setVisibility(8);
        ((in.swiggy.android.blpathways.databinding.g) eVar.f44986e).f30562c.setVisibility(8);
        e0 e0Var2 = this.x;
        if (e0Var2 != null) {
            e0Var2.v(true);
        }
        this.F = true;
        W();
    }

    public final void W() {
        boolean z = this.F;
        in.swiggy.android.clusterwidget.databinding.g gVar = this.E;
        if (!z) {
            if (gVar != null) {
                ((ImageButton) gVar.f31142d).setImageResource(i.dls_ic_play_20dp);
                return;
            } else {
                Intrinsics.l("controlsBinding");
                throw null;
            }
        }
        if (gVar == null) {
            Intrinsics.l("controlsBinding");
            throw null;
        }
        ((ImageButton) gVar.f31142d).setImageResource(i.dls_ic_pause_20dp);
        ((ImageButton) this.u.f44987f).setVisibility(8);
    }
}
