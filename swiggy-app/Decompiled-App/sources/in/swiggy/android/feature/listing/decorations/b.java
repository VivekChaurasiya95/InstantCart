package in.swiggy.android.feature.listing.decorations;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p1;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import in.swiggy.android.mvvm.recyclerview.adapter.d;
import in.swiggy.android.mxn_common.bindingadapters.e;
import kotlin.Pair;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f49485a;
    public final /* synthetic */ RecyclerView b;

    public b(c cVar, RecyclerView recyclerView) {
        this.f49485a = cVar;
        this.b = recyclerView;
    }

    @Override // androidx.recyclerview.widget.h1
    public final boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        Object tag;
        Pair pair;
        w1 w1Var;
        View view;
        w1 w1Var2;
        View view2;
        motionEvent.getClass();
        if (motionEvent.getAction() != 0) {
            return false;
        }
        c cVar = this.f49485a;
        Pair pair2 = cVar.b;
        View view3 = null;
        Integer numValueOf = (pair2 == null || (w1Var2 = (w1) pair2.b) == null || (view2 = w1Var2.f11577a) == null) ? null : Integer.valueOf(view2.getBottom());
        if (numValueOf == null || motionEvent.getY() > numValueOf.intValue() + cVar.f49489e) {
            return false;
        }
        RecyclerView recyclerView2 = this.b;
        v0 adapter = recyclerView2.getAdapter();
        if ((!(adapter instanceof in.swiggy.android.mvvm.recyclerview.adapter.c) && !(adapter instanceof e)) || (tag = recyclerView2.getTag(-202)) == null || !(tag instanceof d) || (pair = cVar.b) == null || (w1Var = (w1) pair.b) == null || (view = w1Var.f11577a) == null) {
            return false;
        }
        RecyclerView recyclerView3 = (RecyclerView) view.findViewById(in.swiggy.android.foodcommons.e.facets_bar);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (recyclerView3 == null) {
            return false;
        }
        for (int iN = recyclerView3.f11351f.n() - 1; iN >= 0; iN--) {
            View viewL = recyclerView3.f11351f.l(iN);
            float translationX = viewL.getTranslationX();
            float translationY = viewL.getTranslationY();
            if (x >= viewL.getLeft() + translationX && x <= viewL.getRight() + translationX && y >= viewL.getTop() + translationY && y <= viewL.getBottom() + translationY) {
                view3 = viewL;
                break;
            }
        }
        if (view3 != null) {
            view3.performClick();
        }
        return true;
    }
}
