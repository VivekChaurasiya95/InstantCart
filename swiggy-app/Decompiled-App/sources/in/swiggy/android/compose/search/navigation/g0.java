package in.swiggy.android.compose.search.navigation;

import androidx.compose.runtime.h1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.p0;
import in.swiggy.android.compose.search.result.n0;
import in.swiggy.android.widget.compose.kit.a2;
import in.swiggy.android.widget.compose.kit.q1;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f36368a;
    public final /* synthetic */ n0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.navigation.e f36369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f36370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f36371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f36372f;

    public g0(i0 i0Var, n0 n0Var, in.swiggy.android.compose.navigation.e eVar, j0 j0Var, h1 h1Var, h1 h1Var2) {
        this.f36368a = i0Var;
        this.b = n0Var;
        this.f36369c = eVar;
        this.f36370d = j0Var;
        this.f36371e = h1Var;
        this.f36372f = h1Var2;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        a2 a2Var = (a2) obj;
        h1 h1Var = this.f36371e;
        if (Intrinsics.e(((p0) h1Var.getValue()).b, c1.f36085a)) {
            String str = ((p0) h1Var.getValue()).f36132h;
            h1 h1Var2 = this.f36372f;
            if (Intrinsics.e(str, ((j) h1Var2.getValue()).f36384a.f34590g)) {
                i0 i0Var = this.f36368a;
                if (i0Var.a() && (a2Var instanceof q1)) {
                    this.b.V3((q1) a2Var);
                } else {
                    j0 j0Var = this.f36370d;
                    coil3.network.g.C(a2Var, this.f36369c, j0Var.f36391g, j0Var.f36390f, ((j) h1Var2.getValue()).f36384a, i0Var.a());
                }
            }
        }
        return Unit.f87273a;
    }
}
