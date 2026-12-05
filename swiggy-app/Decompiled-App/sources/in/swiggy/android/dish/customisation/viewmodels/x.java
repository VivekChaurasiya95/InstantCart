package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableInt;
import in.swiggy.android.dagger.r1;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43505a;
    public final /* synthetic */ y b;

    public /* synthetic */ x(y yVar, int i2) {
        this.f43505a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f43505a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) yVar.P).b.c()) * 0.8d));
            case 1:
                in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
                x xVar = new x(yVar, 4);
                x xVar2 = new x(yVar, 5);
                int i3 = yVar.G.b;
                yVar.S.getClass();
                return new in.swiggy.android.dls.addbutton.g(qVar, xVar, xVar2, null, null, i3, null, null, null, null, ThemeType.DEFAULT, null, null, null, null, null, null, 260032);
            case 2:
                in.swiggy.android.commons.utils.a aVar = yVar.W;
                if (aVar != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 3:
                in.swiggy.android.commons.utils.a aVar2 = yVar.W;
                if (aVar2 != null) {
                    return r1.b((in.swiggy.android.dependencyconfig.d) aVar2);
                }
                Intrinsics.l("appBuildDetails");
                throw null;
            case 4:
                ObservableInt observableInt = yVar.G;
                observableInt.f(observableInt.b + 1);
                yVar.f4();
                return Unit.f87273a;
            default:
                ObservableInt observableInt2 = yVar.G;
                observableInt2.f(observableInt2.b - 1);
                if (observableInt2.b == 0) {
                    yVar.T.y();
                }
                yVar.f4();
                return Unit.f87273a;
        }
    }
}
