package in.swiggy.dls.componentkit.basecrouton.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.b1;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.s1;
import androidx.recyclerview.widget.v0;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f80232a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f80234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f80235e;

    /* JADX WARN: Code duplicated, block: B:10:0x0048  */
    public q(Context context) {
        int iIntValue;
        context.getClass();
        Drawable drawable = context.getDrawable(in.swiggy.dls.componentkit.f.dls_ck_dashed_separator);
        this.f80232a = drawable;
        this.b = kotlin.math.c.b(16.0f * context.getResources().getDisplayMetrics().density);
        this.f80233c = kotlin.math.c.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO * context.getResources().getDisplayMetrics().density);
        if (drawable != null) {
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Integer numValueOf = intrinsicHeight <= 0 ? null : Integer.valueOf(intrinsicHeight);
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 1;
            }
        } else {
            iIntValue = 1;
        }
        this.f80234d = iIntValue;
        this.f80235e = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        int iQ = RecyclerView.Q(view);
        v0 adapter = recyclerView.getAdapter();
        int iE = adapter != null ? adapter.e() : s1Var.b();
        rect.setEmpty();
        if (iQ == -1 || iQ >= iE - 1) {
            return;
        }
        Float f2 = (Float) this.f80235e.get(view);
        float fFloatValue = f2 != null ? f2.floatValue() : 1.0f;
        int i2 = this.f80234d;
        int i3 = this.b;
        rect.bottom = kotlin.math.c.b((i2 + i3 + i3) * fFloatValue);
    }

    @Override // androidx.recyclerview.widget.b1
    public final void e(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        canvas.getClass();
        s1Var.getClass();
        Drawable drawable = this.f80232a;
        if (drawable == null) {
            return;
        }
        v0 adapter = recyclerView.getAdapter();
        int iE = adapter != null ? adapter.e() : s1Var.b();
        int paddingLeft = recyclerView.getPaddingLeft();
        int i2 = this.f80233c;
        int i3 = paddingLeft + i2;
        int width = (recyclerView.getWidth() - recyclerView.getPaddingRight()) - i2;
        int childCount = recyclerView.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = recyclerView.getChildAt(i4);
            int iQ = RecyclerView.Q(childAt);
            if (iQ != -1 && iQ < iE - 1) {
                Float f2 = (Float) this.f80235e.get(childAt);
                float fFloatValue = f2 != null ? f2.floatValue() : 1.0f;
                if (fFloatValue > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.getClass();
                    int iB = kotlin.math.c.b(this.b * fFloatValue);
                    int iB2 = kotlin.math.c.b(this.f80234d * fFloatValue);
                    int iB3 = kotlin.math.c.b(childAt.getTranslationY()) + childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((e1) layoutParams)).bottomMargin + iB;
                    drawable.setAlpha(kotlin.math.c.b(255.0f * fFloatValue));
                    drawable.setBounds(i3, iB3, width, iB2 + iB3);
                    drawable.draw(canvas);
                }
            }
        }
        drawable.setAlpha(255);
    }
}
