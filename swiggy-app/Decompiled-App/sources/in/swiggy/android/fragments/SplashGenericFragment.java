package in.swiggy.android.fragments;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.t;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/fragments/SplashGenericFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/mvvm/viewmodels/location/d;", "Lin/swiggy/android/databinding/o0;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SplashGenericFragment extends BaseFragment {
    public static final /* synthetic */ int c1 = 0;
    public dagger.b A0;
    public in.swiggy.android.splashcommon.b C0;
    public final Lazy c0;
    public dagger.b p0;

    public SplashGenericFragment() {
        super(t.fragment_splash_generic, q.a(in.swiggy.android.mvvm.viewmodels.location.d.class));
        this.c0 = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 27));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "SplashGenericFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        dagger.b bVar = this.A0;
        if (bVar == null) {
            Intrinsics.l("genericLocationSplashServiceInjector");
            throw null;
        }
        Lazy lazy = this.c0;
        bVar.injectMembers((in.swiggy.android.splashcommon.service.a) lazy.getF87262a());
        in.swiggy.android.splashcommon.navigator.a aVar = new in.swiggy.android.splashcommon.navigator.a((in.swiggy.android.splashcommon.service.a) lazy.getF87262a());
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        aVar.a(viewLifecycleOwner, ((in.swiggy.android.mvvm.viewmodels.location.d) u1()).R3());
        dagger.b bVar2 = this.p0;
        if (bVar2 != null) {
            bVar2.injectMembers(aVar);
        } else {
            Intrinsics.l("splashLocationNavigatorInjector");
            throw null;
        }
    }
}
