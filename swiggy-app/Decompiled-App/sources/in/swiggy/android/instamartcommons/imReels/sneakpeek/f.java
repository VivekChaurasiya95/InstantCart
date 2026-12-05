package in.swiggy.android.instamartcommons.imReels.sneakpeek;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.foundation.gestures.q1;
import androidx.core.view.e1;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.viewpager2.widget.ViewPager2;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart.config.l;
import in.swiggy.android.instamart.config.o;
import java.util.WeakHashMap;
import kotlin.ranges.r;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f55225a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f55226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f55227d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TextView f55228e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AnimatorSet f55229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObjectAnimator f55230g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f55231h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f55232i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f55233j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f55234k;

    public static GradientDrawable c(o oVar) {
        GradientDrawable.Orientation orientation;
        int iD = d(oVar.f53436c, oVar.f53437d);
        String str = oVar.f53436c;
        int iD2 = d(str, oVar.f53438e);
        int iD3 = d(str, oVar.f53439f);
        float fC = r.c((float) oVar.f53440g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        float fC2 = r.c(r.c((float) oVar.f53441h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), fC, 1.0f);
        GradientDrawable gradientDrawableD = x0.d(0);
        in.swiggy.android.instamart.config.r rVar = oVar.f53442i;
        in.swiggy.android.instamart.config.r rVar2 = oVar.f53443j;
        double d2 = rVar2.f53445a - rVar.f53445a;
        double d3 = rVar2.b - rVar.b;
        if (Math.abs(d2) < 0.01d && d3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        } else if (Math.abs(d2) < 0.01d && d3 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (Math.abs(d3) < 0.01d && d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (Math.abs(d3) < 0.01d && d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            orientation = GradientDrawable.Orientation.TL_BR;
        } else if (d2 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            orientation = (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d3 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? GradientDrawable.Orientation.BR_TL : GradientDrawable.Orientation.BL_TR;
        } else {
            orientation = GradientDrawable.Orientation.TR_BL;
        }
        gradientDrawableD.setOrientation(orientation);
        if (Build.VERSION.SDK_INT >= 29) {
            gradientDrawableD.setColors(new int[]{iD, iD2, iD3}, new float[]{fC, fC2, 1.0f});
            return gradientDrawableD;
        }
        gradientDrawableD.setColors(new int[]{iD, iD2, iD3});
        return gradientDrawableD;
    }

    public static int d(String str, double d2) {
        int color;
        try {
            color = Color.parseColor(str);
        } catch (IllegalArgumentException unused) {
            color = -16777216;
        }
        return Color.argb((int) (r.b(d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 1.0d) * 255.0d), Color.red(color), Color.green(color), Color.blue(color));
    }

    public static int j(View view) {
        int dimensionPixelSize;
        androidx.core.graphics.c cVarG;
        WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
        k2 k2VarA = p0.a(view);
        Integer numValueOf = (k2VarA == null || (cVarG = k2VarA.f9964a.g(2)) == null) ? null : Integer.valueOf(cVarG.f9753d);
        if (numValueOf != null && numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        int identifier = view.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier <= 0 || (dimensionPixelSize = view.getResources().getDimensionPixelSize(identifier)) < 0) {
            return 0;
        }
        return dimensionPixelSize;
    }

    public final void a(o oVar, float f2) {
        View view = this.b;
        if (view == null) {
            return;
        }
        if (!oVar.f53435a) {
            f();
            return;
        }
        try {
            int iQ = com.google.android.play.core.appupdate.b.Q((float) oVar.b, view.getContext());
            int i2 = (int) f2;
            if (i2 < 0) {
                i2 = 0;
            }
            int iD = r.d(iQ, 0, i2);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iD;
                view.setLayoutParams(layoutParams);
            } else {
                view.setLayoutParams(new ViewGroup.LayoutParams(-1, iD));
            }
            if (iD <= 0) {
                f();
            } else {
                view.setBackground(c(oVar));
                view.setVisibility(0);
            }
        } catch (Exception e2) {
            w.p("ImReelSneakPeekAnimationEngine", "bindGradient failed", e2);
            f();
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x0108  */
    public final void b(View view, String str, float f2) {
        boolean z;
        String string = StringsKt.u0(str).toString();
        View view2 = this.f55226c;
        if (view2 == null || string.length() == 0 || f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            g();
            return;
        }
        try {
            TextView textView = this.f55228e;
            if (textView != null) {
                textView.setText(string);
            }
            Context context = view2.getContext();
            context.getClass();
            Resources resources = context.getResources();
            int identifier = resources.getIdentifier("config_navBarInteractionMode", "integer", "android");
            boolean z2 = (identifier != 0 ? resources.getInteger(identifier) : 0) == 2;
            int iJ = z2 ? 0 : j(view2);
            int iQ = z2 ? com.google.android.play.core.appupdate.b.Q(4.0f, view2.getContext()) * 2 : 0;
            if (z2) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.gravity = 17;
                    layoutParams2.bottomMargin = iQ < 0 ? 0 : iQ;
                    view2.setLayoutParams(layoutParams2);
                }
            } else {
                int i2 = iJ + iQ;
                ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.gravity = 81;
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    layoutParams4.bottomMargin = i2;
                    view2.setLayoutParams(layoutParams4);
                }
            }
            ImageView imageView = this.f55227d;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            int width = view.getWidth();
            Integer numValueOf = width > 0 ? Integer.valueOf(width) : null;
            view2.measure(View.MeasureSpec.makeMeasureSpec(numValueOf != null ? numValueOf.intValue() : view.getResources().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = view2.getMeasuredHeight();
            if (measuredHeight < 0) {
                measuredHeight = 0;
            }
            int iQ2 = com.google.android.play.core.appupdate.b.Q(4.0f, view2.getContext());
            if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || StringsKt.u0(string).toString().length() == 0) {
                z = false;
            } else {
                if (iJ < 0) {
                    iJ = 0;
                }
                if (iQ < 0) {
                    iQ = 0;
                }
                int i3 = iJ + iQ;
                if (measuredHeight < 0) {
                    measuredHeight = 0;
                }
                int i4 = i3 + measuredHeight;
                if (iQ2 < 0) {
                    iQ2 = 0;
                }
                if (f2 >= i4 + iQ2) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                ImageView imageView2 = this.f55227d;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                view2.setVisibility(0);
                this.f55233j = true;
            } else {
                g();
            }
        } catch (Exception e2) {
            w.p("ImReelSneakPeekAnimationEngine", "bindLabel failed", e2);
            g();
        }
        try {
            ImageView imageView3 = this.f55227d;
            if (imageView3 != null) {
                imageView3.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        } catch (Exception e3) {
            w.p("ImReelSneakPeekAnimationEngine", "bindLabel reset translation failed", e3);
        }
    }

    public final void e(ViewPager2 viewPager2) {
        try {
            if (!viewPager2.e()) {
                try {
                    if (viewPager2.e()) {
                        viewPager2.b();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    w.p("ImReelSneakPeekAnimationEngine", "endFakeDrag failed", e2);
                    this.f55231h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    return;
                }
            }
            float f2 = this.f55231h;
            if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                try {
                    try {
                        viewPager2.c(f2);
                    } catch (Exception e3) {
                        w.p("ImReelSneakPeekAnimationEngine", "fakeDragBy remainder failed", e3);
                    }
                    this.f55231h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                } catch (Throwable th) {
                    this.f55231h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    throw th;
                }
            }
            try {
                if (viewPager2.e()) {
                    viewPager2.b();
                }
            } catch (Exception e4) {
                w.p("ImReelSneakPeekAnimationEngine", "endFakeDrag failed", e4);
                this.f55231h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
        } catch (Throwable th2) {
            try {
                if (viewPager2.e()) {
                    viewPager2.b();
                }
            } catch (Exception e5) {
                w.p("ImReelSneakPeekAnimationEngine", "endFakeDrag failed", e5);
                this.f55231h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            throw th2;
        }
    }

    public final void f() {
        try {
            View view = this.b;
            if (view != null) {
                view.setBackground(null);
            }
            View view2 = this.b;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } catch (Exception e2) {
            w.p("ImReelSneakPeekAnimationEngine", "hideGradient failed", e2);
        }
    }

    public final void g() {
        this.f55233j = false;
        try {
            TextView textView = this.f55228e;
            if (textView != null) {
                textView.setText("");
            }
            ImageView imageView = this.f55227d;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View view = this.f55226c;
            if (view != null) {
                view.setVisibility(8);
            }
        } catch (Exception e2) {
            w.p("ImReelSneakPeekAnimationEngine", "hideLabel failed", e2);
        }
    }

    public final void h(float f2, l lVar) {
        View view = this.f55225a;
        if (view == null) {
            return;
        }
        o oVar = lVar.f53433l;
        this.b = view.findViewById(in.swiggy.android.instamartcommons.d.sneakPeekOverlay);
        this.f55226c = view.findViewById(in.swiggy.android.instamartcommons.d.sneakPeekLabelRow);
        this.f55227d = (ImageView) view.findViewById(in.swiggy.android.instamartcommons.d.sneakPeekIcon);
        this.f55228e = (TextView) view.findViewById(in.swiggy.android.instamartcommons.d.sneakPeekText);
        this.f55233j = false;
        this.f55234k = false;
        int i2 = (int) f2;
        if (i2 < 0) {
            i2 = 0;
        }
        try {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = i2;
                view.setLayoutParams(layoutParams);
            } else {
                view.setLayoutParams(new ViewGroup.LayoutParams(-1, i2));
            }
            b(view, lVar.f53432k, f2);
            a(oVar, f2);
            if (!this.f55233j && !oVar.f53435a) {
                view.setVisibility(8);
                this.f55234k = false;
            } else {
                view.setTranslationY(f2);
                view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                view.setVisibility(0);
                this.f55234k = true;
            }
        } catch (Exception e2) {
            w.p("ImReelSneakPeekAnimationEngine", "preparePeekContainer failed; hiding peek container", e2);
            g();
            f();
            try {
                view.setVisibility(8);
            } catch (Exception e3) {
                w.p("ImReelSneakPeekAnimationEngine", "failed to hide peek container after prepare failure", e3);
            }
            this.f55234k = false;
        }
    }

    public final void i() {
        l();
        g();
        f();
        this.f55234k = false;
        View view = this.f55225a;
        if (view == null) {
            return;
        }
        try {
            ImageView imageView = this.f55227d;
            if (imageView != null) {
                imageView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            view.setVisibility(8);
            view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float f2 = this.f55232i;
            if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                view.setTranslationY(f2);
            }
        } catch (Exception e2) {
            w.p("ImReelSneakPeekAnimationEngine", "resetPeekContainer failed", e2);
        }
        this.b = null;
        this.f55226c = null;
        this.f55227d = null;
        this.f55228e = null;
        this.f55225a = null;
    }

    public final boolean k(ViewPager2 viewPager2, FrameLayout frameLayout, l lVar) {
        boolean z;
        viewPager2.getClass();
        this.f55225a = frameLayout;
        final int i2 = 0;
        if (!viewPager2.a()) {
            return false;
        }
        try {
            float fQ = com.google.android.play.core.appupdate.b.Q((float) lVar.f53431j, viewPager2.getContext());
            this.f55232i = fQ;
            this.f55231h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            h(fQ, lVar);
            final q1 q1Var = new q1(viewPager2, this, fQ);
            long j2 = (long) (lVar.f53429h * 1000.0d);
            long j3 = 0;
            if (j2 < 0) {
                j2 = 0;
            }
            final int i3 = 1;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fQ);
            long j4 = (long) (lVar.f53428g * 1000.0d);
            if (j4 < 0) {
                j4 = 0;
            }
            valueAnimatorOfFloat.setDuration(j4);
            in.swiggy.android.commonsui.utils.g gVar = g.f55235a;
            valueAnimatorOfFloat.setInterpolator(gVar);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.instamartcommons.imReels.sneakpeek.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    Float f2;
                    int i4 = i2;
                    q1 q1Var2 = q1Var;
                    switch (i4) {
                        case 0:
                            valueAnimator.getClass();
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            f2 = animatedValue instanceof Float ? (Float) animatedValue : null;
                            if (f2 != null) {
                                q1Var2.invoke(f2);
                            }
                            break;
                        default:
                            valueAnimator.getClass();
                            Object animatedValue2 = valueAnimator.getAnimatedValue();
                            f2 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                            if (f2 != null) {
                                q1Var2.invoke(f2);
                            }
                            break;
                    }
                }
            });
            valueAnimatorOfFloat.addListener(new e(this, j2, viewPager2));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fQ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            z = false;
            try {
                long j5 = (long) (lVar.f53430i * 1000.0d);
                if (j5 >= 0) {
                    j3 = j5;
                }
                valueAnimatorOfFloat2.setDuration(j3);
                valueAnimatorOfFloat2.setStartDelay(j2);
                valueAnimatorOfFloat2.setInterpolator(gVar);
                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.instamartcommons.imReels.sneakpeek.d
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Float f2;
                        int i4 = i3;
                        q1 q1Var2 = q1Var;
                        switch (i4) {
                            case 0:
                                valueAnimator.getClass();
                                Object animatedValue = valueAnimator.getAnimatedValue();
                                f2 = animatedValue instanceof Float ? (Float) animatedValue : null;
                                if (f2 != null) {
                                    q1Var2.invoke(f2);
                                }
                                break;
                            default:
                                valueAnimator.getClass();
                                Object animatedValue2 = valueAnimator.getAnimatedValue();
                                f2 = animatedValue2 instanceof Float ? (Float) animatedValue2 : null;
                                if (f2 != null) {
                                    q1Var2.invoke(f2);
                                }
                                break;
                        }
                    }
                });
                valueAnimatorOfFloat2.addListener(new androidx.appcompat.widget.c(this, 17));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                animatorSet.addListener(new e1(8, this, viewPager2));
                animatorSet.start();
                this.f55229f = animatorSet;
                return true;
            } catch (Exception e2) {
                e = e2;
                w.p("ImReelSneakPeekAnimationEngine", "sneak peek start failed after beginFakeDrag", e);
                e(viewPager2);
                i();
                this.f55229f = null;
                return z;
            }
        } catch (Exception e3) {
            e = e3;
            z = false;
        }
    }

    public final void l() {
        ObjectAnimator objectAnimator = this.f55230g;
        this.f55230g = null;
        if (objectAnimator != null) {
            try {
                objectAnimator.cancel();
            } catch (Exception e2) {
                w.p("ImReelSneakPeekAnimationEngine", "stopIconBounce cancel failed", e2);
            }
        }
        try {
            ImageView imageView = this.f55227d;
            if (imageView != null) {
                imageView.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        } catch (Exception e3) {
            w.p("ImReelSneakPeekAnimationEngine", "stopIconBounce reset translation failed", e3);
        }
    }
}
