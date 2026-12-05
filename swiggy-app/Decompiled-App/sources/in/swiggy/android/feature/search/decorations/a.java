package in.swiggy.android.feature.search.decorations;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e1;
import androidx.recyclerview.widget.s1;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.doutils.viewmodels.b;
import in.swiggy.android.feature.listing.decorations.c;
import in.swiggy.android.feature.search.q;
import in.swiggy.android.mxn.grid.nativemxn.o;
import in.swiggy.android.searchlanding.recents.e;
import in.swiggy.android.searchsuggestion.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f50229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f50230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f50231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f50232i;

    public a(in.swiggy.android.feature.menuv2.viewmodel.c cVar, q qVar, Function0 function0, Integer num) {
        super(cVar);
        this.f50229f = qVar;
        this.f50230g = function0;
        this.f50231h = num;
    }

    @Override // androidx.recyclerview.widget.b1
    public final void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        rect.getClass();
        view.getClass();
        s1Var.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.getClass();
        int iP = ((e1) layoutParams).f11439a.p();
        Object tag = view.getTag(-124);
        if (tag != null) {
            int iIntValue = ((Number) ((PropertyReference0) this.f50230g).get()).intValue();
            if ((tag instanceof e) && iP > 0) {
                rect.top = view.getContext().getResources().getDimensionPixelSize(g.dimen_8dp);
            } else if ((tag instanceof w) && iP == 0) {
                rect.top = view.getContext().getResources().getDimensionPixelSize(g.dimen_16dp);
            }
            if (!(tag instanceof in.swiggy.android.searchcommons.error.c) && !(tag instanceof b) && iP == iIntValue - 1) {
                Resources resources = view.getContext().getResources();
                Integer num = this.f50232i;
                rect.bottom = resources.getDimensionPixelSize(num != null ? num.intValue() : ((Number) this.f50229f.invoke()).intValue());
                return;
            } else if ((tag instanceof o) && iP == iIntValue - 1) {
                rect.bottom = view.getContext().getResources().getDimensionPixelSize(g.dimen_8dp);
                return;
            }
        }
        rect.bottom = 0;
    }

    @Override // in.swiggy.android.feature.listing.decorations.c, androidx.recyclerview.widget.b1
    public final void e(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        View childAt;
        int bottom;
        int height;
        canvas.getClass();
        s1Var.getClass();
        Integer num = this.f50231h;
        if (num == null || (childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1)) == null || (bottom = childAt.getBottom()) >= (height = recyclerView.getHeight())) {
            return;
        }
        Paint paint = new Paint();
        paint.setColor(num.intValue());
        canvas.drawRect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, bottom, recyclerView.getWidth(), height, paint);
    }
}
