package androidx.compose.foundation.text.selection;

import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.r2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5129a = 1;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f5131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5133f;

    public /* synthetic */ c(long j2, String str, boolean z, androidx.compose.ui.q qVar, Function1 function1, int i2) {
        this.b = j2;
        this.f5132e = str;
        this.f5130c = z;
        this.f5131d = qVar;
        this.f5133f = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5129a;
        Object obj3 = this.f5133f;
        Object obj4 = this.f5132e;
        switch (i2) {
            case 0:
                r2 r2Var = (r2) obj4;
                l lVar = (l) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.runtime.j.a(i1.t.a(r2Var), androidx.compose.runtime.internal.g.d(1260045569, new e(this.b, this.f5130c, this.f5131d, lVar), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.y.z(this.b, (String) obj4, this.f5130c, this.f5131d, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(r2 r2Var, long j2, boolean z, androidx.compose.ui.q qVar, l lVar) {
        this.f5132e = r2Var;
        this.b = j2;
        this.f5130c = z;
        this.f5131d = qVar;
        this.f5133f = lVar;
    }
}
