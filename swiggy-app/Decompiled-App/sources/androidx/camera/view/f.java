package androidx.camera.view;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.constraintlayout.motion.widget.u;
import com.google.android.exoplayer2.ui.o0;
import com.google.android.exoplayer2.ui.p0;
import com.google.android.exoplayer2.ui.t0;
import in.swiggy.android.feature.home.stackedwidget.DineoutSlidingSelectorLayout;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DineCashVoucherCardView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1990a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f1990a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int height;
        int height2;
        int i10 = this.f1990a;
        int i11 = 1;
        Object obj = this.b;
        switch (i10) {
            case 0:
                h hVar = (h) obj;
                PreviewView$ImplementationMode previewView$ImplementationMode = h.f1992m;
                if (i4 - i2 != i8 - i6 || i5 - i3 != i9 - i7) {
                    hVar.a();
                    in.swiggy.android.nux.fragments.b.v();
                    hVar.getViewPort();
                }
                break;
            case 1:
                o0 o0Var = (o0) obj;
                int i12 = o0Var.p1;
                PopupWindow popupWindow = o0Var.e1;
                int i13 = i5 - i3;
                int i14 = i9 - i7;
                if ((i4 - i2 != i8 - i6 || i13 != i14) && popupWindow.isShowing()) {
                    o0Var.o();
                    popupWindow.update(view, (o0Var.getWidth() - popupWindow.getWidth()) - i12, (-popupWindow.getHeight()) - i12, -1, -1);
                }
                break;
            case 2:
                t0 t0Var = (t0) obj;
                o0 o0Var2 = t0Var.f19451a;
                int width = (o0Var2.getWidth() - o0Var2.getPaddingLeft()) - o0Var2.getPaddingRight();
                int height3 = (o0Var2.getHeight() - o0Var2.getPaddingBottom()) - o0Var2.getPaddingTop();
                ViewGroup viewGroup = t0Var.f19452c;
                int iC = t0.c(viewGroup) - (viewGroup != null ? viewGroup.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
                if (viewGroup == null) {
                    height = 0;
                } else {
                    height = viewGroup.getHeight();
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        height += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                    }
                }
                int paddingBottom = height - (viewGroup != null ? viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() : 0);
                int iMax = Math.max(iC, t0.c(t0Var.f19460k) + t0.c(t0Var.f19458i));
                ViewGroup viewGroup2 = t0Var.f19453d;
                if (viewGroup2 == null) {
                    height2 = 0;
                } else {
                    height2 = viewGroup2.getHeight();
                    ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
                    if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        height2 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                    }
                }
                int i15 = 2;
                boolean z = width <= iMax || height3 <= (height2 * 2) + paddingBottom;
                if (t0Var.A != z) {
                    t0Var.A = z;
                    view.post(new p0(t0Var, i11));
                }
                i11 = i4 - i2 == i8 - i6 ? 0 : 1;
                if (!t0Var.A && i11 != 0) {
                    view.post(new p0(t0Var, i15));
                    break;
                }
                break;
            case 3:
                DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout = (DineoutSlidingSelectorLayout) obj;
                int i16 = DineoutSlidingSelectorLayout.t;
                if (!dineoutSlidingSelectorLayout.f49056c) {
                    ValueAnimator valueAnimator = dineoutSlidingSelectorLayout.b;
                    if (valueAnimator == null || !valueAnimator.isRunning()) {
                        dineoutSlidingSelectorLayout.h();
                    }
                }
                break;
            case 4:
                u uVar = (u) obj;
                if (i8 != i9) {
                    uVar.n();
                }
                break;
            case 5:
                ((Function0) obj).invoke();
                break;
            case 6:
                Function1 function1 = (Function1) obj;
                int i17 = i5 - i3;
                if (i17 > 0) {
                    function1.invoke(Integer.valueOf(i17));
                }
                break;
            default:
                in.swiggy.dls.componentkit.snackbar.helpers.c cVar = DineCashVoucherCardView.f83336c;
                ((DineCashVoucherCardView) obj).o();
                break;
        }
    }
}
