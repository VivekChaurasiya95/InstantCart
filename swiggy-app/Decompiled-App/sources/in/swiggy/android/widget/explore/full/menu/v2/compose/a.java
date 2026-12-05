package in.swiggy.android.widget.explore.full.menu.v2.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.widget.explore.full.menu.v2.compose.kit.e;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71382a;
    public final /* synthetic */ e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f71383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f71384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f71385e;

    public /* synthetic */ a(e eVar, Function1 function1, q qVar, int i2, int i3) {
        this.f71382a = i3;
        this.b = eVar;
        this.f71383c = function1;
        this.f71384d = qVar;
        this.f71385e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71382a;
        int i3 = this.f71385e;
        q qVar = this.f71384d;
        Function1 function1 = this.f71383c;
        e eVar = this.b;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                h.d(eVar, function1, qVar, mVar, j.t(i3 | 1));
                break;
            default:
                h.e(eVar, function1, qVar, mVar, j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }
}
