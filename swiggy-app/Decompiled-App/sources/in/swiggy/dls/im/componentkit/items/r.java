package in.swiggy.dls.im.componentkit.items;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.w1;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends androidx.recyclerview.widget.v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f83976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f83977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f83978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f83979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.food.feature.offers.bottomsheet.a f83980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f83981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f83982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f83983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f83984l;

    public r(List list, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, in.swiggy.android.food.feature.offers.bottomsheet.a aVar, Function1 function1) {
        list.getClass();
        hVar.getClass();
        gVar.getClass();
        this.f83976d = hVar;
        this.f83977e = gVar;
        this.f83978f = 120;
        this.f83979g = i2;
        this.f83980h = aVar;
        this.f83981i = function1;
        this.f83982j = true;
        this.f83983k = list;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        boolean z = this.f83982j;
        List list = this.f83983k;
        if (!z || list.size() <= 1) {
            return list.size();
        }
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        f0 f0VarW = w(i2);
        if (f0VarW instanceof d0) {
            return 0;
        }
        if (f0VarW instanceof e0) {
            return 1;
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        int size = i2;
        f0 f0VarW = w(size);
        if (this.f83982j) {
            List list = this.f83983k;
            if (!list.isEmpty()) {
                size %= list.size();
            }
        }
        int i3 = 0;
        boolean z = size == this.f83984l;
        if (w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.c) {
            int i4 = this.f83979g;
            if (z) {
                i4 = (int) (i4 * 1.2f);
            }
            in.swiggy.dls.im.componentkit.items.viewholder.c cVar = (in.swiggy.dls.im.componentkit.items.viewholder.c) w1Var;
            q qVar = new q(this, size, i3);
            f0VarW.getClass();
            in.swiggy.android.dls.imageloading.h hVar = this.f83976d;
            hVar.getClass();
            in.swiggy.android.dls.imageloading.g gVar = this.f83977e;
            gVar.getClass();
            in.swiggy.android.commonsui.ui.databinding.j jVar = cVar.u;
            MaterialCardView materialCardView = (MaterialCardView) jVar.f32421d;
            FrameLayout frameLayout = (FrameLayout) jVar.f32424g;
            LinearLayout linearLayout = (LinearLayout) jVar.b;
            View view = (View) jVar.f32422e;
            AppCompatImageView appCompatImageView = (AppCompatImageView) jVar.f32423f;
            materialCardView.getClass();
            ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            layoutParams.width = i4;
            int i5 = this.f83978f;
            layoutParams.height = i5;
            materialCardView.setLayoutParams(layoutParams);
            view.setVisibility(z ? 0 : 4);
            int i6 = i4;
            appCompatImageView.animate().scaleX(z ? 1.1f : 1.0f).setDuration(200L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
            view.setVisibility(z ? 0 : 4);
            if (f0VarW instanceof d0) {
                linearLayout.setVisibility(0);
                frameLayout.setVisibility(8);
                d0 d0Var = (d0) f0VarW;
                gVar.a(hVar.b(i6, i5, d0Var.f83802a), appCompatImageView, cVar.v);
                Integer num = d0Var.b;
                if (num != null) {
                    appCompatImageView.setBackgroundResource(num.intValue());
                }
            } else {
                frameLayout.setVisibility(0);
                linearLayout.setVisibility(8);
            }
            ((MaterialCardView) jVar.f32420c).setOnClickListener(new in.swiggy.dls.componentkit.restaurantlist.datamodels.q(qVar, 27));
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        View viewU;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.im.componentkit.e.im_ck_full_screen_preview_thumbnail_item, viewGroup, false);
        MaterialCardView materialCardView = (MaterialCardView) viewInflate;
        int i3 = in.swiggy.dls.im.componentkit.d.full_screen_product_thumbnail_image_linear_layout;
        LinearLayout linearLayout = (LinearLayout) com.facebook.appevents.c.u(viewInflate, i3);
        if (linearLayout != null) {
            i3 = in.swiggy.dls.im.componentkit.d.full_screen_product_thumbnail_image_view;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewInflate, i3);
            if (appCompatImageView != null) {
                i3 = in.swiggy.dls.im.componentkit.d.full_screen_product_thumbnail_video_frame_layout;
                FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i3);
                if (frameLayout != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i3 = in.swiggy.dls.im.componentkit.d.selection_indicator))) != null) {
                    return new in.swiggy.dls.im.componentkit.items.viewholder.c(new in.swiggy.android.commonsui.ui.databinding.j(materialCardView, materialCardView, linearLayout, appCompatImageView, frameLayout, viewU));
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        return null;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void s(w1 w1Var) {
        in.swiggy.dls.im.componentkit.items.viewholder.g gVar = w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.g ? (in.swiggy.dls.im.componentkit.items.viewholder.g) w1Var : null;
        if (gVar == null || !gVar.B) {
            return;
        }
        gVar.S(MediaPlaybackIntent.AUTOMATIC, Priority.Immediate);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void t(w1 w1Var) {
        in.swiggy.dls.im.componentkit.items.viewholder.g gVar = w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.g ? (in.swiggy.dls.im.componentkit.items.viewholder.g) w1Var : null;
        if (gVar != null) {
            gVar.releasePlayer();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final void u(w1 w1Var) {
        w1Var.getClass();
        in.swiggy.dls.im.componentkit.items.viewholder.g gVar = w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.g ? (in.swiggy.dls.im.componentkit.items.viewholder.g) w1Var : null;
        if (gVar != null) {
            gVar.R();
        }
    }

    public final f0 w(int i2) {
        boolean z = this.f83982j;
        List list = this.f83983k;
        if (z && !list.isEmpty()) {
            i2 %= list.size();
        }
        return (f0) list.get(i2);
    }

    public final void x(int i2) {
        int i3 = this.f83984l;
        if (this.f83982j) {
            List list = this.f83983k;
            if (!list.isEmpty()) {
                i2 %= list.size();
            }
        }
        this.f83984l = i2;
        if (i3 != i2) {
            i(i3);
            i(this.f83984l);
        }
    }
}
