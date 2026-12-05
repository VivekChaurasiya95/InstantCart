package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2965a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f2965a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        androidx.compose.ui.node.i iVar;
        int i2 = this.f2965a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                h1 h1Var = (h1) androidx.compose.ui.node.c0.a(cVar, e1.a());
                if (h1Var == null) {
                    androidx.compose.foundation.internal.a.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + h1Var);
                }
                h1 h1Var2 = cVar.y;
                cVar.y = h1Var;
                if (h1Var2 != null && !Intrinsics.e(h1Var, h1Var2) && ((iVar = cVar.A) != null || !cVar.H)) {
                    if (iVar != null) {
                        cVar.b1(iVar);
                    }
                    cVar.A = null;
                    cVar.k1();
                }
                return Unit.f87273a;
            default:
                cVar.w.invoke();
                return Boolean.TRUE;
        }
    }
}
