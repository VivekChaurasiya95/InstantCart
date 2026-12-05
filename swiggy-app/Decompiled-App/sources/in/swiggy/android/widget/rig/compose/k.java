package in.swiggy.android.widget.rig.compose;

import androidx.compose.runtime.y2;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77625a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f77626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f77627d;

    public /* synthetic */ k(y2 y2Var, androidx.compose.foundation.lazy.d0 d0Var, int i2) {
        this.f77625a = 3;
        this.f77627d = y2Var;
        this.b = d0Var;
        this.f77626c = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f77625a;
        boolean z = false;
        int i3 = this.f77626c;
        androidx.compose.foundation.lazy.d0 d0Var = this.b;
        y2 y2Var = this.f77627d;
        switch (i2) {
            case 0:
                androidx.compose.foundation.lazy.u uVarI = d0Var.i();
                androidx.compose.foundation.lazy.v vVar = (androidx.compose.foundation.lazy.v) CollectionsKt.d0(uVarI.f4270k);
                if (vVar != null) {
                    int i4 = vVar.f4273a;
                    int i5 = vVar.o;
                    int i6 = vVar.p;
                    int i7 = uVarI.f4271l;
                    int i8 = uVarI.f4272m;
                    in.swiggy.android.dls.icon.compose.b bVar = q.f77887a;
                    if (i4 == i3 - 1 && i5 >= i7 && i5 + i6 <= i8) {
                        z = true;
                    }
                }
                return new Pair(Boolean.valueOf(z), y2Var.getValue());
            case 1:
                androidx.compose.foundation.lazy.u uVarI2 = d0Var.i();
                androidx.compose.foundation.lazy.v vVar2 = (androidx.compose.foundation.lazy.v) CollectionsKt.d0(uVarI2.f4270k);
                if (vVar2 != null) {
                    int i9 = vVar2.f4273a;
                    int i10 = vVar2.o;
                    int i11 = vVar2.p;
                    int i12 = uVarI2.f4271l;
                    int i13 = uVarI2.f4272m;
                    if (i9 == i3 - 1 && i10 >= i12 && i10 + i11 <= i13) {
                        z = true;
                    }
                }
                return new Pair(Boolean.valueOf(z), y2Var.getValue());
            case 2:
                androidx.compose.foundation.lazy.u uVarI3 = d0Var.i();
                androidx.compose.foundation.lazy.v vVar3 = (androidx.compose.foundation.lazy.v) CollectionsKt.d0(uVarI3.f4270k);
                if (vVar3 != null && vVar3.f4273a == i3 - 1 && vVar3.o + vVar3.p <= uVarI3.f4272m) {
                    z = true;
                }
                return new Pair(Boolean.valueOf(z), y2Var.getValue());
            default:
                if (((Boolean) y2Var.getValue()).booleanValue()) {
                    androidx.compose.foundation.lazy.u uVarI4 = d0Var.i();
                    androidx.compose.foundation.lazy.v vVar4 = (androidx.compose.foundation.lazy.v) CollectionsKt.d0(uVarI4.f4270k);
                    if (vVar4 != null && vVar4.f4273a == i3 - 1 && vVar4.o + vVar4.p <= uVarI4.f4272m) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ k(androidx.compose.foundation.lazy.d0 d0Var, int i2, y2 y2Var, int i3) {
        this.f77625a = i3;
        this.b = d0Var;
        this.f77626c = i2;
        this.f77627d = y2Var;
    }
}
