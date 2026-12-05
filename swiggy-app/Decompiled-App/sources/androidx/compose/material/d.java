package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5510a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5511c;

    public /* synthetic */ d(f1 f1Var, Function2 function2) {
        this.f5510a = 4;
        this.f5511c = f1Var;
        this.b = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f5510a;
        int i3 = 2;
        Object obj3 = this.f5511c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                j.a((Function2) obj4, (Function2) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(7));
                break;
            case 1:
                float fFloatValue = ((Float) obj).floatValue();
                float fFloatValue2 = ((Float) obj2).floatValue();
                q qVar = ((n) obj4).f5767a;
                qVar.f5864j.j(fFloatValue);
                qVar.f5865k.j(fFloatValue2);
                ((Ref$FloatRef) obj3).f87426a = fFloatValue;
                break;
            case 2:
                r5 r5Var = (r5) obj4;
                androidx.compose.runtime.internal.f fVar = (androidx.compose.runtime.internal.f) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q5.a(r5Var.f5932i, androidx.compose.runtime.internal.g.d(905505767, new androidx.compose.foundation.layout.s0(fVar, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            case 3:
                androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj4;
                i3 i3Var = (i3) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    fVar2.invoke(i3Var.f5655a, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            case 4:
                f1 f1Var = (f1) obj3;
                Function2 function2 = (Function2) obj4;
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    androidx.compose.runtime.j.a(h3.f5632a.a(f1Var), function2, i0Var3, 8);
                } else {
                    i0Var3.c0();
                }
                break;
            case 5:
                androidx.compose.runtime.internal.f fVar3 = (androidx.compose.runtime.internal.f) obj4;
                g3 g3Var = (g3) obj3;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    fVar3.invoke(g3Var, i0Var4, 6);
                } else {
                    i0Var4.c0();
                }
                break;
            default:
                kotlin.jvm.functions.c cVar = (kotlin.jvm.functions.c) obj4;
                p3 p3Var = (p3) obj3;
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    p3Var.getClass();
                    cVar.invoke(p3Var, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(int i2, Object obj, Object obj2) {
        this.f5510a = i2;
        this.b = obj;
        this.f5511c = obj2;
    }

    public /* synthetic */ d(Function2 function2, Function2 function3, int i2) {
        this.f5510a = 0;
        this.b = function2;
        this.f5511c = function3;
    }
}
