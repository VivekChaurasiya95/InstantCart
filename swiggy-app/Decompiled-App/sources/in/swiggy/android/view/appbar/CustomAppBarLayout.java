package in.swiggy.android.view.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import androidx.camera.view.l;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.e;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.recyclerview.widget.RecyclerView;
import com.moengage.pushbase.activities.d;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonapp.f;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.discovery.usecases.y;
import in.swiggy.android.mxn.k;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CustomAppBarLayout extends ConstraintLayout implements androidx.coordinatorlayout.widget.a {
    public static final /* synthetic */ int o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CustomAppBarLayoutBehavior f68187a;
    public CustomCollapsingToolBar b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ValueAnimator f68191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ValueAnimator f68192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f68194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f68195j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f68196k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f68197l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f68198m;
    public Function1 n;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/view/appbar/CustomAppBarLayout$CustomAppBarLayoutBehavior;", "Landroidx/coordinatorlayout/widget/b;", "Lin/swiggy/android/view/appbar/CustomAppBarLayout;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CustomAppBarLayoutBehavior extends androidx.coordinatorlayout.widget.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f68199a;
        public ViewGroup b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f68200c;

        public CustomAppBarLayoutBehavior(@NotNull Context context, AttributeSet attributeSet) {
            context.getClass();
            this.f68200c = -1;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) view;
            view2.getClass();
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            e eVar = layoutParams instanceof e ? (e) layoutParams : null;
            if ((eVar != null ? eVar.f9567a : null) == null || this.f68199a || !(view2 instanceof ConstraintLayout)) {
                return false;
            }
            this.b = (ViewGroup) view2;
            this.f68199a = true;
            Iterator it = new a1(customAppBarLayout).iterator();
            while (true) {
                b1 b1Var = (b1) it;
                if (!b1Var.hasNext()) {
                    return false;
                }
                View view3 = (View) b1Var.next();
                if (view3 instanceof CustomCollapsingToolBar) {
                    view3.post(new in.swiggy.android.splashrevamped.helper.e(7, customAppBarLayout, this));
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0041  */
        @Override // androidx.coordinatorlayout.widget.b
        public final void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i2, int i3, int[] iArr, int i4) {
            int iP;
            CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) view;
            view2.getClass();
            iArr.getClass();
            float translationY = customAppBarLayout.getTranslationY();
            if (i3 > 0) {
                int i5 = customAppBarLayout.f68188c;
                if ((-i5) >= translationY || translationY > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    iP = 0;
                } else {
                    iP = customAppBarLayout.p(-i5, translationY, customAppBarLayout.getTranslationY() - i3);
                }
            } else if (i3 >= 0 || (-customAppBarLayout.f68188c) > translationY || translationY >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                iP = 0;
            } else {
                iP = customAppBarLayout.p(translationY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, customAppBarLayout.getTranslationY() - i3);
            }
            b bVar = customAppBarLayout.f68198m;
            if (bVar != null) {
                ((y) ((com.google.android.material.snackbar.e) bVar).b).j4((int) customAppBarLayout.getTranslationY(), 100);
            }
            if (iP != 0) {
                iArr[1] = iP;
            }
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i2, int i3) {
            CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) view;
            view2.getClass();
            view3.getClass();
            if ((view3 instanceof RecyclerView) && ((RecyclerView) view3).getId() == k.pathway_horizontal_recycler_home && (i2 & 2) == 0) {
                return false;
            }
            ValueAnimator valueAnimator = customAppBarLayout.f68191f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = customAppBarLayout.f68192g;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            this.f68200c = i3;
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.b
        public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i2) {
            CustomAppBarLayout customAppBarLayout = (CustomAppBarLayout) view;
            view2.getClass();
            if ((this.f68200c == 0 || i2 == 1) && customAppBarLayout.f68193h) {
                float translationY = customAppBarLayout.getTranslationY();
                ValueAnimator valueAnimatorN = customAppBarLayout.f68191f;
                if (valueAnimatorN == null) {
                    valueAnimatorN = CustomAppBarLayout.n(new a(customAppBarLayout, 2));
                }
                customAppBarLayout.f68191f = valueAnimatorN;
                ValueAnimator valueAnimatorN2 = customAppBarLayout.f68192g;
                if (valueAnimatorN2 == null) {
                    valueAnimatorN2 = CustomAppBarLayout.n(new a(customAppBarLayout, 3));
                }
                customAppBarLayout.f68192g = valueAnimatorN2;
                ValueAnimator valueAnimator = customAppBarLayout.f68191f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = customAppBarLayout.f68192g;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                if ((-customAppBarLayout.f68188c) >= translationY || translationY >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    return;
                }
                float fAbs = Math.abs(translationY);
                float f2 = customAppBarLayout.f68188c;
                float f3 = fAbs / f2;
                double d2 = f3;
                if (d2 <= 0.5d) {
                    ValueAnimator valueAnimator3 = customAppBarLayout.f68191f;
                    if (valueAnimator3 != null) {
                        valueAnimator3.setFloatValues(translationY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    ValueAnimator valueAnimator4 = customAppBarLayout.f68192g;
                    if (valueAnimator4 != null) {
                        CustomCollapsingToolBar customCollapsingToolBar = customAppBarLayout.b;
                        valueAnimator4.setFloatValues(customCollapsingToolBar != null ? customCollapsingToolBar.getAlpha() : 0.5f, 1.0f);
                    }
                } else if (d2 > 0.5d && f3 < 1.0f) {
                    ValueAnimator valueAnimator5 = customAppBarLayout.f68191f;
                    if (valueAnimator5 != null) {
                        valueAnimator5.setFloatValues(translationY, -f2);
                    }
                    ValueAnimator valueAnimator6 = customAppBarLayout.f68192g;
                    if (valueAnimator6 != null) {
                        CustomCollapsingToolBar customCollapsingToolBar2 = customAppBarLayout.b;
                        valueAnimator6.setFloatValues(customCollapsingToolBar2 != null ? customCollapsingToolBar2.getAlpha() : 0.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                }
                ValueAnimator valueAnimator7 = customAppBarLayout.f68191f;
                if (valueAnimator7 != null) {
                    valueAnimator7.start();
                }
                ValueAnimator valueAnimator8 = customAppBarLayout.f68192g;
                if (valueAnimator8 != null) {
                    valueAnimator8.start();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomAppBarLayout(Context context, AttributeSet attributeSet) {
        Object failure;
        super(context, attributeSet);
        context.getClass();
        try {
            kotlin.k kVar = Result.b;
            failure = Integer.valueOf(getResources().getDimensionPixelSize(getResources().getIdentifier(getResources().getString(m.status_bar_height), getResources().getString(m.status_bar_defType), getResources().getString(m.status_bar_package))) / 2);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        this.f68197l = ((Number) (failure instanceof Result.Failure ? Integer.valueOf(getResources().getDimensionPixelSize(f.default_status_bar_height)) : failure)).intValue();
    }

    private final ViewGroup getContainerListing() {
        CustomAppBarLayoutBehavior customAppBarLayoutBehavior = this.f68187a;
        if (customAppBarLayoutBehavior == null) {
            return null;
        }
        if (customAppBarLayoutBehavior != null) {
            return customAppBarLayoutBehavior.b;
        }
        Intrinsics.l("customAppBarBehavior");
        throw null;
    }

    public static Unit l(CustomAppBarLayout customAppBarLayout, Object obj) {
        obj.getClass();
        float fFloatValue = ((Float) obj).floatValue();
        customAppBarLayout.setTranslationY(fFloatValue);
        ViewGroup containerListing = customAppBarLayout.getContainerListing();
        if (containerListing != null) {
            containerListing.setTranslationY(customAppBarLayout.f68190e + fFloatValue);
            Function1 function1 = customAppBarLayout.n;
            if (function1 != null) {
                function1.invoke(Integer.valueOf((int) (fFloatValue + customAppBarLayout.f68190e)));
            }
        }
        return Unit.f87273a;
    }

    public static Unit m(CustomAppBarLayout customAppBarLayout) {
        View view;
        if (customAppBarLayout.b != null) {
            customAppBarLayout.f68190e = customAppBarLayout.getBottom() - customAppBarLayout.f68189d;
            ViewGroup containerListing = customAppBarLayout.getContainerListing();
            if (containerListing != null) {
                containerListing.setTranslationY(customAppBarLayout.f68190e);
            }
            Function1 function1 = customAppBarLayout.n;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(customAppBarLayout.f68190e));
            }
            if (containerListing != null) {
                int i2 = customAppBarLayout.f68190e;
                CustomCollapsingToolBar customCollapsingToolBar = customAppBarLayout.b;
                containerListing.setPadding(containerListing.getPaddingLeft(), containerListing.getPaddingTop(), containerListing.getPaddingRight(), i2 - (customCollapsingToolBar != null ? customCollapsingToolBar.getHeight() : 0));
            }
            if (containerListing != null && (view = (View) s.h(new a1(containerListing))) != null) {
                view.setTranslationY(60.0f);
            }
        }
        return Unit.f87273a;
    }

    public static ValueAnimator n(Function1 function1) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(new PathInterpolator(0.33f, 1.0f, 0.68f, 1.0f));
        valueAnimator.addUpdateListener(new l(function1, 28));
        valueAnimator.setDuration(400L);
        return valueAnimator;
    }

    @Override // androidx.coordinatorlayout.widget.a
    @NotNull
    public androidx.coordinatorlayout.widget.b getBehavior() {
        if (this.f68187a == null) {
            Context context = getContext();
            context.getClass();
            this.f68187a = new CustomAppBarLayoutBehavior(context, null);
        }
        CustomAppBarLayoutBehavior customAppBarLayoutBehavior = this.f68187a;
        if (customAppBarLayoutBehavior != null) {
            return customAppBarLayoutBehavior;
        }
        Intrinsics.l("customAppBarBehavior");
        throw null;
    }

    public final Function1<Integer, Unit> getOnContentContainerTranslationYChanged() {
        return this.n;
    }

    public final int getStatusBarHeight() {
        return this.f68197l;
    }

    public final void o() {
        in.swiggy.android.searchresults.shimmer.a aVar = new in.swiggy.android.searchresults.shimmer.a(this, 28);
        if (this.b != null) {
            return;
        }
        Iterator it = new a1(this).iterator();
        while (true) {
            b1 b1Var = (b1) it;
            if (!b1Var.hasNext()) {
                return;
            }
            View view = (View) b1Var.next();
            if ((view instanceof CustomCollapsingToolBar) && this.b == null) {
                CustomCollapsingToolBar customCollapsingToolBar = (CustomCollapsingToolBar) view;
                this.b = customCollapsingToolBar;
                view.post(new d(28, this, customCollapsingToolBar, aVar));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.n = null;
    }

    public final int p(float f2, float f3, float f4) {
        if (f4 >= f2) {
            f2 = f4 > f3 ? f3 : f4;
        }
        float translationY = getTranslationY() - f2;
        setTranslationY(f2);
        int i2 = this.f68193h ? this.f68197l : 0;
        CustomCollapsingToolBar customCollapsingToolBar = this.b;
        if (customCollapsingToolBar != null) {
            float f5 = this.f68188c - i2;
            customCollapsingToolBar.setAlpha((f5 + f2) / f5);
        }
        ViewGroup containerListing = getContainerListing();
        if (containerListing != null) {
            containerListing.setTranslationY(this.f68190e + f2);
            Function1 function1 = this.n;
            if (function1 != null) {
                function1.invoke(Integer.valueOf((int) (this.f68190e + f2)));
            }
        }
        return (int) translationY;
    }

    public final void setIsSnapEnabled(boolean z) {
        this.f68193h = z;
    }

    public final void setOnContentContainerTranslationYChanged(Function1<? super Integer, Unit> function1) {
        this.n = function1;
    }

    public final void setScrollListener(@NotNull b bVar) {
        bVar.getClass();
        this.f68198m = bVar;
    }

    public final void setStatusBarHeight(int i2) {
        this.f68197l = i2;
    }
}
