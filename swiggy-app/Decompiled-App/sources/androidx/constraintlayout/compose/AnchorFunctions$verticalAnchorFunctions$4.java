package androidx.constraintlayout.compose;

import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.state.State$Constraint;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00000\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/constraintlayout/core/state/b;", "", "other", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "kotlin.jvm.PlatformType", "<anonymous>", "(Landroidx/constraintlayout/core/state/b;Ljava/lang/Object;Landroidx/compose/ui/unit/LayoutDirection;)Landroidx/constraintlayout/core/state/b;"}, k = 3, mv = {1, 5, 1})
final class AnchorFunctions$verticalAnchorFunctions$4 extends Lambda implements kotlin.jvm.functions.c {
    public static final AnchorFunctions$verticalAnchorFunctions$4 b = new AnchorFunctions$verticalAnchorFunctions$4(3);

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        androidx.constraintlayout.core.state.b bVar = (androidx.constraintlayout.core.state.b) obj;
        LayoutDirection layoutDirection = (LayoutDirection) obj3;
        bVar.getClass();
        obj2.getClass();
        layoutDirection.getClass();
        kotlin.jvm.functions.c[][] cVarArr = b.f8905a;
        b.b(bVar, layoutDirection);
        bVar.H = State$Constraint.RIGHT_TO_RIGHT;
        bVar.u = obj2;
        return bVar;
    }
}
