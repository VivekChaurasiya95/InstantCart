package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f8128a;
    public final HashMap b;

    public s0(Context context) {
        super(context);
        setClipChildren(false);
        this.f8128a = new HashMap();
        this.b = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @NotNull
    public final HashMap<androidx.compose.ui.viewinterop.c, androidx.compose.ui.node.f0> getHolderToLayoutNode() {
        return this.f8128a;
    }

    @NotNull
    public final HashMap<androidx.compose.ui.node.f0, androidx.compose.ui.viewinterop.c> getLayoutNodeToHolder() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        for (androidx.compose.ui.viewinterop.c cVar : this.f8128a.keySet()) {
            cVar.layout(cVar.getLeft(), cVar.getTop(), cVar.getRight(), cVar.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        if (!(View.MeasureSpec.getMode(i2) == 1073741824)) {
            androidx.compose.ui.internal.a.a("widthMeasureSpec should be EXACTLY");
        }
        if (!(View.MeasureSpec.getMode(i3) == 1073741824)) {
            androidx.compose.ui.internal.a.a("heightMeasureSpec should be EXACTLY");
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i2), View.MeasureSpec.getSize(i3));
        for (androidx.compose.ui.viewinterop.c cVar : this.f8128a.keySet()) {
            int i5 = cVar.v;
            if (i5 != Integer.MIN_VALUE && (i4 = cVar.w) != Integer.MIN_VALUE) {
                cVar.measure(i5, i4);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            androidx.compose.ui.node.f0 f0Var = (androidx.compose.ui.node.f0) this.f8128a.get(childAt);
            if (childAt.isLayoutRequested() && f0Var != null) {
                androidx.compose.ui.node.f0.W(f0Var, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
