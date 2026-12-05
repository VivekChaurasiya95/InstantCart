package in.swiggy.android.searchcommons.tabs;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements in.swiggy.android.searchkit.tabs.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f63543a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f63544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f63545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f63546e = new ObservableBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f63547f = new ObservableBoolean(false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f63548g = new ObservableInt(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f63549h = new ObservableInt(0);

    public j(Function2 function2, Function0 function0) {
        this.f63543a = function2;
        this.b = function0;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void a() {
        this.f63546e.f(true);
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void b() {
        this.f63547f.f(true);
        this.f63549h.f(0);
        p.h(700L, new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 21));
        in.swiggy.android.searchutils.c.b = true;
        SharedPreferences sharedPreferences = this.f63544c;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.b.invoke();
        iFeatureFlags.getClass();
        sharedPreferences.edit().putString("as_revamp_animation_count", String.valueOf(com.facebook.appevents.j.S(com.facebook.appevents.j.S(0, "0"), iFeatureFlags.getValue("as_revamp_animation_count")) + 1)).apply();
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void c(int i2) {
        this.f63549h.f(in.swiggy.android.searchcommons.h.layout_animation_tabs);
        this.f63546e.f(false);
        this.f63548g.f(i2);
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final ObservableInt d() {
        return this.f63548g;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void e(boolean z, boolean z2) {
        this.f63543a.invoke(Boolean.valueOf(z), Boolean.valueOf(z2));
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final ObservableBoolean f() {
        return this.f63547f;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final ObservableInt g() {
        return this.f63549h;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final void h() {
        this.f63547f.f(false);
        this.f63548g.f(0);
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final ObservableBoolean i() {
        return this.f63546e;
    }

    @Override // in.swiggy.android.searchkit.tabs.a
    public final boolean j(in.swiggy.android.searchkit.l lVar) {
        lVar.getClass();
        Function0 function0 = this.b;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) function0.invoke();
        in.swiggy.android.repositories.interfaces.b bVar = this.f63545d;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        iFeatureFlags.getClass();
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_as_revamp_search"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("search_as_revamp", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
        if (zO && zEquals) {
            IFeatureFlags iFeatureFlags2 = (IFeatureFlags) function0.invoke();
            iFeatureFlags2.getClass();
            if (com.facebook.appevents.j.O(iFeatureFlags2.getValue("as_revamp_animation_enabled"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                IFeatureFlags iFeatureFlags3 = (IFeatureFlags) function0.invoke();
                iFeatureFlags3.getClass();
                if (com.facebook.appevents.j.S(com.facebook.appevents.j.S(0, "0"), iFeatureFlags3.getValue("as_revamp_animation_count")) < com.facebook.appevents.j.S(com.facebook.appevents.j.S(3, LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT), iFeatureFlags3.getValue("as_revamp_animation_max_count")) && lVar.equals(in.swiggy.android.searchkit.i.b) && !in.swiggy.android.searchutils.c.b) {
                    return true;
                }
            }
        }
        return false;
    }
}
