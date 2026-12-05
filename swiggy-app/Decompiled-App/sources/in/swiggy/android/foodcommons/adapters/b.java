package in.swiggy.android.foodcommons.adapters;

import android.view.View;
import android.view.ViewTreeObserver;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.food.pageviewmodels.d;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51340a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f51341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyCommonRecyclerView f51342d;

    public /* synthetic */ b(View view, d dVar, SwiggyCommonRecyclerView swiggyCommonRecyclerView, int i2) {
        this.f51340a = i2;
        this.b = view;
        this.f51341c = dVar;
        this.f51342d = swiggyCommonRecyclerView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i2 = this.f51340a;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.f51342d;
        d dVar = this.f51341c;
        View view = this.b;
        switch (i2) {
            case 0:
                if (view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    dVar.invoke(Integer.valueOf(swiggyCommonRecyclerView.computeVerticalScrollOffset()));
                    break;
                }
                break;
            default:
                if (view.getMeasuredWidth() > 0 && view.getMeasuredHeight() > 0) {
                    view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    dVar.invoke(Integer.valueOf(swiggyCommonRecyclerView.computeVerticalScrollOffset()));
                    break;
                }
                break;
        }
    }
}
