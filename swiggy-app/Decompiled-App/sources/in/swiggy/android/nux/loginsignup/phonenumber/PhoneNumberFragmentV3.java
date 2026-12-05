package in.swiggy.android.nux.loginsignup.phonenumber;

import android.app.Activity;
import android.content.ComponentName;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.f0;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.r0;
import androidx.lifecycle.LifecycleOwner;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.nux.databinding.u;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/nux/loginsignup/phonenumber/PhoneNumberFragmentV3;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/nux/loginsignup/phonenumber/k;", "Lin/swiggy/android/nux/databinding/u;", "Lin/swiggy/android/commonsFeature/b;", "Lin/swiggy/android/nux/onboarding/utility/a;", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class PhoneNumberFragmentV3 extends BaseFragment implements in.swiggy.android.commonsFeature.b, in.swiggy.android.nux.onboarding.utility.a {
    public static final /* synthetic */ int y1 = 0;
    public in.swiggy.android.nux.onboarding.services.interfaces.a A0;
    public in.swiggy.android.commons.utils.contextservice.c C0;
    public final /* synthetic */ in.swiggy.android.nux.onboarding.utility.c c0;
    public in.swiggy.android.mvvm.services.k c1;
    public boolean e1;
    public in.swiggy.android.permission.gps.d g1;
    public in.swiggy.android.nux.onboarding.services.c p0;
    public final r0 p1;
    public final Lazy x1;

    public PhoneNumberFragmentV3() {
        super(in.swiggy.android.nux.g.phone_number_fragment_v3, q.a(k.class));
        this.c0 = new in.swiggy.android.nux.onboarding.utility.c();
        this.p1 = new r0(this, false, 3);
        this.x1 = LazyKt.lazy(new e(this, 0));
    }

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void C0(in.swiggy.android.nux.services.b bVar) {
        this.c0.f60910c = bVar;
    }

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void Z(Activity activity) {
        this.c0.Z(activity);
    }

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        ComponentName componentName = requireActivity().getComponentName();
        componentName.getClass();
        return componentName;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "PhoneNumberFragmentV3";
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        return (in.swiggy.android.tejas.network.c) this.x1.getF87262a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        activity.getClass();
        super.onAttach(activity);
        in.swiggy.android.analytics.gtm.b.d(in.swiggy.android.constants.h.a("PhoneNumberFragmentV3"));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.e1 = arguments.getBoolean("can_navigate_up", false);
        }
        requireActivity().getOnBackPressedDispatcher().b(this.p1, this);
        this.g1 = new in.swiggy.android.permission.gps.d(this, new PhoneNumberFragmentV3$initialiseGpsRequest$1(1, u1(), k.class, "handleGpsDeviceOnRequest", "handleGpsDeviceOnRequest(Z)V", 0));
        this.c0.a(this, new d(this, 0));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) v1()).a();
        appTypeA.getClass();
        if (BusinessLine.Instamart == null || com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() throws JSONException {
        super.onResume();
        in.swiggy.android.analytics.gtm.b.d(in.swiggy.android.constants.h.a("PhoneNumberFragmentV3"));
        k kVar = (k) u1();
        kVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("OnboardingFlowType", "ExpressOnboarding");
        kVar.S3().p(kVar.S3().f(9999, "onboarding-screen", "impression_new_onboarding_flow", "-", JSONObjectInstrumentation.toString(jSONObject)));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        k kVar = (k) u1();
        in.swiggy.android.nux.loginsignup.g gVarA = com.facebook.appevents.f.A(this);
        kVar.W = gVarA != null ? gVarA.t4() : false;
        in.swiggy.android.nux.onboarding.services.c cVar = this.p0;
        if (cVar == null) {
            Intrinsics.l("loginSignupFragmentService");
            throw null;
        }
        in.swiggy.android.nux.onboarding.services.interfaces.a aVar = this.A0;
        if (aVar == null) {
            Intrinsics.l("loginSinupBindingService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new com.facebook.applinks.c(cVar, aVar, viewLifecycleOwner, ((k) u1()).S);
        ((k) u1()).A.observe(getViewLifecycleOwner(), new androidx.navigation.fragment.j(2, new d(this, 1)));
        ComposeView composeView = ((u) t1()).E;
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new l(this, 2), true, 2038711759));
        if (this.e1) {
            ((k) u1()).c2.f(Boolean.TRUE);
            ((u) t1()).w.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.android.nux.loginsignup.phonenumber.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i2 = PhoneNumberFragmentV3.y1;
                    androidx.navigation.q qVarS = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.s(this.f60778a);
                    if (qVarS == null) {
                        qVarS.d();
                    } else {
                        NavigationController.navigateUp(qVarS);
                    }
                }
            });
        }
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.C0;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        in.swiggy.android.mvvm.services.k kVar2 = this.c1;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        if (com.facebook.appevents.internal.e.J(cVar2, kVar2, v1())) {
            ConstraintLayout constraintLayout = ((u) t1()).y;
            constraintLayout.getClass();
            in.swiggy.android.feature.logout.a.c(constraintLayout);
        } else {
            ConstraintLayout constraintLayout2 = ((u) t1()).y;
            constraintLayout2.getClass();
            f0 f0Var = new f0(constraintLayout2, 20);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(constraintLayout2, f0Var);
        }
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e("onboarding-screen", false));
    }

    @Override // in.swiggy.android.nux.onboarding.utility.a
    public final void v0(in.swiggy.android.nux.services.a aVar) {
        this.c0.f60911d = aVar;
    }
}
