package in.swiggy.android.nux.loginsignup.giftreveal.fragment;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.constants.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.nux.databinding.l;
import in.swiggy.android.nux.g;
import in.swiggy.android.nux.loginsignup.notificationpermission.nuxPermissionPopup.d;
import in.swiggy.android.nux.onboarding.services.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/nux/loginsignup/giftreveal/fragment/GiftIntrigueFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/nux/loginsignup/giftreveal/viewmodel/b;", "Lin/swiggy/android/nux/databinding/l;", "Lin/swiggy/android/commonsFeature/b;", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftIntrigueFragment extends BaseFragment implements in.swiggy.android.commonsFeature.b {
    public static final /* synthetic */ int A1 = 0;
    public SharedPreferences A0;
    public io.reactivex.processors.a C0;
    public c c0;
    public k c1;
    public dagger.a e1;
    public dagger.a g1;
    public in.swiggy.android.nux.onboarding.services.interfaces.a p0;
    public dagger.a p1;
    public d x1;
    public final Lazy y1;

    public GiftIntrigueFragment() {
        super(g.fragment_gift_intrigue_onboarding, q.a(in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b.class));
        this.y1 = LazyKt.lazy(new x(this, 28));
    }

    public final void A1() {
        ConstraintLayout constraintLayout = ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) u1()).V3() ? ((l) t1()).w : ((l) t1()).x.w;
        constraintLayout.getClass();
        k kVar = this.c1;
        if (kVar == null) {
            Intrinsics.l("iResourcesService");
            throw null;
        }
        float f2 = -kVar.n(in.swiggy.android.commonsui.ui.g.dimen_70dp);
        constraintLayout.setVisibility(8);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner).launchWhenCreated(new GiftIntrigueFragment$textAnimation$1(f2, constraintLayout, null));
    }

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        ComponentName componentName = requireActivity().getComponentName();
        componentName.getClass();
        return componentName;
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        return (in.swiggy.android.tejas.network.c) this.y1.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        ((l) t1()).getClass();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        dagger.a aVar = this.p1;
        if (aVar == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        if (e.L((IFeatureFlags) obj)) {
            dagger.a aVar2 = this.e1;
            if (aVar2 == null) {
                Intrinsics.l("pnPermissionHelper");
                throw null;
            }
            dagger.a aVar3 = this.p1;
            if (aVar3 == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            dagger.a aVar4 = this.g1;
            if (aVar4 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            this.x1 = new d(this, aVar2, aVar3, aVar4);
        }
        in.swiggy.android.analytics.gtm.b.d(h.a("GiftIntrigueFragment"));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) u1();
            arguments.getString("phoneNumber", null);
            bVar.getClass();
            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) u1();
            arguments.getString("nameForAutofill", null);
            bVar2.getClass();
            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) u1();
            arguments.getString("emailForAutofill", null);
            bVar3.getClass();
            io.reactivex.processors.a aVar = this.C0;
            if (aVar == null) {
                Intrinsics.l("deeplinkProcessor");
                throw null;
            }
            if (aVar.s() != null) {
                io.reactivex.processors.a aVar2 = this.C0;
                if (aVar2 == null) {
                    Intrinsics.l("deeplinkProcessor");
                    throw null;
                }
                in.swiggy.android.apputils.deeplink.a aVar3 = (in.swiggy.android.apputils.deeplink.a) aVar2.s();
                String strA = aVar3 != null ? aVar3.a() : null;
                in.swiggy.android.nux.login.b bVar4 = new in.swiggy.android.nux.login.b(this, 3);
                if (strA != null && !StringsKt.T(strA)) {
                    bVar4.invoke(strA);
                }
            }
        }
        boolean z = this.x1 != null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.getBoolean("show_notification_permission_popup_on_gift_intrigue") && z) {
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                arguments3.remove("show_notification_permission_popup_on_gift_intrigue");
            }
            d dVar = this.x1;
            if (dVar != null) {
                dVar.b();
            } else {
                Intrinsics.l("nuxNotificationPermissionPopupManager");
                throw null;
            }
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        in.swiggy.android.analytics.gtm.b.d(h.a("GiftIntrigueFragment"));
        SharedPreferences sharedPreferences = this.A0;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        sharedPreferences.edit().putString("user_eligible_for_onboarding_flow", "true").apply();
        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) u1()).X3();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenStarted(new GiftIntrigueFragment$registerForObservable$1(this, null));
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b bVar = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) u1();
        bVar.U3(bVar.S3());
        c cVar = this.c0;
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
        new com.facebook.applinks.c(cVar, aVar, viewLifecycleOwner, ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) u1()).R3());
        if (((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.b) u1()).V3()) {
            return;
        }
        A1();
    }
}
