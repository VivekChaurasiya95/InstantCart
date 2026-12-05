package in.swiggy.android.doeventdetail.ui;

import android.R;
import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.activity.i0;
import androidx.appcompat.app.v;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o0;
import androidx.core.view.o2;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.card.MaterialCardView;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.activities.l;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.lottieloader.k;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.utils.g0;
import in.swiggy.android.view.DineoutToolbar;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/doeventdetail/ui/EventsDetailFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/doeventdetail/viewmodels/b;", "Lin/swiggy/android/doeventdetail/databinding/b;", "<init>", "()V", "androidx/camera/core/impl/utils/executor/i", "do-event-detail"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventsDetailFragment extends BaseFragment {
    public static final /* synthetic */ int A1 = 0;
    public k A0;
    public View C0;
    public in.swiggy.android.dinersone.navigation.d c0;
    public boolean c1;
    public g e1;
    public boolean g1;
    public in.swiggy.android.mvvm.services.k p0;
    public boolean p1;
    public androidx.core.splashscreen.b x1;
    public in.swiggy.android.commonsui.bindingadapters.b y1;

    public EventsDetailFragment() {
        super(in.swiggy.android.doeventdetail.f.fragment_event_detail, q.a(in.swiggy.android.doeventdetail.viewmodels.b.class));
    }

    public static final void A1(EventsDetailFragment eventsDetailFragment, View view, int i2, long j2, Interpolator interpolator) {
        if (view == null || i2 == 100) {
            return;
        }
        if (i2 < 1) {
            i2 = 1;
        }
        float f2 = i2 / 100.0f;
        view.setScaleX(f2);
        view.setScaleY(f2);
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(j2).setInterpolator(interpolator).start();
    }

    public static View D1(View view) {
        WeakHashMap weakHashMap = x0.f10008a;
        if (Intrinsics.e(o0.f(view), "edp_shared_image")) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            childAt.getClass();
            View viewD1 = D1(childAt);
            if (viewD1 != null) {
                return viewD1;
            }
        }
        return null;
    }

    public final void B1(boolean z) {
        if (getView() == null || !isAdded()) {
            return;
        }
        if (!z) {
            ConstraintLayout constraintLayout = ((in.swiggy.android.doeventdetail.databinding.b) t1()).K;
            constraintLayout.getClass();
            androidx.work.impl.utils.a.q(constraintLayout, false);
            ((in.swiggy.android.doeventdetail.databinding.b) t1()).K.animate().alpha(1.0f).setDuration(1000L).start();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new EventsDetailFragment$changeVisibilityOfTransitionPlaceholderViews$1(this, null), 3);
            return;
        }
        ConstraintLayout constraintLayout2 = ((in.swiggy.android.doeventdetail.databinding.b) t1()).K;
        constraintLayout2.getClass();
        constraintLayout2.setVisibility(4);
        ((in.swiggy.android.doeventdetail.databinding.b) t1()).K.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        AppCompatImageView appCompatImageView = ((in.swiggy.android.doeventdetail.databinding.b) t1()).C;
        appCompatImageView.getClass();
        androidx.work.impl.utils.a.q(appCompatImageView, false);
        ShimmerFrameLayout shimmerFrameLayout = ((in.swiggy.android.doeventdetail.databinding.b) t1()).y;
        shimmerFrameLayout.getClass();
        androidx.work.impl.utils.a.q(shimmerFrameLayout, false);
        ShimmerFrameLayout shimmerFrameLayout2 = ((in.swiggy.android.doeventdetail.databinding.b) t1()).z;
        shimmerFrameLayout2.getClass();
        androidx.work.impl.utils.a.q(shimmerFrameLayout2, false);
        ShimmerFrameLayout shimmerFrameLayout3 = ((in.swiggy.android.doeventdetail.databinding.b) t1()).A;
        shimmerFrameLayout3.getClass();
        androidx.work.impl.utils.a.q(shimmerFrameLayout3, false);
    }

    public final void C1(View view) {
        ViewTreeObserver viewTreeObserver;
        androidx.core.splashscreen.b bVar = this.x1;
        if (bVar != null && view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            if (!viewTreeObserver.isAlive()) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(bVar);
            }
        }
        this.x1 = null;
        in.swiggy.android.commonsui.bindingadapters.b bVar2 = this.y1;
        if (bVar2 != null && view != null) {
            view.removeCallbacks(bVar2);
        }
        this.y1 = null;
    }

    public final boolean E1() {
        d0 d0Var = ((in.swiggy.android.doeventdetail.viewmodels.b) u1()).O;
        if (d0Var != null) {
            return s.w(d0Var.e(BusinessLine.Events, null, ((in.swiggy.android.doeventdetail.viewmodels.b) u1()).z));
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    public final void F1(String str) {
        ((in.swiggy.android.doeventdetail.viewmodels.b) u1()).g4(str);
    }

    public final void H1() {
        if (this.p1) {
            return;
        }
        this.p1 = true;
        C1(getView());
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startPostponedEnterTransition();
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.facebook.appevents.cloudbridge.c m2Var;
        com.facebook.appevents.cloudbridge.c m2Var2;
        layoutInflater.getClass();
        d0 d0Var = ((in.swiggy.android.doeventdetail.viewmodels.b) u1()).O;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        String str = ((in.swiggy.android.doeventdetail.viewmodels.b) u1()).z;
        BusinessLine businessLine = BusinessLine.Events;
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), d0.d(d0Var, str, businessLine)));
        in.swiggy.android.doeventdetail.viewmodels.b bVar = (in.swiggy.android.doeventdetail.viewmodels.b) u1();
        d0 d0Var2 = bVar.O;
        if (d0Var2 == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        boolean zW = s.w(d0Var2.e(businessLine, null, bVar.z));
        Context context = getContext();
        context.getClass();
        boolean zHasExtra = ((Activity) context).getIntent().hasExtra("EDP_SHARED_VIEWS_IMAGE_URL");
        this.g1 = zHasExtra;
        String str2 = "";
        if (zHasExtra) {
            this.p1 = false;
            Context context2 = getContext();
            context2.getClass();
            ((Activity) context2).postponeEnterTransition();
            Context context3 = getContext();
            context3.getClass();
            String stringExtra = ((Activity) context3).getIntent().getStringExtra("EDP_SHARED_VIEWS_IMAGE_URL");
            in.swiggy.android.doeventdetail.viewmodels.b bVar2 = (in.swiggy.android.doeventdetail.viewmodels.b) u1();
            if (stringExtra == null) {
                stringExtra = "";
            }
            bVar2.getClass();
            bVar2.W1 = stringExtra;
            ((in.swiggy.android.doeventdetail.viewmodels.b) u1()).getClass();
            ((in.swiggy.android.doeventdetail.viewmodels.b) u1()).X1.f(true);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            androidx.camera.camera2.internal.compat.a.a(activity, zW);
            if (zW) {
                Window window = activity.getWindow();
                View decorView = window != null ? window.getDecorView() : null;
                if (window != null && decorView != null) {
                    v vVar = new v(decorView);
                    int i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 35) {
                        m2Var2 = new o2(window, vVar);
                    } else if (i2 >= 30) {
                        m2Var2 = new n2(window, vVar);
                    } else {
                        m2Var2 = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
                    }
                    m2Var2.B();
                    m2Var2.Z(false);
                }
            } else {
                Window window2 = activity.getWindow();
                View decorView2 = window2 != null ? window2.getDecorView() : null;
                if (window2 != null && decorView2 != null) {
                    v vVar2 = new v(decorView2);
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 >= 35) {
                        m2Var = new o2(window2, vVar2);
                    } else if (i3 >= 30) {
                        m2Var = new n2(window2, vVar2);
                    } else {
                        m2Var = i3 >= 26 ? new m2(window2, vVar2) : new l2(window2, vVar2);
                    }
                    m2Var.B();
                    m2Var.Z(true);
                }
            }
        }
        in.swiggy.android.doeventdetail.viewmodels.b bVar3 = (in.swiggy.android.doeventdetail.viewmodels.b) u1();
        Bundle arguments = getArguments();
        bVar3.getClass();
        if (arguments != null) {
            String strValueOf = String.valueOf(arguments.getString("deeplink"));
            try {
                Uri uri = Uri.parse(strValueOf);
                List<String> pathSegments = uri.getPathSegments();
                pathSegments.getClass();
                String str3 = (String) CollectionsKt.W(0, pathSegments);
                if (str3 == null) {
                    str3 = "";
                }
                bVar3.c1 = str3;
                List<String> pathSegments2 = uri.getPathSegments();
                pathSegments2.getClass();
                String str4 = (String) CollectionsKt.W(1, pathSegments2);
                if (str4 != null) {
                    str2 = str4;
                }
                bVar3.C0 = str2;
                bVar3.g1 = uri.getBooleanQueryParameter("showLoaderV2", false);
                if (bVar3.C0.length() == 0) {
                    in.swiggy.android.analytics.newrelic.b bVar4 = bVar3.f46724j;
                    if (bVar4 == null) {
                        Intrinsics.l("newrelicUtils");
                        throw null;
                    }
                    bVar4.a("eid_missing_exception", p0.g(new Pair("screen_name", bVar3.z), new Pair("eventDeeplink", strValueOf)));
                }
                bVar3.g4(strValueOf);
            } catch (Exception e2) {
                w.l(in.swiggy.android.doeventdetail.viewmodels.b.Z1, e2);
            }
        }
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        if (this.g1) {
            H1();
        } else {
            C1(getView());
        }
        super.onDestroyView();
        g gVar = this.e1;
        if (gVar != null) {
            ((in.swiggy.android.doeventdetail.viewmodels.b) u1()).X1.y3(gVar);
            this.e1 = null;
        }
        this.C0 = null;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            activity = null;
        }
        if (activity != null) {
            activity.setEnterSharedElementCallback((SharedElementCallback) null);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        final EventsDetailFragment eventsDetailFragment;
        view.getClass();
        super.onViewCreated(view, bundle);
        try {
            kotlin.k kVar = Result.b;
            MaterialCardView materialCardView = ((in.swiggy.android.doeventdetail.databinding.b) t1()).H;
            materialCardView.getClass();
            ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = (int) in.swiggy.android.menupage.fragment.g.j(56.0f, getContext());
            materialCardView.setLayoutParams(eVar);
            final int i2 = 1;
            if (this.g1) {
                Context context = getContext();
                context.getClass();
                Intent intent = ((Activity) context).getIntent();
                if (getResources().getBoolean(in.swiggy.android.doeventdetail.b.edp_transition_enabled)) {
                    long integer = getResources().getInteger(in.swiggy.android.doeventdetail.e.edp_transition_duration_ms);
                    if (intent != null) {
                        integer = intent.getLongExtra("EXTRA_EDP_TRANSITION_DURATION_MS", integer);
                    }
                    long j2 = integer;
                    int intExtra = intent != null ? intent.getIntExtra("EXTRA_EDP_TRANSITION_ENTER_SCALE_PERCENT", getResources().getInteger(in.swiggy.android.doeventdetail.e.edp_transition_enter_scale_percent)) : getResources().getInteger(in.swiggy.android.doeventdetail.e.edp_transition_enter_scale_percent);
                    int intExtra2 = intent != null ? intent.getIntExtra("EXTRA_EDP_TRANSITION_RETURN_SCALE_PERCENT", getResources().getInteger(in.swiggy.android.doeventdetail.e.edp_transition_return_scale_percent)) : getResources().getInteger(in.swiggy.android.doeventdetail.e.edp_transition_return_scale_percent);
                    Transition transitionInflateTransition = TransitionInflater.from(getContext()).inflateTransition(in.swiggy.android.doeventdetail.g.edp_shared_element);
                    transitionInflateTransition.setDuration(j2);
                    Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(getContext(), R.interpolator.fast_out_slow_in);
                    Transition transitionClone = transitionInflateTransition.clone();
                    transitionClone.setDuration(j2);
                    transitionInflateTransition.setInterpolator(interpolatorLoadInterpolator);
                    transitionClone.setInterpolator(interpolatorLoadInterpolator);
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        androidx.core.app.d.w(activity, new h(this));
                    }
                    eventsDetailFragment = this;
                    transitionInflateTransition.addListener(new i(eventsDetailFragment, intExtra, j2, interpolatorLoadInterpolator, 0));
                    transitionClone.addListener(new i(eventsDetailFragment, intExtra2, j2, interpolatorLoadInterpolator, 1));
                    Context context2 = eventsDetailFragment.getContext();
                    context2.getClass();
                    ((Activity) context2).getWindow().setSharedElementEnterTransition(transitionInflateTransition);
                    Context context3 = eventsDetailFragment.getContext();
                    context3.getClass();
                    ((Activity) context3).getWindow().setSharedElementReturnTransition(transitionClone);
                    Context context4 = eventsDetailFragment.getContext();
                    context4.getClass();
                    ((Activity) context4).getWindow().setAllowEnterTransitionOverlap(true);
                    Context context5 = eventsDetailFragment.getContext();
                    context5.getClass();
                    ((Activity) context5).getWindow().setAllowReturnTransitionOverlap(true);
                } else {
                    eventsDetailFragment = this;
                }
                ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).K.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                ConstraintLayout constraintLayout = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).K;
                constraintLayout.getClass();
                constraintLayout.setVisibility(4);
            } else {
                eventsDetailFragment = this;
            }
            ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).Z(((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).S3());
            final int i3 = 0;
            ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).S3().f47370e.observe(eventsDetailFragment.getViewLifecycleOwner(), new l(18, new c(eventsDetailFragment, i3)));
            in.swiggy.android.dinersone.navigation.d dVar = eventsDetailFragment.c0;
            if (dVar == null) {
                Intrinsics.l("dineoutNavigator");
                throw null;
            }
            LifecycleOwner viewLifecycleOwner = eventsDetailFragment.getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            FragmentActivity activity2 = eventsDetailFragment.getActivity();
            in.swiggy.android.discovery.services.d dVar2 = ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).E;
            if (dVar2 == null) {
                Intrinsics.l("dineoutRestaurantNavigationService");
                throw null;
            }
            c cVar = new c(eventsDetailFragment, i2);
            dVar.f41567c = viewLifecycleOwner;
            dVar.f41568d = activity2;
            dVar.f41569e = dVar2;
            dVar.f41570f = cVar;
            in.swiggy.android.dinersone.navigation.d dVar3 = eventsDetailFragment.c0;
            if (dVar3 == null) {
                Intrinsics.l("dineoutNavigator");
                throw null;
            }
            dVar3.b();
            in.swiggy.android.dinersone.navigation.d dVar4 = eventsDetailFragment.c0;
            if (dVar4 == null) {
                Intrinsics.l("dineoutNavigator");
                throw null;
            }
            p pVar = ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).F;
            if (pVar == null) {
                Intrinsics.l("clickActionNavigationService");
                throw null;
            }
            dVar4.a(pVar.f());
            boolean zE1 = eventsDetailFragment.E1();
            in.swiggy.android.dinersone.navigation.d dVar5 = eventsDetailFragment.c0;
            if (dVar5 == null) {
                Intrinsics.l("dineoutNavigator");
                throw null;
            }
            final int i4 = 2;
            t tVar = new t(dVar5, new Function0(eventsDetailFragment) { // from class: in.swiggy.android.doeventdetail.ui.d
                public final /* synthetic */ EventsDetailFragment b;

                {
                    this.b = eventsDetailFragment;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i2;
                    EventsDetailFragment eventsDetailFragment2 = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = EventsDetailFragment.A1;
                            return new in.swiggy.android.dinersone.ui.scenes.d(eventsDetailFragment2, 1);
                        case 1:
                            int i7 = EventsDetailFragment.A1;
                            return (String) ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment2.u1()).p0.b;
                        default:
                            int i8 = EventsDetailFragment.A1;
                            in.swiggy.android.doeventdetail.viewmodels.b bVar = (in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment2.u1();
                            in.swiggy.android.analytics.interfaces.a aVar = bVar.J;
                            if (aVar == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarF = aVar.f(bVar.c0, bVar.z, "entity_info_masthead", FirebaseAnalytics.Event.SHARE, JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("eid", bVar.C0))));
                            in.swiggy.android.analytics.interfaces.a aVar2 = bVar.J;
                            if (aVar2 != null) {
                                aVar2.d(cVarF);
                                return Unit.f87273a;
                            }
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                    }
                }
            }, new Function0(eventsDetailFragment) { // from class: in.swiggy.android.doeventdetail.ui.d
                public final /* synthetic */ EventsDetailFragment b;

                {
                    this.b = eventsDetailFragment;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    EventsDetailFragment eventsDetailFragment2 = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = EventsDetailFragment.A1;
                            return new in.swiggy.android.dinersone.ui.scenes.d(eventsDetailFragment2, 1);
                        case 1:
                            int i7 = EventsDetailFragment.A1;
                            return (String) ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment2.u1()).p0.b;
                        default:
                            int i8 = EventsDetailFragment.A1;
                            in.swiggy.android.doeventdetail.viewmodels.b bVar = (in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment2.u1();
                            in.swiggy.android.analytics.interfaces.a aVar = bVar.J;
                            if (aVar == null) {
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                            }
                            in.swiggy.android.analytics.gtm.c cVarF = aVar.f(bVar.c0, bVar.z, "entity_info_masthead", FirebaseAnalytics.Event.SHARE, JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("eid", bVar.C0))));
                            in.swiggy.android.analytics.interfaces.a aVar2 = bVar.J;
                            if (aVar2 != null) {
                                aVar2.d(cVarF);
                                return Unit.f87273a;
                            }
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                    }
                }
            }, 13);
            DineoutToolbar dineoutToolbar = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).N;
            dineoutToolbar.getClass();
            a aVar = new a(5);
            aVar.b = dineoutToolbar;
            aVar.m(new View.OnClickListener(eventsDetailFragment) { // from class: in.swiggy.android.doeventdetail.ui.e
                public final /* synthetic */ EventsDetailFragment b;

                {
                    this.b = eventsDetailFragment;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    i0 onBackPressedDispatcher;
                    i0 onBackPressedDispatcher2;
                    int i5 = i3;
                    EventsDetailFragment eventsDetailFragment2 = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = EventsDetailFragment.A1;
                            FragmentActivity activity3 = eventsDetailFragment2.getActivity();
                            if (activity3 != null && (onBackPressedDispatcher = activity3.getOnBackPressedDispatcher()) != null) {
                                onBackPressedDispatcher.c();
                                break;
                            }
                            break;
                        default:
                            int i7 = EventsDetailFragment.A1;
                            FragmentActivity activity4 = eventsDetailFragment2.getActivity();
                            if (activity4 != null && (onBackPressedDispatcher2 = activity4.getOnBackPressedDispatcher()) != null) {
                                onBackPressedDispatcher2.c();
                                break;
                            }
                            break;
                    }
                }
            });
            aVar.p(new f(tVar, i3));
            aVar.y(zE1);
            aVar.o(false);
            DineoutToolbar dineoutToolbar2 = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).I;
            dineoutToolbar2.getClass();
            a aVar2 = new a(5);
            aVar2.b = dineoutToolbar2;
            aVar2.m(new View.OnClickListener(eventsDetailFragment) { // from class: in.swiggy.android.doeventdetail.ui.e
                public final /* synthetic */ EventsDetailFragment b;

                {
                    this.b = eventsDetailFragment;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    i0 onBackPressedDispatcher;
                    i0 onBackPressedDispatcher2;
                    int i5 = i2;
                    EventsDetailFragment eventsDetailFragment2 = this.b;
                    switch (i5) {
                        case 0:
                            int i6 = EventsDetailFragment.A1;
                            FragmentActivity activity3 = eventsDetailFragment2.getActivity();
                            if (activity3 != null && (onBackPressedDispatcher = activity3.getOnBackPressedDispatcher()) != null) {
                                onBackPressedDispatcher.c();
                                break;
                            }
                            break;
                        default:
                            int i7 = EventsDetailFragment.A1;
                            FragmentActivity activity4 = eventsDetailFragment2.getActivity();
                            if (activity4 != null && (onBackPressedDispatcher2 = activity4.getOnBackPressedDispatcher()) != null) {
                                onBackPressedDispatcher2.c();
                                break;
                            }
                            break;
                    }
                }
            });
            aVar2.p(new f(tVar, i2));
            aVar2.y(zE1);
            aVar2.x(zE1);
            aVar2.o(false);
            boolean zE2 = eventsDetailFragment.E1();
            int i5 = zE2 ? -16777216 : -1;
            LayoutInflater.Factory activity3 = eventsDetailFragment.getActivity();
            g0 g0Var = activity3 instanceof g0 ? (g0) activity3 : null;
            if (g0Var != null) {
                g0Var.a(i5, zE2);
            }
            if (!eventsDetailFragment.E1()) {
                ConstraintLayout constraintLayout2 = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).K;
                in.swiggy.android.mvvm.services.k kVar2 = eventsDetailFragment.p0;
                if (kVar2 == null) {
                    Intrinsics.l("resourceService");
                    throw null;
                }
                constraintLayout2.setBackgroundColor(kVar2.a(in.swiggy.android.doeventdetail.c.rdp_page_grey));
            }
            if (((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).g1) {
                ScreenName screenName = ScreenName.SCENES_THEME_LANDING;
                k kVar3 = eventsDetailFragment.A0;
                if (kVar3 == null) {
                    Intrinsics.l("lottieLoaderFactory");
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVarA = kVar3.a(screenName, 0, new Function0(eventsDetailFragment) { // from class: in.swiggy.android.doeventdetail.ui.d
                    public final /* synthetic */ EventsDetailFragment b;

                    {
                        this.b = eventsDetailFragment;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i3;
                        EventsDetailFragment eventsDetailFragment2 = this.b;
                        switch (i6) {
                            case 0:
                                int i7 = EventsDetailFragment.A1;
                                return new in.swiggy.android.dinersone.ui.scenes.d(eventsDetailFragment2, 1);
                            case 1:
                                int i8 = EventsDetailFragment.A1;
                                return (String) ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment2.u1()).p0.b;
                            default:
                                int i9 = EventsDetailFragment.A1;
                                in.swiggy.android.doeventdetail.viewmodels.b bVar = (in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment2.u1();
                                in.swiggy.android.analytics.interfaces.a aVar3 = bVar.J;
                                if (aVar3 == null) {
                                    Intrinsics.l("mSwiggyEventHandler");
                                    throw null;
                                }
                                in.swiggy.android.analytics.gtm.c cVarF = aVar3.f(bVar.c0, bVar.z, "entity_info_masthead", FirebaseAnalytics.Event.SHARE, JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("eid", bVar.C0))));
                                in.swiggy.android.analytics.interfaces.a aVar4 = bVar.J;
                                if (aVar4 != null) {
                                    aVar4.d(cVarF);
                                    return Unit.f87273a;
                                }
                                Intrinsics.l("mSwiggyEventHandler");
                                throw null;
                        }
                    }
                });
                if (aVarA instanceof in.swiggy.android.lottieloader.l) {
                    in.swiggy.android.lottieloader.l lVar = (in.swiggy.android.lottieloader.l) aVarA;
                    lVar.init();
                    in.swiggy.android.doeventdetail.databinding.b bVar = (in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1();
                    bVar.a0(lVar);
                    in.swiggy.android.lottieloader.databinding.a aVar3 = bVar.B;
                    if (aVar3 != null) {
                        aVar3.j();
                    }
                    ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).init();
                } else {
                    FrameLayout frameLayout = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).x;
                    frameLayout.getClass();
                    androidx.work.impl.utils.a.f(frameLayout, false);
                }
            } else {
                FrameLayout frameLayout2 = ((in.swiggy.android.doeventdetail.databinding.b) eventsDetailFragment.t1()).x;
                frameLayout2.getClass();
                androidx.work.impl.utils.a.f(frameLayout2, false);
            }
            if (eventsDetailFragment.g1) {
                g gVar = new g(eventsDetailFragment);
                eventsDetailFragment.e1 = gVar;
                ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).X1.z(gVar);
                ((in.swiggy.android.doeventdetail.viewmodels.b) eventsDetailFragment.u1()).X1.b();
                View viewD1 = D1(view);
                if (viewD1 != null && viewD1.isLaidOut()) {
                    eventsDetailFragment.H1();
                    return;
                }
                androidx.core.splashscreen.b bVar2 = new androidx.core.splashscreen.b(i2, eventsDetailFragment, view);
                eventsDetailFragment.x1 = bVar2;
                view.getViewTreeObserver().addOnPreDrawListener(bVar2);
                in.swiggy.android.commonsui.bindingadapters.b bVar3 = new in.swiggy.android.commonsui.bindingadapters.b(19, eventsDetailFragment, view);
                eventsDetailFragment.y1 = bVar3;
                view.postDelayed(bVar3, 1000L);
            }
        } catch (Throwable th) {
            kotlin.k kVar4 = Result.b;
            new Result.Failure(th);
        }
    }
}
