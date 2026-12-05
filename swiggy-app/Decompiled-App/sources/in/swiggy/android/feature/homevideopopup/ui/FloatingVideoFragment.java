package in.swiggy.android.feature.homevideopopup.ui;

import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.transition.z;
import coil.request.o;
import com.google.android.exoplayer2.r;
import com.google.android.exoplayer2.v0;
import com.google.android.exoplayer2.x0;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp.databinding.w1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.fragment.DataBindingFragment;
import in.swiggy.android.commonsui.utils.b0;
import in.swiggy.android.feature.homevideopopup.model.VideoEndReason;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\rB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/feature/homevideopopup/ui/FloatingVideoFragment;", "Lin/swiggy/android/commonsui/ui/fragment/DataBindingFragment;", "Lin/swiggy/android/commonapp/databinding/w1;", "Lin/swiggy/android/feature/homevideopopup/a;", "Lin/swiggy/android/feature/home/fragments/interfaces/a;", "<init>", "()V", "", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "y", "", "setPopupPosition", "(II)V", "in/swiggy/android/swiggylynx/utils/f", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FloatingVideoFragment extends DataBindingFragment<w1, in.swiggy.android.feature.homevideopopup.a> implements in.swiggy.android.feature.home.fragments.interfaces.a {
    public in.swiggy.android.repositories.interfaces.b A0;
    public boolean A1;
    public dagger.a C0;
    public f C1;
    public r P;
    public dagger.a R;
    public dagger.a S;
    public SharedPreferences T;
    public f T1;
    public in.swiggy.android.customisationsheets.analytics.interfaces.a U;
    public f U1;
    public in.swiggy.android.feature.homevideopopup.a V;
    public g V1;
    public in.swiggy.android.commons.utils.contextservice.c W;
    public in.swiggy.android.widget.compact.item.compose.factory.j X;
    public String X1;
    public in.swiggy.android.overlay.handler.b Y;
    public in.swiggy.android.tejas.feature.home.model.pageconfig.h Y1;
    public dagger.a Z;
    public int a2;
    public in.swiggy.android.instamart.utils.g c0;
    public androidx.compose.material.pullrefresh.a d2;
    public androidx.compose.material.pullrefresh.a e2;
    public in.swiggy.android.feature.homevideopopup.d g1;
    public String h2;
    public int j2;
    public final Lazy n2;
    public final Lazy o2;
    public y p0;
    public int p1;
    public final d p2;
    public int x1;
    public in.swiggy.android.feature.homevideopopup.b y1;
    public final Handler Q = new Handler(Looper.getMainLooper());
    public final Lazy c1 = LazyKt.lazy(new c(this, 1));
    public final o e1 = new o(2);
    public boolean W1 = true;
    public final boolean Z1 = true;
    public float b2 = in.swiggy.android.utils.k.f(16);
    public float c2 = in.swiggy.android.utils.k.f(56);
    public BusinessLine f2 = BusinessLine.Food;
    public String g2 = "ux4-home-page";
    public final Lazy i2 = LazyKt.lazy(new c(this, 2));
    public final Lazy k2 = LazyKt.lazy(new c(this, 3));
    public final Lazy l2 = LazyKt.lazy(new c(this, 4));
    public final Handler m2 = new Handler(Looper.getMainLooper());

    public FloatingVideoFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.n2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(this, 5));
        this.o2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new c(this, 6));
        this.p2 = new d(this, 2);
    }

    public static int B1(int i2, int i3) {
        return i3 == 0 ? i2 : B1(i3, i2 % i3);
    }

    public static final void w1(FloatingVideoFragment floatingVideoFragment) {
        String strE;
        Map<String, String> extraData;
        CTA ctaU3 = floatingVideoFragment.I1().U3();
        if (ctaU3 != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar = floatingVideoFragment.Y1;
            String requestId = hVar != null ? hVar.getRequestId() : null;
            String strJ1 = floatingVideoFragment.J1();
            aVar.getClass();
            Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
            if (floatingVideoFragment.f2 == BusinessLine.Instamart) {
                mapC = p0.l(mapC, new Pair("bl", "IM"));
            }
            AnalyticsData analyticsDataC1 = floatingVideoFragment.C1();
            if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                mapC = p0.k(mapC, extraData);
            }
            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = floatingVideoFragment.H1();
            in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.g) CollectionsKt.firstOrNull(floatingVideoFragment.I1().V3());
            if (gVar == null || (strE = gVar.e()) == null) {
                strE = "";
            }
            boolean zL1 = floatingVideoFragment.L1();
            AnalyticsData analyticsDataC2 = floatingVideoFragment.C1();
            aVarH1.c(strE, zL1, mapC, analyticsDataC2 != null ? analyticsDataC2.getContext() : null);
            in.swiggy.android.feature.home.viewmodel.delegates.a aVar2 = (in.swiggy.android.feature.home.viewmodel.delegates.a) floatingVideoFragment.o2.getF87262a();
            if (aVar2 != null) {
                in.swiggy.android.listingkit.interfaces.k.v(aVar2, ctaU3.getType(), ctaU3.getLink(), null, 4);
            }
            com.bumptech.glide.f.n(500L, new c(floatingVideoFragment, 7));
        }
    }

    public static final void x1(FloatingVideoFragment floatingVideoFragment) {
        floatingVideoFragment.I1().d4().f(true);
        if (!floatingVideoFragment.L1()) {
            ((w1) floatingVideoFragment.t1()).E.setVisibility(0);
            floatingVideoFragment.V1();
        }
        floatingVideoFragment.I1().S3().f(true);
        floatingVideoFragment.I1().R3().f(floatingVideoFragment.L1());
        floatingVideoFragment.T1();
        ((w1) floatingVideoFragment.t1()).j();
        floatingVideoFragment.A1 = true;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.disableTransitionType(0);
        layoutTransition.disableTransitionType(1);
        ((w1) floatingVideoFragment.t1()).G.setLayoutTransition(layoutTransition);
    }

    public static final void y1(FloatingVideoFragment floatingVideoFragment) {
        r rVar = floatingVideoFragment.P;
        if (rVar != null && rVar.Z() == 3) {
            ConstraintLayout constraintLayout = ((w1) floatingVideoFragment.t1()).G;
            constraintLayout.getClass();
            if (constraintLayout.getVisibility() == 0) {
                return;
            }
            com.bumptech.glide.f.n(100L, new c(floatingVideoFragment, 0));
        }
    }

    public final void A1() throws Throwable {
        Throwable th;
        PopupPosition popupPosition;
        Window window;
        Map<String, String> extraData;
        if (L1()) {
            r rVar = this.P;
            if (rVar == null) {
                Intrinsics.l("player");
                throw null;
            }
            rVar.f0(2);
            String str = this.X1;
            if (str != null) {
                I1().f4(str);
            }
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String requestId = I1().b4().getRequestId();
        String strJ1 = J1();
        aVar.getClass();
        Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
        if (this.f2 == BusinessLine.Instamart) {
            mapC = p0.l(mapC, new Pair("bl", "IM"));
        }
        AnalyticsData analyticsDataC1 = C1();
        if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
            mapC = p0.k(mapC, extraData);
        }
        Map map = mapC;
        if (M1()) {
            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = H1();
            String strE1 = E1();
            in.swiggy.android.feature.homevideopopup.d dVar = this.g1;
            if (dVar == null) {
                Intrinsics.l("mediaPlayerWrapper");
                throw null;
            }
            String strA = dVar.a();
            String str2 = strA == null ? "" : strA;
            boolean zL1 = L1();
            AnalyticsData analyticsDataC2 = C1();
            aVarH1.e(str2, strE1, analyticsDataC2 != null ? analyticsDataC2.getContext() : null, zL1, map);
        }
        int i2 = 1;
        ((w1) t1()).f10142e.setKeepScreenOn(true);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setStatusBarColor(0);
        }
        r rVar2 = this.P;
        if (rVar2 == null) {
            Intrinsics.l("player");
            throw null;
        }
        rVar2.v(false);
        Object parent = ((w1) t1()).G.getParent();
        if (parent == null || !(parent instanceof View)) {
            th = null;
        } else {
            I1().S3().f(false);
            this.a2 = ((w1) t1()).G.getWidth();
            ConstraintLayout constraintLayout = ((w1) t1()).G;
            constraintLayout.getClass();
            b0 b0Var = new b0(constraintLayout, ((View) parent).getWidth());
            b0Var.setDuration(300L);
            b0Var.setAnimationListener(new h(this, i2));
            b0Var.setInterpolator(new DecelerateInterpolator());
            in.swiggy.android.accounts.fragmentservices.impl.e eVar = new in.swiggy.android.accounts.fragmentservices.impl.e(((w1) t1()).G.getX(), ((w1) t1()).G.getY(), ((w1) t1()).G.getLeft(), ((w1) t1()).G.getTop());
            Path path = new Path();
            path.reset();
            path.moveTo(((w1) t1()).G.getX(), ((w1) t1()).G.getY());
            Object parent2 = ((w1) t1()).G.getParent();
            View view = parent2 instanceof View ? (View) parent2 : null;
            if (view != null) {
                int right = view.getRight() / 2;
                int bottom = view.getBottom() / 2;
                ConstraintLayout constraintLayout2 = ((w1) t1()).G;
                float f2 = bottom;
                if (constraintLayout2.getY() < f2) {
                    th = null;
                    if (constraintLayout2.getX() < right) {
                        popupPosition = PopupPosition.TOP_LEFT;
                    }
                } else {
                    th = null;
                }
                if (constraintLayout2.getY() >= f2 || constraintLayout2.getX() <= right) {
                    popupPosition = (constraintLayout2.getY() <= f2 || constraintLayout2.getX() >= ((float) right)) ? PopupPosition.BOTTOM_RIGHT : PopupPosition.BOTTOM_LEFT;
                } else {
                    popupPosition = PopupPosition.TOP_RIGHT;
                }
            } else {
                th = null;
                popupPosition = PopupPosition.BOTTOM_LEFT;
            }
            int i3 = e.f49171a[popupPosition.ordinal()];
            int i4 = 4;
            if (i3 == 1 || i3 == 2) {
                D1(path, eVar.o(), eVar.p());
            } else if (i3 == 3 || i3 == 4) {
                D1(path, eVar.x(), eVar.y());
            }
            ObjectAnimator duration = ObjectAnimator.ofMultiInt(this, "popupPosition", path).setDuration(300L);
            duration.getClass();
            duration.addListener(new in.swiggy.android.clusterwidget.b(i4, this, b0Var));
            duration.setInterpolator(new AccelerateInterpolator());
            duration.start();
        }
        if (L1()) {
            I1().X3().f(false);
        } else {
            String string = F1().getString("android_video_audio_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
            if (com.facebook.appevents.j.O(string != null ? string : "", false)) {
                I1().X3().f(true);
            }
        }
        in.swiggy.android.feature.homevideopopup.a aVarI1 = I1();
        CappingMode cappingMode = CappingMode.CLICK;
        in.swiggy.android.feature.homevideopopup.d dVar2 = this.g1;
        if (dVar2 != null) {
            aVarI1.m4(cappingMode, dVar2.a());
        } else {
            Intrinsics.l("mediaPlayerWrapper");
            throw th;
        }
    }

    public final AnalyticsData C1() {
        List listE;
        Object next;
        String strE;
        in.swiggy.android.feature.homevideopopup.d dVar;
        in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar = this.Y1;
        if (hVar != null && (listE = hVar.e()) != null) {
            Iterator it = listE.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                strE = ((in.swiggy.android.tejas.feature.home.model.pageconfig.g) next).e();
                dVar = this.g1;
                if (dVar == null) {
                    Intrinsics.l("mediaPlayerWrapper");
                    throw null;
                }
            } while (!Intrinsics.e(strE, dVar.a()));
            in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.g) next;
            if (gVar != null) {
                return gVar.a();
            }
        }
        return null;
    }

    public final void D1(Path path, androidx.compose.material.pullrefresh.a aVar, androidx.compose.material.pullrefresh.a aVar2) {
        this.b2 = ((w1) t1()).G.getX();
        this.c2 = ((w1) t1()).G.getY();
        this.d2 = aVar;
        this.e2 = aVar2;
        this.c2 = ((w1) t1()).G.getY();
        path.cubicTo(aVar.a(), aVar.b(), aVar2.a(), aVar2.b(), ((w1) t1()).G.getLeft(), ((w1) t1()).G.getTop());
    }

    public final String E1() {
        return I1().d4().b ? "swiggy-story-page" : this.g2;
    }

    public final SharedPreferences F1() {
        SharedPreferences sharedPreferences = this.T;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final in.swiggy.android.customisationsheets.analytics.interfaces.a H1() {
        in.swiggy.android.customisationsheets.analytics.interfaces.a aVar = this.U;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("videoEventsLogger");
        throw null;
    }

    public final in.swiggy.android.feature.homevideopopup.a I1() {
        in.swiggy.android.feature.homevideopopup.a aVar = this.V;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("videoPlayerViewModel");
        throw null;
    }

    public final String J1() {
        String widgetId;
        in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar = this.Y1;
        return (hVar == null || (widgetId = hVar.getWidgetId()) == null) ? "" : widgetId;
    }

    public final boolean L1() {
        return ((Boolean) this.l2.getF87262a()).booleanValue();
    }

    public final boolean M1() {
        v0 v0Var;
        v0 v0Var2;
        r rVar = this.P;
        Object obj = null;
        if (rVar == null) {
            Intrinsics.l("player");
            throw null;
        }
        x0 x0VarI = rVar.i();
        if (((x0VarI == null || (v0Var2 = x0VarI.b) == null) ? null : v0Var2.f19776f) == null) {
            return false;
        }
        r rVar2 = this.P;
        if (rVar2 == null) {
            Intrinsics.l("player");
            throw null;
        }
        x0 x0VarI2 = rVar2.i();
        if (x0VarI2 != null && (v0Var = x0VarI2.b) != null) {
            obj = v0Var.f19776f;
        }
        return obj instanceof String;
    }

    public final void N1() {
        String strE;
        Map<String, String> extraData;
        v0 v0Var;
        r rVar = this.P;
        if (rVar == null) {
            Intrinsics.l("player");
            throw null;
        }
        x0 x0VarI = rVar.i();
        Object obj = (x0VarI == null || (v0Var = x0VarI.b) == null) ? null : v0Var.f19776f;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            S1(str);
            if (L1()) {
                I1().f4(str);
            } else {
                I1().g4(str);
            }
            this.X1 = str;
        }
        in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar = this.Y1;
        if (hVar != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String requestId = hVar.getRequestId();
            String strJ1 = J1();
            aVar.getClass();
            Map mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, strJ1);
            if (this.f2 == BusinessLine.Instamart) {
                mapC = p0.l(mapC, new Pair("bl", "IM"));
            }
            AnalyticsData analyticsDataC1 = C1();
            if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                mapC = p0.k(mapC, extraData);
            }
            Map map = mapC;
            I1().k4(System.currentTimeMillis());
            in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = H1();
            in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.g) CollectionsKt.firstOrNull(I1().V3());
            if (gVar == null || (strE = gVar.e()) == null) {
                strE = "";
            }
            String str2 = strE;
            String strE1 = E1();
            PopupPosition popupPositionC = hVar.c();
            boolean zL1 = L1();
            AnalyticsData analyticsDataC2 = C1();
            aVarH1.f(str2, strE1, popupPositionC, map, zL1, analyticsDataC2 != null ? analyticsDataC2.getContext() : null);
        }
    }

    public final void O1() {
        View view;
        com.facebook.appevents.cloudbridge.c m2Var;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (((w1) t1()).G.getParent() == null || !(((w1) t1()).G.getParent() instanceof View)) {
                view = null;
            } else {
                Object parent = ((w1) t1()).G.getParent();
                parent.getClass();
                view = (View) parent;
            }
            if (view != null) {
                com.facebook.appevents.c.b0(activity.getWindow(), false);
                if (Build.VERSION.SDK_INT <= 30) {
                    activity.getWindow().getDecorView().setSystemUiVisibility(5122);
                } else {
                    Window window = activity.getWindow();
                    androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(view);
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 35) {
                        m2Var = new o2(window, vVar);
                    } else if (i2 >= 30) {
                        m2Var = new n2(window, vVar);
                    } else {
                        m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
                    }
                    m2Var.y();
                    m2Var.e0();
                }
            }
        }
        in.swiggy.android.feature.homevideopopup.b bVar = this.y1;
        if (bVar != null) {
            ((HomeActivity) bVar).w1().M.setVisibility(0);
        }
    }

    public final void P1() {
        Window window;
        FragmentManager supportFragmentManager;
        q1 q1VarBeginTransaction;
        in.swiggy.android.instamart.utils.g gVar = this.c0;
        if (gVar == null) {
            Intrinsics.l("videoPopupUtils");
            throw null;
        }
        gVar.b();
        U1();
        FragmentActivity activity = getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null && (q1VarBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
            q1VarBeginTransaction.i(this);
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
        F1().edit().remove("deeplink_type");
        if (this.Z1) {
            in.swiggy.android.overlay.handler.b bVar = this.Y;
            if (bVar == null) {
                Intrinsics.l("overlayUseCase");
                throw null;
            }
            in.swiggy.android.overlay.data.g gVar2 = new in.swiggy.android.overlay.data.g(OverlayType.FLOATING_VIDEO_OVERLAY, OverlayRemovalState.ALL_SCREENS);
            String str = in.swiggy.android.overlay.handler.b.f61314k;
            bVar.a(gVar2, false);
        }
        if (activity instanceof HomeActivity) {
            w wVarV1 = ((HomeActivity) activity).v1();
            wVarV1.D4 = false;
            wVarV1.D5();
        }
        FragmentActivity activity2 = getActivity();
        HomeActivity homeActivity = activity2 instanceof HomeActivity ? (HomeActivity) activity2 : null;
        if (homeActivity != null && (window = homeActivity.getWindow()) != null) {
            com.facebook.appevents.c.b0(window, false);
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
        }
        this.X1 = null;
    }

    public final void Q1() {
        I1().S3().f(true);
        I1().d4().f(false);
        I1().R3().f(true);
        FrameLayout frameLayout = ((w1) t1()).J;
        frameLayout.getClass();
        androidx.work.impl.utils.a.f(frameLayout, false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0035  */
    public final void R1(boolean z) {
        String str;
        int width;
        int height;
        int iB1;
        int i2;
        int i3;
        q qVar = new q();
        qVar.g(((w1) t1()).G);
        int id = ((w1) t1()).z.getId();
        if (z) {
            str = "9:16";
        } else {
            Boolean bool = (Boolean) this.c1.getF87262a();
            bool.getClass();
            if (com.facebook.appevents.j.C(bool)) {
                str = "9:20";
            } else {
                str = this.h2;
                if (str == null) {
                    try {
                        Object parent = ((w1) t1()).G.getParent();
                        View view = parent instanceof View ? (View) parent : null;
                        if (view != null) {
                            width = view.getWidth();
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar = this.W;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            width = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().f12685c).widthPixels;
                        }
                        if (view != null) {
                            height = view.getHeight();
                        } else {
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = this.W;
                            if (cVar2 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            height = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u().f12685c).heightPixels;
                        }
                        if (width <= 0 || height <= 0 || (iB1 = B1(width, height)) <= 0 || (i2 = width / iB1) >= (i3 = height / iB1)) {
                            str = "9:20";
                        } else {
                            str = i2 + ":" + i3;
                            this.h2 = str;
                        }
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("FloatingVideoFragment", e2);
                    }
                }
            }
        }
        qVar.v(id, str);
        qVar.b(((w1) t1()).G);
    }

    public final void S1(String str) {
        if (I1().d4().b) {
            z.a(((w1) t1()).G, new androidx.transition.g());
            I1().n4(str, this.f2, new FloatingVideoFragment$showCtaIfRequired$1(this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008c  */
    public final void T1() {
        boolean z;
        ObservableBoolean observableBooleanT3 = I1().T3();
        int i2 = 0;
        if (!I1().i4() || I1().b4().e().isEmpty() || ((in.swiggy.android.tejas.feature.home.model.pageconfig.g) I1().b4().e().get(0)).b() == null) {
            z = false;
        } else {
            CTA ctaB = ((in.swiggy.android.tejas.feature.home.model.pageconfig.g) I1().b4().e().get(0)).b();
            String text = ctaB != null ? ctaB.getText() : null;
            if (text == null || text.length() == 0) {
                z = false;
            } else {
                I1().n4(((in.swiggy.android.tejas.feature.home.model.pageconfig.g) I1().b4().e().get(0)).e(), this.f2, new FloatingVideoFragment$shouldShowCTA$1(this));
                z = true;
            }
        }
        observableBooleanT3.f(z);
        if (this.C1 != null) {
            return;
        }
        f fVar = new f(this, i2);
        this.C1 = fVar;
        I1().a4().z(fVar);
    }

    public final void U1() {
        View view;
        com.facebook.appevents.cloudbridge.c m2Var;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (((w1) t1()).G.getParent() == null || !(((w1) t1()).G.getParent() instanceof View)) {
            view = null;
        } else {
            Object parent = ((w1) t1()).G.getParent();
            parent.getClass();
            view = (View) parent;
        }
        if (view != null) {
            com.facebook.appevents.c.b0(activity.getWindow(), true);
            Window window = activity.getWindow();
            androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(view);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.f0();
            m2Var.Y(true);
            m2Var.Z(true);
        }
    }

    public final void V1() {
        Handler handler = this.Q;
        d dVar = this.p2;
        handler.removeCallbacks(dVar);
        if (!isAdded() || getView() == null) {
            return;
        }
        LinearLayout linearLayout = ((w1) t1()).E;
        linearLayout.getClass();
        if (linearLayout.getVisibility() == 0) {
            in.swiggy.android.feature.homevideopopup.d dVar2 = this.g1;
            if (dVar2 == null) {
                Intrinsics.l("mediaPlayerWrapper");
                throw null;
            }
            String strA = dVar2.a();
            if (strA == null) {
                strA = "";
            }
            r rVar = this.P;
            if (rVar == null) {
                Intrinsics.l("player");
                throw null;
            }
            int iQ0 = (int) rVar.q0();
            r rVar2 = this.P;
            if (rVar2 == null) {
                Intrinsics.l("player");
                throw null;
            }
            this.e1.b(iQ0, (int) rVar2.getDuration(), strA, false);
            r rVar3 = this.P;
            if (rVar3 == null) {
                Intrinsics.l("player");
                throw null;
            }
            if (rVar3.a0()) {
                handler.postDelayed(dVar, 16L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        if (!(context instanceof in.swiggy.android.feature.homevideopopup.b)) {
            throw new ClassCastException("Attached Activity should implement OnPopupExpandListener");
        }
        this.y1 = (in.swiggy.android.feature.homevideopopup.b) context;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.y1 = null;
        r rVar = this.P;
        if (rVar != null) {
            if (rVar == null) {
                Intrinsics.l("player");
                throw null;
            }
            rVar.release();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        g gVar;
        this.Q.removeCallbacks(this.p2);
        this.m2.removeCallbacksAndMessages(null);
        r rVar = this.P;
        if (rVar != null && (gVar = this.V1) != null) {
            rVar.l(gVar);
        }
        this.V1 = null;
        f fVar = this.C1;
        if (fVar != null) {
            I1().a4().y3(fVar);
        }
        f fVar2 = this.T1;
        if (fVar2 != null) {
            I1().d4().y3(fVar2);
        }
        f fVar3 = this.U1;
        if (fVar3 != null) {
            I1().X3().y3(fVar3);
        }
        this.C1 = null;
        this.T1 = null;
        this.U1 = null;
        this.A1 = false;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        ConstraintLayout constraintLayout = ((w1) t1()).G;
        constraintLayout.getClass();
        if (constraintLayout.getVisibility() == 0) {
            z1(false, VideoEndReason.NONE);
            return;
        }
        in.swiggy.android.instamart.utils.g gVar = this.c0;
        if (gVar != null) {
            gVar.a();
        } else {
            Intrinsics.l("videoPopupUtils");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar;
        String string;
        String string2;
        Object objB;
        String string3;
        Object objB2;
        view.getClass();
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (string3 = arguments.getString("video_data")) == null) {
            hVar = null;
        } else {
            try {
                in.swiggy.android.commons.utils.gson.c cVarU = m.u();
                cVarU.getClass();
                objB2 = cVarU.b(string3, new TypeToken<in.swiggy.android.tejas.feature.home.model.pageconfig.h>() { // from class: in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$onViewCreated$$inlined$toClass$1
                }.getType());
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l("Extension", th);
                objB2 = null;
            }
            hVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.h) objB2;
        }
        this.Y1 = hVar;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("arg_bl")) != null) {
            try {
                in.swiggy.android.commons.utils.gson.c cVarU2 = m.u();
                cVarU2.getClass();
                objB = cVarU2.b(string2, new TypeToken<BusinessLine>() { // from class: in.swiggy.android.feature.homevideopopup.ui.FloatingVideoFragment$onViewCreated$$inlined$toClass$2
                }.getType());
            } catch (Throwable th2) {
                in.swiggy.android.commons.utils.w.l("Extension", th2);
                objB = null;
            }
            BusinessLine businessLine = (BusinessLine) objB;
            if (businessLine != null) {
                this.f2 = businessLine;
            }
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("arg_screen_name")) != null) {
            this.g2 = string;
        }
        if (this.Y1 == null || bundle != null) {
            P1();
            return;
        }
        I1().W3().observe(getViewLifecycleOwner(), new in.swiggy.android.activities.l(21, new a(this)));
        in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar2 = this.Y1;
        if (hVar2 != null) {
            I1().j4(hVar2);
        }
        ObservableBoolean observableBooleanX3 = I1().X3();
        String string4 = F1().getString("android_video_audio_enabled", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string4 == null) {
            string4 = "";
        }
        observableBooleanX3.f(com.facebook.appevents.j.O(string4, false));
        I1().l4(System.currentTimeMillis());
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FloatingVideoFragment$setPopupStateListeners$1(this, null), 3);
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new FloatingVideoFragment$setPopupStateListeners$2(this, null), 3);
        if (this.T1 == null) {
            f fVar = new f(this, 1);
            this.T1 = fVar;
            I1().d4().z(fVar);
        }
        if (this.U1 == null) {
            f fVar2 = new f(this, 2);
            this.U1 = fVar2;
            I1().X3().z(fVar2);
        }
        if (L1()) {
            y yVar = this.p0;
            if (yVar == null) {
                Intrinsics.l("cart");
                throw null;
            }
            e0 cart = yVar.getCart();
            c0 c0Var = cart instanceof c0 ? (c0) cart : null;
            List list = c0Var != null ? c0Var.a().b : null;
            I1().e4().f((list == null || list.isEmpty()) ? getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_60dp) : getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_110dp));
        }
    }

    @Keep
    @SuppressLint({"ObjectAnimatorBinding"})
    public final void setPopupPosition(int x, int y) {
        ((w1) t1()).G.setX(x);
        ((w1) t1()).G.setY(y);
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final int u1() {
        return in.swiggy.android.commonapp.i.fragment_floating_video;
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.DataBindingFragment
    public final Object v1() {
        return I1();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0110  */
    public final void z1(boolean z, VideoEndReason videoEndReason) {
        AnalyticsData analyticsDataA;
        String str;
        Map<String, String> extraData;
        Map<String, String> extraData2;
        List listE;
        Object next;
        Window window;
        Window window2;
        View decorView;
        Window window3;
        Window window4;
        videoEndReason.getClass();
        ((w1) t1()).f10142e.setKeepScreenOn(false);
        this.Q.removeCallbacks(this.p2);
        in.swiggy.android.feature.homevideopopup.b bVar = this.y1;
        if (bVar != null) {
            ((HomeActivity) bVar).w1().M.setVisibility(8);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window4 = activity.getWindow()) != null) {
            window4.clearFlags(512);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (window3 = activity2.getWindow()) != null) {
            window3.clearFlags(1024);
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (window2 = activity3.getWindow()) != null && (decorView = window2.getDecorView()) != null) {
            decorView.setSystemUiVisibility(this.p1);
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 != null && (window = activity4.getWindow()) != null) {
            window.setStatusBarColor(this.x1);
        }
        if (this.P != null) {
            if ((videoEndReason != VideoEndReason.NONE || L1()) && M1()) {
                Iterator it = I1().b4().e().iterator();
                while (it.hasNext()) {
                    String strH = ((in.swiggy.android.tejas.feature.home.model.pageconfig.g) it.next()).h();
                    in.swiggy.android.feature.homevideopopup.d dVar = this.g1;
                    if (dVar == null) {
                        Intrinsics.l("mediaPlayerWrapper");
                        throw null;
                    }
                    if (Intrinsics.e(strH, dVar.a())) {
                        break;
                    }
                }
                Long lValueOf = L1() ? Long.valueOf(System.currentTimeMillis() - I1().Y3()) : null;
                in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar = this.Y1;
                if (hVar == null || (listE = hVar.e()) == null) {
                    analyticsDataA = null;
                } else {
                    Iterator it2 = listE.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.e(((in.swiggy.android.tejas.feature.home.model.pageconfig.g) next).h(), this.X1));
                    in.swiggy.android.tejas.feature.home.model.pageconfig.g gVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.g) next;
                    if (gVar != null) {
                        analyticsDataA = gVar.a();
                    } else {
                        analyticsDataA = null;
                    }
                }
                Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, I1().b4().getRequestId());
                Pair pair2 = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, J1());
                Pair pair3 = new Pair("Time_spend", String.valueOf(lValueOf));
                Pair pair4 = new Pair("End_reason", videoEndReason.getType());
                in.swiggy.android.feature.homevideopopup.d dVar2 = this.g1;
                if (dVar2 == null) {
                    Intrinsics.l("mediaPlayerWrapper");
                    throw null;
                }
                String strA = dVar2.a();
                if (strA == null) {
                    strA = "";
                }
                Map mapE = p0.e(pair, pair2, pair3, pair4, new Pair("video_id", strA));
                if (analyticsDataA != null && (extraData2 = analyticsDataA.getExtraData()) != null) {
                    mapE = p0.k(mapE, extraData2);
                }
                if (this.f2 == BusinessLine.Instamart) {
                    mapE = p0.l(mapE, new Pair("bl", "IM"));
                }
                AnalyticsData analyticsDataC1 = C1();
                if (analyticsDataC1 != null && (extraData = analyticsDataC1.getExtraData()) != null) {
                    mapE = p0.k(mapE, extraData);
                }
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVarH1 = H1();
                in.swiggy.android.feature.homevideopopup.d dVar3 = this.g1;
                if (dVar3 == null) {
                    Intrinsics.l("mediaPlayerWrapper");
                    throw null;
                }
                String strA2 = dVar3.a();
                if (strA2 == null) {
                    strA2 = "";
                }
                r rVar = this.P;
                if (rVar == null) {
                    Intrinsics.l("player");
                    throw null;
                }
                long jQ0 = rVar.q0();
                Map map = mapE;
                String strE1 = E1();
                boolean zL1 = L1();
                AnalyticsData analyticsDataC2 = C1();
                aVarH1.g(strA2, videoEndReason, jQ0, map, strE1, zL1, analyticsDataC2 != null ? analyticsDataC2.getContext() : null);
                if (L1() && (str = this.X1) != null) {
                    I1().f4(str);
                }
            }
            try {
                r rVar2 = this.P;
                if (rVar2 == null) {
                    Intrinsics.l("player");
                    throw null;
                }
                rVar2.v(false);
                r rVar3 = this.P;
                if (rVar3 == null) {
                    Intrinsics.l("player");
                    throw null;
                }
                rVar3.m();
                r rVar4 = this.P;
                if (rVar4 == null) {
                    Intrinsics.l("player");
                    throw null;
                }
                rVar4.J(true);
                r rVar5 = this.P;
                if (rVar5 == null) {
                    Intrinsics.l("player");
                    throw null;
                }
                rVar5.release();
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("FloatingVideoFragment", e2);
            }
        }
        if (!z) {
            P1();
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = ((w1) t1()).G.animate().y(((w1) t1()).G.getBottom()).setDuration(500L).withEndAction(new d(this, 3));
        viewPropertyAnimatorWithEndAction.getClass();
        if (I1().d4().b) {
            viewPropertyAnimatorWithEndAction.setInterpolator(new DecelerateInterpolator());
        } else {
            viewPropertyAnimatorWithEndAction.setInterpolator(new AnticipateInterpolator());
        }
        viewPropertyAnimatorWithEndAction.start();
    }
}
