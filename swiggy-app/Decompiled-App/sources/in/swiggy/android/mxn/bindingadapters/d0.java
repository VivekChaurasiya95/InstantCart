package in.swiggy.android.mxn.bindingadapters;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 implements Runnable, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView f58301a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f58302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f58303d;

    public d0(RecyclerView recyclerView, int i2, long j2) {
        recyclerView.getClass();
        this.f58301a = recyclerView;
        this.b = i2;
        this.f58302c = j2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        if (this.f58303d) {
            RecyclerView recyclerView = this.f58301a;
            recyclerView.removeCallbacks(this);
            recyclerView.postDelayed(this, 500L);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
        this.f58301a.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f58303d) {
            RecyclerView recyclerView = this.f58301a;
            d1 layoutManager = recyclerView.getLayoutManager();
            if (layoutManager != null && layoutManager.p()) {
                int iComputeHorizontalScrollRange = recyclerView.computeHorizontalScrollRange();
                int iComputeHorizontalScrollExtent = recyclerView.computeHorizontalScrollExtent();
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                if (iComputeHorizontalScrollRange > iComputeHorizontalScrollExtent) {
                    int i2 = iComputeHorizontalScrollOffset + iComputeHorizontalScrollExtent;
                    int i3 = this.b;
                    int i4 = i2 + i3;
                    if (i4 >= iComputeHorizontalScrollRange) {
                        int i5 = i4 - iComputeHorizontalScrollRange;
                        recyclerView.getAdapter();
                        recyclerView.u0(0);
                        if (i5 > 0) {
                            recyclerView.post(new androidx.camera.camera2.internal.m(this, i5, 8));
                        }
                    } else {
                        recyclerView.scrollBy(i3, 0);
                    }
                }
            }
            recyclerView.postDelayed(this, this.f58302c);
        }
    }
}
