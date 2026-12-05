package in.swiggy.android.widget.page.section.navigator.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import in.swiggy.android.utils.toolargetool.d;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.page.section.navigator.compose.kit.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76027a = 0;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f76028c;

    public /* synthetic */ b(e eVar, y yVar) {
        this.b = eVar;
        this.f76028c = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76027a;
        y yVar = this.f76028c;
        e eVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    d.e(eVar, yVar, null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                d.e(eVar, yVar, n.b, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(e eVar, y yVar, int i2) {
        this.b = eVar;
        this.f76028c = yVar;
    }
}
