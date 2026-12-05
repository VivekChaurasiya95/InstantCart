package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.w0;
import androidx.recyclerview.widget.w1;
import com.google.android.exoplayer2.ui.m0;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.shape.m;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.databinding.h;
import in.swiggy.android.dls.filterchip.dropdown.c;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.f;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends k0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f83200e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f83201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g f83202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g f83203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f83204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f83205j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(j jVar, g gVar, in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g gVar2, in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.g gVar3, q0 q0Var) {
        super(new c(6));
        jVar.getClass();
        this.f83200e = jVar;
        this.f83201f = gVar;
        this.f83202g = gVar2;
        this.f83203h = gVar3;
        this.f83204i = q0Var;
        this.f83205j = -1;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        a aVar = (a) w1Var;
        in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b bVar = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) w(i2);
        bVar.getClass();
        boolean z = i2 == this.f83205j;
        b bVar2 = aVar.x;
        h hVar = aVar.u;
        DlsTextView dlsTextView = (DlsTextView) hVar.b;
        ShapeableImageView shapeableImageView = (ShapeableImageView) hVar.f44994c;
        ConstraintLayout constraintLayout = (ConstraintLayout) hVar.f44995d;
        dlsTextView.setText(bVar.b);
        Context context = constraintLayout.getContext();
        context.getClass();
        float fApplyDimension = TypedValue.applyDimension(1, 9.0f, context.getResources().getDisplayMetrics());
        m mVar = new m();
        mVar.h(fApplyDimension);
        mVar.j(fApplyDimension, 0);
        mVar.d(fApplyDimension);
        mVar.f(fApplyDimension);
        shapeableImageView.setShapeAppearanceModel(mVar.a());
        String str = bVar.f83208c;
        Integer num = bVar.f83209d;
        if (num != null) {
            shapeableImageView.setImageResource(num.intValue());
        } else if (str == null || StringsKt.T(str)) {
            shapeableImageView.setImageDrawable(null);
        } else {
            bVar2.f83201f.a(((in.swiggy.android.dls.imageloading.h) aVar.v.getF87262a()).b(constraintLayout.getContext().getResources().getDimensionPixelSize(d.dls_ck_dimen_28dp), constraintLayout.getContext().getResources().getDimensionPixelSize(d.dls_ck_dimen_28dp), str), shapeableImageView, aVar.w);
        }
        aVar.Q(z);
        constraintLayout.setOnClickListener(new m0(11, aVar, bVar2, bVar));
    }

    @Override // androidx.recyclerview.widget.v0
    public final void o(w1 w1Var, int i2, List list) {
        a aVar = (a) w1Var;
        list.getClass();
        if (list.contains("selection_changed")) {
            aVar.Q(i2 == this.f83205j);
        } else {
            n(aVar, i2);
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.do_component_kit.g.dls_ck_item_side_navigation_category, viewGroup, false);
        int i3 = f.fl_image_border_container;
        FrameLayout frameLayout = (FrameLayout) com.facebook.appevents.c.u(viewInflate, i3);
        if (frameLayout != null) {
            i3 = f.iv_category_image;
            ShapeableImageView shapeableImageView = (ShapeableImageView) com.facebook.appevents.c.u(viewInflate, i3);
            if (shapeableImageView != null) {
                i3 = f.tv_category_name;
                DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                if (dlsTextView != null) {
                    return new a(this, new h((ViewGroup) viewInflate, (View) frameLayout, (View) shapeableImageView, dlsTextView, 12));
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
        return null;
    }

    public final void x(String str) {
        int i2;
        str.getClass();
        List list = this.f11495d.f11413f;
        list.getClass();
        Iterator it = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            } else if (Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) it.next()).f83207a, str)) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1 || i3 == (i2 = this.f83205j)) {
            return;
        }
        this.f83205j = i3;
        w0 w0Var = this.f11568a;
        if (i2 != -1) {
            w0Var.d(i2, 1, "selection_changed");
        }
        w0Var.d(this.f83205j, 1, "selection_changed");
    }
}
