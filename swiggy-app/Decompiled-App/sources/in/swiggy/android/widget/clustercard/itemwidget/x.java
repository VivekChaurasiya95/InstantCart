package in.swiggy.android.widget.clustercard.itemwidget;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class x implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f69438a;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object value;
        Object value2;
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        Integer num2 = (Integer) obj2;
        int iIntValue2 = num2.intValue();
        if (iIntValue > 0 && iIntValue2 > 0) {
            z zVar = this.f69438a;
            zVar.A0 = iIntValue;
            zVar.C0 = iIntValue2;
            q0 q0Var = zVar.Y;
            do {
                value = q0Var.getValue();
                ((Number) value).intValue();
            } while (!q0Var.j(value, num2));
            q0 q0Var2 = zVar.Z;
            do {
                value2 = q0Var2.getValue();
                ((Number) value2).intValue();
            } while (!q0Var2.j(value2, num));
        }
        return Unit.f87273a;
    }
}
