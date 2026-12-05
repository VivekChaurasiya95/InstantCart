package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f7 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34901a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f34902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f34903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f34905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f34906g;

    public /* synthetic */ f7(j1 j1Var, androidx.compose.foundation.lazy.grid.y yVar, q7 q7Var, boolean z, boolean z2, boolean z3, int i2) {
        this.f34904e = j1Var;
        this.f34905f = yVar;
        this.f34906g = q7Var;
        this.b = z;
        this.f34902c = z2;
        this.f34903d = z3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f34901a;
        Object obj3 = this.f34906g;
        Object obj4 = this.f34905f;
        Object obj5 = this.f34904e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                j7.d((j1) obj5, (androidx.compose.foundation.lazy.grid.y) obj4, (q7) obj3, this.b, this.f34902c, this.f34903d, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(7);
                in.swiggy.android.utils.toolargetool.d.d((in.swiggy.android.widget.page.section.navigator.compose.kit.c) obj5, this.b, this.f34902c, this.f34903d, (androidx.compose.ui.q) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f7(in.swiggy.android.widget.page.section.navigator.compose.kit.c cVar, boolean z, boolean z2, boolean z3, androidx.compose.ui.q qVar, Function0 function0, int i2) {
        this.f34904e = cVar;
        this.b = z;
        this.f34902c = z2;
        this.f34903d = z3;
        this.f34905f = qVar;
        this.f34906g = function0;
    }
}
