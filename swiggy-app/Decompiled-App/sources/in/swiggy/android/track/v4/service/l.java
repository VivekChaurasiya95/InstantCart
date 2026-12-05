package in.swiggy.android.track.v4.service;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.k2;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.core.view.p0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import androidx.recyclerview.widget.w1;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swiggy.gandalf.widgets.v2.Analytics;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.bindingadapters.f0;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;
import in.swiggy.android.track.v4.fragment.TrackOrderFragmentV4;
import in.swiggy.android.track.views.ClippedRelativeLayout;
import in.swiggy.dls.componentkit.orderTracking.orderStatus.OrderTrackingStatusCardView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements in.swiggy.android.track.v4.service.interfaces.a {
    public final Lazy A;
    public final in.swiggy.dls.componentkit.tabs.b B;
    public float C;
    public final GradientDrawable D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f67266a;
    public final in.swiggy.android.track.v4.repository.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TrackOrderFragmentV4 f67267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f67269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public kotlinx.coroutines.flow.c0 f67272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WeakReference f67273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f67274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ValueAnimator f67275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f67276l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f67277m;
    public u1 n;
    public final float o;
    public u1 p;
    public u1 q;
    public u1 r;
    public u1 s;
    public int t;
    public ViewPager2 u;
    public f0 v;
    public ValueAnimator w;
    public ValueAnimator x;
    public AnimatorSet y;
    public final boolean z;

    public l(String str, in.swiggy.android.track.v4.repository.e eVar, TrackOrderFragmentV4 trackOrderFragmentV4, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar) {
        str.getClass();
        eVar.getClass();
        trackOrderFragmentV4.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        cVar.getClass();
        aVar.getClass();
        this.f67266a = str;
        this.b = eVar;
        this.f67267c = trackOrderFragmentV4;
        this.f67268d = kVar;
        this.f67269e = iFeatureFlags;
        this.f67270f = cVar;
        this.f67271g = aVar;
        this.f67277m = kotlinx.coroutines.flow.i.a(0);
        String value = iFeatureFlags.getValue("dynamic_immersive_ads_media_height_v2");
        this.o = value != null ? Float.parseFloat(value) : Float.parseFloat("310");
        this.z = com.facebook.appevents.j.O(iFeatureFlags.getValue("dynamic_immersive_ads_height_v2"), false);
        this.A = LazyKt.lazy(new b(this, 1));
        this.B = new in.swiggy.dls.componentkit.tabs.b(100L);
        this.D = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, 0});
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00af, code lost:
    
        if (kotlinx.coroutines.n.D(r8, r11, r1) == r2) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ed, code lost:
    
        if (kotlinx.coroutines.n.D(r8, r11, r1) == r2) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0117, code lost:
    
        if (kotlinx.coroutines.n.D(r8, r11, r1) == r2) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(l lVar, TrackDisplayState trackDisplayState, boolean z, boolean z2, ContinuationImpl continuationImpl) {
        TrackImmersiveAdsService$animateBetweenMapAndAds$1 trackImmersiveAdsService$animateBetweenMapAndAds$1;
        TrackOrderFragmentV4 trackOrderFragmentV4 = lVar.f67267c;
        if (continuationImpl instanceof TrackImmersiveAdsService$animateBetweenMapAndAds$1) {
            trackImmersiveAdsService$animateBetweenMapAndAds$1 = (TrackImmersiveAdsService$animateBetweenMapAndAds$1) continuationImpl;
            int i2 = trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = i2 - Integer.MIN_VALUE;
            } else {
                trackImmersiveAdsService$animateBetweenMapAndAds$1 = new TrackImmersiveAdsService$animateBetweenMapAndAds$1(lVar, continuationImpl);
            }
        } else {
            trackImmersiveAdsService$animateBetweenMapAndAds$1 = new TrackImmersiveAdsService$animateBetweenMapAndAds$1(lVar, continuationImpl);
        }
        Object obj = trackImmersiveAdsService$animateBetweenMapAndAds$1.f67017c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e) {
            case 0:
                kotlin.l.b(obj);
                if (!lVar.p()) {
                    return Unit.f87273a;
                }
                in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
                in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
                if (z2) {
                    hVar.B.f10142e.performHapticFeedback(1);
                }
                int i3 = i.f67262a[trackDisplayState.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        if (pVar.D4()) {
                            return Unit.f87273a;
                        }
                        ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).H4(true);
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 3;
                        if (lVar.t(false, trackImmersiveAdsService$animateBetweenMapAndAds$1) != obj2) {
                            CoroutineContext coroutineContextQ = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                            TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$2 trackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$2 = new TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$2(lVar, null);
                            trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                            trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                            trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 4;
                        }
                    } else {
                        if (i3 != 3) {
                            return Unit.f87273a;
                        }
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 5;
                        if (lVar.t(true, trackImmersiveAdsService$animateBetweenMapAndAds$1) != obj2) {
                            CoroutineContext coroutineContextQ2 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                            TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$3 trackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$3 = new TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$3(null, lVar, z);
                            trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                            trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                            trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 6;
                        }
                    }
                    break;
                } else {
                    trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                    trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                    trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 1;
                    if (lVar.t(true, trackImmersiveAdsService$animateBetweenMapAndAds$1) != obj2) {
                        CoroutineContext coroutineContextQ3 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                        TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$1 trackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$1 = new TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$1(null, lVar, z);
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                        trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 2;
                    }
                    break;
                }
                return obj2;
            case 1:
                z2 = trackImmersiveAdsService$animateBetweenMapAndAds$1.b;
                z = trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a;
                kotlin.l.b(obj);
                CoroutineContext coroutineContextQ4 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$1 trackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$4 = new TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$1(null, lVar, z);
                trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 2;
                break;
            case 2:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 3:
                z2 = trackImmersiveAdsService$animateBetweenMapAndAds$1.b;
                z = trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a;
                kotlin.l.b(obj);
                CoroutineContext coroutineContextQ5 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$2 trackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$5 = new TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$2(lVar, null);
                trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 4;
                break;
            case 4:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 5:
                z2 = trackImmersiveAdsService$animateBetweenMapAndAds$1.b;
                z = trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a;
                kotlin.l.b(obj);
                CoroutineContext coroutineContextQ6 = com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c());
                TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$3 trackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$6 = new TrackImmersiveAdsService$animateBetweenMapAndAds$$inlined$uiWith$3(null, lVar, z);
                trackImmersiveAdsService$animateBetweenMapAndAds$1.f67016a = z;
                trackImmersiveAdsService$animateBetweenMapAndAds$1.b = z2;
                trackImmersiveAdsService$animateBetweenMapAndAds$1.f67019e = 6;
                break;
            case 6:
                kotlin.l.b(obj);
                return Unit.f87273a;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public static final Object b(l lVar, boolean z, boolean z2, SuspendLambda suspendLambda) throws Throwable {
        ObjectAnimator objectAnimatorOfFloat;
        TrackOrderFragmentV4 trackOrderFragmentV4 = lVar.f67267c;
        if (!lVar.p()) {
            return Unit.f87273a;
        }
        in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
        boolean z3 = pVar.K2.f66480g;
        ClippedRelativeLayout clippedRelativeLayout = hVar.K;
        in.swiggy.android.track.databinding.k kVar = hVar.B;
        float fHypot = (float) Math.hypot(clippedRelativeLayout.getWidth(), clippedRelativeLayout.getHeight());
        int i2 = 1;
        if (!z2) {
            if (!z3) {
                View view = kVar.f10142e;
                float x = view.getX() + (view.getWidth() / 2);
                float y = view.getY() + (view.getHeight() / 2);
                clippedRelativeLayout.b = x;
                clippedRelativeLayout.f67862c = y;
                clippedRelativeLayout.setRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            clippedRelativeLayout.setVisibility(8);
            if (!z3) {
                kVar.f10142e.setAlpha(1.0f);
                kVar.f10142e.setEnabled(true);
            }
            Object objD = kotlinx.coroutines.n.D(com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), new TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$1(lVar, pVar, null, z), suspendLambda);
            return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
        }
        if (!z3) {
            View view2 = kVar.f10142e;
            float x2 = view2.getX() + (view2.getWidth() / 2);
            float y2 = view2.getY() + (view2.getHeight() / 2);
            clippedRelativeLayout.b = x2;
            clippedRelativeLayout.f67862c = y2;
            clippedRelativeLayout.setRadius(fHypot);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(kVar.f10142e, "alpha", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat2.setStartDelay(300L);
        objectAnimatorOfFloat2.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(kVar.f10142e, "alpha", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat3.setStartDelay(600L);
        objectAnimatorOfFloat3.setDuration(200L);
        if (z3) {
            objectAnimatorOfFloat = null;
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(clippedRelativeLayout, "radius", fHypot, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            objectAnimatorOfFloat.setDuration(800L);
            objectAnimatorOfFloat.addListener(new j(hVar, i2));
            objectAnimatorOfFloat.addListener(new in.swiggy.android.menupage.menuprogressbar.h(fHypot, lVar, hVar, 4));
        }
        AnimatorSet animatorSet = lVar.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        lVar.y = animatorSet2;
        if (objectAnimatorOfFloat != null) {
            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        } else {
            animatorSet2.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        }
        animatorSet2.start();
        Object objD2 = kotlinx.coroutines.n.D(com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), new TrackImmersiveAdsService$hideMapAndShowAds$$inlined$uiWith$2(null, lVar, z), suspendLambda);
        return objD2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objD2 : Unit.f87273a;
    }

    public static void c(l lVar, int i2) {
        if (lVar.p()) {
            BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(((in.swiggy.android.track.databinding.h) lVar.f67267c.t1()).y);
            ValueAnimator valueAnimator = lVar.x;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(bottomSheetBehaviorY.A(), i2);
            lVar.x = valueAnimatorOfInt;
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.addUpdateListener(new h(lVar, bottomSheetBehaviorY, i2, 0));
            valueAnimatorOfInt.addListener(new in.swiggy.android.clusterwidget.c(lVar, i2, 4));
            valueAnimatorOfInt.addListener(new androidx.camera.view.n(lVar, 22));
            valueAnimatorOfInt.start();
        }
    }

    public static final int j(View view) {
        if (view == null || view.getHeight() <= 0) {
            return 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        return view.getHeight() + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
    }

    public static final boolean q(RecyclerView recyclerView, int i2, ViewPager2 viewPager2) {
        d1 layoutManager;
        View viewC;
        ExoPlayerCustomVideoView exoPlayerCustomVideoView;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewC = layoutManager.C(i2)) == null || (exoPlayerCustomVideoView = (ExoPlayerCustomVideoView) viewC.findViewById(in.swiggy.android.track.j.custom_video_view)) == null) {
            return false;
        }
        exoPlayerCustomVideoView.post(new androidx.activity.q(viewPager2, i2, exoPlayerCustomVideoView, 20));
        return true;
    }

    public final int d() {
        int iE;
        androidx.core.graphics.c cVarG;
        float fFloatValue;
        int width;
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
        if (!p()) {
            return this.t;
        }
        try {
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            int height = hVar.f10142e.getHeight();
            View view = hVar.f10142e;
            view.getClass();
            if (Build.VERSION.SDK_INT <= 29) {
                iE = this.f67268d.e();
            } else {
                WeakHashMap weakHashMap = x0.f10008a;
                k2 k2VarA = p0.a(view);
                iE = (k2VarA == null || (cVarG = k2VarA.f9964a.g(2)) == null) ? 0 : cVarG.f9753d;
            }
            int i2 = height - iE;
            int iIntValue = ((Number) ((q0) g()).getValue()).intValue();
            in.swiggy.android.track.databinding.h hVar2 = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            if (this.z) {
                width = e(iIntValue);
            } else {
                in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar3 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).y1.b;
                if (hVar3 != null) {
                    Float fG = kotlin.text.w.g(hVar3.f67549a.a());
                    fFloatValue = fG != null ? fG.floatValue() : 1.6f;
                } else {
                    fFloatValue = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                width = (int) (hVar2.f10142e.getWidth() * fFloatValue);
            }
            int i3 = (i2 - width) + iIntValue;
            this.t = i3;
            return i3;
        } catch (Exception unused) {
            return this.t;
        }
    }

    public final int e(int i2) {
        View childAt;
        int i3;
        w1 w1VarL;
        int iQ = com.google.android.play.core.appupdate.b.Q(this.o, ((in.swiggy.android.commons.utils.contextservice.b) this.f67270f).f31949a);
        boolean zP = p();
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
        int iH = 0;
        if (zP) {
            try {
                in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
                ViewPager2 viewPager2 = hVar.R.w;
                viewPager2.getClass();
                View childAt2 = viewPager2.getChildAt(0);
                RecyclerView recyclerView = childAt2 instanceof RecyclerView ? (RecyclerView) childAt2 : null;
                if (recyclerView == null || (w1VarL = recyclerView.L(viewPager2.getCurrentItem())) == null || (childAt = w1VarL.f11577a) == null) {
                    childAt = recyclerView != null ? recyclerView.getChildAt(0) : null;
                }
                if (((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).K2.f66480g) {
                    int iJ = j(childAt != null ? childAt.findViewById(in.swiggy.android.track.j.btn_cta_revamp) : null);
                    int iJ2 = j(hVar.R.y);
                    i3 = iJ + iJ2 + i();
                    iH = (iJ > 0 || iJ2 > 0) ? 1 : 0;
                    if (((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).K2.c() && iH == 0) {
                        i3 = h();
                    }
                } else {
                    int iJ3 = j(childAt != null ? childAt.findViewById(in.swiggy.android.track.j.ad_title) : null) + j(childAt != null ? childAt.findViewById(in.swiggy.android.track.j.btn_cta) : null);
                    if (iJ3 <= 0) {
                        iJ3 = h();
                    }
                    i3 = iJ3;
                }
                iH = i3;
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.h("TrackImmersiveAdsService", e2.getMessage());
                iH = h();
            }
            Integer numValueOf = Integer.valueOf(iH);
            q0 q0Var = this.f67277m;
            q0Var.getClass();
            q0Var.l(null, numValueOf);
        }
        int height = ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).U.y.getHeight();
        int height2 = ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).V.y.getHeight();
        Integer numValueOf2 = height > 0 ? Integer.valueOf(height) : null;
        if (numValueOf2 != null) {
            height2 = numValueOf2.intValue();
        }
        return iQ + iH + i2 + height2 + ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).U.x.getHeight();
    }

    public final void f() {
        ViewPager2 viewPager2;
        u1 u1Var = this.q;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.q = null;
        u1 u1Var2 = this.n;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        this.n = null;
        u1 u1Var3 = this.p;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        this.p = null;
        u1 u1Var4 = this.r;
        if (u1Var4 != null) {
            u1Var4.e(null);
        }
        this.r = null;
        u1 u1Var5 = this.s;
        if (u1Var5 != null) {
            u1Var5.e(null);
        }
        this.s = null;
        ValueAnimator valueAnimator = this.f67275k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f67275k = null;
        ValueAnimator valueAnimator2 = this.w;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.w = null;
        ValueAnimator valueAnimator3 = this.x;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        this.x = null;
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.y = null;
        f0 f0Var = this.v;
        if (f0Var != null && (viewPager2 = this.u) != null) {
            viewPager2.k(f0Var);
        }
        this.v = null;
        this.u = null;
        this.f67273i = null;
        this.f67274j = false;
        this.f67276l = 0;
        this.C = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final kotlinx.coroutines.flow.c0 g() {
        kotlinx.coroutines.flow.c0 c0Var = this.f67272h;
        if (c0Var != null) {
            return c0Var;
        }
        Intrinsics.l("cardHeightState");
        throw null;
    }

    public final int h() {
        int iQ;
        int iQ2;
        boolean z = ((in.swiggy.android.track.v4.viewmodels.p) this.f67267c.u1()).K2.f66480g;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f67270f;
        if (z) {
            int iQ3 = com.google.android.play.core.appupdate.b.Q(42.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            int iQ4 = com.google.android.play.core.appupdate.b.Q(6.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            iQ = i();
            iQ2 = iQ3 + iQ4;
        } else {
            iQ = com.google.android.play.core.appupdate.b.Q(17.6f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            iQ2 = com.google.android.play.core.appupdate.b.Q(32.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        }
        return iQ2 + iQ;
    }

    public final int i() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f67270f;
        try {
            DisplayMetrics displayMetrics = this.f67267c.getResources().getDisplayMetrics();
            if (displayMetrics.heightPixels / displayMetrics.widthPixels > 2.1666667f) {
                return com.google.android.play.core.appupdate.b.Q(45.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.i("TrackImmersiveAdsService", "Error checking device aspect ratio", e2);
        }
        return com.google.android.play.core.appupdate.b.Q(15.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
    }

    public final void k(boolean z) {
        if (p()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            View view = hVar.R.f10142e;
            view.getClass();
            if (view.getVisibility() == 0) {
                if (!z && !((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).D4()) {
                    LifecycleOwner viewLifecycleOwner = trackOrderFragmentV4.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), in.swiggy.android.commons.utils.f.b().R0(), null, new TrackImmersiveAdsService$handleImmersiveAdsVisibility$1(this, null), 2);
                } else if (!z && ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).D4()) {
                    in.swiggy.android.track.v4.viewmodels.p.O4((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1(), true, 6);
                    u1 u1Var = this.q;
                    if (u1Var != null) {
                        in.swiggy.android.commons.utils.p.c(u1Var);
                    }
                    ValueAnimator valueAnimator = this.f67275k;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    u1 u1Var2 = this.s;
                    if (u1Var2 != null) {
                        u1Var2.e(null);
                    }
                    s();
                }
                View view2 = hVar.B.f10142e;
                int i2 = 8;
                if (!((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).K2.f66480g && z) {
                    i2 = 0;
                }
                view2.setVisibility(i2);
            }
        }
    }

    public final void l(boolean z) {
        com.facebook.appevents.cloudbridge.c m2Var;
        com.facebook.appevents.cloudbridge.c m2Var2;
        if (p()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
            in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            if (!z) {
                pVar.K2.f66476c = true;
                FragmentActivity activity = trackOrderFragmentV4.getActivity();
                Window window = activity != null ? activity.getWindow() : null;
                View decorView = window != null ? window.getDecorView() : null;
                if (window != null && decorView != null) {
                    androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(decorView);
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 35) {
                        m2Var = new o2(window, vVar);
                    } else if (i2 >= 30) {
                        m2Var = new n2(window, vVar);
                    } else {
                        m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
                    }
                    m2Var.B();
                    m2Var.Z(false);
                }
                trackOrderFragmentV4.B1().m(null);
                if (!pVar.K2.f66480g) {
                    hVar.U.E.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                    hVar.U.A.setTextColor(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE);
                }
                hVar.U.y.setBackground(this.D);
                return;
            }
            FragmentActivity activity2 = trackOrderFragmentV4.getActivity();
            Window window2 = activity2 != null ? activity2.getWindow() : null;
            View decorView2 = window2 != null ? window2.getDecorView() : null;
            if (window2 != null && decorView2 != null) {
                androidx.appcompat.app.v vVar2 = new androidx.appcompat.app.v(decorView2);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 35) {
                    m2Var2 = new o2(window2, vVar2);
                } else if (i3 >= 30) {
                    m2Var2 = new n2(window2, vVar2);
                } else {
                    m2Var2 = i3 >= 26 ? new m2(window2, vVar2) : new l2(window2, vVar2);
                }
                m2Var2.B();
                m2Var2.Z(true);
            }
            in.swiggy.android.track.v4.data.immersiveads.model.a aVar = pVar.K2;
            aVar.f66476c = false;
            in.swiggy.android.track.v4.navigation.a0 a0Var = aVar.f66477d;
            if (a0Var != null) {
                trackOrderFragmentV4.B1().m(a0Var.f66850a);
            }
            in.swiggy.android.track.v4.navigation.l lVar = aVar.f66478e;
            if (lVar != null) {
                trackOrderFragmentV4.B1().j(lVar.f66883a, lVar.b, lVar.f66884c);
                if (aVar.f66480g) {
                    return;
                }
                hVar.U.E.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                hVar.U.A.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            }
        }
    }

    public final Object m(Function0 function0, SuspendLambda suspendLambda) throws Throwable {
        ObjectAnimator objectAnimatorOfFloat;
        if (!p()) {
            return Unit.f87273a;
        }
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
        in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
        ClippedRelativeLayout clippedRelativeLayout = hVar.K;
        in.swiggy.android.track.databinding.k kVar = hVar.B;
        float fHypot = (float) Math.hypot(clippedRelativeLayout.getWidth(), clippedRelativeLayout.getHeight());
        if (!pVar.K2.f66480g) {
            View view = kVar.f10142e;
            View view2 = kVar.f10142e;
            float x = view.getX() + (view2.getWidth() / 2);
            float y = view2.getY() + (view2.getHeight() / 2);
            clippedRelativeLayout.b = x;
            clippedRelativeLayout.f67862c = y;
            clippedRelativeLayout.setRadius(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(kVar.f10142e, "alpha", 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat2.setDuration(300L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(kVar.f10142e, "alpha", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat3.setStartDelay(300L);
        objectAnimatorOfFloat3.setDuration(200L);
        int i2 = 0;
        if (pVar.K2.f66480g) {
            objectAnimatorOfFloat = null;
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(clippedRelativeLayout, "radius", in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fHypot);
            objectAnimatorOfFloat.setDuration(800L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.addListener(new j(hVar, i2));
            objectAnimatorOfFloat.addListener(new in.swiggy.android.dochatbot.viewmodels.p(4, this, hVar, function0));
        }
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        if (objectAnimatorOfFloat != null) {
            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        } else {
            animatorSet2.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
            animatorSet2.addListener(new in.swiggy.android.clusterwidget.b(14, this, function0));
        }
        animatorSet2.start();
        Object objD = kotlinx.coroutines.n.D(com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), new TrackImmersiveAdsService$hideAdsAndShowMaps$$inlined$uiWith$1(this, pVar, null), suspendLambda);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    public final void n() {
        if (p()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            u1 u1Var = this.r;
            if (u1Var != null) {
                in.swiggy.android.commons.utils.p.c(u1Var);
            }
            LifecycleOwner viewLifecycleOwner = trackOrderFragmentV4.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            this.r = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TrackImmersiveAdsService$hideImmersiveAdsView$1(this, hVar, null), 3);
        }
    }

    public final void o() {
        ViewPager2 viewPager2;
        if (p()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
            in.swiggy.android.track.databinding.b0 b0Var = hVar.R;
            View view = hVar.f10142e;
            in.swiggy.android.track.databinding.k kVar = hVar.B;
            b0Var.f10142e.setVisibility(0);
            in.swiggy.android.track.v4.viewmodels.immersiveads.i iVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.i) pVar.A1.getF87262a();
            in.swiggy.android.track.v4.data.immersiveads.model.a aVar = pVar.K2;
            kVar.N(225, iVar);
            View view2 = kVar.f10142e;
            view2.setVisibility(aVar.f66480g ? 8 : 0);
            if (aVar.f66480g) {
                hVar.E.setBackgroundColor(-1);
            }
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) pVar.y1.b;
            if (hVar2 != null) {
                ViewPager2 viewPager3 = b0Var.w;
                viewPager3.getClass();
                f0 f0Var = this.v;
                if (f0Var != null && (viewPager2 = this.u) != null) {
                    viewPager2.k(f0Var);
                }
                this.v = null;
                this.u = null;
                if (((Boolean) hVar2.U.getF87262a()).booleanValue()) {
                    f0 f0Var2 = new f0(viewPager3, hVar2, this);
                    this.u = viewPager3;
                    viewPager3.f(f0Var2);
                    this.v = f0Var2;
                }
            }
            if (hVar2 != null) {
                int height = hVar.U.y.getHeight();
                hVar2.K = height;
                Iterator<T> it = hVar2.z.iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.track.v4.viewmodels.immersiveads.e) it.next()).j(height);
                }
            }
            if (this.z) {
                view.post(new g(this, hVar));
            } else if (hVar2 != null) {
                Float fG = kotlin.text.w.g(hVar2.f67549a.a());
                int width = (int) (view.getWidth() * (fG != null ? fG.floatValue() : 1.6f));
                View view3 = b0Var.f10142e;
                view3.getClass();
                in.swiggy.android.instamart_widgets.di.b.X(view3, width);
            }
            u1 u1Var = this.q;
            if (u1Var != null) {
                in.swiggy.android.commons.utils.p.c(u1Var);
            }
            in.swiggy.android.track.v4.viewmodels.p pVar2 = pVar;
            l lVar = this;
            kotlinx.coroutines.flow.g gVarN = kotlinx.coroutines.flow.i.n(new kotlinx.coroutines.flow.q(g(), new TrackImmersiveAdsService$initiateImmersiveAds$4(lVar, hVar, hVar2, pVar2, null), 3), in.swiggy.android.commons.utils.f.b().w2());
            LifecycleOwner viewLifecycleOwner = trackOrderFragmentV4.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            lVar.q = kotlinx.coroutines.flow.i.o(gVarN, LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner));
            if (!aVar.f66480g) {
                in.swiggy.android.feature.collection.service.b bVar = new in.swiggy.android.feature.collection.service.b(hVar, pVar2, hVar2, lVar, 2);
                lVar = lVar;
                pVar2 = pVar2;
                view2.setOnClickListener(bVar);
            }
            u1 u1Var2 = lVar.n;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            LifecycleOwner viewLifecycleOwner2 = trackOrderFragmentV4.getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            lVar.n = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new TrackImmersiveAdsService$initiateImmersiveAds$6(lVar, pVar2, null), 3);
            if (lVar.f67274j) {
                return;
            }
            LifecycleOwner viewLifecycleOwner3 = trackOrderFragmentV4.getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new TrackImmersiveAdsService$initiateImmersiveAds$7(lVar, null), 3);
        }
    }

    public final boolean p() {
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
        return trackOrderFragmentV4.isAdded() && trackOrderFragmentV4.getView() != null;
    }

    public final void r(WeakReference weakReference) {
        weakReference.getClass();
        if (p()) {
            this.f67273i = weakReference;
            in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) this.f67267c.u1();
            OrderTrackingStatusCardView orderTrackingStatusCardView = (OrderTrackingStatusCardView) weakReference.get();
            if (orderTrackingStatusCardView != null && orderTrackingStatusCardView.getMiniMapHolder().getVisibility() != 0) {
                orderTrackingStatusCardView.addOnLayoutChangeListener(new androidx.viewpager2.adapter.a(3, this, orderTrackingStatusCardView, pVar));
            }
            if (!((Boolean) this.A.getF87262a()).booleanValue() || pVar.K2.f66480g) {
                FrameLayout miniMapHolder = orderTrackingStatusCardView != null ? orderTrackingStatusCardView.getMiniMapHolder() : null;
                if (miniMapHolder != null) {
                    miniMapHolder.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.track.v4.service.f
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            String context;
                            l lVar = this.f67256a;
                            boolean zP = lVar.p();
                            TrackOrderFragmentV4 trackOrderFragmentV4 = lVar.f67267c;
                            if (zP) {
                                in.swiggy.android.track.v4.viewmodels.p pVar2 = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
                                if (pVar2.K2.f66480g) {
                                    u1 u1Var = pVar2.C2;
                                    if (u1Var != null) {
                                        in.swiggy.android.commons.utils.p.c(u1Var);
                                    }
                                    if (pVar2.D4()) {
                                        return;
                                    }
                                    in.swiggy.android.analytics.interfaces.a aVar = lVar.f67271g;
                                    in.swiggy.android.track.v4.viewmodels.p pVar3 = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
                                    Analytics analytics = pVar3.F2;
                                    if (analytics == null || (context = analytics.getContext()) == null) {
                                        context = "{}";
                                    }
                                    String strF = in.swiggy.android.feature.egregiouscart.d.f(in.swiggy.android.feature.egregiouscart.d.f(context, CTAData.TYPE_TRANSITION, "manual"), "isminimise", String.valueOf(1));
                                    String str = lVar.f67266a;
                                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                                    String str2 = pVar3.D2;
                                    String str3 = pVar3.E2;
                                    aVar2.getClass();
                                    aVar.d(aVar.s(str, "click-map-widget", "null", 9999, strF, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str2, str3)));
                                    ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).S.setLocked(true);
                                    TrackDisplayState trackDisplayState = TrackDisplayState.TRACK_DISPLAY_STATE_MAPS;
                                    trackDisplayState.getClass();
                                    lVar.v(trackDisplayState, true, true);
                                }
                            }
                        }
                    });
                }
                boolean zD4 = pVar.D4();
                boolean zE = Intrinsics.e(pVar.G2, Boolean.TRUE);
                boolean z = this.f67275k != null;
                if (zD4 || !zE || z) {
                    return;
                }
                com.google.common.util.concurrent.c.E(this);
            }
        }
    }

    public final void s() {
        OrderTrackingStatusCardView orderTrackingStatusCardView;
        if (p()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            hVar.R.f10142e.setVisibility(8);
            hVar.K.setVisibility(0);
            hVar.L.setVisibility(8);
            in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
            WeakReference weakReference = this.f67273i;
            if (weakReference != null && (orderTrackingStatusCardView = (OrderTrackingStatusCardView) weakReference.get()) != null) {
                orderTrackingStatusCardView.getMiniMapHolder().setVisibility(8);
                orderTrackingStatusCardView.getMiniMapExpandIcon().setVisibility(8);
            }
            pVar.s4(true);
            pVar.S3(false, false);
            ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).S.setLocked(false);
        }
    }

    public final Object t(boolean z, kotlin.coroutines.d dVar) {
        float f2;
        if (!p()) {
            return Unit.f87273a;
        }
        TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
        in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
        BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(hVar.y);
        if (z) {
            if (bottomSheetBehaviorY.F == 4) {
                bottomSheetBehaviorY.F(true);
                c(this, d());
                return Unit.f87273a;
            }
            bottomSheetBehaviorY.F(true);
            bottomSheetBehaviorY.I(d());
            bottomSheetBehaviorY.L(4);
            Object objL = kotlinx.coroutines.n.l(200L, dVar);
            return objL == CoroutineSingletons.COROUTINE_SUSPENDED ? objL : Unit.f87273a;
        }
        in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
        TrackMapHeight trackMapHeight = pVar.p1;
        int height = hVar.T.getHeight();
        TrackMapHeight trackMapHeight2 = TrackMapHeight.EXPANDED;
        trackMapHeight2.getClass();
        int i2 = e.f67162a[trackMapHeight2.ordinal()];
        if (i2 == 1) {
            f2 = com.google.android.play.core.splitinstall.o.f22831e;
        } else if (i2 == 2 || i2 == 3) {
            f2 = com.google.android.play.core.splitinstall.o.f22832f;
        } else {
            if (i2 != 4) {
                androidx.work.impl.model.p.j();
                return null;
            }
            f2 = 0.3f;
        }
        int i3 = (int) (height * f2);
        if (pVar.K2.c()) {
            trackOrderFragmentV4.B1().r(trackMapHeight);
            bottomSheetBehaviorY.J(i3, false);
        } else {
            bottomSheetBehaviorY.F(false);
            bottomSheetBehaviorY.J(i3, true);
            bottomSheetBehaviorY.L(6);
            trackOrderFragmentV4.B1().r(trackMapHeight);
        }
        Object objL2 = kotlinx.coroutines.n.l(250L, dVar);
        return objL2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objL2 : Unit.f87273a;
    }

    public final void u(int i2) {
        if (p()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            RelativeLayout relativeLayout = hVar.y;
            in.swiggy.android.track.databinding.k kVar = hVar.B;
            int i3 = BottomSheetBehavior.y(relativeLayout).F;
            if (i3 == 1 || i3 == 2) {
                return;
            }
            boolean zH4 = ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).h4();
            ViewGroup.LayoutParams layoutParams = kVar.f10142e.getLayoutParams();
            androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
            if (eVar != null) {
                eVar.setMargins(0, 0, 16, (zH4 ? 20 : 0) + i2);
                kVar.f10142e.setLayoutParams(eVar);
            }
        }
    }

    public final void v(TrackDisplayState trackDisplayState, boolean z, boolean z2) {
        trackDisplayState.getClass();
        if (p()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
            if (trackOrderFragmentV4.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
                u1 u1Var = this.p;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                LifecycleOwner viewLifecycleOwner = trackOrderFragmentV4.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                this.p = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), in.swiggy.android.commons.utils.f.b().w2(), null, new TrackImmersiveAdsService$updateImmersiveAds$1(this, trackDisplayState, z, z2, null), 2);
            }
        }
    }

    public final void w(TrackMapHeight trackMapHeight) {
        float f2;
        trackMapHeight.getClass();
        if (p()) {
            TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
            if (((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).K2.f66480g) {
                return;
            }
            in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
            int height = hVar.T.getHeight();
            int i2 = e.f67162a[trackMapHeight.ordinal()];
            int i3 = 4;
            if (i2 == 1) {
                f2 = com.google.android.play.core.splitinstall.o.f22831e;
            } else if (i2 == 2 || i2 == 3) {
                f2 = com.google.android.play.core.splitinstall.o.f22832f;
            } else {
                if (i2 != 4) {
                    androidx.work.impl.model.p.j();
                    return;
                }
                f2 = 0.3f;
            }
            int i4 = (((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).h4() ? 20 : 0) + ((int) (height * f2));
            ViewGroup.LayoutParams layoutParams = hVar.B.f10142e.getLayoutParams();
            androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
            if (eVar != null) {
                int i5 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
                ValueAnimator valueAnimator = this.w;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i5, i4);
                this.w = valueAnimatorOfInt;
                valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.addUpdateListener(new in.swiggy.android.dls.filterchip.active.a(i3, this, eVar, hVar));
                valueAnimatorOfInt.addListener(new in.swiggy.android.dls.addbutton.l(this, eVar, i4, hVar));
                valueAnimatorOfInt.start();
            }
        }
    }

    public final void x(float f2) {
        float fC;
        if (p()) {
            ValueAnimator valueAnimator = this.f67275k;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                TrackOrderFragmentV4 trackOrderFragmentV4 = this.f67267c;
                in.swiggy.android.track.databinding.h hVar = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
                BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(hVar.y);
                if (bottomSheetBehaviorY.b) {
                    int height = hVar.T.getHeight();
                    float fA = bottomSheetBehaviorY.A();
                    float f3 = height;
                    float top = f3 - hVar.y.getTop();
                    if (top < fA) {
                        top = fA;
                    }
                    float f4 = f3 - fA;
                    if (f4 < 1.0f) {
                        f4 = 1.0f;
                    }
                    fC = kotlin.ranges.r.c((top - fA) / f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                } else {
                    fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                }
                if (p()) {
                    boolean z = fC > this.C;
                    this.C = fC;
                    in.swiggy.android.track.v4.viewmodels.p pVar = (in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1();
                    View view = ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).R.f10142e;
                    view.getClass();
                    if (view.getVisibility() == 0 && pVar.K2.f66480g && this.f67274j && pVar.D4() && this.f67275k == null && !((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).S.f67873a) {
                        boolean zC = pVar.K2.c();
                        float f5 = zC ? 0.35f : 0.62f;
                        if (z && fC >= f5) {
                            ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).S.setLocked(true);
                            boolean z2 = !zC || pVar.g1 == 4;
                            try {
                                MotionEvent motionEventObtain = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0);
                                ((in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1()).y.dispatchTouchEvent(motionEventObtain);
                                motionEventObtain.recycle();
                            } catch (Exception e2) {
                                in.swiggy.android.commons.utils.w.l("TrackImmersiveRevampAnimationsExtension", e2);
                            }
                            u1 u1Var = pVar.C2;
                            if (u1Var != null) {
                                in.swiggy.android.commons.utils.p.c(u1Var);
                            }
                            v(TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS, true, z2);
                        }
                    }
                }
                if (!((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).K2.f66480g && fC <= 0.8d) {
                    in.swiggy.android.track.databinding.h hVar2 = (in.swiggy.android.track.databinding.h) trackOrderFragmentV4.t1();
                    RelativeLayout relativeLayout = hVar2.y;
                    in.swiggy.android.track.databinding.k kVar = hVar2.B;
                    BottomSheetBehavior bottomSheetBehaviorY2 = BottomSheetBehavior.y(relativeLayout);
                    boolean zH4 = ((in.swiggy.android.track.v4.viewmodels.p) trackOrderFragmentV4.u1()).h4();
                    int iA = bottomSheetBehaviorY2.A();
                    float height2 = ((hVar2.T.getHeight() - iA) * fC) + iA + (zH4 ? 20 : 0);
                    ViewGroup.LayoutParams layoutParams = kVar.f10142e.getLayoutParams();
                    androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
                    if (eVar != null) {
                        eVar.setMargins(0, 0, 16, (int) height2);
                        kVar.f10142e.setLayoutParams(eVar);
                    }
                }
            }
        }
    }
}
