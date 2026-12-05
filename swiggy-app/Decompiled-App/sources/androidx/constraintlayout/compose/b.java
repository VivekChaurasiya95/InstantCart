package androidx.constraintlayout.compose;

import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.core.state.State$Constraint;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.jvm.functions.c[][] f8905a = {new kotlin.jvm.functions.c[]{AnchorFunctions$verticalAnchorFunctions$1.b, AnchorFunctions$verticalAnchorFunctions$2.b}, new kotlin.jvm.functions.c[]{AnchorFunctions$verticalAnchorFunctions$3.b, AnchorFunctions$verticalAnchorFunctions$4.b}};
    public static final Function2[][] b = {new Function2[]{AnchorFunctions$horizontalAnchorFunctions$1.b, AnchorFunctions$horizontalAnchorFunctions$2.b}, new Function2[]{AnchorFunctions$horizontalAnchorFunctions$3.b, AnchorFunctions$horizontalAnchorFunctions$4.b}};

    public static final void a(androidx.constraintlayout.core.state.b bVar, LayoutDirection layoutDirection) {
        bVar.getClass();
        bVar.H = State$Constraint.LEFT_TO_LEFT;
        bVar.r = null;
        bVar.H = State$Constraint.LEFT_TO_RIGHT;
        bVar.s = null;
        int i2 = a.f8904a[layoutDirection.ordinal()];
        if (i2 == 1) {
            bVar.H = State$Constraint.START_TO_START;
            bVar.v = null;
            bVar.H = State$Constraint.START_TO_END;
            bVar.w = null;
            return;
        }
        if (i2 != 2) {
            return;
        }
        bVar.H = State$Constraint.END_TO_START;
        bVar.x = null;
        bVar.H = State$Constraint.END_TO_END;
        bVar.y = null;
    }

    public static final void b(androidx.constraintlayout.core.state.b bVar, LayoutDirection layoutDirection) {
        bVar.getClass();
        bVar.H = State$Constraint.RIGHT_TO_LEFT;
        bVar.t = null;
        bVar.H = State$Constraint.RIGHT_TO_RIGHT;
        bVar.u = null;
        int i2 = a.f8904a[layoutDirection.ordinal()];
        if (i2 == 1) {
            bVar.H = State$Constraint.END_TO_START;
            bVar.x = null;
            bVar.H = State$Constraint.END_TO_END;
            bVar.y = null;
            return;
        }
        if (i2 != 2) {
            return;
        }
        bVar.H = State$Constraint.START_TO_START;
        bVar.v = null;
        bVar.H = State$Constraint.START_TO_END;
        bVar.w = null;
    }
}
