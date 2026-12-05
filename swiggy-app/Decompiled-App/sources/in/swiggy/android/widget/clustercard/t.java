package in.swiggy.android.widget.clustercard;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h1;

/* JADX INFO: loaded from: classes8.dex */
public final class t implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f69486a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f69487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f69488d;

    @Override // androidx.recyclerview.widget.h1
    public final void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    @Override // androidx.recyclerview.widget.h1
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        ViewParent parent;
        ViewParent parent2;
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f69486a = motionEvent.getX();
            this.b = motionEvent.getY();
            this.f69487c = false;
            this.f69488d = ViewConfiguration.get(recyclerView.getContext()).getScaledTouchSlop();
            ViewParent parent3 = recyclerView.getParent();
            if (parent3 != null) {
                parent3.requestDisallowInterceptTouchEvent(true);
            }
        } else if (actionMasked == 1) {
            this.f69487c = false;
            parent = recyclerView.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(false);
                return false;
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                this.f69487c = false;
                parent = recyclerView.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(false);
                    return false;
                }
            }
        } else if (!this.f69487c) {
            float fAbs = Math.abs(motionEvent.getX() - this.f69486a);
            float fAbs2 = Math.abs(motionEvent.getY() - this.b);
            float f2 = this.f69488d;
            if (fAbs > f2 || fAbs2 > f2) {
                this.f69487c = true;
                if (fAbs <= fAbs2 * 0.466f && (parent2 = recyclerView.getParent()) != null) {
                    parent2.requestDisallowInterceptTouchEvent(false);
                    return false;
                }
            }
        }
        return false;
    }
}
