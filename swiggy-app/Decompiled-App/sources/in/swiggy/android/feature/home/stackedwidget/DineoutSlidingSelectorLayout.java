package in.swiggy.android.feature.home.stackedwidget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.u;
import in.swiggy.android.commonapp.databinding.j7;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.k0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.j;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class DineoutSlidingSelectorLayout extends FrameLayout {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j7 f49055a;
    public ValueAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f49056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f49059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f49060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f49061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f49062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f49063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f49064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f49065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f49066m;
    public float n;
    public float o;
    public boolean p;
    public final u q;
    public final androidx.camera.view.f r;
    public final in.swiggy.android.commonsui.view.decorations.a s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutSlidingSelectorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f49057d = -1;
        EmptyList emptyList = EmptyList.f87280a;
        this.f49062i = emptyList;
        this.f49065l = emptyList;
        this.f49066m = new Rect();
        this.q = new u(this, 9);
        this.r = new androidx.camera.view.f(this, 3);
        this.s = new in.swiggy.android.commonsui.view.decorations.a(this, 1);
    }

    public static void a(DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout) {
        in.swiggy.android.commonsui.view.decorations.a aVar = dineoutSlidingSelectorLayout.s;
        androidx.camera.view.f fVar = dineoutSlidingSelectorLayout.r;
        u uVar = dineoutSlidingSelectorLayout.q;
        j7 j7Var = dineoutSlidingSelectorLayout.f49055a;
        if (j7Var == null) {
            DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
            j7Var = (j7) z.l(dineoutSlidingSelectorLayout);
            if (j7Var != null) {
                dineoutSlidingSelectorLayout.f49055a = j7Var;
            } else {
                j7Var = null;
            }
            if (j7Var == null) {
                return;
            }
        }
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = j7Var.y;
        swiggyCommonRecyclerView.p0(uVar);
        swiggyCommonRecyclerView.l(uVar);
        swiggyCommonRecyclerView.removeOnLayoutChangeListener(fVar);
        swiggyCommonRecyclerView.addOnLayoutChangeListener(fVar);
        Iterable iterableK = r.k(0, swiggyCommonRecyclerView.getItemDecorationCount());
        if ((iterableK instanceof Collection) && ((Collection) iterableK).isEmpty()) {
            swiggyCommonRecyclerView.h(aVar);
        } else {
            Iterator it = iterableK.iterator();
            while (((j) it).f87490c) {
                if (swiggyCommonRecyclerView.V(((k0) it).nextInt()) == aVar) {
                }
            }
            swiggyCommonRecyclerView.h(aVar);
        }
        dineoutSlidingSelectorLayout.f();
        dineoutSlidingSelectorLayout.h();
    }

    public static void b(DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout, int i2, boolean z) {
        if (dineoutSlidingSelectorLayout.f49057d != i2) {
            return;
        }
        if (!z || (Build.VERSION.SDK_INT >= 26 && !ValueAnimator.areAnimatorsEnabled())) {
            dineoutSlidingSelectorLayout.f49056c = false;
            dineoutSlidingSelectorLayout.h();
            return;
        }
        Pair pairG = dineoutSlidingSelectorLayout.g(dineoutSlidingSelectorLayout.f49057d);
        if (pairG == null) {
            dineoutSlidingSelectorLayout.f49056c = false;
            return;
        }
        float f2 = dineoutSlidingSelectorLayout.n;
        float f3 = dineoutSlidingSelectorLayout.o;
        ValueAnimator valueAnimator = dineoutSlidingSelectorLayout.b;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = dineoutSlidingSelectorLayout.b;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new androidx.interpolator.view.animation.b());
        valueAnimatorOfFloat.addUpdateListener(new b(dineoutSlidingSelectorLayout, pairG, f2, f3, 0));
        valueAnimatorOfFloat.addListener(new androidx.appcompat.widget.c(dineoutSlidingSelectorLayout, 12));
        dineoutSlidingSelectorLayout.b = valueAnimatorOfFloat;
        dineoutSlidingSelectorLayout.f49056c = false;
        valueAnimatorOfFloat.start();
    }

    public static void c(View view, int i2, int i3, List list) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.height = i2 < 0 ? 0 : i2;
        view.setLayoutParams(layoutParams2);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i3);
        if (list.size() == 8) {
            gradientDrawable.setCornerRadii(CollectionsKt.B0(list));
        } else {
            gradientDrawable.setCornerRadius(i2 / 2.0f);
        }
        view.setBackground(gradientDrawable);
    }

    public final Pair d(float f2, float f3) {
        Rect rect = this.f49066m;
        float f4 = f2 + rect.left;
        float f5 = f3 - rect.right;
        float f6 = 1.0f + f4;
        if (f5 < f6) {
            f5 = f6;
        }
        return new Pair(Float.valueOf(f4), Float.valueOf(f5));
    }

    public final void e(float f2, float f3) {
        View view;
        j7 j7Var = this.f49055a;
        if (j7Var == null || (view = j7Var.x) == null) {
            return;
        }
        int iB = kotlin.math.c.b(f3 - f2);
        if (iB < 1) {
            iB = 1;
        }
        if (view.getLayoutParams().width != iB) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                return;
            } else {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.width = iB;
                view.setLayoutParams(layoutParams2);
            }
        }
        view.setTranslationX(f2);
        this.n = f2;
        this.o = f3;
        this.p = true;
    }

    public final void f() {
        j7 j7Var = this.f49055a;
        if (j7Var == null) {
            return;
        }
        View view = j7Var.w;
        View view2 = j7Var.x;
        view2.getClass();
        c(view2, this.f49060g, this.f49061h, this.f49062i);
        view.getClass();
        c(view, this.f49063j, this.f49064k, this.f49065l);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        Rect rect = this.f49066m;
        layoutParams2.bottomMargin = rect.bottom;
        view2.setLayoutParams(layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
        if (layoutParams3 == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            return;
        }
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
        layoutParams4.leftMargin = rect.left;
        layoutParams4.rightMargin = rect.right;
        layoutParams4.bottomMargin = rect.bottom;
        view.setLayoutParams(layoutParams4);
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = j7Var.y;
        swiggyCommonRecyclerView.getClass();
        swiggyCommonRecyclerView.setPadding(swiggyCommonRecyclerView.getPaddingLeft(), swiggyCommonRecyclerView.getPaddingTop(), swiggyCommonRecyclerView.getPaddingRight(), Math.max(this.f49060g, this.f49063j) + rect.top + rect.bottom);
    }

    public final Pair g(int i2) {
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        d1 layoutManager;
        int iQ;
        int i3;
        j7 j7Var = this.f49055a;
        if (j7Var == null || (swiggyCommonRecyclerView = j7Var.y) == null || (layoutManager = swiggyCommonRecyclerView.getLayoutManager()) == null) {
            return null;
        }
        View viewC = layoutManager.C(i2);
        if (viewC != null && viewC.getWidth() > 0) {
            float left = swiggyCommonRecyclerView.getLeft() + viewC.getLeft();
            return d(left, viewC.getWidth() + left);
        }
        View childAt = swiggyCommonRecyclerView.getChildAt(0);
        if (childAt == null || (iQ = RecyclerView.Q(childAt)) == -1 || (i3 = this.f49058e) <= 0) {
            return null;
        }
        float left2 = childAt.getLeft() + swiggyCommonRecyclerView.getLeft() + ((i2 - iQ) * (i3 + this.f49059f));
        return d(left2, this.f49058e + left2);
    }

    public final void h() {
        Pair pairG;
        int i2 = this.f49057d;
        if (i2 == -1 || (pairG = g(i2)) == null) {
            return;
        }
        e(((Number) pairG.f87263a).floatValue(), ((Number) pairG.b).floatValue());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new a(this, 1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        SwiggyCommonRecyclerView swiggyCommonRecyclerView2;
        this.f49056c = false;
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        j7 j7Var = this.f49055a;
        if (j7Var != null && (swiggyCommonRecyclerView2 = j7Var.y) != null) {
            swiggyCommonRecyclerView2.p0(this.q);
        }
        j7 j7Var2 = this.f49055a;
        if (j7Var2 != null && (swiggyCommonRecyclerView = j7Var2.y) != null) {
            swiggyCommonRecyclerView.removeOnLayoutChangeListener(this.r);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        post(new a(this, 1));
    }

    public final void setDineoutIndicatorColor(int i2) {
        if (this.f49061h == i2) {
            return;
        }
        this.f49061h = i2;
        f();
    }

    public final void setDineoutIndicatorCornerRadii(List<Float> list) {
        if (list == null || list.size() != 8) {
            list = null;
        }
        if (list == null) {
            list = EmptyList.f87280a;
        }
        if (Intrinsics.e(this.f49062i, list)) {
            return;
        }
        this.f49062i = list;
        f();
    }

    public final void setDineoutIndicatorHeight(int i2) {
        if (i2 < 0 || this.f49060g == i2) {
            return;
        }
        this.f49060g = i2;
        f();
    }

    public final void setDineoutIndicatorPadding(Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        Rect rect2 = this.f49066m;
        if (Intrinsics.e(rect2, rect)) {
            return;
        }
        rect2.set(rect);
        f();
        post(new a(this, 0));
    }

    public final void setDineoutSelectedIndex(int i2) {
        int i3;
        if (i2 < 0 || (i3 = this.f49057d) == i2) {
            return;
        }
        boolean z = i3 != -1 && this.p;
        this.f49057d = i2;
        this.f49056c = z;
        post(new in.swiggy.android.blpathways.view.j(i2, 2, this, z));
    }

    public final void setDineoutTabSpacing(int i2) {
        SwiggyCommonRecyclerView swiggyCommonRecyclerView;
        if (i2 < 0) {
            i2 = 0;
        }
        if (this.f49059f == i2) {
            return;
        }
        this.f49059f = i2;
        j7 j7Var = this.f49055a;
        if (j7Var != null && (swiggyCommonRecyclerView = j7Var.y) != null) {
            swiggyCommonRecyclerView.X();
        }
        post(new a(this, 0));
    }

    public final void setDineoutTabWidth(int i2) {
        if (i2 <= 0 || this.f49058e == i2) {
            return;
        }
        this.f49058e = i2;
        post(new a(this, 0));
    }

    public final void setDineoutTrackColor(int i2) {
        if (this.f49064k == i2) {
            return;
        }
        this.f49064k = i2;
        f();
    }

    public final void setDineoutTrackCornerRadii(List<Float> list) {
        if (list == null || list.size() != 8) {
            list = null;
        }
        if (list == null) {
            list = EmptyList.f87280a;
        }
        if (Intrinsics.e(this.f49065l, list)) {
            return;
        }
        this.f49065l = list;
        f();
    }

    public final void setDineoutTrackHeight(int i2) {
        if (i2 < 0 || this.f49063j == i2) {
            return;
        }
        this.f49063j = i2;
        f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DineoutSlidingSelectorLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ DineoutSlidingSelectorLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
