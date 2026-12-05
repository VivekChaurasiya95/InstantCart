package in.swiggy.android.widget.rdp.footer.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import in.swiggy.android.widget.compose.kit.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76679a = 0;
    public final /* synthetic */ in.swiggy.android.widget.rdp.footer.compose.kit.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f76680c;

    public /* synthetic */ b(in.swiggy.android.widget.rdp.footer.compose.kit.c cVar, y yVar) {
        this.b = cVar;
        this.f76680c = yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f76679a;
        y yVar = this.f76680c;
        in.swiggy.android.widget.rdp.footer.compose.kit.c cVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.instamart_widgets.di.b.g(cVar, yVar, null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                in.swiggy.android.instamart_widgets.di.b.g(cVar, yVar, n.b, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(in.swiggy.android.widget.rdp.footer.compose.kit.c cVar, y yVar, int i2) {
        this.b = cVar;
        this.f76680c = yVar;
    }
}
