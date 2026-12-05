package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.node.b2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4072a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i2) {
        this.f4072a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4072a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.ui.layout.s1) obj).f((androidx.compose.ui.layout.t1) obj2, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            case 1:
                return new androidx.activity.compose.e((m0) obj2, 2);
            case 2:
                return new androidx.activity.compose.e((x0) obj2, 4);
            case 3:
                androidx.compose.runtime.saveable.f fVar = (androidx.compose.runtime.saveable.f) obj2;
                return Boolean.valueOf(fVar != null ? fVar.canBeSaved(obj) : true);
            default:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj2;
                b2 b2Var = (b2) obj;
                b2Var.getClass();
                c1 c1Var = ((y1) b2Var).o;
                List listL = (List) ref$ObjectRef.f87429a;
                if (listL != null) {
                    listL.add(c1Var);
                } else {
                    listL = kotlin.collections.a0.l(c1Var);
                }
                ref$ObjectRef.f87429a = listL;
                return TraversableNode$Companion$TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
        }
    }
}
