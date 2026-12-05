package in.swiggy.android.blpathways.tutorial;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Path;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.camera.camera2.internal.m;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.blpathways.view.AdaptiveBlPathwaysTabRow;
import in.swiggy.android.blpathways.view.BlPathwaysFadeContainer;
import in.swiggy.android.blpathways.view.BlPathwaysIndicatorView;
import in.swiggy.android.blpathways.view.r;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends FrameLayout {
    public static final /* synthetic */ int p = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f30629a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.blpathways.viewmodel.f f30630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f30631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.blpathways.databinding.a f30632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Animator f30633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.feature.collection.compose.b f30635h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f30636i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f30637j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f30638k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f30639l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f30640m;
    public int n;
    public float o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context) {
        super(context, null);
        context.getClass();
        this.f30629a = LazyKt.lazy(new com.moengage.pushbase.internal.action.b(context, this, false, 28));
        this.f30636i = new int[]{1, 0};
        this.f30637j = 60.0f;
        this.o = 1.0f;
    }

    public static void a(int i2, g gVar) {
        BlPathwaysIndicatorView blPathwaysIndicatorView;
        Animator animator = gVar.f30633f;
        if (animator != null) {
            animator.cancel();
        }
        gVar.f30634g = true;
        if (gVar.b == null) {
            return;
        }
        if (!gVar.isLaidOut() || gVar.isLayoutRequested()) {
            gVar.addOnLayoutChangeListener(new f(i2, gVar));
            return;
        }
        i(i2, gVar);
        ConstraintLayout constraintLayout = gVar.getBinding().b;
        constraintLayout.getClass();
        if (!constraintLayout.isLaidOut() || constraintLayout.isLayoutRequested()) {
            constraintLayout.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(gVar, 3));
            return;
        }
        in.swiggy.android.blpathways.databinding.a aVar = gVar.f30632e;
        if (aVar != null && (blPathwaysIndicatorView = aVar.x) != null) {
            in.swiggy.android.utils.toolargetool.d.A(blPathwaysIndicatorView).c();
        }
        d(gVar);
    }

    public static void b(g gVar) {
        gVar.f30634g = false;
        Animator animator = gVar.f30633f;
        if (animator != null) {
            animator.cancel();
        }
        gVar.getBinding().f30560h.f();
        gVar.getBinding().f30560h.k();
        float f2 = -(gVar.getBinding().f30557e.getHeight() > 0 ? gVar.getBinding().f30557e.getHeight() : gVar.l(60.0f));
        DlsTextView dlsTextView = gVar.getBinding().f30557e;
        float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2};
        Property property = FrameLayout.TRANSLATION_Y;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) property, fArr);
        objectAnimatorOfFloat.setDuration(gVar.m(250L));
        DlsTextView dlsTextView2 = gVar.getBinding().f30557e;
        float[] fArr2 = {1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO};
        Property property2 = FrameLayout.ALPHA;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dlsTextView2, (Property<DlsTextView, Float>) property2, fArr2);
        objectAnimatorOfFloat2.setDuration(gVar.m(250L));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(gVar.getBinding().f30558f, (Property<AppCompatImageView, Float>) property2, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat3.setDuration(gVar.m(250L));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(gVar.getBinding().f30558f, (Property<AppCompatImageView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2);
        objectAnimatorOfFloat4.setDuration(gVar.m(250L));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.addListener(new b(2, gVar));
        animatorSet.start();
    }

    public static Unit c(g gVar) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(gVar.getBinding().f30560h, (Property<DLSLottieAnimationView, Float>) FrameLayout.ALPHA, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat.setDuration(gVar.m(300L));
        objectAnimatorOfFloat.addListener(new b(1, gVar));
        gVar.f30633f = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
        return Unit.f87273a;
    }

    public static final void d(g gVar) {
        if (gVar.f30634g) {
            View view = gVar.getBinding().f30556d;
            float[] fArr = {in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f};
            Property property = FrameLayout.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
            objectAnimatorOfFloat.setDuration(gVar.m(550L));
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(gVar.getBinding().f30559g, (Property<FrameLayout, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            objectAnimatorOfFloat2.setDuration(gVar.m(550L));
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(gVar.getBinding().f30559g, (Property<FrameLayout, Float>) FrameLayout.TRANSLATION_X, gVar.getWidth() * 0.8f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat3.setDuration(gVar.m(550L));
            objectAnimatorOfFloat3.setInterpolator(new OvershootInterpolator(1.2f));
            DlsTextView dlsTextView = gVar.getBinding().f30557e;
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) FrameLayout.TRANSLATION_Y, -(dlsTextView.getHeight() > 0 ? dlsTextView.getHeight() : gVar.l(60.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat4.setDuration(gVar.m(550L));
            objectAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator());
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            objectAnimatorOfFloat5.setDuration(gVar.m(550L));
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(gVar.getBinding().f30558f, (Property<AppCompatImageView, Float>) property, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            objectAnimatorOfFloat6.setDuration(gVar.m(550L));
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(gVar.getBinding().f30558f, (Property<AppCompatImageView, Float>) FrameLayout.ROTATION, -30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat7.setDuration(gVar.m(550L));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setStartDelay(500L);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6, objectAnimatorOfFloat7);
            animatorSet.addListener(new b(0, gVar));
            gVar.f30633f = animatorSet;
            animatorSet.start();
        }
    }

    public static final void e(g gVar) {
        gVar.getBinding().f30560h.setX(gVar.getWidth());
        gVar.getBinding().f30560h.setY(gVar.getBinding().b.getHeight() * 0.5f);
        gVar.getBinding().f30560h.setAlpha(1.0f);
        gVar.j(0, new in.swiggy.android.accounts.components.ui.header.c(gVar, 7));
    }

    public static final void f(g gVar) {
        DlsTextView dlsTextView = gVar.getBinding().f30555c;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) FrameLayout.TRANSLATION_Y, -(dlsTextView.getHeight() > 0 ? dlsTextView.getHeight() : gVar.l(48.0f)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat.setDuration(gVar.m(300L));
        objectAnimatorOfFloat.setInterpolator(new OvershootInterpolator(1.5f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(dlsTextView, (Property<DlsTextView, Float>) FrameLayout.ALPHA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat2.setDuration(gVar.m(300L));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        gVar.f30633f = animatorSet;
        animatorSet.start();
    }

    public static final void g(g gVar) {
        List listJ = a0.j(gVar.getBinding().f30556d, gVar.getBinding().f30559g, gVar.getBinding().f30557e, gVar.getBinding().f30558f, gVar.getBinding().f30560h, gVar.getBinding().f30555c);
        ArrayList<View> arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (((View) obj).getAlpha() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                arrayList.add(obj);
            }
        }
        View view = gVar.b;
        if (view != null) {
            view.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        View view2 = gVar.b;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        if (arrayList.isEmpty()) {
            gVar.k();
            return;
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (View view3 : arrayList) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) FrameLayout.ALPHA, view3.getAlpha(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat.setDuration(gVar.m(250L));
            arrayList2.add(objectAnimatorOfFloat);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList2);
        animatorSet.addListener(new b(3, gVar));
        animatorSet.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final in.swiggy.android.blpathways.databinding.f getBinding() {
        return (in.swiggy.android.blpathways.databinding.f) this.f30629a.getF87262a();
    }

    public static final void i(int i2, g gVar) {
        q qVar = new q();
        qVar.g(gVar.getBinding().b);
        qVar.w(in.swiggy.android.blpathways.j.tutorial_pathways_container, 3, i2);
        qVar.w(in.swiggy.android.blpathways.j.tutorial_label, 6, gVar.f30638k);
        qVar.w(in.swiggy.android.blpathways.j.tutorial_label, 4, gVar.f30640m);
        qVar.w(in.swiggy.android.blpathways.j.tutorial_marker, 4, gVar.f30639l);
        qVar.w(in.swiggy.android.blpathways.j.tutorial_cta_label, 3, gVar.n);
        qVar.b(gVar.getBinding().b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    public final float getAnimationSpeedMultiplier() {
        return this.o;
    }

    public final void j(int i2, in.swiggy.android.accounts.components.ui.header.c cVar) {
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow;
        BlPathwaysIndicatorView blPathwaysIndicatorView;
        in.swiggy.android.blpathways.view.q qVar;
        if (this.f30634g) {
            int[] iArr = this.f30636i;
            if (i2 >= iArr.length) {
                cVar.invoke();
                return;
            }
            int i3 = iArr[i2];
            in.swiggy.android.blpathways.databinding.a aVar = this.f30632e;
            Pair pair = null;
            if (aVar != null && (adaptiveBlPathwaysTabRow = aVar.y) != null && (blPathwaysIndicatorView = aVar.x) != null) {
                r rVar = adaptiveBlPathwaysTabRow.f30655g;
                View view = (rVar == null || (qVar = (in.swiggy.android.blpathways.view.q) CollectionsKt.W(i3, rVar.f30732e)) == null) ? null : qVar.f30728c;
                if (view != null) {
                    int[] iArr2 = new int[2];
                    int[] iArr3 = new int[2];
                    int[] iArr4 = new int[2];
                    view.getLocationInWindow(iArr2);
                    blPathwaysIndicatorView.getLocationInWindow(iArr3);
                    getLocationInWindow(iArr4);
                    float f2 = iArr2[0] - iArr4[0];
                    float width = view.getWidth() - getResources().getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.dimen_32dp);
                    if (width < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        width = 0.0f;
                    }
                    pair = new Pair(Float.valueOf((width / 2.0f) + f2), Float.valueOf((blPathwaysIndicatorView.getHeight() / 2.0f) + (iArr3[1] - iArr4[1])));
                }
            }
            if (pair == null) {
                j(i2 + 1, cVar);
                return;
            }
            float fFloatValue = ((Number) pair.f87263a).floatValue();
            float fFloatValue2 = ((Number) pair.b).floatValue();
            float x = getBinding().f30560h.getX();
            float y = getBinding().f30560h.getY();
            Path path = new Path();
            path.moveTo(x, y);
            path.quadTo((x + fFloatValue) / 2.0f, l(this.f30637j) + Math.max(y, fFloatValue2), fFloatValue, fFloatValue2 - (getBinding().f30559g.getHeight() * 0.3f));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getBinding().f30560h, (Property<DLSLottieAnimationView, Float>) FrameLayout.X, (Property<DLSLottieAnimationView, Float>) FrameLayout.Y, path);
            objectAnimatorOfFloat.setDuration(m(650L));
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.addListener(new d(this, i2, cVar));
            this.f30633f = objectAnimatorOfFloat;
            objectAnimatorOfFloat.start();
        }
    }

    public final void k() {
        in.swiggy.android.blpathways.viewmodel.f fVar = this.f30630c;
        if (fVar == null) {
            return;
        }
        e eVar = this.f30631d;
        if (eVar != null) {
            fVar.w.y3(eVar);
        }
        in.swiggy.android.blpathways.databinding.a aVar = this.f30632e;
        View view = aVar != null ? aVar.f10142e : null;
        BlPathwaysFadeContainer blPathwaysFadeContainer = view instanceof BlPathwaysFadeContainer ? (BlPathwaysFadeContainer) view : null;
        if (blPathwaysFadeContainer != null) {
            blPathwaysFadeContainer.f30668f = false;
        }
        this.f30631d = null;
        this.f30632e = null;
        this.f30630c = null;
        this.f30633f = null;
        this.f30634g = false;
        in.swiggy.android.feature.collection.compose.b bVar = this.f30635h;
        if (bVar != null) {
            bVar.invoke();
        }
        this.f30635h = null;
        setVisibility(8);
        this.b = null;
    }

    public final float l(float f2) {
        return TypedValue.applyDimension(1, f2, getResources().getDisplayMetrics());
    }

    public final long m(long j2) {
        return (long) (j2 * this.o);
    }

    public final void n(in.swiggy.android.blpathways.viewmodel.h hVar, View view, a aVar, int i2, in.swiggy.android.feature.collection.compose.b bVar) {
        r rVar;
        hVar.getClass();
        ObservableBoolean observableBoolean = hVar.w;
        view.getClass();
        this.f30630c = hVar;
        this.b = view;
        this.f30635h = bVar;
        h hVar2 = aVar.b;
        j jVar = aVar.f30616d;
        i iVar = aVar.f30614a;
        ObservableArrayList observableArrayList = hVar.v;
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.blpathways.viewmodel.c) {
                arrayList.add(obj);
            }
        }
        int i3 = 1;
        this.f30636i = arrayList.size() == 2 ? new int[]{1, 0} : new int[]{1, 2, 0};
        this.f30637j = 60.0f;
        this.o = 1.0f;
        this.f30638k = (int) l(iVar.f30646d);
        this.f30640m = (int) l(iVar.f30647e);
        this.f30639l = (int) l(16.0f);
        this.n = (int) l(hVar2.f30643d);
        View view2 = this.b;
        if (view2 != null) {
            view2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        getBinding().f30556d.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        FrameLayout frameLayout = getBinding().f30559g;
        frameLayout.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        frameLayout.setTranslationX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        DlsTextView dlsTextView = getBinding().f30557e;
        dlsTextView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        dlsTextView.setText(iVar.f30644a);
        dlsTextView.setTextStyleV2(iVar.b);
        dlsTextView.setTextColor(iVar.f30645c);
        AppCompatImageView appCompatImageView = getBinding().f30558f;
        appCompatImageView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        appCompatImageView.setBackgroundResource(jVar.f30648a);
        DLSLottieAnimationView dLSLottieAnimationView = getBinding().f30560h;
        dLSLottieAnimationView.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        dLSLottieAnimationView.setAnimationFromUrl(aVar.f30615c.f30649a);
        DlsTextView dlsTextView2 = getBinding().f30555c;
        dlsTextView2.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        dlsTextView2.setText(hVar2.f30641a);
        dlsTextView2.setTextStyleV2(hVar2.b);
        dlsTextView2.setTextColor(hVar2.f30642c);
        dlsTextView2.setOnClickListener(new com.google.android.exoplayer2.ui.b0(this, 5));
        dlsTextView2.setOnTouchListener(new in.swiggy.android.a(2));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        FrameLayout frameLayout2 = getBinding().f30559g;
        int i4 = in.swiggy.android.blpathways.databinding.a.B;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        in.swiggy.android.blpathways.databinding.a aVar2 = (in.swiggy.android.blpathways.databinding.a) z.s(layoutInflaterFrom, in.swiggy.android.blpathways.k.layout_bl_pathways, frameLayout2, true, null);
        aVar2.getClass();
        this.f30632e = aVar2;
        aVar2.Z(hVar);
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow = aVar2.y;
        View view3 = aVar2.f10142e;
        aVar2.j();
        View view4 = aVar2.w;
        view4.setAlpha(0.5f);
        BlPathwaysIndicatorView blPathwaysIndicatorView = aVar2.x;
        blPathwaysIndicatorView.getClass();
        in.swiggy.android.utils.toolargetool.d.A(blPathwaysIndicatorView).f30723i = 150L;
        View view5 = this.b;
        AdaptiveBlPathwaysTabRow adaptiveBlPathwaysTabRow2 = view5 != null ? (AdaptiveBlPathwaysTabRow) view5.findViewById(in.swiggy.android.blpathways.j.row_pathways) : null;
        if (adaptiveBlPathwaysTabRow2 != null && (rVar = adaptiveBlPathwaysTabRow2.f30655g) != null && rVar.u() > 0) {
            BlPathwaysFadeContainer blPathwaysFadeContainer = view3 instanceof BlPathwaysFadeContainer ? (BlPathwaysFadeContainer) view3 : null;
            if (blPathwaysFadeContainer != null) {
                blPathwaysFadeContainer.f30668f = true;
            }
            adaptiveBlPathwaysTabRow.getClass();
            if (!adaptiveBlPathwaysTabRow.isLaidOut() || adaptiveBlPathwaysTabRow.isLayoutRequested()) {
                adaptiveBlPathwaysTabRow.addOnLayoutChangeListener(new com.google.android.material.tabs.j(i3, aVar2, this));
            } else {
                ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(0);
                    marginLayoutParams.setMarginStart((int) l(18.0f));
                    view4.setLayoutParams(marginLayoutParams);
                    view4.requestLayout();
                }
            }
        }
        view3.setOnTouchListener(new in.swiggy.android.a(1));
        adaptiveBlPathwaysTabRow.f30661m = true;
        r rVar2 = adaptiveBlPathwaysTabRow.f30655g;
        if (rVar2 != null) {
            rVar2.f30740m = true;
        }
        if (observableBoolean.b) {
            setVisibility(0);
            post(new m(this, i2, 5));
        } else {
            setVisibility(8);
        }
        e eVar = new e(hVar, this, i2);
        this.f30631d = eVar;
        observableBoolean.z(eVar);
    }

    public final void setAnimationSpeedMultiplier(float f2) {
        this.o = f2;
    }
}
