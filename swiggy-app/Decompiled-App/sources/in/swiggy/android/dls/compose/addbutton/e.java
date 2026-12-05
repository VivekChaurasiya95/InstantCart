package in.swiggy.android.dls.compose.addbutton;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44105a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Haptic f44106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f44107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f44109f;

    public /* synthetic */ e(View view, Haptic haptic, a aVar, int i2, h1 h1Var, int i3) {
        this.f44105a = i3;
        this.b = view;
        this.f44106c = haptic;
        this.f44107d = aVar;
        this.f44108e = i2;
        this.f44109f = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f44105a;
        h1 h1Var = this.f44109f;
        int i3 = this.f44108e;
        a aVar = this.f44107d;
        Haptic haptic = this.f44106c;
        View view = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                aVar.b.invoke();
                if (i3 - 1 == 0) {
                    h1Var.setValue(Boolean.TRUE);
                }
                break;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, haptic);
                aVar.b.invoke();
                if (i3 - 1 == 0) {
                    h1Var.setValue(Boolean.TRUE);
                }
                break;
        }
        return Unit.f87273a;
    }
}
