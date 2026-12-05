package in.swiggy.android.feature.landing;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.widget.FrameLayout;
import androidx.activity.d0;
import androidx.activity.u;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.appevents.j;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.databinding.g;
import in.swiggy.android.feature.landing.viewmodel.p;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.t;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/feature/landing/LandingCollectionListingActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "Ldagger/android/d;", "", "Lin/swiggy/android/commonsui/bindingadapters/interfaces/a;", "Lin/swiggy/android/deeplink/interfaces/e;", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "in/swiggy/android/utils/toolargetool/d", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LandingCollectionListingActivity extends MvvmSwiggyBaseActivity implements in.swiggy.android.commonsui.bindingadapters.interfaces.a, in.swiggy.android.deeplink.interfaces.e, in.swiggy.android.commoninterfaces.c {
    public static final /* synthetic */ int F = 0;
    public in.swiggy.android.commonsui.rv.b A;
    public dagger.android.c B;
    public SharedPreferences C;
    public in.swiggy.android.feature.loyalty.a D;
    public final Lazy E = LazyKt.lazy(new in.swiggy.android.feature.collection.compose.a(13));

    public static Unit K0(LandingCollectionListingActivity landingCollectionListingActivity, d0 d0Var) {
        d0Var.getClass();
        LifecycleOwner lifecycleOwnerFindFragmentByTag = landingCollectionListingActivity.getSupportFragmentManager().findFragmentByTag("LandingCollectionFragment");
        in.swiggy.android.commonsui.ui.arch.f fVar = lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.commonsui.ui.arch.f ? (in.swiggy.android.commonsui.ui.arch.f) lifecycleOwnerFindFragmentByTag : null;
        if (j.C(Boolean.valueOf(Intrinsics.e(fVar != null ? Boolean.valueOf(fVar.m()) : null, Boolean.TRUE)))) {
            d0Var.setEnabled(false);
            super.onBackPressed();
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        return (p) this.E.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return t.activity_landing_collection;
    }

    public final void N0(Intent intent) {
        Bundle extras;
        boolean z = false;
        if (intent != null && (extras = intent.getExtras()) != null) {
            z = extras.getBoolean("disableScreenshot", false);
        }
        if (z) {
            getWindow().setFlags(8192, 8192);
        } else {
            getWindow().clearFlags(8192);
        }
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return "new-fusion-landing";
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.interfaces.a
    public final in.swiggy.android.commonsui.rv.b l0() {
        in.swiggy.android.commonsui.rv.b bVar = this.A;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("viewPool");
        throw null;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            SharedPreferences sharedPreferences = this.C;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            if (sharedPreferences.getBoolean("refresh_home_after_super_payment", false)) {
                finish();
            }
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        N0(getIntent());
        u.b(this);
        z zVar = this.f57526l;
        zVar.getClass();
        FrameLayout frameLayout = ((g) zVar).w;
        if (frameLayout != null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            int id = frameLayout.getId();
            int i2 = LandingCollectionFragment.X1;
            q1VarBeginTransaction.j(id, in.swiggy.android.widget.list.expandable.cta.di.a.J(getIntent().getExtras()), "LandingCollectionFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
        }
        s.d(this, new in.swiggy.android.dodigitalmenu.navigator.b(this, 23));
        in.swiggy.android.feature.loyalty.a aVar = this.D;
        if (aVar != null) {
            aVar.a();
        } else {
            Intrinsics.l("loyaltyStore");
            throw null;
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        N0(intent);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("LandingCollectionFragment");
        LandingCollectionFragment landingCollectionFragment = fragmentFindFragmentByTag instanceof LandingCollectionFragment ? (LandingCollectionFragment) fragmentFindFragmentByTag : null;
        if (landingCollectionFragment == null) {
            return;
        }
        ((in.swiggy.android.feature.landing.viewmodel.u) landingCollectionFragment.u1()).C5(intent.getExtras());
        in.swiggy.android.feature.landing.viewmodel.f.A4((in.swiggy.android.feature.landing.viewmodel.f) landingCollectionFragment.u1(), null, 3);
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        fragments.getClass();
        LifecycleOwner lifecycleOwner = (Fragment) CollectionsKt.firstOrNull(fragments);
        return lifecycleOwner instanceof in.swiggy.android.apputils.interfaces.b ? ((in.swiggy.android.apputils.interfaces.b) lifecycleOwner).a1() : "-";
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, dagger.android.d
    public final dagger.android.b t() {
        dagger.android.c cVar = this.B;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("androidInjector");
        throw null;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle, PersistableBundle persistableBundle) {
        com.facebook.appevents.cloudbridge.c.A(this);
        super.onCreate(bundle, persistableBundle);
    }
}
