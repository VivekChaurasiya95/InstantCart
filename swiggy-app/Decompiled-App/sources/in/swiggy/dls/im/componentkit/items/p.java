package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.ui.PlayerView;
import in.swiggy.dls.im.componentkit.image.ZoomableImageView;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends androidx.recyclerview.widget.v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f83944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f83945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f83946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f83947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f83948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f83949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.imOverlay.multivariant.viewmodel.j f83950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f83951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f83952l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f83953m;

    public p(boolean z, List list, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, int i3, int i4, in.swiggy.android.imOverlay.multivariant.viewmodel.j jVar, Function1 function1) {
        list.getClass();
        hVar.getClass();
        gVar.getClass();
        this.f83944d = z;
        this.f83945e = hVar;
        this.f83946f = gVar;
        this.f83947g = i2;
        this.f83948h = i3;
        this.f83949i = i4;
        this.f83950j = jVar;
        this.f83951k = function1;
        this.f83952l = true;
        this.f83953m = list;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        boolean z = this.f83952l;
        List list = this.f83953m;
        if (!z || list.size() <= 1) {
            return list.size();
        }
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        boolean z = this.f83952l;
        List list = this.f83953m;
        if (z) {
            i2 %= list.size();
        }
        f0 f0Var = (f0) list.get(i2);
        if (f0Var instanceof d0) {
            return 0;
        }
        if (f0Var instanceof e0) {
            return 1;
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        boolean z = this.f83952l;
        List list = this.f83953m;
        if (z) {
            i2 %= list.size();
        }
        f0 f0Var = (f0) list.get(i2);
        boolean z2 = w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.b;
        int i3 = 0;
        int i4 = this.f83948h;
        int i5 = this.f83949i;
        in.swiggy.android.dls.imageloading.g gVar = this.f83946f;
        in.swiggy.android.dls.imageloading.h hVar = this.f83945e;
        if (z2 && (f0Var instanceof d0)) {
            in.swiggy.dls.im.componentkit.items.viewholder.b bVar = (in.swiggy.dls.im.componentkit.items.viewholder.b) w1Var;
            d0 d0Var = (d0) f0Var;
            hVar.getClass();
            gVar.getClass();
            String str = d0Var.f83802a;
            Integer num = d0Var.b;
            String strB = hVar.b(i4, i5, str);
            boolean z3 = bVar.v;
            in.swiggy.android.clusterwidget.databinding.g gVar2 = bVar.u;
            if (z3) {
                ((ZoomableImageView) gVar2.f31141c).setVisibility(0);
                ((AppCompatImageView) gVar2.f31142d).setVisibility(8);
            } else {
                ((AppCompatImageView) gVar2.f31142d).setVisibility(0);
                ((ZoomableImageView) gVar2.f31141c).setVisibility(8);
            }
            if (z3) {
                if (num != null) {
                    ((ZoomableImageView) gVar2.f31141c).setImageResource(num.intValue());
                }
                ((ZoomableImageView) gVar2.f31141c).d();
                gVar.a(strB, (ZoomableImageView) gVar2.f31141c, new in.swiggy.android.nux.databinding.a0(bVar, 18));
                return;
            }
            gVar.a(strB, (AppCompatImageView) gVar2.f31142d, bVar.w);
            if (num != null) {
                ((AppCompatImageView) gVar2.f31142d).setImageResource(num.intValue());
                return;
            }
            return;
        }
        if ((w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.f) && (f0Var instanceof e0)) {
            in.swiggy.dls.im.componentkit.items.viewholder.f fVar = (in.swiggy.dls.im.componentkit.items.viewholder.f) w1Var;
            e0 e0Var = (e0) f0Var;
            hVar.getClass();
            gVar.getClass();
            in.swiggy.android.dls.databinding.e eVar = fVar.u;
            FrameLayout frameLayout = (FrameLayout) eVar.f44985d;
            AppCompatImageView appCompatImageView = ((in.swiggy.android.blpathways.databinding.g) eVar.f44986e).f30562c;
            ImageButton imageButton = (ImageButton) eVar.f44987f;
            ConstraintLayout constraintLayout = (ConstraintLayout) eVar.b;
            frameLayout.getLayoutParams().height = fVar.w;
            fVar.y = e0Var;
            kotlin.jvm.functions.c cVar = e0Var.b;
            Context context = constraintLayout.getContext();
            context.getClass();
            fVar.z = (com.google.android.exoplayer2.source.j0) cVar.invoke(context, Integer.valueOf(i5), Integer.valueOf(i5));
            fVar.C = false;
            fVar.D = false;
            Function1 function1 = fVar.v;
            if (function1 != null) {
                function1.invoke(new in.swiggy.dls.im.componentkit.items.viewholder.e(fVar));
            }
            imageButton.setOnClickListener(new in.swiggy.dls.im.componentkit.items.viewholder.d(fVar, i3));
            constraintLayout.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(25, this.f83950j));
            appCompatImageView.setVisibility(0);
            imageButton.setVisibility(0);
            String strB2 = hVar.b(i4, i5, e0Var.f83818d);
            appCompatImageView.getClass();
            gVar.a(strB2, appCompatImageView, new in.swiggy.dls.componentkit.view.recycler.c(8));
            if (fVar.B) {
                fVar.T(MediaPlaybackIntent.AUTOMATIC);
            }
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        View viewU;
        if (i2 != 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.im.componentkit.e.im_ck_full_screen_preview_item, viewGroup, false);
            int i3 = in.swiggy.dls.im.componentkit.d.full_screen_image_preview;
            ZoomableImageView zoomableImageView = (ZoomableImageView) com.facebook.appevents.c.u(viewInflate, i3);
            if (zoomableImageView != null) {
                i3 = in.swiggy.dls.im.componentkit.d.full_screen_image_preview_no_zoom;
                AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewInflate, i3);
                if (appCompatImageView != null) {
                    return new in.swiggy.dls.im.componentkit.items.viewholder.b(new in.swiggy.android.clusterwidget.databinding.g((CoordinatorLayout) viewInflate, zoomableImageView, appCompatImageView, 10), this.f83944d);
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
            return null;
        }
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.im.componentkit.e.im_ck_full_screen_product_video_item, viewGroup, false);
        int i4 = in.swiggy.dls.im.componentkit.d.frame;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate2, i4);
        if (frameLayout != null) {
            i4 = in.swiggy.dls.im.componentkit.d.full_screen_video_player;
            PlayerView playerView = (PlayerView) com.facebook.appevents.c.u(viewInflate2, i4);
            if (playerView != null && (viewU = com.facebook.appevents.c.u(viewInflate2, (i4 = in.swiggy.dls.im.componentkit.d.image_layout))) != null) {
                in.swiggy.android.blpathways.databinding.g gVarA = in.swiggy.android.blpathways.databinding.g.a(viewU);
                i4 = in.swiggy.dls.im.componentkit.d.play_video_image_btn;
                ImageButton imageButton = (ImageButton) com.facebook.appevents.c.u(viewInflate2, i4);
                if (imageButton != null) {
                    return new in.swiggy.dls.im.componentkit.items.viewholder.f(new in.swiggy.android.dls.databinding.e((ConstraintLayout) viewInflate2, frameLayout, playerView, gVarA, imageButton), this.f83951k, this.f83947g);
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i4)));
        return null;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void s(w1 w1Var) {
        in.swiggy.dls.im.componentkit.items.viewholder.f fVar = w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.f ? (in.swiggy.dls.im.componentkit.items.viewholder.f) w1Var : null;
        if (fVar == null || !fVar.B) {
            return;
        }
        fVar.T(MediaPlaybackIntent.AUTOMATIC);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void t(w1 w1Var) {
        in.swiggy.dls.im.componentkit.items.viewholder.f fVar = w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.f ? (in.swiggy.dls.im.componentkit.items.viewholder.f) w1Var : null;
        if (fVar != null) {
            fVar.S();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void u(w1 w1Var) {
        w1Var.getClass();
        if (w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.f) {
            Function1 function1 = ((in.swiggy.dls.im.componentkit.items.viewholder.f) w1Var).v;
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        if (w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.b) {
            in.swiggy.android.clusterwidget.databinding.g gVar = ((in.swiggy.dls.im.componentkit.items.viewholder.b) w1Var).u;
            ((ZoomableImageView) gVar.f31141c).setImageDrawable(null);
            ((ZoomableImageView) gVar.f31141c).d();
            ((AppCompatImageView) gVar.f31142d).setImageDrawable(null);
        }
    }
}
