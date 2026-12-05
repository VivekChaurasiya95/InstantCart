package in.swiggy.android.nux.loginsignup.notificationpermission.fragment;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.v;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.analytics.newrelic.b;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.nux.databinding.o;
import in.swiggy.android.nux.g;
import in.swiggy.android.nux.onboarding.services.c;
import in.swiggy.android.permission.e;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/nux/loginsignup/notificationpermission/fragment/NotificationPermissionFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/nux/loginsignup/notificationpermission/viewmodel/a;", "Lin/swiggy/android/nux/databinding/o;", "", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NotificationPermissionFragment extends BaseFragment {
    public static final /* synthetic */ int x1 = 0;
    public in.swiggy.android.nux.onboarding.services.interfaces.a A0;
    public SharedPreferences C0;
    public c c0;
    public b c1;
    public boolean e1;
    public final e g1;
    public in.swiggy.android.discovery.permissions.pushnotification.c p0;
    public boolean p1;

    public NotificationPermissionFragment() {
        super(g.fragment_notification_permission, q.a(in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a.class));
        this.g1 = new e(this, Build.VERSION.SDK_INT >= 33 ? z.c("android.permission.POST_NOTIFICATIONS") : EmptyList.f87280a);
    }

    public final SharedPreferences A1() {
        SharedPreferences sharedPreferences = this.C0;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final boolean B1() {
        in.swiggy.android.mxn.feature.reels.analytics.a aVar = new in.swiggy.android.mxn.feature.reels.analytics.a(15);
        FragmentActivity activity = getActivity();
        Boolean bool = (Boolean) (activity != null ? aVar.invoke(activity) : null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "NotificationPermissionFragment";
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        com.facebook.appevents.cloudbridge.c m2Var;
        context.getClass();
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 30) {
            if (window != null) {
                window.setStatusBarColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
            }
            if (window != null) {
                window.setNavigationBarColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
            }
            if (window != null) {
                window.clearFlags(67108864);
            }
            if (window != null) {
                window.addFlags(Integer.MIN_VALUE);
            }
        } else if (i2 >= 30) {
            if (window != null) {
                window.setStatusBarColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
            }
            if (window != null) {
                window.setNavigationBarColor(Color.parseColor(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR));
            }
        }
        if (window != null) {
            v vVar = new v(window.getDecorView());
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i3 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i3 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.Z(true);
            com.facebook.appevents.c.b0(window, true);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        s.d(fragmentActivityRequireActivity, new a(this, 2));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        AppType appTypeA = ((d) v1()).a();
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
        view.getClass();
        super.onViewCreated(view, bundle);
        int i2 = 0;
        this.e1 = A1().getBoolean("NOTIFICATION_DONT_ALLOW_DONE_ONCE", false);
        Bundle arguments = getArguments();
        ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) u1()).X3(arguments != null ? arguments.getBoolean("IS_SIGNUP_FLOW", false) : false);
        if (this.p0 == null) {
            Intrinsics.l("pnIPNPermissionHelper");
            throw null;
        }
        int i3 = 1;
        in.swiggy.android.discovery.permissions.pushnotification.c.f42287i = true;
        ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) u1()).V3();
        c cVar = this.c0;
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
        new com.facebook.applinks.c(cVar, aVar, viewLifecycleOwner, ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) u1()).R3());
        ((in.swiggy.android.nux.loginsignup.notificationpermission.viewmodel.a) u1()).S3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(4, new a(this, i2)));
        ((o) t1()).z.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 23));
        this.g1.d().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(4, new a(this, i3)));
    }
}
