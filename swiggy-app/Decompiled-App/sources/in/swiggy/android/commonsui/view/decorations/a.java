package in.swiggy.android.commonsui.view.decorations;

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
import in.swiggy.android.feature.home.stackedwidget.DineoutSlidingSelectorLayout;
import in.swiggy.android.feature.print.viewmodels.v;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32783a;
    public final Object b;

    public a(Drawable drawable) {
        this.f32783a = 0;
        drawable.getClass();
        this.b = drawable;
    }

    @Override // androidx.recyclerview.widget.b1
    public void c(Rect rect, View view, RecyclerView recyclerView, s1 s1Var) {
        int i2 = this.f32783a;
        Object obj = this.b;
        switch (i2) {
            case 1:
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                int iQ = RecyclerView.Q(view);
                if (iQ != -1 && iQ < s1Var.b() - 1) {
                    rect.right = ((DineoutSlidingSelectorLayout) obj).f49059f;
                    break;
                }
                break;
            case 2:
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                int i3 = (int) ((v) obj).f49850k;
                rect.right = i3;
                rect.left = i3;
                break;
            case 3:
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                int iP = recyclerView.R(view).p();
                int iB = s1Var.b();
                in.swiggy.android.commons.utils.contextservice.c cVar = ((in.swiggy.android.web.intentChooser.d) obj).f68565d;
                rect.left = iP == 0 ? com.google.android.play.core.appupdate.b.Q(2.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a) : com.google.android.play.core.appupdate.b.Q(12.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
                rect.right = iP == iB + (-1) ? com.google.android.play.core.appupdate.b.Q(2.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a) : 0;
                break;
            case 4:
                in.swiggy.dls.common_component_kit.util.b bVar = (in.swiggy.dls.common_component_kit.util.b) obj;
                rect.getClass();
                view.getClass();
                s1Var.getClass();
                int iQ2 = RecyclerView.Q(view);
                if (iQ2 == 0) {
                    rect.top = view.getResources().getDimensionPixelOffset(bVar.f79765a.intValue());
                } else if (iQ2 != 0) {
                    rect.top = view.getResources().getDimensionPixelOffset(bVar.f79766c.intValue());
                }
                if (iQ2 == s1Var.b() - 1) {
                    rect.bottom = view.getResources().getDimensionPixelOffset(bVar.b.intValue());
                }
                break;
            default:
                super.c(rect, view, recyclerView, s1Var);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.b1
    public void e(Canvas canvas, RecyclerView recyclerView, s1 s1Var) {
        switch (this.f32783a) {
            case 0:
                Drawable drawable = (Drawable) this.b;
                canvas.getClass();
                s1Var.getClass();
                int paddingLeft = recyclerView.getPaddingLeft();
                int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
                v0 adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    int iE = adapter.e() - 1;
                    for (int i2 = 0; i2 < iE; i2++) {
                        View childAt = recyclerView.getChildAt(i2);
                        if (childAt != null) {
                            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                            layoutParams.getClass();
                            int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((e1) layoutParams)).bottomMargin;
                            drawable.setBounds(paddingLeft, bottom, width, drawable.getIntrinsicHeight() + bottom);
                            drawable.draw(canvas);
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f32783a = i2;
        this.b = obj;
    }
}
