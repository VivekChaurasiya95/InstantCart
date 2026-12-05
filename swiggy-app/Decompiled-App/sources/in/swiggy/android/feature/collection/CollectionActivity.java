package in.swiggy.android.feature.collection;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.k2;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commonapp.databinding.a2;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0001\rB\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/feature/collection/CollectionActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "Ldagger/android/d;", "", "Lin/swiggy/android/commonsui/bindingadapters/interfaces/a;", "Lin/swiggy/dls/componentkit/b;", "Lin/swiggy/android/deeplink/interfaces/f;", "Lin/swiggy/android/deeplink/interfaces/e;", "Lin/swiggy/android/deeplink/interfaces/c;", "Lin/swiggy/android/utils/g0;", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "in/swiggy/android/feature/collection/v0", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CollectionActivity extends MvvmSwiggyBaseActivity implements in.swiggy.android.commonsui.bindingadapters.interfaces.a, in.swiggy.dls.componentkit.b, in.swiggy.android.deeplink.interfaces.f, in.swiggy.android.deeplink.interfaces.e, in.swiggy.android.deeplink.interfaces.c, in.swiggy.android.utils.g0, in.swiggy.android.commoninterfaces.c {
    public static final /* synthetic */ int M = 0;
    public in.swiggy.android.commonsui.rv.b A;
    public dagger.android.c B;
    public in.swiggy.android.commonapp.databinding.b C;
    public in.swiggy.android.differentialapps.b D;
    public in.swiggy.android.commonsui.rv.c E;
    public dagger.b F;
    public dagger.a G;
    public in.swiggy.android.commonapp.navigator.a H;
    public dagger.a I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;

    public CollectionActivity() {
        final int i2 = 0;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.collection.a
            public final /* synthetic */ CollectionActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                CollectionActivity collectionActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = CollectionActivity.M;
                        LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
                        return new in.swiggy.android.feature.collection.usecase.c(collectionActivity);
                    case 1:
                        int i5 = CollectionActivity.M;
                        collectionActivity.S0();
                        return new in.swiggy.android.listingkit.rv.a(collectionActivity);
                    default:
                        int i6 = CollectionActivity.M;
                        c cVar = new c();
                        dagger.b bVar = collectionActivity.F;
                        if (bVar != null) {
                            bVar.injectMembers(cVar);
                            return cVar;
                        }
                        Intrinsics.l("vmInjector");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.collection.a
            public final /* synthetic */ CollectionActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                CollectionActivity collectionActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = CollectionActivity.M;
                        LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
                        return new in.swiggy.android.feature.collection.usecase.c(collectionActivity);
                    case 1:
                        int i6 = CollectionActivity.M;
                        collectionActivity.S0();
                        return new in.swiggy.android.listingkit.rv.a(collectionActivity);
                    default:
                        int i7 = CollectionActivity.M;
                        c cVar = new c();
                        dagger.b bVar = collectionActivity.F;
                        if (bVar != null) {
                            bVar.injectMembers(cVar);
                            return cVar;
                        }
                        Intrinsics.l("vmInjector");
                        throw null;
                }
            }
        });
        final int i4 = 2;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.collection.a
            public final /* synthetic */ CollectionActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                CollectionActivity collectionActivity = this.b;
                switch (i5) {
                    case 0:
                        int i6 = CollectionActivity.M;
                        LinkedHashMap linkedHashMap = in.swiggy.android.swiggylynx.utils.e.f66058a;
                        return new in.swiggy.android.feature.collection.usecase.c(collectionActivity);
                    case 1:
                        int i7 = CollectionActivity.M;
                        collectionActivity.S0();
                        return new in.swiggy.android.listingkit.rv.a(collectionActivity);
                    default:
                        int i8 = CollectionActivity.M;
                        c cVar = new c();
                        dagger.b bVar = collectionActivity.F;
                        if (bVar != null) {
                            bVar.injectMembers(cVar);
                            return cVar;
                        }
                        Intrinsics.l("vmInjector");
                        throw null;
                }
            }
        });
    }

    public static Unit K0(CollectionActivity collectionActivity, androidx.activity.d0 d0Var) {
        boolean zE;
        d0Var.getClass();
        if (collectionActivity.O0().g()) {
            zE = true;
        } else {
            LifecycleOwner lifecycleOwnerT0 = collectionActivity.T0();
            in.swiggy.android.commonsui.ui.arch.f fVar = lifecycleOwnerT0 instanceof in.swiggy.android.commonsui.ui.arch.f ? (in.swiggy.android.commonsui.ui.arch.f) lifecycleOwnerT0 : null;
            zE = Intrinsics.e(fVar != null ? Boolean.valueOf(fVar.m()) : null, Boolean.TRUE);
        }
        if (com.facebook.appevents.j.C(Boolean.valueOf(zE))) {
            d0Var.setEnabled(false);
            super.onBackPressed();
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        return (c) this.L.getF87262a();
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.commonsui.interfaces.a
    public final in.swiggy.android.commonsui.rv.c D() {
        return S0();
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.commonapp.i.activity_collection;
    }

    @Override // in.swiggy.dls.componentkit.b
    public final in.swiggy.android.listingkit.rv.a J(int i2) {
        in.swiggy.android.listingkit.rv.a aVar = (in.swiggy.android.listingkit.rv.a) this.K.getF87262a();
        if (aVar != null) {
            return aVar.a(S0().d(i2));
        }
        return null;
    }

    @Override // in.swiggy.android.deeplink.interfaces.c
    public final boolean K(String str) {
        in.swiggy.android.feature.bottombar.l1bottombar.b bVarC1;
        LifecycleOwner lifecycleOwnerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("DisoveryWrapperFragment");
        in.swiggy.android.discovery.interfaces.j jVar = lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerFindFragmentByTag : null;
        if (jVar == null || (bVarC1 = ((DiscoveryWrapperFragment) jVar).C1()) == null) {
            return false;
        }
        return bVarC1.a(str);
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

    public final in.swiggy.android.feature.collection.usecase.c O0() {
        return (in.swiggy.android.feature.collection.usecase.c) this.J.getF87262a();
    }

    public final in.swiggy.android.commonsui.rv.c S0() {
        in.swiggy.android.commonsui.rv.c cVar = this.E;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("customRecyclerViewPoolHandler");
        throw null;
    }

    public final Fragment T0() {
        boolean booleanExtra = getIntent().getBooleanExtra("launch_collection_pager_fragment", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("has_its_own_bottom_bar", false);
        if (booleanExtra) {
            return getSupportFragmentManager().findFragmentByTag("CollectionViewPagerFragment");
        }
        return booleanExtra2 ? getSupportFragmentManager().findFragmentByTag("DisoveryWrapperFragment") : getSupportFragmentManager().findFragmentByTag("CollectionFragment");
    }

    @Override // in.swiggy.android.utils.g0
    public final void a(int i2, boolean z) {
        in.swiggy.android.utils.f0.b(this, z);
        View view = this.f57526l.f10142e;
        view.getClass();
        androidx.databinding.z zVar = this.f57526l;
        zVar.getClass();
        View view2 = ((in.swiggy.android.commonapp.databinding.b) zVar).y;
        view2.getClass();
        in.swiggy.android.utils.f0.a(view, view2, i2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getClass();
        if (keyEvent.getAction() == 0 || (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1)) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
            in.swiggy.android.instamart_tooltip_kit.u.p();
        }
        try {
            return super.dispatchKeyEvent(keyEvent);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.f("CollectionActivity", "onDispatchKeyEvent", e2);
            return false;
        }
    }

    @Override // in.swiggy.android.deeplink.interfaces.f
    public final String h0() {
        LifecycleOwner lifecycleOwnerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("DisoveryWrapperFragment");
        if ((lifecycleOwnerFindFragmentByTag instanceof in.swiggy.android.discovery.interfaces.j) && ((in.swiggy.android.discovery.pageviewmodels.m) ((DiscoveryWrapperFragment) ((in.swiggy.android.discovery.interfaces.j) lifecycleOwnerFindFragmentByTag)).u1()).g4()) {
            return "instamart";
        }
        if (this.D != null) {
            return "collection";
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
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
        coil3.svg.internal.a.u(this, i2, i3, intent);
        if (i3 == -1 && i2 == 289) {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, android.app.Activity, android.view.Window.Callback
    public final void onAttachedToWindow() {
        k0 k0Var;
        Function0 function0U6;
        WindowInsets rootWindowInsets;
        super.onAttachedToWindow();
        androidx.work.impl.model.z zVarU = ((in.swiggy.android.commons.utils.contextservice.b) this.f30495m).u();
        Integer numZ = zVarU.z();
        if (!zVarU.F() && (rootWindowInsets = getWindow().getDecorView().getRootWindowInsets()) != null) {
            numZ = Integer.valueOf(k2.h(null, rootWindowInsets).f9964a.g(1).b);
        }
        if (numZ != null && numZ.intValue() > 0) {
            zVarU.U(numZ);
        }
        Fragment fragmentT0 = T0();
        CollectionFragment collectionFragment = fragmentT0 instanceof CollectionFragment ? (CollectionFragment) fragmentT0 : null;
        if (collectionFragment == null || (k0Var = (k0) collectionFragment.u1()) == null || (function0U6 = k0Var.U6()) == null) {
            return;
        }
        ((v) function0U6).invoke();
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        com.facebook.appevents.cloudbridge.c m2Var;
        N0(getIntent());
        O0().c();
        O0().h();
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        Bundle extras = getIntent().getExtras();
        if (!(extras != null ? extras.getBoolean("collectionComparisonChrome", true) : true)) {
            Window window = getWindow();
            androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(getWindow().getDecorView());
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 35) {
                m2Var = new o2(window, vVar);
            } else if (i2 >= 30) {
                m2Var = new n2(window, vVar);
            } else {
                m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
            }
            m2Var.y();
            m2Var.e0();
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 4102);
        }
        androidx.databinding.z zVar = this.f57526l;
        zVar.getClass();
        this.C = (in.swiggy.android.commonapp.databinding.b) zVar;
        g0(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        f(101);
        if (O0().i()) {
            O0().j();
        }
        O0().a();
        Bundle extras2 = getIntent().getExtras();
        String string = extras2 != null ? extras2.getString(CollectionLinkProcessor.THEME) : null;
        if (string != null && string.equalsIgnoreCase("gourmet_dark")) {
            a(-16777216, true);
        }
        boolean booleanExtra = getIntent().getBooleanExtra("launch_collection_pager_fragment", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("launch_discovery_fragment", false);
        boolean booleanExtra3 = getIntent().getBooleanExtra("launch_discovery_wrapper_fragment", false);
        boolean booleanExtra4 = getIntent().getBooleanExtra("has_its_own_bottom_bar", false);
        Serializable serializableExtra = getIntent().getSerializableExtra("parentData");
        ArrayList arrayList = serializableExtra instanceof ArrayList ? (ArrayList) serializableExtra : null;
        if (booleanExtra) {
            in.swiggy.android.commonapp.databinding.b bVar = this.C;
            if (bVar != null && (frameLayout4 = bVar.z) != null) {
                if (this.H == null) {
                    Intrinsics.l("collectionActivityNavigator");
                    throw null;
                }
                Intent intent = getIntent();
                intent.getClass();
                in.swiggy.android.commonapp.navigator.a.c(this, frameLayout4, intent);
            }
        } else if (booleanExtra4 || booleanExtra3) {
            in.swiggy.android.commonapp.databinding.b bVar2 = this.C;
            if (bVar2 != null && (frameLayout = bVar2.z) != null) {
                if (this.H == null) {
                    Intrinsics.l("collectionActivityNavigator");
                    throw null;
                }
                Intent intent2 = getIntent();
                intent2.getClass();
                in.swiggy.android.commonapp.navigator.a.e(this, frameLayout, intent2, arrayList);
            }
        } else {
            in.swiggy.android.commonapp.databinding.b bVar3 = this.C;
            if (!booleanExtra2) {
                if (bVar3 != null && (frameLayout2 = bVar3.z) != null) {
                    q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
                    int id = frameLayout2.getId();
                    int i3 = CollectionFragment.w2;
                    q1VarBeginTransaction.j(id, in.swiggy.android.instamart_widgets.di.a.x(getIntent().getExtras()), "CollectionFragment");
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
                }
                in.swiggy.android.commonsui.rv.c cVarS0 = S0();
                dagger.a aVar = this.I;
                if (aVar == null) {
                    Intrinsics.l("swiggyPreFetchViewProvidersV2");
                    throw null;
                }
                cVarS0.e((HashMap) ((in.swiggy.android.mvvm.o) ((in.swiggy.android.mvvm.g) aVar.get())).M.getF87262a());
            } else if (bVar3 != null && (frameLayout3 = bVar3.z) != null) {
                if (this.H == null) {
                    Intrinsics.l("collectionActivityNavigator");
                    throw null;
                }
                Intent intent3 = getIntent();
                intent3.getClass();
                in.swiggy.android.commonapp.navigator.a.d(this, frameLayout3, intent3);
            }
        }
        in.swiggy.android.menu.header.s.d(this, new p0(this, 5));
        String stringExtra = getIntent().getStringExtra("deeplink");
        if (stringExtra != null && com.bumptech.glide.e.E(stringExtra)) {
            Lazy lazy = this.L;
            ((c) lazy.getF87262a()).r4();
            ((c) lazy.getF87262a()).q4();
            ((c) lazy.getF87262a()).p4();
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        S0().a();
        this.w = null;
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        N0(intent);
        LifecycleOwner lifecycleOwnerT0 = T0();
        in.swiggy.android.discovery.interfaces.a aVar = lifecycleOwnerT0 instanceof in.swiggy.android.discovery.interfaces.a ? (in.swiggy.android.discovery.interfaces.a) lifecycleOwnerT0 : null;
        if (aVar != null) {
            CollectionViewPagerFragment collectionViewPagerFragment = (CollectionViewPagerFragment) aVar;
            in.swiggy.android.commonsui.viewpager.b bVar = collectionViewPagerFragment.A1;
            if ((bVar != null ? bVar.E(((a2) collectionViewPagerFragment.t1()).z.getCurrentItem()) : null) instanceof LynxFragment) {
                in.swiggy.android.commonsui.viewpager.b bVar2 = collectionViewPagerFragment.A1;
                Fragment fragmentE = bVar2 != null ? bVar2.E(((a2) collectionViewPagerFragment.t1()).z.getCurrentItem()) : null;
                fragmentE.getClass();
                SwiggyLynxWebView swiggyLynxWebViewV1 = ((LynxFragment) fragmentE).v1();
                if (swiggyLynxWebViewV1 != null) {
                    swiggyLynxWebViewV1.h(intent);
                }
            }
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        O0().d();
        ((c) this.L.getF87262a()).Q3();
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
