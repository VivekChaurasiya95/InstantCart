package in.swiggy.android.dls.compose.addbutton;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44099a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Haptic f44100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f44101d;

    public /* synthetic */ c(View view, Haptic haptic, a aVar, int i2) {
        this.f44099a = i2;
        this.b = view;
        this.f44100c = haptic;
        this.f44101d = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f44099a;
        a aVar = this.f44101d;
        Haptic haptic = this.f44100c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                aVar.f44082c.invoke();
                return Boolean.TRUE;
            case 1:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                aVar.f44081a.invoke();
                return Unit.f87273a;
            case 2:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                aVar.f44082c.invoke();
                return Boolean.TRUE;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                aVar.f44081a.invoke();
                return Unit.f87273a;
        }
    }
}
