package in.swiggy.android.nux.onboarding.services;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.a0;
import androidx.navigation.q;
import androidx.work.impl.model.p;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.nux.f;
import in.swiggy.android.nux.onboarding.GiftIntrigueLaunchSource;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f60895a;
    public in.swiggy.android.apps.swiggy.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f60896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.worker.a f60897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.navigation.a f60898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.ozone.a f60899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f60900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f60901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.discovery.permissions.pushnotification.c f60902i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f60903j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.reactivex.processors.a f60904k;

    public c(Fragment fragment) {
        fragment.getClass();
        this.f60895a = fragment;
        this.f60903j = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 19));
    }

    public final void a() {
        if (this.f60902i == null) {
            Intrinsics.l("pnPermissionHelper");
            throw null;
        }
        if (in.swiggy.android.discovery.permissions.pushnotification.c.f42287i) {
            SharedPreferences.Editor editorEdit = b().edit();
            editorEdit.remove("show_notification_permission_popup_on_home");
            editorEdit.apply();
            d();
            return;
        }
        SharedPreferences.Editor editorEdit2 = b().edit();
        editorEdit2.putBoolean("show_notification_permission_popup_on_home", true);
        editorEdit2.apply();
        d();
    }

    public final SharedPreferences b() {
        SharedPreferences sharedPreferences = this.f60896c;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final void c(GiftIntrigueLaunchSource giftIntrigueLaunchSource) {
        Pair pair;
        giftIntrigueLaunchSource.getClass();
        int i2 = a.f60893a[giftIntrigueLaunchSource.ordinal()];
        if (i2 == 1) {
            pair = new Pair(Integer.valueOf(f.notificationPermissionFragment), Integer.valueOf(f.action_notificationPermissionFragment_to_giftIntrigueFragment));
        } else {
            if (i2 != 2) {
                p.j();
                return;
            }
            pair = new Pair(Integer.valueOf(f.signUpFragmentV3), Integer.valueOf(f.action_signUpFragmentV3_to_giftIntrigueFragment));
        }
        int iIntValue = ((Number) pair.f87263a).intValue();
        int iIntValue2 = ((Number) pair.b).intValue();
        boolean z = giftIntrigueLaunchSource == GiftIntrigueLaunchSource.SIGNUP;
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g(new Pair("phoneNumber", ""), new Pair("nameForAutofill", ""), new Pair("emailForAutofill", ""));
        bundleG.putBoolean("show_notification_permission_popup_on_gift_intrigue", z);
        f(Integer.valueOf(iIntValue), iIntValue2, bundleG);
    }

    public final void d() {
        in.swiggy.android.navigation.a aVar = this.f60898e;
        if (aVar == null) {
            Intrinsics.l("navigation");
            throw null;
        }
        FragmentActivity activity = this.f60895a.getActivity();
        io.reactivex.processors.a aVar2 = this.f60904k;
        if (aVar2 == null) {
            Intrinsics.l("referrerProcessor");
            throw null;
        }
        dagger.a aVar3 = aVar.o;
        if (aVar3 == null) {
            Intrinsics.l("bottomBarNavigator");
            throw null;
        }
        Object obj = aVar3.get();
        obj.getClass();
        in.swiggy.android.deeplink.interfaces.a aVar4 = (in.swiggy.android.deeplink.interfaces.a) obj;
        io.reactivex.processors.a aVar5 = aVar.p;
        if (aVar5 != null) {
            in.swiggy.android.utils.c.q(activity, aVar4, aVar5, aVar2, aVar.f60186g, aVar.f60182c.f30321a);
        } else {
            Intrinsics.l("deeplinkProcessor");
            throw null;
        }
    }

    public final void e(boolean z) {
        if (z) {
            e.P(b(), "IS_SEARCH_LAUNCHED_FROM_EXPRESS_ONBOARDING", Boolean.TRUE);
        }
        if (this.f60898e == null) {
            Intrinsics.l("navigation");
            throw null;
        }
        dagger.a aVar = this.f60901h;
        if (aVar == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        BusinessLine businessLine = BusinessLine.Food;
        Fragment fragment = this.f60895a;
        fragment.getClass();
        businessLine.getClass();
        if (fragment.getContext() != null) {
            in.swiggy.android.utils.c.s(fragment, 151, true, false, businessLine, 64);
        }
    }

    public final void f(Integer num, int i2, Bundle bundle) {
        q qVarS = h.s(this.f60895a);
        a0 a0VarG = qVarS.b.g();
        if (Intrinsics.e(a0VarG != null ? Integer.valueOf(a0VarG.b.f11041e) : null, num)) {
            qVarS.b(i2, bundle, null);
        }
    }
}
