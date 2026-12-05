package in.swiggy.android.mvvm.adapters;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.v0;
import in.swiggy.android.dls.titleBar.delegate.f;
import in.swiggy.android.mvvm.viewmodels.account.i;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f57521a;
    public final /* synthetic */ v0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f57522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f57523d;

    public b(LinearLayoutManager linearLayoutManager, v0 v0Var, f fVar, RecyclerView recyclerView) {
        this.f57521a = linearLayoutManager;
        this.b = v0Var;
        this.f57522c = fVar;
        this.f57523d = recyclerView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iD1 = this.f57521a.d1();
        int iE = this.b.e() - 1;
        f fVar = this.f57522c;
        if (iD1 < iE) {
            ((i) fVar.b).C1.f(0);
        } else {
            ((i) fVar.b).C1.f(8);
        }
        this.f57523d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }
}
