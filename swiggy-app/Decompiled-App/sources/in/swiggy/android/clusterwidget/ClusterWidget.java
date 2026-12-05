package in.swiggy.android.clusterwidget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.a1;
import androidx.core.view.b1;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import com.google.android.gms.measurement.internal.w;
import in.swiggy.android.clusterwidget.datamodel.ClusterWidgetState;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.DLSLottieAnimationView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ClusterWidget extends ConstraintLayout {
    public static final /* synthetic */ int C = 0;
    public Function1 A;
    public Function1 B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.databinding.d f31085a;
    public in.swiggy.android.clusterwidget.datamodel.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f31090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f31091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f31092i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f31093j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FrameLayout f31094k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AppCompatImageView f31095l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.clusterwidget.databinding.f f31096m;
    public in.swiggy.android.clusterwidget.databinding.g n;
    public f o;
    public in.swiggy.android.tejas.feature.home.grid.service.a p;
    public final Path q;
    public final Rect r;
    public final RectF s;
    public final float[] t;
    public final Lazy u;
    public float v;
    public float w;
    public float x;
    public float y;
    public Function1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClusterWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, ClusterWidget$binding$1.b);
        aVarO.getClass();
        in.swiggy.android.clusterwidget.databinding.d dVar = (in.swiggy.android.clusterwidget.databinding.d) aVarO;
        this.f31085a = dVar;
        this.f31088e = 80;
        this.f31093j = this.f31091h;
        this.f31094k = dVar.f31137c;
        this.f31095l = dVar.b;
        this.q = new Path();
        this.r = new Rect();
        this.s = new RectF();
        this.t = new float[8];
        this.u = LazyKt.lazy(new in.swiggy.android.accounts.components.ui.header.c(this, 12));
    }

    private final float getCornerRadius() {
        return ((Number) this.u.getF87262a()).floatValue();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        Path path = this.q;
        path.reset();
        Rect rect = this.r;
        if (!canvas.getClipBounds(rect)) {
            rect.setEmpty();
        }
        RectF rectF = this.s;
        rectF.set(rect);
        float f2 = this.v;
        float[] fArr = this.t;
        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.w > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.x > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.y > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fArr[0] = f2;
            fArr[1] = f2;
            float f3 = this.w;
            fArr[2] = f3;
            fArr[3] = f3;
            float f4 = this.y;
            fArr[4] = f4;
            fArr[5] = f4;
            float f5 = this.x;
            fArr[6] = f5;
            fArr[7] = f5;
        } else {
            in.swiggy.android.clusterwidget.datamodel.i iVar = this.b;
            float cornerRadius = (iVar == null || !iVar.b) ? 0.0f : getCornerRadius();
            fArr.getClass();
            Arrays.fill(fArr, 0, 4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            Arrays.fill(fArr, 4, 8, cornerRadius);
        }
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
    }

    public final boolean getCanAnimate() {
        return this.f31093j;
    }

    public final void l(int i2) {
        FrameLayout frameLayout;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout frameLayout2;
        ViewGroup.LayoutParams layoutParams2;
        int i3;
        this.f31086c = i2;
        FrameLayout frameLayout3 = this.f31094k;
        ViewGroup.LayoutParams layoutParams3 = frameLayout3.getLayoutParams();
        if (layoutParams3.height != i2) {
            layoutParams3.height = i2;
            frameLayout3.setLayoutParams(layoutParams3);
        }
        setMaxHeight(i2);
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        ViewGroup.LayoutParams layoutParams5 = null;
        if (layoutParams4 != null) {
            int i4 = layoutParams4.height;
            if (i4 <= 0 || i4 == i2) {
                layoutParams4 = null;
            }
            if (layoutParams4 != null) {
                layoutParams4.height = i2;
                setLayoutParams(layoutParams4);
            }
        }
        if (i2 > 0 && this.f31087d > 0) {
            AppCompatImageView appCompatImageView = this.f31095l;
            ViewGroup.LayoutParams layoutParams6 = appCompatImageView.getLayoutParams();
            if (layoutParams6 != null && (i3 = layoutParams6.height) > 0 && i3 != i2) {
                layoutParams6.height = i2;
                appCompatImageView.setLayoutParams(layoutParams6);
            }
            in.swiggy.android.clusterwidget.databinding.f fVar = this.f31096m;
            if (fVar != null && (frameLayout2 = fVar.x) != null && (layoutParams2 = frameLayout2.getLayoutParams()) != null) {
                int i5 = layoutParams2.height;
                if (i5 <= 0 || i5 == i2) {
                    layoutParams2 = null;
                }
                if (layoutParams2 != null) {
                    layoutParams2.height = i2;
                    frameLayout2.setLayoutParams(layoutParams2);
                }
            }
            in.swiggy.android.clusterwidget.databinding.g gVar = this.n;
            if (gVar != null && (frameLayout = (FrameLayout) gVar.f31141c) != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                int i6 = layoutParams.height;
                if (i6 > 0 && i6 != i2) {
                    layoutParams5 = layoutParams;
                }
                if (layoutParams5 != null) {
                    layoutParams5.height = i2;
                    frameLayout.setLayoutParams(layoutParams5);
                }
            }
        }
        Function1 function1 = this.z;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i2));
        }
    }

    public final void m() {
        FrameLayout frameLayout;
        View view;
        FrameLayout frameLayout2;
        View view2;
        FrameLayout frameLayout3;
        View view3;
        in.swiggy.android.clusterwidget.datamodel.i iVar = this.b;
        Integer num = null;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = iVar != null ? iVar.f31158a : null;
        boolean z = hVar instanceof in.swiggy.android.clusterwidget.datamodel.a;
        ImageView imageView = this.f31095l;
        int i2 = 0;
        if (z) {
            in.swiggy.android.dls.imageloading.e eVar = ((in.swiggy.android.clusterwidget.datamodel.a) hVar).f31143a;
            if (this.f31086c > 0) {
                imageView.setLayoutParams(new androidx.constraintlayout.widget.e(this.f31087d, this.f31086c));
            }
            w wVar = new w(29);
            in.swiggy.android.clusterwidget.datamodel.i iVar2 = this.b;
            eVar.f45174c.a(eVar.b.b((iVar2 != null ? iVar2.f31160d : 0) > 0 ? this.f31086c : 0, this.f31087d, eVar.f45173a), imageView, wVar);
            p();
            imageView.setVisibility(0);
            in.swiggy.android.clusterwidget.databinding.f fVar = this.f31096m;
            if (fVar != null && (view3 = fVar.f10142e) != null) {
                view3.setVisibility(8);
            }
            in.swiggy.android.clusterwidget.databinding.g gVar = this.n;
            if (gVar == null || (frameLayout3 = (FrameLayout) gVar.b) == null) {
                return;
            }
            frameLayout3.setVisibility(8);
            return;
        }
        if (hVar instanceof in.swiggy.android.clusterwidget.datamodel.e) {
            in.swiggy.android.clusterwidget.datamodel.e eVar2 = (in.swiggy.android.clusterwidget.datamodel.e) hVar;
            if (this.f31086c > 0) {
                imageView.setLayoutParams(new androidx.constraintlayout.widget.e(this.f31087d, this.f31086c));
            }
            String str = eVar2.f31151a;
            Context context = getContext();
            context.getClass();
            in.swiggy.android.clusterwidget.datamodel.i iVar3 = this.b;
            if (iVar3 != null && iVar3.o == BusinessLine.Dineout) {
                num = iVar3.p;
            }
            imageView.setBackgroundColor(in.swiggy.android.dlsutils.a.d(context, str, 0, num));
            imageView.setVisibility(0);
            in.swiggy.android.clusterwidget.databinding.f fVar2 = this.f31096m;
            if (fVar2 != null && (view2 = fVar2.f10142e) != null) {
                view2.setVisibility(8);
            }
            in.swiggy.android.clusterwidget.databinding.g gVar2 = this.n;
            if (gVar2 == null || (frameLayout2 = (FrameLayout) gVar2.b) == null) {
                return;
            }
            frameLayout2.setVisibility(8);
            return;
        }
        int i3 = 1;
        if (!(hVar instanceof in.swiggy.android.clusterwidget.datamodel.b)) {
            boolean z2 = hVar instanceof in.swiggy.android.clusterwidget.datamodel.c;
            in.swiggy.android.clusterwidget.databinding.d dVar = this.f31085a;
            if (z2) {
                in.swiggy.android.clusterwidget.datamodel.c cVar = (in.swiggy.android.clusterwidget.datamodel.c) hVar;
                if (this.f31096m != null) {
                    q(cVar);
                    return;
                } else {
                    dVar.f31138d.setOnInflateListener(new e(i3, this, cVar));
                    dVar.f31138d.setVisibility(0);
                    return;
                }
            }
            if (!(hVar instanceof in.swiggy.android.clusterwidget.datamodel.d)) {
                in.swiggy.android.commons.utils.w.l(ClusterWidget.class.getName(), new Throwable("Invalid BackgroundConfig: " + hVar));
                return;
            }
            in.swiggy.android.clusterwidget.datamodel.d dVar2 = (in.swiggy.android.clusterwidget.datamodel.d) hVar;
            if (this.n != null) {
                r(dVar2);
                return;
            } else {
                dVar.f31139e.setOnInflateListener(new e(i2, this, dVar2));
                dVar.f31139e.setVisibility(0);
                return;
            }
        }
        in.swiggy.android.clusterwidget.datamodel.b bVar = (in.swiggy.android.clusterwidget.datamodel.b) hVar;
        if (this.f31086c > 0) {
            imageView.setLayoutParams(new androidx.constraintlayout.widget.e(this.f31087d, this.f31086c));
        }
        GradientDrawable.Orientation orientation = bVar.f31146d;
        String str2 = bVar.f31145c;
        Context context2 = getContext();
        context2.getClass();
        in.swiggy.android.clusterwidget.datamodel.i iVar4 = this.b;
        if (iVar4 != null && iVar4.o == BusinessLine.Dineout) {
            num = iVar4.p;
        }
        String str3 = bVar.b;
        boolean zT = StringsKt.T(str2);
        String str4 = bVar.f31144a;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, zT ? new int[]{in.swiggy.android.dlsutils.a.d(context2, str4, 0, num), in.swiggy.android.dlsutils.a.d(context2, str3, 0, num)} : new int[]{in.swiggy.android.dlsutils.a.d(context2, str4, 0, num), in.swiggy.android.dlsutils.a.d(context2, str3, 0, num), in.swiggy.android.dlsutils.a.d(context2, str2, 0, num)});
        gradientDrawable.setGradientType(0);
        imageView.setBackground(gradientDrawable);
        imageView.setVisibility(0);
        in.swiggy.android.clusterwidget.databinding.f fVar3 = this.f31096m;
        if (fVar3 != null && (view = fVar3.f10142e) != null) {
            view.setVisibility(8);
        }
        in.swiggy.android.clusterwidget.databinding.g gVar3 = this.n;
        if (gVar3 == null || (frameLayout = (FrameLayout) gVar3.b) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public final void n() {
        in.swiggy.android.clusterwidget.datamodel.j jVar;
        in.swiggy.android.clusterwidget.datamodel.i iVar = this.b;
        if (iVar == null || (jVar = iVar.f31161e) == null) {
            return;
        }
        FrameLayout frameLayout = this.f31094k;
        frameLayout.removeAllViews();
        in.swiggy.android.clusterwidget.datamodel.i iVar2 = this.b;
        LinearLayout linearLayoutP = in.swiggy.android.widget.list.label.di.a.p(this.f31094k, jVar, this.f31088e, iVar2 != null ? iVar2.o : BusinessLine.Food, iVar2 != null ? iVar2.t : true, this, iVar2 != null ? iVar2.p : null, iVar2 != null ? iVar2.q : null);
        if (linearLayoutP == null) {
            return;
        }
        frameLayout.setPadding(0, this.f31090g, 0, 0);
        frameLayout.setVisibility(8);
        frameLayout.removeAllViews();
        linearLayoutP.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout.setVisibility(4);
        frameLayout.addView(linearLayoutP);
        frameLayout.post(new com.appsflyer.internal.i(this, 29));
    }

    public final void o() {
        in.swiggy.android.rive.q qVar;
        in.swiggy.android.rive.j jVar;
        g1 g1Var;
        in.swiggy.android.rive.n nVar;
        in.swiggy.android.clusterwidget.databinding.g gVar = this.n;
        RiveAnimationView riveAnimationView = gVar != null ? (RiveAnimationView) gVar.f31142d : null;
        f fVar = this.o;
        if (fVar != null && (nVar = fVar.f31176d) != null) {
            nVar.c();
        }
        if (fVar != null && (g1Var = fVar.f31174a) != null) {
            g1Var.e(null);
        }
        in.swiggy.android.rive.j jVar2 = fVar != null ? fVar.b : null;
        if (jVar2 != null && riveAnimationView != null) {
            riveAnimationView.removeEventListener(jVar2.f62925e);
        }
        if (fVar != null && (jVar = fVar.b) != null) {
            jVar.b();
        }
        if (fVar != null && (qVar = fVar.f31175c) != null) {
            qVar.release();
        }
        if (riveAnimationView != null) {
            riveAnimationView.setOnClickListener(null);
        }
        if (riveAnimationView != null) {
            in.swiggy.android.rive.o.g(riveAnimationView);
        }
        this.o = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        RiveFileController controller;
        DLSLottieAnimationView dLSLottieAnimationView;
        super.onAttachedToWindow();
        in.swiggy.android.clusterwidget.databinding.f fVar = this.f31096m;
        if (fVar != null && (dLSLottieAnimationView = fVar.w) != null) {
            dLSLottieAnimationView.m();
        }
        if (this.o == null) {
            in.swiggy.android.clusterwidget.datamodel.i iVar = this.b;
            if ((iVar != null ? iVar.f31158a : null) instanceof in.swiggy.android.clusterwidget.datamodel.d) {
                in.swiggy.android.widget.rxcards.viewmodels.rig.h hVar = iVar != null ? iVar.f31158a : null;
                hVar.getClass();
                r((in.swiggy.android.clusterwidget.datamodel.d) hVar);
                return;
            }
        }
        in.swiggy.android.clusterwidget.databinding.g gVar = this.n;
        if (gVar == null || (controller = ((RiveAnimationView) gVar.f31142d).getController()) == null) {
            return;
        }
        RiveFileController.play$default(controller, null, null, false, 7, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        RiveFileController controller;
        DLSLottieAnimationView dLSLottieAnimationView;
        super.onDetachedFromWindow();
        in.swiggy.android.clusterwidget.databinding.f fVar = this.f31096m;
        if (fVar != null && (dLSLottieAnimationView = fVar.w) != null) {
            dLSLottieAnimationView.i();
        }
        in.swiggy.android.clusterwidget.databinding.g gVar = this.n;
        if (gVar != null && (controller = ((RiveAnimationView) gVar.f31142d).getController()) != null) {
            controller.pause();
        }
        o();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        Function1 function1;
        super.onSizeChanged(i2, i3, i4, i5);
        if (i3 > 0) {
            if ((i3 != i5 || i5 == 0) && (function1 = this.B) != null) {
                function1.invoke(Integer.valueOf(i3));
            }
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.f31089f = i2 == 0;
        if (this.f31092i && i2 == 0) {
            n();
            this.f31092i = false;
        }
    }

    public final void p() {
        String str;
        in.swiggy.android.clusterwidget.datamodel.i iVar = this.b;
        if (iVar == null || (str = iVar.f31168l) == null) {
            return;
        }
        Context context = getContext();
        context.getClass();
        in.swiggy.android.clusterwidget.datamodel.i iVar2 = this.b;
        int iD = in.swiggy.android.dlsutils.a.d(context, str, 0, (iVar2 != null && iVar2.o == BusinessLine.Dineout) ? iVar2.p : null);
        AppCompatImageView appCompatImageView = this.f31095l;
        appCompatImageView.setBackgroundColor(iD);
        appCompatImageView.setVisibility(0);
    }

    public final void q(in.swiggy.android.clusterwidget.datamodel.c cVar) {
        String name;
        String str = cVar.f31147a;
        in.swiggy.android.clusterwidget.databinding.f fVar = this.f31096m;
        if (fVar == null) {
            return;
        }
        DLSLottieAnimationView dLSLottieAnimationView = fVar.w;
        if (this.f31086c > 0) {
            fVar.x.setLayoutParams(new androidx.constraintlayout.widget.e(this.f31087d, this.f31086c));
        }
        try {
            Context context = dLSLottieAnimationView.getContext();
            context.getClass();
            dLSLottieAnimationView.setFontAssetDelegate(new in.swiggy.android.dls.utils.a(context));
            com.airbnb.lottie.n.k(dLSLottieAnimationView.getContext(), str).b(new com.swiggy.android.dw.renderer.view.ui.view.e(2, fVar, this));
        } catch (Exception e2) {
            dLSLottieAnimationView.clearAnimation();
            if (ClusterWidget.class.isAnonymousClass()) {
                name = ClusterWidget.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = "ClusterWidget";
            }
            in.swiggy.android.commons.utils.w.l(name, new Throwable(defpackage.w.n("Faulty asset configured: ", str, ", msg: ", e2.getMessage())));
        }
        this.f31095l.setVisibility(8);
        dLSLottieAnimationView.setVisibility(0);
        p();
    }

    public final void r(in.swiggy.android.clusterwidget.datamodel.d dVar) {
        Boolean boolQ0;
        in.swiggy.android.rive.q qVar;
        in.swiggy.android.rive.j jVar;
        g1 g1Var;
        in.swiggy.android.rive.n nVar;
        View view;
        in.swiggy.android.clusterwidget.databinding.g gVar = this.n;
        if (gVar == null) {
            return;
        }
        RiveAnimationView riveAnimationView = (RiveAnimationView) gVar.f31142d;
        if (this.f31086c > 0) {
            ((FrameLayout) gVar.f31141c).setLayoutParams(new androidx.constraintlayout.widget.e(this.f31087d, this.f31086c));
        }
        this.f31095l.setVisibility(8);
        in.swiggy.android.clusterwidget.databinding.f fVar = this.f31096m;
        if (fVar != null && (view = fVar.f10142e) != null) {
            view.setVisibility(8);
        }
        boolean z = false;
        riveAnimationView.setVisibility(0);
        p();
        in.swiggy.android.tejas.feature.home.grid.service.a aVar = this.p;
        if (aVar == null) {
            return;
        }
        d0 d0VarE = in.swiggy.android.widget.griddishfirst.view.di.a.E(this);
        in.swiggy.android.clusterwidget.datamodel.i iVar = this.b;
        in.swiggy.android.rive.g gVar2 = iVar != null ? iVar.r : null;
        boolean z2 = iVar != null && iVar.s;
        f fVar2 = this.o;
        Function1 function1 = iVar != null ? iVar.u : null;
        Function1 function2 = iVar != null ? iVar.v : null;
        d dVar2 = new d(this, 0);
        if (fVar2 != null && (nVar = fVar2.f31176d) != null) {
            nVar.c();
        }
        if (fVar2 != null && (g1Var = fVar2.f31174a) != null) {
            g1Var.e(null);
        }
        in.swiggy.android.rive.j jVar2 = fVar2 != null ? fVar2.b : null;
        if (jVar2 != null) {
            riveAnimationView.removeEventListener(jVar2.f62925e);
        }
        if (fVar2 != null && (jVar = fVar2.b) != null) {
            jVar.b();
        }
        if (fVar2 != null && (qVar = fVar2.f31175c) != null) {
            qVar.release();
        }
        riveAnimationView.setOnClickListener(null);
        in.swiggy.android.rive.o.g(riveAnimationView);
        in.swiggy.android.rive.k kVarC = in.swiggy.android.rive.o.c(dVar.f31148a);
        String str = kVarC.f62929e;
        boolean zBooleanValue = (str == null || (boolQ0 = StringsKt.q0(str)) == null) ? false : boolQ0.booleanValue();
        if (zBooleanValue && z2) {
            z = true;
        }
        in.swiggy.android.rive.j jVar3 = gVar2 != null ? new in.swiggy.android.rive.j(z, dVar.f31150d, gVar2) : null;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        in.swiggy.android.rive.j jVar4 = jVar3;
        u1 u1VarW = kotlinx.coroutines.n.w(d0VarE, null, null, new ClusterWidgetRiveBackgroundHelper$render$1(aVar, kVarC, jVar4, riveAnimationView, dVar2, function2, dVar, d0VarE, zBooleanValue, z, z2, ref$ObjectRef, function1, null), 3);
        ref$ObjectRef.f87429a = u1VarW;
        dVar2.invoke(new f(u1VarW, jVar4, null, null));
    }

    public final void s() {
        in.swiggy.android.clusterwidget.datamodel.j jVar;
        List list;
        FrameLayout frameLayout = this.f31094k;
        frameLayout.setAlpha(1.0f);
        Iterator it = new a1(frameLayout).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(1.0f);
        }
        in.swiggy.android.clusterwidget.datamodel.i iVar = this.b;
        frameLayout.setVisibility((iVar == null || (jVar = iVar.f31161e) == null || (list = jVar.f31170a) == null) ? false : list.isEmpty() ^ true ? 0 : 8);
    }

    public final void setCanAnimate(boolean z) {
        this.f31093j = z;
    }

    public final void setDataModel(in.swiggy.android.clusterwidget.datamodel.i iVar) {
        FrameLayout frameLayout;
        View view;
        in.swiggy.android.clusterwidget.datamodel.j jVar;
        in.swiggy.android.clusterwidget.datamodel.i iVar2;
        in.swiggy.android.clusterwidget.datamodel.j jVar2;
        List list;
        if (iVar == null) {
            return;
        }
        ClusterWidgetState clusterWidgetState = iVar.f31164h;
        in.swiggy.android.clusterwidget.datamodel.i iVar3 = this.b;
        FrameLayout frameLayout2 = this.f31094k;
        if (iVar3 != null) {
            String str = iVar3.f31162f;
            if (Intrinsics.e(str, iVar.f31162f) && (((iVar2 = this.b) == null || (jVar2 = iVar2.f31161e) == null || (list = jVar2.f31170a) == null || list.isEmpty() || frameLayout2.getChildCount() > 0) && clusterWidgetState != ClusterWidgetState.LOADING && str != null)) {
                return;
            }
        }
        this.b = iVar;
        int i2 = iVar.f31160d;
        int i3 = iVar.f31163g;
        this.f31086c = i2;
        this.f31087d = iVar.f31159c;
        in.swiggy.android.clusterwidget.datamodel.j jVar3 = iVar.f31161e;
        this.f31088e = jVar3 != null ? jVar3.b : 80;
        this.f31090g = i3;
        boolean z = iVar.f31166j;
        this.f31091h = z;
        this.f31093j = z;
        if (i2 <= 0) {
            if (clusterWidgetState == ClusterWidgetState.LOADING) {
                AppCompatImageView appCompatImageView = this.f31095l;
                ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                if (layoutParams.height != i3) {
                    layoutParams.height = i3;
                    appCompatImageView.setLayoutParams(layoutParams);
                }
                frameLayout2.removeAllViews();
                frameLayout2.setVisibility(8);
                appCompatImageView.setBackgroundDrawable(null);
                appCompatImageView.setVisibility(8);
                in.swiggy.android.clusterwidget.databinding.f fVar = this.f31096m;
                if (fVar != null && (view = fVar.f10142e) != null) {
                    view.setVisibility(8);
                }
                in.swiggy.android.clusterwidget.databinding.g gVar = this.n;
                if (gVar != null && (frameLayout = (FrameLayout) gVar.b) != null) {
                    frameLayout.setVisibility(8);
                }
                this.f31085a.f31137c.setVisibility(8);
                return;
            }
            if (clusterWidgetState == ClusterWidgetState.LOADED && z) {
                n();
                return;
            }
            if (jVar3 == null) {
                return;
            }
            frameLayout2.removeAllViews();
            in.swiggy.android.clusterwidget.datamodel.i iVar4 = this.b;
            LinearLayout linearLayoutP = in.swiggy.android.widget.list.label.di.a.p(this.f31094k, jVar3, this.f31088e, iVar4 != null ? iVar4.o : BusinessLine.Food, iVar4 != null ? iVar4.t : true, this, iVar4 != null ? iVar4.p : null, iVar4 != null ? iVar4.q : null);
            if (linearLayoutP == null) {
                return;
            }
            frameLayout2.setPadding(0, this.f31090g, 0, 0);
            frameLayout2.setVisibility(0);
            frameLayout2.addView(linearLayoutP);
            m();
            Function1 function1 = this.A;
            if (function1 != null) {
                if (!isLaidOut() || isLayoutRequested()) {
                    addOnLayoutChangeListener(new com.google.android.material.tabs.j(2, function1, this));
                    return;
                } else {
                    function1.invoke(Integer.valueOf(getHeight()));
                    return;
                }
            }
            return;
        }
        m();
        frameLayout2.removeAllViews();
        frameLayout2.setVisibility(8);
        in.swiggy.android.clusterwidget.datamodel.i iVar5 = this.b;
        if (iVar5 == null || (jVar = iVar5.f31161e) == null) {
            return;
        }
        LinearLayout linearLayoutP2 = in.swiggy.android.widget.list.label.di.a.p(this.f31094k, jVar, this.f31088e, iVar5.o, iVar5.t, this, iVar5.p, iVar5.q);
        if (linearLayoutP2 == null) {
            return;
        }
        frameLayout2.setLayoutParams(new androidx.constraintlayout.widget.e(this.f31087d, this.f31086c));
        frameLayout2.addView(linearLayoutP2);
        frameLayout2.setVisibility(0);
        if (this.f31091h) {
            return;
        }
        frameLayout2.setAlpha(1.0f);
        Iterator it = new a1(frameLayout2).iterator();
        while (true) {
            b1 b1Var = (b1) it;
            if (!b1Var.hasNext()) {
                return;
            } else {
                ((View) b1Var.next()).setAlpha(1.0f);
            }
        }
    }

    public final void setHeightListener(@NotNull Function1<? super Integer, Unit> function1) {
        function1.getClass();
        this.z = function1;
    }

    public final void setMeasuredHeightListener(Function1<? super Integer, Unit> function1) {
        this.B = function1;
        if (function1 == null || getHeight() <= 0) {
            return;
        }
        function1.invoke(Integer.valueOf(getHeight()));
    }

    public final void setPathwaysCallback(@NotNull Function1<? super Integer, Unit> function1) {
        function1.getClass();
        this.A = function1;
    }

    public final void setRiveCacheService(in.swiggy.android.tejas.feature.home.grid.service.a aVar) {
        this.p = aVar;
    }

    public final void setToggleViews(Boolean bool) {
        in.swiggy.android.clusterwidget.datamodel.j jVar;
        if (bool != null) {
            FrameLayout frameLayout = this.f31094k;
            if (frameLayout.getChildCount() == 1) {
                in.swiggy.android.clusterwidget.datamodel.i iVar = this.b;
                if (iVar == null || (jVar = iVar.f31169m) == null) {
                    return;
                }
                LinearLayout linearLayoutP = in.swiggy.android.widget.list.label.di.a.p(this.f31094k, jVar, this.f31088e, iVar.o, iVar.t, this, iVar.p, iVar.q);
                if (linearLayoutP == null) {
                    return;
                } else {
                    frameLayout.addView(linearLayoutP);
                }
            }
            if (bool.equals(Boolean.TRUE)) {
                if (frameLayout.getChildCount() > 1) {
                    com.bumptech.glide.d.K(1, frameLayout).setVisibility(0);
                    com.bumptech.glide.d.K(0, frameLayout).setVisibility(8);
                    return;
                }
                return;
            }
            if (frameLayout.getChildCount() > 1) {
                com.bumptech.glide.d.K(0, frameLayout).setVisibility(0);
                com.bumptech.glide.d.K(1, frameLayout).setVisibility(8);
            }
        }
    }
}
