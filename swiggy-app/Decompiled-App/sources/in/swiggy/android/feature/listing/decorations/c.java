package in.swiggy.android.feature.listing.decorations;

import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import androidx.viewpager2.adapter.f;
import in.swiggy.android.commonsui.ui.g;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f49486a;
    public Pair b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f49487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f49489e;

    public c(Function1 function1) {
        this.f49486a = function1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    @Override // androidx.recyclerview.widget.b1
    public void e(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        int iQ;
        Function1 function1;
        View view;
        v0 adapter;
        View view2;
        View view3;
        Pair pair;
        w1 w1Var;
        canvas.getClass();
        s1Var.getClass();
        if (!this.f49487c) {
            v0 adapter2 = recyclerView.getAdapter();
            if (adapter2 != null) {
                adapter2.v(new f(this, 2));
            }
            recyclerView.k(new b(this, recyclerView));
        }
        this.f49487c = true;
        View childAt = recyclerView.getChildAt(0);
        if (childAt == null || (iQ = RecyclerView.Q(childAt)) == -1) {
            return;
        }
        while (true) {
            Integer numValueOf = Integer.valueOf(iQ);
            function1 = this.f49486a;
            view = null;
            if (((Boolean) function1.invoke(numValueOf)).booleanValue()) {
                this.b = null;
                break;
            }
            iQ--;
            if (iQ < 0) {
                iQ = -1;
                break;
            }
        }
        if (recyclerView.getAdapter() == null || iQ == -1 || (adapter = recyclerView.getAdapter()) == null) {
            view3 = null;
        } else {
            int iG = adapter.g(iQ);
            Pair pair2 = this.b;
            if (pair2 == null || ((Number) pair2.f87263a).intValue() != iQ || (pair = this.b) == null || (w1Var = (w1) pair.b) == null || w1Var.f11581f != iG) {
                v0 adapter3 = recyclerView.getAdapter();
                w1 w1VarD = adapter3 != null ? adapter3.d(iG, recyclerView) : null;
                if (w1VarD != null) {
                    v0 adapter4 = recyclerView.getAdapter();
                    if (adapter4 != null) {
                        adapter4.n(w1VarD, iQ);
                    }
                    this.b = new Pair(Integer.valueOf(iQ), w1VarD);
                }
                if (w1VarD == null || (view2 = w1VarD.f11577a) == null) {
                    view3 = null;
                } else {
                    if (view2 instanceof LinearLayoutCompat) {
                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view2;
                        View view4 = new View(linearLayoutCompat.getContext());
                        view4.setLayoutParams(new LinearLayout.LayoutParams(-1, view4.getContext().getResources().getDimensionPixelSize(g.dimen_6dp)));
                        view4.setBackground(view4.getContext().getDrawable(in.swiggy.android.dish.f.header_bottom_shadow));
                        linearLayoutCompat.addView(view4);
                    }
                    view3 = view2;
                }
            } else {
                view3 = w1Var.f11577a;
            }
        }
        if (view3 == null) {
            return;
        }
        view3.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), recyclerView.getPaddingRight() + recyclerView.getPaddingLeft(), view3.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingBottom() + recyclerView.getPaddingTop(), view3.getLayoutParams().height));
        this.f49488d = view3.getMeasuredHeight();
        view3.layout(0, 0, view3.getMeasuredWidth(), view3.getMeasuredHeight());
        int paddingTop = recyclerView.getPaddingTop() + view3.getBottom();
        int childCount = recyclerView.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt2 = recyclerView.getChildAt(i2);
            if ((childAt2.getTop() > 0 ? childAt2.getBottom() + ((iQ == i2 || !((Boolean) function1.invoke(Integer.valueOf(RecyclerView.Q(childAt2)))).booleanValue()) ? 0 : this.f49488d - childAt2.getHeight()) : childAt2.getBottom()) > paddingTop && childAt2.getTop() <= paddingTop) {
                view = childAt2;
                break;
            }
            i2++;
        }
        if (view == null) {
            return;
        }
        if (!((Boolean) function1.invoke(Integer.valueOf(RecyclerView.Q(view)))).booleanValue()) {
            int paddingTop2 = recyclerView.getPaddingTop();
            canvas.save();
            canvas.translate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, paddingTop2);
            view3.draw(canvas);
            canvas.restore();
            return;
        }
        recyclerView.getPaddingTop();
        canvas.save();
        float top = view.getTop() - view3.getHeight();
        this.f49489e = top;
        canvas.translate(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, top);
        view3.draw(canvas);
        canvas.restore();
    }
}
