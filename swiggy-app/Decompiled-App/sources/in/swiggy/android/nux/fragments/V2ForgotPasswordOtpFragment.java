package in.swiggy.android.nux.fragments;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.base.fragments.arch.NetworkComponentBaseFragment;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.nux.databinding.z;
import in.swiggy.android.nux.g;
import in.swiggy.android.nux.viewmodels.loginsignup.n;
import in.swiggy.android.screenshotcapture.kit.c0;
import in.swiggy.android.view.SwiggyTextView;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/nux/fragments/V2ForgotPasswordOtpFragment;", "Lin/swiggy/android/base/fragments/arch/NetworkComponentBaseFragment;", "Lin/swiggy/android/nux/viewmodels/loginsignup/n;", "Lin/swiggy/android/nux/databinding/z;", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class V2ForgotPasswordOtpFragment extends NetworkComponentBaseFragment<n, z> {
    public static final /* synthetic */ int C0 = 0;

    public V2ForgotPasswordOtpFragment() {
        super(g.v2_fragment_forgot_password_otp_layout, q.a(n.class));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "V2ForgotPasswordOtpFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            ((n) u1()).l4(arguments);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        AppType appTypeA = ((d) ((n) u1()).L).a();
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

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        String str = in.swiggy.android.analytics.mixpanel.b.f30074a;
        in.swiggy.android.analytics.mixpanel.b.a(((z) t1()).D, "otp_phone_number");
        Set set = c0.f63332a;
        c0.a(((z) t1()).D);
        super.onDestroyView();
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        SwiggyTextView swiggyTextView = ((z) t1()).D;
        swiggyTextView.post(new in.swiggy.android.imOverlay.ui.b(swiggyTextView, 17));
    }
}
