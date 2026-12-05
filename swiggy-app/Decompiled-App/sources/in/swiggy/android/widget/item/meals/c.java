package in.swiggy.android.widget.item.meals;

import in.swiggy.android.instamart_tooltip_kit.k;
import in.swiggy.android.listingkit.interfaces.t;
import in.swiggy.android.listingkit.interfaces.u;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends in.swiggy.android.widget.commons.d implements in.swiggy.android.listingkit.interfaces.b, u, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.e f74515a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f74516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f74517d;

    public c(in.swiggy.android.mxn.feature.dynamicwidget.e eVar, ArrayList arrayList, List list, Function1 function1, k kVar) {
        this.f74515a = eVar;
        this.b = list;
        this.f74516c = function1;
        this.f74517d = kVar;
        eVar.C1 = new MealItemViewModel$1(1, this, c.class, "onDynamicWidgetEvent", "onDynamicWidgetEvent$widget_item_meals(Lcom/swiggy/android/dw/renderer/view/utils/analytics/DynamicWidgetEvent;)V", 0);
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        this.f74515a.C1(z);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void D(in.swiggy.android.commonsui.model.e eVar) {
        this.f74515a.getClass();
    }

    public final void F0() {
        in.swiggy.android.apputils.relevance.interfaces.a orchestratorProvider = getOrchestratorProvider();
        in.swiggy.android.mxn.feature.dynamicwidget.e eVar = this.f74515a;
        eVar.setOrchestratorProvider(orchestratorProvider);
        eVar.R0();
    }

    public final in.swiggy.android.mxn.feature.dynamicwidget.e I0() {
        return this.f74515a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        this.f74515a.getClass();
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        k kVar = this.f74517d;
        if (kVar != null) {
            kVar.a0();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        this.f74515a.getClass();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        this.f74515a.e(i2);
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final boolean v() {
        return this.f74515a.v();
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final in.swiggy.android.cappingsdk.a x() {
        return this.f74515a.x();
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        k kVar = this.f74517d;
        if (kVar != null) {
            kVar.z0();
        }
    }
}
