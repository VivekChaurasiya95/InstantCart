package in.swiggy.android.dodigitalmenu.ui.activity;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.activity.u;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q1;
import androidx.lifecycle.ViewModelProvider;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.moengage.sdk.debugger.e;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.apputils.f;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.q;
import in.swiggy.android.dodigitalmenu.liveupdate.b;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuSearchFragment;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.dodigitalmenu.viewmodel.l;
import in.swiggy.android.mxn_common.interfaces.c;
import in.swiggy.android.notificationkit.utils.j;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import in.swiggy.dls.dodigitalmenu.d;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00062\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lin/swiggy/android/dodigitalmenu/ui/activity/DoDigitalMenuActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "Lin/swiggy/android/mxn_common/interfaces/c;", "Lin/swiggy/android/commoninterfaces/c;", "<init>", "()V", "Companion", "in/swiggy/android/dodigitalmenu/ui/activity/a", "do-digital-menu"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DoDigitalMenuActivity extends DaggerAppCompatActivity implements c, in.swiggy.android.commoninterfaces.c {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.dls.dodigitalmenu.databinding.a f46081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ViewModelProvider.Factory f46082l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.navigation.a f46083m;
    public ICartOperationsService n;
    public in.swiggy.android.deeplink.c o;
    public f p;
    public in.swiggy.android.commons.utils.a q;
    public l r;
    public String s = "";
    public String t = "";
    public DoDigitalMenuSearchFragment u;
    public in.swiggy.android.dodigitalmenu.liveupdate.a v;
    public j w;

    public final void C0() {
        try {
            ICartOperationsService iCartOperationsService = this.n;
            if (iCartOperationsService != null) {
                iCartOperationsService.clearDineoutCart();
            } else {
                Intrinsics.l("cartOperationsService");
                throw null;
            }
        } catch (Exception unused) {
        }
    }

    public final void D0() {
        in.swiggy.android.dodigitalmenu.liveupdate.a aVar = this.v;
        if (aVar == null) {
            return;
        }
        l lVar = this.r;
        if (lVar == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        if (Intrinsics.e(lVar.T3().d().getValue(), Boolean.TRUE)) {
            return;
        }
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("DoDigitalMenuFragment");
        DoDigitalMenuFragment doDigitalMenuFragment = fragmentFindFragmentByTag instanceof DoDigitalMenuFragment ? (DoDigitalMenuFragment) fragmentFindFragmentByTag : null;
        if (doDigitalMenuFragment == null || !doDigitalMenuFragment.isAdded()) {
            return;
        }
        b.a(this, aVar.b(), aVar.a());
        this.v = null;
    }

    public final in.swiggy.dls.dodigitalmenu.databinding.a E0() {
        in.swiggy.dls.dodigitalmenu.databinding.a aVar = this.f46081k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    public final String H0() {
        String strS3;
        String strT4;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(E0().w.getId());
        boolean z = fragmentFindFragmentById instanceof DoDigitalMenuSearchFragment;
        if (!(fragmentFindFragmentById instanceof DoDigitalMenuFragment)) {
            return (!z || (strS3 = ((DoDigitalMenuSearchFragment) fragmentFindFragmentById).t1().S3()) == null) ? "" : strS3;
        }
        e0 e0Var = (e0) ((DoDigitalMenuFragment) fragmentFindFragmentById).u1();
        return (e0Var == null || (strT4 = e0Var.t4()) == null) ? "" : strT4;
    }

    public final f J0() {
        f fVar = this.p;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("flowUtil");
        throw null;
    }

    public final void K0(Intent intent) {
        if (intent == null) {
            return;
        }
        String dataString = intent.getDataString();
        Uri uri = dataString != null ? Uri.parse(dataString) : null;
        String queryParameter = uri != null ? uri.getQueryParameter("tab") : null;
        if (queryParameter != null && queryParameter.equalsIgnoreCase("search")) {
            O0();
            return;
        }
        String stringExtra = intent.getStringExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.s = stringExtra;
        String stringExtra2 = intent.getStringExtra(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.t = stringExtra2;
        if ((this.s.length() == 0 || this.t.length() == 0) && uri != null) {
            List<String> pathSegments = uri.getPathSegments();
            if (this.s.length() == 0) {
                pathSegments.getClass();
                String str = (String) CollectionsKt.W(0, pathSegments);
                if (str == null) {
                    str = "";
                }
                this.s = str;
            }
            if (this.t.length() == 0) {
                pathSegments.getClass();
                String str2 = (String) CollectionsKt.W(1, pathSegments);
                if (str2 == null) {
                    str2 = "";
                }
                this.t = str2;
            }
        }
        if (this.s.length() > 0 && this.t.length() > 0) {
            l lVar = this.r;
            if (lVar == null) {
                Intrinsics.l("viewModel");
                throw null;
            }
            lVar.W3(this.s, this.t);
            in.swiggy.android.perfmetrics.b bVar = h.f62120a;
            com.swiggy.gandalf.widgets.v2.h.A("-", "DoDigitalMenu");
            l lVar2 = this.r;
            if (lVar2 == null) {
                Intrinsics.l("viewModel");
                throw null;
            }
            lVar2.V3(this.s);
        }
        String stringExtra3 = intent.getStringExtra("extra_pending_live_action");
        if (uri != null) {
            if (stringExtra3 != null) {
                this.v = new in.swiggy.android.dodigitalmenu.liveupdate.a(uri, stringExtra3);
            } else if (x.q(uri.getQueryParameter("userJourney"), "LIVE_NOTIFICATION", true)) {
                this.v = new in.swiggy.android.dodigitalmenu.liveupdate.a(uri, "");
            }
        }
    }

    public final int N0(Resources.Theme theme, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        if (!theme.resolveAttribute(i2, typedValue, true)) {
            return i3;
        }
        int i4 = typedValue.resourceId;
        Integer numValueOf = Integer.valueOf(i4);
        if (i4 == 0) {
            numValueOf = null;
        }
        return numValueOf != null ? getColor(numValueOf.intValue()) : typedValue.data;
    }

    public final void O0() {
        Object objA;
        l lVar = this.r;
        if (lVar == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        RestaurantMenuConfig restaurantMenuConfigU3 = lVar.U3();
        if (restaurantMenuConfigU3 == null || (objA = restaurantMenuConfigU3.getF65273d()) == null) {
            objA = "THEME_DEFAULT";
        }
        if (this.u == null) {
            in.swiggy.android.dodigitalmenu.ui.fragment.l lVar2 = DoDigitalMenuSearchFragment.Companion;
            String string = objA.toString();
            lVar2.getClass();
            this.u = in.swiggy.android.dodigitalmenu.ui.fragment.l.a(string);
        }
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i2 = in.swiggy.android.commonsui.ui.b.activity_slide_up;
        int i3 = in.swiggy.android.commonsui.ui.b.activity_slide_down;
        q1VarBeginTransaction.k(i2, i3, i2, i3);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("DoDigitalMenuFragment");
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded()) {
            q1VarBeginTransaction.h(fragmentFindFragmentByTag);
        }
        int id = E0().w.getId();
        DoDigitalMenuSearchFragment doDigitalMenuSearchFragment = this.u;
        doDigitalMenuSearchFragment.getClass();
        q1VarBeginTransaction.g(id, doDigitalMenuSearchFragment, "DoDigitalMenuSearchFragment", 1);
        q1VarBeginTransaction.d("DoDigitalMenuSearchFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        setTheme(q.Theme_Swiggy_Storefront_Light);
        super.onCreate(bundle);
        this.w = in.swiggy.android.widget.grid.meals.view.di.a.A(this);
        u.b(this);
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(this, false);
        in.swiggy.android.widget.grid.rxcards.view.di.b.d0(i0.o(a0.b), this);
        z zVarE = androidx.databinding.h.e(this, d.activity_digital_menu);
        zVarE.getClass();
        this.f46081k = (in.swiggy.dls.dodigitalmenu.databinding.a) zVarE;
        ViewModelProvider.Factory factory = this.f46082l;
        if (factory == null) {
            Intrinsics.l("viewModelFactory");
            throw null;
        }
        this.r = (l) new ViewModelProvider(this, factory).get(l.class);
        in.swiggy.dls.dodigitalmenu.databinding.a aVarE0 = E0();
        l lVar = this.r;
        if (lVar == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        aVarE0.Z(lVar);
        E0().J(this);
        l lVar2 = this.r;
        if (lVar2 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        lVar2.T3().d().observe(this, new e(13, new in.swiggy.android.dodigitalmenu.liveupdate.c(this, 1)));
        l lVar3 = this.r;
        if (lVar3 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        lVar3.T3().c().observe(this, new m(new in.swiggy.android.dodigitalmenu.liveupdate.c(this, 2)));
        J0().b.f(true);
        C0();
        if (bundle == null) {
            K0(getIntent());
        } else {
            String string = bundle.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "");
            string.getClass();
            this.s = string;
            String string2 = bundle.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, "");
            string2.getClass();
            this.t = string2;
            l lVar4 = this.r;
            if (lVar4 == null) {
                Intrinsics.l("viewModel");
                throw null;
            }
            lVar4.W3(this.s, string2);
        }
        if (getIntent().hasExtra("deeplink")) {
            getIntent().getStringExtra("deeplink");
        }
        l lVar5 = this.r;
        if (lVar5 == null) {
            Intrinsics.l("viewModel");
            throw null;
        }
        lVar5.S3().observe(this, new e(13, new in.swiggy.android.dodigitalmenu.liveupdate.c(this, 3)));
        Intent intent = getIntent();
        intent.getClass();
        String stringExtra = intent.getStringExtra("extra_pending_live_action");
        if (stringExtra != null) {
            String dataString = intent.getDataString();
            Uri uri = dataString != null ? Uri.parse(dataString) : null;
            if (uri == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Live Update pending action without URI: actionKey=".concat(stringExtra));
                try {
                    k kVar = Result.b;
                    FirebaseCrashlytics.getInstance().recordException(illegalStateException);
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    new Result.Failure(th);
                }
                finish();
            } else {
                this.v = new in.swiggy.android.dodigitalmenu.liveupdate.a(uri, stringExtra);
            }
        }
        D0();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        J0().b.f(false);
        super.onDestroy();
        C0();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        boolean z;
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        String dataString = intent.getDataString();
        Uri uri = dataString != null ? Uri.parse(dataString) : null;
        if (uri == null) {
            z = false;
        } else {
            if (intent.getStringExtra("extra_pending_live_action") != null ? true : x.q(uri.getQueryParameter("userJourney"), "LIVE_NOTIFICATION", true)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (Intrinsics.e(uri != null ? uri.getAuthority() : null, "dm_v2")) {
            List<String> pathSegments = uri.getPathSegments();
            pathSegments.getClass();
            if (Intrinsics.e(CollectionsKt.firstOrNull(pathSegments), "category")) {
                Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("DoDigitalMenuFragment");
                DoDigitalMenuFragment doDigitalMenuFragment = fragmentFindFragmentByTag instanceof DoDigitalMenuFragment ? (DoDigitalMenuFragment) fragmentFindFragmentByTag : null;
                if (doDigitalMenuFragment != null) {
                    doDigitalMenuFragment.D1(dataString);
                }
            } else if (z || uri == null) {
                K0(intent);
            } else {
                b.a(this, uri, intent.getStringExtra("extra_pending_live_action"));
                D0();
            }
        } else if (z) {
            K0(intent);
        } else {
            K0(intent);
        }
        J0().b.f(true);
        if (z) {
            return;
        }
        C0();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, this.s);
        bundle.putString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, this.t);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        j jVar = this.w;
        if (jVar != null) {
            in.swiggy.android.widget.grid.meals.view.di.a.l(this, jVar);
        } else {
            Intrinsics.l("livePermissionRequester");
            throw null;
        }
    }

    @Override // in.swiggy.android.commoninterfaces.c
    public final String s() {
        return "DO-QR-Menu-Page";
    }
}
