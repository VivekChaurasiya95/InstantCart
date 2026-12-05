package in.swiggy.android.widget.compact.item.v2.compose;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.compact.item.v2.compose.kit.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69732a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f69733c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f69734d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f69735e;

    public /* synthetic */ b(j jVar, Function1 function1, q qVar, int i2, int i3) {
        this.f69732a = i3;
        this.b = jVar;
        this.f69733c = function1;
        this.f69734d = qVar;
        this.f69735e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f69732a;
        int i3 = this.f69735e;
        q qVar = this.f69734d;
        Function1 function1 = this.f69733c;
        j jVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                g.b(jVar, function1, qVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                g.a(jVar, function1, qVar, mVar, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
