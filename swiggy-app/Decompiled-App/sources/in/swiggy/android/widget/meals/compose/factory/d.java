package in.swiggy.android.widget.meals.compose.factory;

import androidx.compose.runtime.d0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74865a;
    public final /* synthetic */ g b;

    public /* synthetic */ d(g gVar, int i2) {
        this.f74865a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f74865a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                ((d0) obj).getClass();
                return new androidx.activity.compose.e(gVar, 19);
            default:
                if (!gVar.o) {
                    q0 q0Var = gVar.f74880l;
                    Integer numValueOf = Integer.valueOf(gVar.d());
                    q0Var.getClass();
                    q0Var.l(null, numValueOf);
                }
                return Unit.f87273a;
        }
    }
}
