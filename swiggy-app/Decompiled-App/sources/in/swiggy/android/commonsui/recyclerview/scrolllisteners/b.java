package in.swiggy.android.commonsui.recyclerview.scrolllisteners;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.i1;
import androidx.recyclerview.widget.r1;
import in.swiggy.android.mxn.bindingadapters.c;
import in.swiggy.android.mxn.bindingadapters.w;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32310a = 0;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f32311c;

    public b(LinearLayoutManager linearLayoutManager) {
        linearLayoutManager.getClass();
        this.f32311c = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.i1
    public void c(RecyclerView recyclerView, int i2) {
        switch (this.f32310a) {
            case 1:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f32311c;
                int i3 = this.b;
                if (i2 == 0) {
                    try {
                        if (!ref$BooleanRef.f87424a) {
                            d1 layoutManager = recyclerView.getLayoutManager();
                            layoutManager.getClass();
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                            r1 cVar = (r1) recyclerView.getTag(-998);
                            if (cVar == null) {
                                Context context = recyclerView.getContext();
                                context.getClass();
                                cVar = new c(context);
                            }
                            int iB1 = linearLayoutManager.b1();
                            Rect rect = new Rect();
                            View viewC = linearLayoutManager.C(iB1);
                            recyclerView.getGlobalVisibleRect(rect);
                            if (i3 <= linearLayoutManager.b1()) {
                                int i4 = w.f58362a;
                                w.A(viewC, i3, cVar, linearLayoutManager);
                            } else {
                                int i5 = w.f58362a;
                                w.z(viewC, i3, cVar, linearLayoutManager);
                            }
                            if (cVar.f11538a != -1) {
                                linearLayoutManager.O0(cVar);
                                recyclerView.setTag(-998, cVar);
                            }
                            ref$BooleanRef.f87424a = true;
                        }
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("NativeMxNBindingAdapter", e2);
                        return;
                    }
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.i1
    public void d(RecyclerView recyclerView, int i2, int i3) {
        switch (this.f32310a) {
            case 0:
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f32311c;
                int iB1 = linearLayoutManager.b1();
                int iD1 = linearLayoutManager.d1();
                int measuredWidth = recyclerView.getMeasuredWidth() / 3;
                View viewG = linearLayoutManager.G(0);
                float f2 = 1.0f;
                if (iD1 == iB1) {
                    this.b = 0;
                } else {
                    int i4 = this.b + i2;
                    this.b = i4;
                    if (i4 > measuredWidth) {
                        f2 = 1.0f - ((i4 - measuredWidth) / measuredWidth);
                    }
                }
                if (viewG != null) {
                    viewG.setAlpha(f2);
                }
                break;
        }
    }

    public b(Ref$BooleanRef ref$BooleanRef, int i2) {
        this.f32311c = ref$BooleanRef;
        this.b = i2;
    }
}
