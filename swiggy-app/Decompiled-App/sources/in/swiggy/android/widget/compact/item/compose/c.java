package in.swiggy.android.widget.compact.item.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.compact.item.compose.kit.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69641a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f69642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f69643d;

    public /* synthetic */ c(i iVar, q qVar, int i2, int i3) {
        this.f69641a = i3;
        this.b = iVar;
        this.f69642c = qVar;
        this.f69643d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69641a;
        int i3 = this.f69643d;
        q qVar = this.f69642c;
        i iVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                h.j(iVar, qVar, mVar, j.t(i3 | 1));
                break;
            case 1:
                num.getClass();
                h.j(iVar, qVar, mVar, j.t(i3 | 1));
                break;
            case 2:
                num.intValue();
                h.l(iVar, qVar, mVar, j.t(i3 | 1));
                break;
            case 3:
                num.intValue();
                h.b(iVar, qVar, mVar, j.t(i3 | 1));
                break;
            case 4:
                num.intValue();
                h.i(iVar, qVar, mVar, j.t(i3 | 1));
                break;
            default:
                num.intValue();
                h.i(iVar, qVar, mVar, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
