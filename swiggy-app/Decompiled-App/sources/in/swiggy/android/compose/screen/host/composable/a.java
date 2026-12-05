package in.swiggy.android.compose.screen.host.composable;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34761a = 0;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f34762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f34763d;

    public /* synthetic */ a(q qVar, Function0 function0, int i2, int i3) {
        this.f34763d = i2;
        this.b = function0;
        this.f34762c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f34761a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                k.a.f(this.f34763d, this.b, this.f34762c, mVar, j.t(1));
                break;
            default:
                o.b(j.t(this.f34763d | 1), mVar, this.f34762c, this.b);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(Function0 function0, q qVar, int i2) {
        this.b = function0;
        this.f34762c = qVar;
        this.f34763d = i2;
    }
}
