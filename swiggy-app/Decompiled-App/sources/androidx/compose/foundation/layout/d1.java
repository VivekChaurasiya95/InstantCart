package androidx.compose.foundation.layout;

import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3558a;
    public final /* synthetic */ e1 b;

    public /* synthetic */ d1(e1 e1Var, int i2) {
        this.f3558a = i2;
        this.b = e1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f3558a;
        e1 e1Var = this.b;
        androidx.compose.ui.node.b2 b2Var = (androidx.compose.ui.node.b2) obj;
        switch (i2) {
            case 0:
                b2Var.getClass();
                e1 e1Var2 = (e1) b2Var;
                x2 x2Var = e1Var.p;
                if (!Intrinsics.e(e1Var2.o, x2Var)) {
                    e1Var2.o = x2Var;
                    e1Var2.b1();
                }
                return TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
            default:
                b2Var.getClass();
                e1Var.o = ((e1) b2Var).p;
                return Boolean.FALSE;
        }
    }
}
