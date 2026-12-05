package in.swiggy.android.mxn.feature.habitforming;

import android.content.SharedPreferences;
import androidx.concurrent.futures.q;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.feature.listing.v;
import java.lang.ref.WeakReference;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f58897a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q0 f58898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f58899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f58900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f58901f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f58902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f58903h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q f58904i;

    public j(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags) {
        this.f58897a = sharedPreferences;
        this.b = iFeatureFlags;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(d.f58893a);
        this.f58898c = q0VarA;
        this.f58899d = kotlinx.coroutines.flow.i.d(q0VarA);
        this.f58900e = new MutableLiveData(Boolean.FALSE);
        this.f58902g = true;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f58904i = kotlinx.coroutines.n.a(kotlinx.coroutines.internal.m.f88127a);
    }

    public final i a() {
        i iVar;
        IFeatureFlags iFeatureFlags = this.b;
        if (iFeatureFlags != null) {
            String value = iFeatureFlags.getValue("android_habit_formation_onboarding_config");
            if (value == null) {
                value = "{\"habit_formation_onboarding_enabled\":false,\"lottie_url\":\"https://instamart-media-assets.swiggy.com/InstamartAssets/Habit_Formation/HF%20onboarding.json\"}";
            }
            try {
                if (StringsKt.T(value)) {
                    iVar = new i();
                } else {
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    aVar.getClass();
                    iVar = (i) aVar.b(value, i.Companion.serializer());
                }
            } catch (Exception unused) {
                iVar = new i();
            }
            if (iVar != null) {
                return iVar;
            }
        }
        return new i();
    }

    public final boolean b() {
        String value;
        SharedPreferences sharedPreferences = this.f58897a;
        if (!(sharedPreferences != null ? sharedPreferences.getBoolean("habit_formation_onboarding_shown_in_session", false) : false)) {
            IFeatureFlags iFeatureFlags = this.b;
            if (iFeatureFlags == null || (value = iFeatureFlags.getValue("xp_habit_formation_onboarding")) == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            if (com.facebook.appevents.j.O(value, false) && a().f58896a) {
                return true;
            }
        }
        return false;
    }

    public final void c(int i2) {
        u1 u1Var = this.f58903h;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (i2 == 0 && b()) {
            this.f58903h = kotlinx.coroutines.n.w(this.f58904i, null, null, new HabitFormationOnboardingUseCase$handleScroll$1(this, null), 3);
        }
    }

    public final void d() {
        u1 u1Var = this.f58903h;
        if (u1Var != null) {
            u1Var.e(null);
        }
        WeakReference weakReference = this.f58901f;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f58901f = null;
        q0 q0Var = this.f58898c;
        q0Var.getClass();
        q0Var.l(null, d.f58893a);
    }
}
