package in.swiggy.android.nux.loginsignup.ui.otp;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.f0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import com.google.android.gms.common.api.Status;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.constants.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.databinding.p;
import in.swiggy.android.nux.g;
import in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1;
import in.swiggy.android.screenshotcapture.kit.c0;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/nux/loginsignup/ui/otp/OtpFragmentV3;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/nux/loginsignup/ui/otp/f;", "Lin/swiggy/android/nux/databinding/p;", "Lin/swiggy/android/commonsFeature/b;", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class OtpFragmentV3 extends BaseFragment implements in.swiggy.android.commonsFeature.b {
    public static final /* synthetic */ int y1 = 0;
    public in.swiggy.android.nux.onboarding.services.interfaces.a A0;
    public in.swiggy.android.commons.utils.contextservice.c C0;
    public final h1 c0;
    public k c1;
    public boolean e1;
    public final androidx.activity.compose.internal.b g1;
    public in.swiggy.android.nux.onboarding.services.c p0;
    public final OtpFragmentV3$smsRetrieverBroadcastReceiver$1 p1;
    public final Lazy x1;

    /* JADX WARN: Type inference failed for: r0v4, types: [in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3$smsRetrieverBroadcastReceiver$1] */
    public OtpFragmentV3() {
        super(g.fragment_otp_v3, q.a(f.class));
        this.c0 = t.p(Boolean.TRUE);
        this.g1 = new androidx.activity.compose.internal.b(this, 16);
        this.p1 = new BroadcastReceiver() { // from class: in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3$smsRetrieverBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                String strGroup;
                intent.getClass();
                if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction())) {
                    Bundle extras = intent.getExtras();
                    Object obj = extras != null ? extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS") : null;
                    Status status = obj instanceof Status ? (Status) obj : null;
                    Integer numValueOf = status != null ? Integer.valueOf(status.f20591a) : null;
                    if (numValueOf == null || numValueOf.intValue() != 0) {
                        if (numValueOf != null && numValueOf.intValue() == 15) {
                            w.l("OTPFragmentV3", new Exception("mSmsRetrievedReceiver Timeout"));
                            return;
                        }
                        return;
                    }
                    String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                    if (str != null) {
                        f fVar = (f) this.f60844a.u1();
                        fVar.getClass();
                        Matcher matcher = in.swiggy.android.repositories.saveablecontexts.f.W.matcher(str);
                        if (!matcher.find() || (strGroup = matcher.group(0)) == null) {
                            strGroup = "";
                        }
                        if (fVar.O.b(strGroup)) {
                            ((in.swiggy.android.repositories.saveablecontexts.f) fVar.b4()).l0(strGroup);
                            fVar.U = true;
                            fVar.d2.f(false);
                            ((w2) fVar.o2).setValue(Boolean.TRUE);
                            fVar.A4(strGroup);
                            n.w(ViewModelKt.getViewModelScope(fVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new OTPFragmentViewModel$readOtpFromSms$$inlined$delayOnIoThread$1(fVar, null), 2);
                        }
                    }
                }
            }
        };
        this.x1 = LazyKt.lazy(new c(this, 3));
    }

    public final void A1() {
        View currentFocus;
        ((w2) this.c0).setValue(Boolean.FALSE);
        if (getView() != null) {
            ((p) t1()).C.clearFocus();
            ((p) t1()).f10142e.clearFocus();
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return;
        }
        currentFocus.clearFocus();
    }

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        ComponentName componentName = requireActivity().getComponentName();
        componentName.getClass();
        return componentName;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "OTPFragmentV3";
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        return (in.swiggy.android.tejas.network.c) this.x1.getF87262a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        activity.getClass();
        super.onAttach(activity);
        in.swiggy.android.analytics.gtm.b.d(h.a("OTPFragmentV3"));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((f) u1()).B4(arguments.getString("phoneNumber", null));
            ((f) u1()).x4(arguments.getBoolean("international_number"));
            ((f) u1()).D4(arguments.getString("userEmail", null));
            ((f) u1()).E4(arguments.getString("userName", null));
            ((f) u1()).z4(arguments.getBoolean("isOtpModeWhatsapp", false));
            f fVar = (f) u1();
            arguments.getString("comingFrom", null);
            fVar.getClass();
            f fVar2 = (f) u1();
            in.swiggy.android.nux.loginsignup.g gVarA = com.facebook.appevents.f.A(this);
            fVar2.y4(gVarA != null ? gVarA.t4() : false);
        }
        requireActivity().getOnBackPressedDispatcher().b(this.g1, this);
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
        androidx.compose.ui.graphics.b.n(requireActivity(), this.p1, new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED"), 2);
        this.e1 = true;
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        A1();
        String str = in.swiggy.android.analytics.mixpanel.b.f30074a;
        in.swiggy.android.analytics.mixpanel.b.a(((p) t1()).G, "otp_phone_number");
        Set set = c0.f63332a;
        c0.a(((p) t1()).G);
        if (this.e1) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                activity = null;
            }
            if (activity != null) {
                activity.unregisterReceiver(this.p1);
            }
            this.e1 = false;
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        A1();
        super.onPause();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        in.swiggy.android.analytics.gtm.b.d(h.a("OTPFragmentV3"));
        ((f) u1()).N4();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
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
        new com.facebook.applinks.c(cVar, aVar, viewLifecycleOwner, ((f) u1()).Z3());
        final int i2 = 0;
        ((f) u1()).f4().observe(getViewLifecycleOwner(), new Observer(this) { // from class: in.swiggy.android.nux.loginsignup.ui.otp.b
            public final /* synthetic */ OtpFragmentV3 b;

            {
                this.b = this;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                int i3 = i2;
                OtpFragmentV3 otpFragmentV3 = this.b;
                Boolean bool = (Boolean) obj;
                switch (i3) {
                    case 0:
                        int i4 = OtpFragmentV3.y1;
                        if (!bool.booleanValue() && otpFragmentV3.e1) {
                            FragmentActivity activity = otpFragmentV3.getActivity();
                            if (activity == null) {
                                activity = null;
                            }
                            if (activity != null) {
                                activity.unregisterReceiver(otpFragmentV3.p1);
                            }
                            otpFragmentV3.e1 = false;
                            break;
                        }
                        break;
                    default:
                        int i5 = OtpFragmentV3.y1;
                        if (bool.booleanValue()) {
                            otpFragmentV3.A1();
                            androidx.navigation.q qVarS = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.s(otpFragmentV3);
                            if (qVarS != null) {
                                NavigationController.navigateUp(qVarS);
                            } else {
                                qVarS.d();
                            }
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        ((f) u1()).L4().observe(getViewLifecycleOwner(), new Observer(this) { // from class: in.swiggy.android.nux.loginsignup.ui.otp.b
            public final /* synthetic */ OtpFragmentV3 b;

            {
                this.b = this;
            }

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                int i4 = i3;
                OtpFragmentV3 otpFragmentV3 = this.b;
                Boolean bool = (Boolean) obj;
                switch (i4) {
                    case 0:
                        int i5 = OtpFragmentV3.y1;
                        if (!bool.booleanValue() && otpFragmentV3.e1) {
                            FragmentActivity activity = otpFragmentV3.getActivity();
                            if (activity == null) {
                                activity = null;
                            }
                            if (activity != null) {
                                activity.unregisterReceiver(otpFragmentV3.p1);
                            }
                            otpFragmentV3.e1 = false;
                            break;
                        }
                        break;
                    default:
                        int i6 = OtpFragmentV3.y1;
                        if (bool.booleanValue()) {
                            otpFragmentV3.A1();
                            androidx.navigation.q qVarS = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.s(otpFragmentV3);
                            if (qVarS != null) {
                                NavigationController.navigateUp(qVarS);
                            } else {
                                qVarS.d();
                            }
                        }
                        break;
                }
            }
        });
        ComposeView composeView = ((p) t1()).C;
        n2 n2Var = n2.f8101a;
        composeView.setViewCompositionStrategy(n2Var);
        composeView.setContent(new androidx.compose.runtime.internal.f(new e(this, ((f) u1()).e4(composeView.getResources().getDisplayMetrics().widthPixels), composeView, i2), true, 1323110376));
        ComposeView composeView2 = ((p) t1()).A;
        composeView2.setViewCompositionStrategy(n2Var);
        composeView2.setContent(new androidx.compose.runtime.internal.f(new d(this, i3), true, -828717281));
        ComposeView composeView3 = ((p) t1()).B;
        composeView3.setViewCompositionStrategy(n2Var);
        composeView3.setContent(new androidx.compose.runtime.internal.f(new d(this, 2), true, -397800480));
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.C0;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        k kVar = this.c1;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        if (com.facebook.appevents.internal.e.J(cVar2, kVar, v1())) {
            LinearLayout linearLayout = ((p) t1()).w;
            linearLayout.getClass();
            in.swiggy.android.feature.logout.a.c(linearLayout);
        } else {
            LinearLayout linearLayout2 = ((p) t1()).w;
            linearLayout2.getClass();
            f0 f0Var = new f0(linearLayout2, 20);
            WeakHashMap weakHashMap = x0.f10008a;
            o0.m(linearLayout2, f0Var);
        }
        DlsTextView dlsTextView = ((p) t1()).G;
        dlsTextView.post(new in.swiggy.android.imOverlay.ui.b(dlsTextView, 18));
    }
}
