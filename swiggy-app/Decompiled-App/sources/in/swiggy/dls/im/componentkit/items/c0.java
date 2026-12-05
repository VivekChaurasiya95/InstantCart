package in.swiggy.dls.im.componentkit.items;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.ui.PlayerView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 extends androidx.recyclerview.widget.v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f83768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f83769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f83770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f83771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f83772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function1 f83773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f83774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f83775k;

    public c0(List list, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, int i2, int i3, Function0 function0, Function1 function1) {
        list.getClass();
        hVar.getClass();
        gVar.getClass();
        this.f83768d = hVar;
        this.f83769e = gVar;
        this.f83770f = i2;
        this.f83771g = i3;
        this.f83772h = function0;
        this.f83773i = function1;
        this.f83774j = true;
        this.f83775k = list;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        boolean z = this.f83774j;
        List list = this.f83775k;
        if (!z || list.size() <= 1) {
            return list.size();
        }
        return Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        boolean z = this.f83774j;
        List list = this.f83775k;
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
        boolean z = this.f83774j;
        List list = this.f83775k;
        if (z) {
            i2 %= list.size();
        }
        f0 f0Var = (f0) list.get(i2);
        boolean z2 = w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.a;
        Function0 function0 = this.f83772h;
        int i3 = this.f83770f;
        int i4 = this.f83771g;
        in.swiggy.android.dls.imageloading.g gVar = this.f83769e;
        in.swiggy.android.dls.imageloading.h hVar = this.f83768d;
        if (z2 && (f0Var instanceof d0)) {
            in.swiggy.dls.im.componentkit.items.viewholder.a aVar = (in.swiggy.dls.im.componentkit.items.viewholder.a) w1Var;
            d0 d0Var = (d0) f0Var;
            hVar.getClass();
            gVar.getClass();
            String strA = hVar.a(d0Var.f83802a, i3, i4, d0Var.f83803c);
            in.swiggy.android.blpathways.databinding.g gVar2 = aVar.u;
            AppCompatImageView appCompatImageView = gVar2.f30562c;
            appCompatImageView.getClass();
            gVar.a(strA, appCompatImageView, aVar.v);
            Integer num = d0Var.b;
            if (num != null) {
                gVar2.f30562c.setBackgroundResource(num.intValue());
            }
            gVar2.b.setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(24, function0));
            return;
        }
        if ((w1Var instanceof in.swiggy.dls.im.componentkit.items.viewholder.g) && (f0Var instanceof e0)) {
            in.swiggy.dls.im.componentkit.items.viewholder.g gVar3 = (in.swiggy.dls.im.componentkit.items.viewholder.g) w1Var;
            e0 e0Var = (e0) f0Var;
            hVar.getClass();
            gVar.getClass();
            gVar3.x = e0Var;
            gVar3.y = false;
            kotlin.jvm.functions.c cVar = e0Var.b;
            in.swiggy.android.dls.databinding.h hVar2 = gVar3.u;
            FrameLayout frameLayout = (FrameLayout) hVar2.f44995d;
            ImageButton imageButton = (ImageButton) hVar2.b;
            Context context = frameLayout.getContext();
            context.getClass();
            gVar3.z = (com.google.android.exoplayer2.source.j0) cVar.invoke(context, Integer.valueOf(i4), Integer.valueOf(i3));
            ((FrameLayout) hVar2.f44995d).setOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(26, function0));
            imageButton.setImageResource(in.swiggy.dls.im.componentkit.c.ic_reel_play_button);
            imageButton.setVisibility(8);
            imageButton.setOnClickListener(new in.swiggy.dls.componentkit.restaurantlist.datamodels.q(gVar3, 28));
            Function1 function1 = gVar3.v;
            if (function1 != null) {
                function1.invoke(gVar3);
            }
            gVar3.C = false;
            gVar3.D = false;
            String strB = hVar.b(i3, i4, e0Var.f83818d);
            AppCompatImageView appCompatImageView2 = ((in.swiggy.android.blpathways.databinding.g) hVar2.f44996e).f30562c;
            appCompatImageView2.getClass();
            gVar.a(strB, appCompatImageView2, new in.swiggy.dls.componentkit.restaurantlist.usecase.a(9));
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        if (i2 != 1) {
            return new in.swiggy.dls.im.componentkit.items.viewholder.a(in.swiggy.android.blpathways.databinding.g.a(LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.im.componentkit.e.im_ck_product_image_item, viewGroup, false)));
        }
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.im.componentkit.e.im_ck_product_video_item, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        int i3 = in.swiggy.dls.im.componentkit.d.image_layout;
        View viewU = com.facebook.appevents.c.u(viewInflate, i3);
        if (viewU != null) {
            in.swiggy.android.blpathways.databinding.g gVarA = in.swiggy.android.blpathways.databinding.g.a(viewU);
            i3 = in.swiggy.dls.im.componentkit.d.play_pause_button;
            ImageButton imageButton = (ImageButton) com.facebook.appevents.c.u(viewInflate, i3);
            if (imageButton != null) {
                i3 = in.swiggy.dls.im.componentkit.d.playerView;
                PlayerView playerView = (PlayerView) com.facebook.appevents.c.u(viewInflate, i3);
                if (playerView != null) {
                    return new in.swiggy.dls.im.componentkit.items.viewholder.g(new in.swiggy.android.dls.databinding.h(frameLayout, gVarA, imageButton, playerView, 17), this.f83773i);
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
}
