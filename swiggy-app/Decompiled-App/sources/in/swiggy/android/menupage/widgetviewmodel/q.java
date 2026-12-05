package in.swiggy.android.menupage.widgetviewmodel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import in.swiggy.android.menupage.databinding.g0;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterVegClassifier;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements in.swiggy.android.view.filtergroup.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuFilterVegClassifier f57067a;
    public final Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.filter.model.a f57068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f57069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f57070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f57071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f57072g;

    public q(MenuFilterVegClassifier menuFilterVegClassifier, Function2 function2, in.swiggy.android.tejas.feature.menu.filter.model.a aVar, Function1 function1, in.swiggy.android.mvvm.services.k kVar, Function1 function3) {
        menuFilterVegClassifier.getClass();
        aVar.getClass();
        this.f57067a = menuFilterVegClassifier;
        this.b = function2;
        this.f57068c = aVar;
        this.f57069d = function1;
        this.f57070e = kVar;
        this.f57071f = function3;
        String strG = aVar.g();
        this.f57072g = strG == null ? aVar.d() : strG;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final void b() {
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final String getId() {
        return this.f57072g;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final com.facebook.appevents.codeless.i getState() {
        int i2 = in.swiggy.android.menupage.k.menu_pure_veg_items;
        in.swiggy.android.mvvm.services.k kVar = this.f57070e;
        return new in.swiggy.android.dls.filterchip.dropdown.h(new in.swiggy.android.dls.filterchip.dropdown.i(a0.l(new in.swiggy.android.dls.filterchip.dropdown.j(kVar.getString(i2)), new in.swiggy.android.dls.filterchip.dropdown.j(kVar.getString(in.swiggy.android.menupage.k.menu_toggle_include_eggs))), Integer.valueOf(this.f57067a == MenuFilterVegClassifier.EGG ? 1 : 0)));
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final void i(com.facebook.appevents.codeless.i iVar) {
        Integer num;
        iVar.getClass();
        int iIntValue = -1;
        if ((iVar instanceof in.swiggy.android.dls.filterchip.dropdown.h) && (num = ((in.swiggy.android.dls.filterchip.dropdown.h) iVar).b.b) != null) {
            iIntValue = num.intValue();
        }
        ((MenuFilterBadgeViewModelV5$createVegToggleViewModel$2) this.f57069d).invoke(iIntValue == 1 ? MenuFilterVegClassifier.EGG : MenuFilterVegClassifier.VEG);
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final in.swiggy.android.dls.filterchip.dropdown.f j0(Context context) {
        context.getClass();
        final g0 g0Var = (g0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.android.menupage.j.menu_filter_toggle_drop_down_chip, null, false, null);
        g0Var.x.setState(1);
        g0Var.x.setOnClickListener(new o(this, 1));
        View view = g0Var.f10142e;
        view.post(new Runnable() { // from class: in.swiggy.android.menupage.widgetviewmodel.p
            @Override // java.lang.Runnable
            public final void run() {
                View view2 = g0Var.f10142e;
                ((MenuFilterBadgeViewModelV5$createVegToggleViewModel$3) this.f57071f).invoke(Float.valueOf(view2.getX() + (view2.getWidth() / 2)));
            }
        });
        boolean z = this.f57067a == MenuFilterVegClassifier.EGG;
        view.getClass();
        return new in.swiggy.android.dls.filterchip.dropdown.f(z, view, new in.swiggy.android.dls.a("", ""), true);
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final boolean m() {
        return false;
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final com.facebook.appevents.codeless.i q0(com.facebook.appevents.codeless.i iVar) {
        iVar.getClass();
        return getState();
    }

    @Override // in.swiggy.android.view.filtergroup.c
    public final in.swiggy.android.dls.filterchip.dropdown.f q2(Context context, com.facebook.appevents.codeless.i iVar) {
        context.getClass();
        iVar.getClass();
        g0 g0Var = (g0) androidx.databinding.h.d(LayoutInflater.from(context), in.swiggy.android.menupage.j.menu_filter_toggle_drop_down_chip, null, false, null);
        g0Var.x.setState(1);
        g0Var.x.setOnClickListener(new o(this, 0));
        boolean z = this.f57067a == MenuFilterVegClassifier.EGG;
        View view = g0Var.f10142e;
        view.getClass();
        return new in.swiggy.android.dls.filterchip.dropdown.f(z, view, new in.swiggy.android.dls.a("", ""), true);
    }
}
