package in.swiggy.android.widget.compact.item.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.compact.item.compose.kit.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69637a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f69638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f69639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f69640e;

    public /* synthetic */ b(i iVar, Function1 function1, q qVar, int i2, int i3) {
        this.f69637a = i3;
        this.b = iVar;
        this.f69638c = function1;
        this.f69639d = qVar;
        this.f69640e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69637a;
        int i3 = this.f69640e;
        q qVar = this.f69639d;
        Function1 function1 = this.f69638c;
        i iVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                h.c(iVar, function1, qVar, mVar, j.t(i3 | 1));
                break;
            default:
                h.a(iVar, function1, qVar, mVar, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
