package in.swiggy.android.irctc.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.activity.u;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commoninterfaces.c;
import in.swiggy.android.commonsui.rv.b;
import in.swiggy.android.deeplink.interfaces.e;
import in.swiggy.android.deeplink.interfaces.f;
import in.swiggy.android.foodcart.MvvmCartSwiggyBaseActivity;
import in.swiggy.android.irctc.d;
import in.swiggy.android.irctc.fragment.IrctcFragment;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.t;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001\tB\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lin/swiggy/android/irctc/activity/IrctcActivity;", "Lin/swiggy/android/foodcart/MvvmCartSwiggyBaseActivity;", "Ldagger/android/d;", "Lin/swiggy/android/commonsui/bindingadapters/interfaces/a;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/deeplink/interfaces/e;", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "in/swiggy/android/nux/fragments/b", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IrctcActivity extends MvvmCartSwiggyBaseActivity implements in.swiggy.android.commonsui.bindingadapters.interfaces.a, f, e, c {
    public static final /* synthetic */ int I = 0;
    public b B;
    public in.swiggy.android.commonsui.rv.c C;
    public in.swiggy.android.tejas.feature.irctc.a D;
    public dagger.a E;
    public dagger.a F;
    public ICartOperationsService G;
    public final Lazy H = LazyKt.lazy(new in.swiggy.android.instamart_base.product.a(28));

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        return (a) this.H.getF87262a();
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.commonsui.interfaces.a
    public final in.swiggy.android.commonsui.rv.c D() {
        in.swiggy.android.commonsui.rv.c cVar = this.C;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("customRecyclerViewPoolHandler");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return t.activity_irctc;
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        return "irctc_food_screen";
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return "irctc_food_screen";
    }

    @Override // in.swiggy.android.commonsui.bindingadapters.interfaces.a
    public final b l0() {
        b bVar = this.B;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("viewPool");
        throw null;
    }

    @Override // in.swiggy.android.deeplink.interfaces.e
    public final String n0() {
        return MroCartScope.IRCTC.getScopeValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        LifecycleOwner lifecycleOwnerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("IrctcActivity");
        in.swiggy.android.commonsui.ui.arch.f fVar = lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.commonsui.ui.arch.f ? (in.swiggy.android.commonsui.ui.arch.f) lifecycleOwnerFindFragmentByTag : null;
        if (fVar == null || !fVar.m()) {
            com.facebook.appevents.f.b = false;
            dagger.a aVar = this.F;
            if (aVar == null) {
                Intrinsics.l("irctcLocationManager");
                throw null;
            }
            d dVar = (d) aVar.get();
            dagger.a aVar2 = this.E;
            if (aVar2 == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            Object obj = aVar2.get();
            obj.getClass();
            dVar.a((in.swiggy.koordinates.compass.core.b) obj);
            super.onBackPressed();
            finish();
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        FrameLayout frameLayout;
        in.swiggy.android.perfmetrics.b bVar = h.f62120a;
        h.b(new in.swiggy.android.perfmetrics.d("event-first-load-irctc_food_screen"));
        super.onCreate(bundle);
        u.b(this);
        ICartOperationsService iCartOperationsService = this.G;
        Integer numValueOf = null;
        if (iCartOperationsService == null) {
            Intrinsics.l("cartOperationsService");
            throw null;
        }
        iCartOperationsService.clearAllFoodCarts(MroCartScope.IRCTC.getScopeValue());
        in.swiggy.android.tejas.feature.irctc.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("irctcDataProvider");
            throw null;
        }
        aVar.m(new in.swiggy.android.tejas.feature.irctc.b(0));
        in.swiggy.android.tejas.feature.irctc.a aVar2 = this.D;
        if (aVar2 == null) {
            Intrinsics.l("irctcDataProvider");
            throw null;
        }
        aVar2.l(null);
        in.swiggy.android.tejas.feature.irctc.a aVar3 = this.D;
        if (aVar3 == null) {
            Intrinsics.l("irctcDataProvider");
            throw null;
        }
        aVar3.j(null);
        if (bundle == null) {
            Intent intent = getIntent();
            intent.getClass();
            onNewIntent(intent);
            return;
        }
        z zVar = this.f57526l;
        in.swiggy.android.databinding.f fVar = zVar instanceof in.swiggy.android.databinding.f ? (in.swiggy.android.databinding.f) zVar : null;
        if (fVar != null && (frameLayout = fVar.w) != null) {
            numValueOf = Integer.valueOf(frameLayout.getId());
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            getSupportFragmentManager().popBackStackImmediate("IrctcFragment", 1);
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            int i2 = IrctcFragment.c1;
            q1VarBeginTransaction.j(iIntValue, in.swiggy.android.widget.rxcards.viewmodels.rig.h.B(getIntent().getExtras()), "IrctcActivity");
            q1VarBeginTransaction.d("IrctcFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        in.swiggy.android.commonsui.rv.c cVar = this.C;
        if (cVar == null) {
            Intrinsics.l("customRecyclerViewPoolHandler");
            throw null;
        }
        cVar.a();
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        FrameLayout frameLayout;
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        Bundle extras = intent.getExtras();
        Integer numValueOf = null;
        if (extras != null) {
            extras.putBoolean("is_launched_from_new_intent", true);
        } else {
            extras = null;
        }
        z zVar = this.f57526l;
        in.swiggy.android.databinding.f fVar = zVar instanceof in.swiggy.android.databinding.f ? (in.swiggy.android.databinding.f) zVar : null;
        if (fVar != null && (frameLayout = fVar.w) != null) {
            numValueOf = Integer.valueOf(frameLayout.getId());
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(iIntValue);
            if (fragmentFindFragmentById != null) {
                ((in.swiggy.android.irctc.fragment.d) ((IrctcFragment) fragmentFindFragmentById).u1()).C5(extras);
                return;
            }
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.getClass();
            int i2 = IrctcFragment.c1;
            q1VarBeginTransaction.g(iIntValue, in.swiggy.android.widget.rxcards.viewmodels.rig.h.B(extras), "IrctcActivity", 1);
            q1VarBeginTransaction.d("IrctcFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        com.facebook.appevents.f.b = true;
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        fragments.getClass();
        LifecycleOwner lifecycleOwner = (Fragment) CollectionsKt.firstOrNull(fragments);
        return lifecycleOwner instanceof in.swiggy.android.apputils.interfaces.b ? ((in.swiggy.android.apputils.interfaces.b) lifecycleOwner).a1() : "-";
    }
}
