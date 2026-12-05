package in.swiggy.dls.im.componentkit.addbutton.compose;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83432a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f83433c;

    public /* synthetic */ c(int i2, View view, Function0 function0) {
        this.f83432a = i2;
        this.b = view;
        this.f83433c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f83432a;
        Function0 function0 = this.f83433c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Neutral);
                function0.invoke();
                return Boolean.TRUE;
            case 1:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Neutral);
                function0.invoke();
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Neutral);
                function0.invoke();
                return Unit.f87273a;
        }
    }
}
