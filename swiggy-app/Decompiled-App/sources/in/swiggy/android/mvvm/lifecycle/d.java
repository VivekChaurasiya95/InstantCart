package in.swiggy.android.mvvm.lifecycle;

import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class d implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f57880a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        super.onDestroy(lifecycleOwner);
        RecyclerView recyclerView = (RecyclerView) this.f57880a.get();
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != null) {
                    Object objR = recyclerView.R(childAt);
                    objR.getClass();
                    ((in.swiggy.android.mxn_common.bindingadapters.d) ((e) objR)).T();
                }
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        super.onStart(lifecycleOwner);
        RecyclerView recyclerView = (RecyclerView) this.f57880a.get();
        if (recyclerView == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        int iB1 = ((LinearLayoutManager) layoutManager).b1();
        d1 layoutManager2 = recyclerView.getLayoutManager();
        layoutManager2.getClass();
        int iD1 = ((LinearLayoutManager) layoutManager2).d1();
        if (iB1 < 0 || iB1 > iD1 || iB1 > iD1) {
            return;
        }
        while (true) {
            Object objL = recyclerView.L(iB1);
            if (objL != null) {
                ((in.swiggy.android.mxn_common.bindingadapters.d) ((e) objL)).U();
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        lifecycleOwner.getClass();
        super.onStop(lifecycleOwner);
        RecyclerView recyclerView = (RecyclerView) this.f57880a.get();
        if (recyclerView == null || !(recyclerView.getLayoutManager() instanceof LinearLayoutManager)) {
            return;
        }
        d1 layoutManager = recyclerView.getLayoutManager();
        layoutManager.getClass();
        int iB1 = ((LinearLayoutManager) layoutManager).b1();
        d1 layoutManager2 = recyclerView.getLayoutManager();
        layoutManager2.getClass();
        int iD1 = ((LinearLayoutManager) layoutManager2).d1();
        if (iB1 < 0 || iB1 > iD1 || iB1 > iD1) {
            return;
        }
        while (true) {
            Object objL = recyclerView.L(iB1);
            if (objL != null) {
                ((in.swiggy.android.mxn_common.bindingadapters.d) ((e) objL)).V();
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }
}
