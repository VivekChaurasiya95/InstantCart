package in.swiggy.android.splashold.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import dagger.b;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.searchresults.shimmer.a;
import in.swiggy.android.splash_old.d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/splashold/fragment/SplashLocationFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/splashold/viewmodel/b;", "Lin/swiggy/android/splash_old/databinding/b;", "<init>", "()V", "in/swiggy/android/menupage/fragment/g", "splash-old"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SplashLocationFragment extends BaseFragment {
    public static final /* synthetic */ int c1 = 0;
    public b A0;
    public b C0;
    public final Lazy c0;
    public in.swiggy.android.splashcommon.b p0;

    public SplashLocationFragment() {
        super(d.fragment_splash_location, q.a(in.swiggy.android.splashold.viewmodel.b.class));
        this.c0 = LazyKt.lazy(new a(this, 6));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "SplashLocationFragment";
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

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AppCompatImageView appCompatImageView;
        view.getClass();
        super.onViewCreated(view, bundle);
        b bVar = this.C0;
        if (bVar == null) {
            Intrinsics.l("genericLocationSplashServiceInjector");
            throw null;
        }
        Lazy lazy = this.c0;
        bVar.injectMembers((in.swiggy.android.splashcommon.service.a) lazy.getF87262a());
        in.swiggy.android.splashcommon.navigator.a aVar = new in.swiggy.android.splashcommon.navigator.a((in.swiggy.android.splashcommon.service.a) lazy.getF87262a());
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        aVar.a(viewLifecycleOwner, ((in.swiggy.android.splashold.viewmodel.b) u1()).R3());
        b bVar2 = this.A0;
        if (bVar2 == null) {
            Intrinsics.l("splashLocationNavigatorInjector");
            throw null;
        }
        bVar2.injectMembers(aVar);
        if (((in.swiggy.android.dependencyconfig.d) v1()).a() == AppType.Swiggy) {
            z zVar = (z) ((in.swiggy.android.splash_old.databinding.b) t1()).B.x.b;
            in.swiggy.android.splash_old.databinding.a aVar2 = zVar instanceof in.swiggy.android.splash_old.databinding.a ? (in.swiggy.android.splash_old.databinding.a) zVar : null;
            Context context = getF30397e();
            if (context == null || aVar2 == null || (appCompatImageView = aVar2.w) == null) {
                return;
            }
            appCompatImageView.setColorFilter(context.getColor(in.swiggy.android.splash_old.b.splash_layer_color));
        }
    }
}
