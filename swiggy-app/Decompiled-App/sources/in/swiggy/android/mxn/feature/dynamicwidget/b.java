package in.swiggy.android.mxn.feature.dynamicwidget;

import com.swiggy.android.dw.renderer.view.utils.analytics.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58773a;
    public final /* synthetic */ e b;

    public /* synthetic */ b(e eVar, int i2) {
        this.f58773a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f58773a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                eVar.V1 = bool.booleanValue();
                q0 q0Var = eVar.R;
                if (bool.booleanValue()) {
                    eVar.X0();
                } else {
                    Object value = q0Var.getValue();
                    p pVar = p.f25809a;
                    if (!Intrinsics.e(value, pVar)) {
                        q0Var.l(null, pVar);
                        i iVarU0 = eVar.U0();
                        h hVar = eVar.C0;
                        if (hVar == null) {
                            Intrinsics.l("dwVideoRequirementsProvider");
                            throw null;
                        }
                        iVarU0.Z3(hVar.f58805d.f25837a);
                    }
                }
                return Unit.f87273a;
            default:
                com.swiggy.android.dw.renderer.view.utils.analytics.a aVar = (com.swiggy.android.dw.renderer.view.utils.analytics.a) obj;
                aVar.getClass();
                eVar.C1.invoke(aVar);
                return Unit.f87273a;
        }
    }
}
