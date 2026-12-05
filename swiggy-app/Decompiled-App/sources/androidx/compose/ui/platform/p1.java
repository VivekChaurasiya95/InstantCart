package androidx.compose.ui.platform;

import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements GestureDetector.OnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1 f8116a;

    public p1(q1 q1Var) {
        this.f8116a = q1Var;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        q1 q1Var = this.f8116a;
        Function1 function1 = q1Var.f8122a;
        if (!q1Var.f8123c) {
            int i2 = q1Var.b;
            if (i2 == 1) {
                if (Math.abs(f2) > Math.abs(f3)) {
                    ((androidx.compose.ui.focus.m) ((AndroidComposeView$indirectPointerNavigationGestureDetector$1) function1).b.getFocusOwner()).j(f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : 2, false);
                    return true;
                }
            } else if (i2 == 2 && Math.abs(f3) > Math.abs(f2)) {
                ((androidx.compose.ui.focus.m) ((AndroidComposeView$indirectPointerNavigationGestureDetector$1) function1).b.getFocusOwner()).j(f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1 : 2, false);
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }
}
