package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.menu.header.compose.kit.q;
import in.swiggy.android.widget.menu.header.compose.kit.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72849a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f72850c;

    public /* synthetic */ a(View view, y yVar, int i2) {
        this.f72849a = i2;
        this.b = view;
        this.f72850c = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f72849a;
        y yVar = this.f72850c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                yVar.f69998a.invoke(g.f72887a);
                break;
            case 1:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                yVar.f69998a.invoke(q.f75597a);
                break;
            case 2:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                yVar.f69998a.invoke(in.swiggy.android.widget.menu.header.compose.kit.p.f75595a);
                break;
            case 3:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                yVar.f69998a.invoke(r.f75599a);
                break;
            case 4:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                yVar.f69998a.invoke(in.swiggy.android.widget.searchsuggestion.itemnew.compose.m.f78226a);
                break;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                yVar.f69998a.invoke(in.swiggy.android.widget.searchsuggestion.nudge.compose.c.f78273a);
                break;
        }
        return Unit.f87273a;
    }
}
