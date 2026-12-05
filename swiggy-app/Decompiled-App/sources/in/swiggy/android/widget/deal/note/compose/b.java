package in.swiggy.android.widget.deal.note.compose;

import androidx.camera.core.impl.utils.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70216a = 0;
    public final /* synthetic */ in.swiggy.android.widget.deal.note.compose.kit.a b;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70216a;
        in.swiggy.android.widget.deal.note.compose.kit.a aVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    p.b(aVar, null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                p.b(aVar, n.b, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(in.swiggy.android.widget.deal.note.compose.kit.a aVar, int i2) {
        this.b = aVar;
    }
}
