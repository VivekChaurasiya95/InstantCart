package in.swiggy.dls.do_component_kit.toptoolbarwidget.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.dls.filterchip.dropdown.c;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dodigitalmenu.viewmodel.x0;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.componentkit.menuitem.d0;
import in.swiggy.dls.do_component_kit.f;
import in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f83254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f83255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f83256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final x0 f83257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.restaurantlist.usecase.a f83258i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h hVar, g gVar, q0 q0Var, x0 x0Var) {
        super(new c(7));
        hVar.getClass();
        gVar.getClass();
        this.f83254e = hVar;
        this.f83255f = gVar;
        this.f83256g = q0Var;
        this.f83257h = x0Var;
        this.f83258i = new in.swiggy.dls.componentkit.restaurantlist.usecase.a(3);
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        String str;
        a aVar = (a) w1Var;
        d dVar = (d) w(i2);
        dVar.getClass();
        b bVar = aVar.v;
        in.swiggy.android.dls.databinding.h hVar = aVar.u;
        DlsTextView dlsTextView = (DlsTextView) hVar.b;
        AppCompatImageView appCompatImageView = (AppCompatImageView) hVar.f44996e;
        dlsTextView.setText(dVar.b);
        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.f44995d;
        int dimensionPixelSize = constraintLayout.getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_dimen_18dp);
        in.swiggy.dls.do_component_kit.toptoolbarwidget.model.a aVar2 = dVar.f83248c;
        if (aVar2 == null || (str = aVar2.f83236a) == null) {
            in.swiggy.android.nux.fragments.b.P(appCompatImageView, false);
        } else {
            bVar.f83255f.a(bVar.f83254e.b(dimensionPixelSize, dimensionPixelSize, str), appCompatImageView, bVar.f83258i);
            in.swiggy.android.nux.fragments.b.n0(appCompatImageView, false);
        }
        constraintLayout.setOnClickListener(new d0(14, bVar, dVar));
        int iP = aVar.p();
        int iE = bVar.e() - 1;
        View view = hVar.f44994c;
        if (iP == iE) {
            in.swiggy.android.nux.fragments.b.P(view, false);
        } else {
            in.swiggy.android.nux.fragments.b.n0(view, false);
        }
        x0 x0Var = this.f83257h;
        if (x0Var != null) {
            x0Var.invoke(dVar);
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        View viewU;
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.do_component_kit.g.dls_ck_pop_up_component_item, viewGroup, false);
        int i3 = f.action_text;
        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
        if (dlsTextView != null && (viewU = com.facebook.appevents.c.u(viewInflate, (i3 = f.divider_view))) != null) {
            i3 = f.lhs_action_icon;
            AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(viewInflate, i3);
            if (appCompatImageView != null) {
                return new a(this, new in.swiggy.android.dls.databinding.h((ViewGroup) viewInflate, (View) dlsTextView, viewU, (View) appCompatImageView, 13));
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        return null;
    }
}
