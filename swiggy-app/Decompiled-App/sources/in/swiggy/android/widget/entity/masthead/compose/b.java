package in.swiggy.android.widget.entity.masthead.compose;

import androidx.compose.runtime.i0;
import in.swiggy.android.widget.compose.kit.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71263a = 0;
    public final /* synthetic */ in.swiggy.android.widget.entity.masthead.compose.kit.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f71264c;

    public /* synthetic */ b(in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, y yVar) {
        this.b = iVar;
        this.f71264c = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71263a;
        y yVar = this.f71264c;
        in.swiggy.android.widget.entity.masthead.compose.kit.i iVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    m.g(iVar, yVar, null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                m.g(iVar, yVar, androidx.compose.ui.n.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(in.swiggy.android.widget.entity.masthead.compose.kit.i iVar, y yVar, int i2) {
        this.b = iVar;
        this.f71264c = yVar;
    }
}
