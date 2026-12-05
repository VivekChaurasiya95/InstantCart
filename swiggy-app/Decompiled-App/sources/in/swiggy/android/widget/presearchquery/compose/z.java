package in.swiggy.android.widget.presearchquery.compose;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f76244a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f76245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f76246d;

    public z(View view, Function2 function2, n nVar, int i2) {
        this.f76244a = view;
        this.b = function2;
        this.f76245c = nVar;
        this.f76246d = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.widget.grid.meals.view.di.a.C(this.f76244a, Haptic.Weak);
        this.b.invoke(this.f76245c, Integer.valueOf(this.f76246d));
        return Unit.f87273a;
    }
}
