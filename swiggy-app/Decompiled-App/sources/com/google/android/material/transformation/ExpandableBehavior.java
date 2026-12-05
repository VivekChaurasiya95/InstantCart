package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.x0;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends androidx.coordinatorlayout.widget.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22562a = 0;

    public ExpandableBehavior() {
    }

    @Override // androidx.coordinatorlayout.widget.b
    public abstract boolean b(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.b
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (com.google.android.material.expandable.a) view2;
        boolean z = ((FloatingActionButton) obj).o.b;
        int i2 = this.f22562a;
        if (z) {
            if (i2 != 0 && i2 != 2) {
                return false;
            }
        } else if (i2 != 1) {
            return false;
        }
        boolean z2 = ((FloatingActionButton) obj).o.b;
        this.f22562a = z2 ? 1 : 2;
        s((View) obj, view, z2, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i2) {
        com.google.android.material.expandable.a aVar;
        WeakHashMap weakHashMap = x0.f10008a;
        if (!view.isLaidOut()) {
            ArrayList arrayListI = coordinatorLayout.i(view);
            int size = arrayListI.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) arrayListI.get(i3);
                if (b(coordinatorLayout, view, view2)) {
                    aVar = (com.google.android.material.expandable.a) view2;
                    break;
                }
                i3++;
            }
            if (aVar != null) {
                boolean z = ((FloatingActionButton) aVar).o.b;
                int i4 = this.f22562a;
                if (!z ? i4 == 1 : !(i4 != 0 && i4 != 2)) {
                    int i5 = z ? 1 : 2;
                    this.f22562a = i5;
                    view.getViewTreeObserver().addOnPreDrawListener(new a(this, view, i5, aVar));
                }
            }
        }
        return false;
    }

    public abstract void s(View view, View view2, boolean z, boolean z2);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
