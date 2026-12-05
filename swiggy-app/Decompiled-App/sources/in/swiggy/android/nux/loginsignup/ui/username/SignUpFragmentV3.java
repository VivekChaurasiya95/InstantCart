package in.swiggy.android.nux.loginsignup.ui.username;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.i0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.constants.h;
import in.swiggy.android.nux.databinding.y;
import in.swiggy.android.nux.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/nux/loginsignup/ui/username/SignUpFragmentV3;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/nux/loginsignup/ui/username/f;", "Lin/swiggy/android/nux/databinding/y;", "Lin/swiggy/android/commonsFeature/b;", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SignUpFragmentV3 extends BaseFragment implements in.swiggy.android.commonsFeature.b {
    public static final /* synthetic */ int c1 = 0;
    public final androidx.activity.compose.internal.b A0;
    public final Lazy C0;
    public in.swiggy.android.nux.onboarding.services.c c0;
    public in.swiggy.android.nux.onboarding.services.interfaces.a p0;

    public SignUpFragmentV3() {
        super(g.signup_fragment_v3, q.a(f.class));
        this.A0 = new androidx.activity.compose.internal.b(this, 17);
        this.C0 = LazyKt.lazy(new c(this, 0));
    }

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        ComponentName componentName = requireActivity().getComponentName();
        componentName.getClass();
        return componentName;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "SignUpFragmentV3";
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        return (in.swiggy.android.tejas.network.c) this.C0.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        in.swiggy.android.analytics.gtm.b.d(h.a("SignUpFragmentV3"));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        i0 onBackPressedDispatcher;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((f) u1()).f4(arguments.getString("phoneNumber", null));
            ((f) u1()).g4(arguments.getString("previousScreenName", null));
            f fVar = (f) u1();
            in.swiggy.android.nux.loginsignup.g gVarA = com.facebook.appevents.f.A(this);
            fVar.e4(gVarA != null ? gVarA.t4() : false);
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.b(this.A0, this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        ((f) u1()).f57508a = getArguments();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.apputils.c.i(12, ((in.swiggy.android.dependencyconfig.d) v1()).a(), BusinessLine.Food)));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() throws JSONException {
        super.onResume();
        in.swiggy.android.analytics.gtm.b.d(h.a("SignUpFragmentV3"));
        ((f) u1()).h4();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        View currentFocus;
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            activity = null;
        }
        if (activity == null || (currentFocus = activity.getCurrentFocus()) == null) {
            return;
        }
        com.facebook.appevents.internal.e.E(getF30397e(), currentFocus);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.nux.onboarding.services.c cVar = this.c0;
        if (cVar == null) {
            Intrinsics.l("onboardingFragmentService");
            throw null;
        }
        in.swiggy.android.nux.onboarding.services.interfaces.a aVar = this.p0;
        if (aVar == null) {
            Intrinsics.l("onboardingBindingService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new com.facebook.applinks.c(cVar, aVar, viewLifecycleOwner, ((f) u1()).U3());
        ((y) t1()).z.setContent(new androidx.compose.runtime.internal.f(new a(this), true, 1912203059));
    }
}
