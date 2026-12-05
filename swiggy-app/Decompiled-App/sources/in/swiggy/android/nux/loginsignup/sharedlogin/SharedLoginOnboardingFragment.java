package in.swiggy.android.nux.loginsignup.sharedlogin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.constants.h;
import in.swiggy.android.nux.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/nux/loginsignup/sharedlogin/SharedLoginOnboardingFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/nux/loginsignup/sharedlogin/f;", "Lin/swiggy/android/nux/databinding/r;", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SharedLoginOnboardingFragment extends BaseFragment {
    public static final /* synthetic */ int C0 = 0;
    public final androidx.activity.compose.internal.b A0;
    public in.swiggy.android.nux.onboarding.services.c c0;
    public in.swiggy.android.nux.onboarding.services.interfaces.a p0;

    public SharedLoginOnboardingFragment() {
        super(g.fragment_shared_login_onboarding, q.a(f.class));
        this.A0 = new androidx.activity.compose.internal.b(this, 15);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return h.a("SharedLoginOnboardingFragment");
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        Integer numValueOf = activity != null ? Integer.valueOf(in.swiggy.android.widget.instamart.grid.di.a.l(activity, in.swiggy.android.dls.f.colorPrimary)) : null;
        FragmentActivity activity2 = getActivity();
        com.facebook.appevents.internal.e.V(activity2 != null ? activity2.getWindow() : null, numValueOf != null ? numValueOf.intValue() : in.swiggy.android.dls.g.orange1);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requireActivity().getOnBackPressedDispatcher().b(this.A0, this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        com.facebook.appevents.internal.e.E(getContext(), view);
        in.swiggy.android.nux.onboarding.services.c cVar = this.c0;
        if (cVar == null) {
            Intrinsics.l("loginSignupFragmentService");
            throw null;
        }
        in.swiggy.android.nux.onboarding.services.interfaces.a aVar = this.p0;
        if (aVar == null) {
            Intrinsics.l("loginSignupBindingService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new com.facebook.applinks.c(cVar, aVar, viewLifecycleOwner, ((f) u1()).R3());
        ((f) u1()).S3().observe(getViewLifecycleOwner(), new in.swiggy.android.imOverlay.ui.c(6, new a(this, 0)));
    }
}
