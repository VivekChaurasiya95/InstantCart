package in.swiggy.android.feature.address.smartNudges.latLngCorrection;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.RemoteException;
import androidx.databinding.z;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.model.MapStyleOptions;
import dagger.android.support.DaggerAppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commonapp.l;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.v3;
import in.swiggy.android.databinding.q1;
import in.swiggy.android.feature.address.smartNudges.latLngCorrection.mapMarker.LatLngCorrectionMarkerState;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nudgeFramework.network.models.NudgeCta;
import in.swiggy.android.t;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/feature/address/smartNudges/latLngCorrection/LatLngCorrectionActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LatLngCorrectionActivity extends DaggerAppCompatActivity {
    public static final String t = "LatLngCorrectionActivity.nudge";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v3 f47663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f47664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.feature.address.d f47665m;
    public in.swiggy.android.accounts.fragmentservices.impl.e n;
    public q1 o;
    public com.google.android.gms.maps.g p;
    public final in.swiggy.android.permission.b q;
    public final in.swiggy.android.permission.gps.a r;
    public Nudge s;

    public LatLngCorrectionActivity() {
        e eVar = new e(this, q.a(i.class), this);
        Lazy lazy = p.f32020a;
        this.f47664l = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) eVar);
        this.q = new in.swiggy.android.permission.b(this, a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        this.r = new in.swiggy.android.permission.gps.a(this, new b(this, 0));
    }

    public final q1 C0() {
        q1 q1Var = this.o;
        if (q1Var != null) {
            return q1Var;
        }
        Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
        throw null;
    }

    public final in.swiggy.android.feature.address.d D0() {
        in.swiggy.android.feature.address.d dVar = this.f47665m;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("polyLineHandler");
        throw null;
    }

    public final i E0() {
        return (i) this.f47664l.getF87262a();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        E0().P3(i2, i3, intent);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AlertDialog alertDialogE;
        String f60499e;
        NudgeCta f60503i;
        super.onCreate(bundle);
        z zVarE = androidx.databinding.h.e(this, t.lat_lng_correction_activity);
        zVarE.getClass();
        this.o = (q1) zVarE;
        C0().J(this);
        C0().a0(E0());
        C0().Z(E0().M3());
        Bundle extras = getIntent().getExtras();
        this.s = extras != null ? (Nudge) extras.getParcelable("LatLngCorrectionActivity.nudge") : null;
        i iVarE0 = E0();
        Nudge nudge = this.s;
        iVarE0.U3((nudge == null || (f60503i = nudge.getF60503i()) == null) ? null : f60503i.getNudgeActions());
        int i2 = 3;
        int i3 = 2;
        if (this.p == null) {
            try {
                com.google.android.gms.common.c cVar = com.google.android.gms.common.c.f20694d;
                int iC = cVar.c(this, com.google.android.gms.common.d.f20695a);
                if (iC != 0 && cVar.f(iC) && (alertDialogE = cVar.e(this, 2, 3, null)) != null) {
                    in.swiggy.android.notificationkit.processors.b.F(alertDialogE);
                }
            } catch (Exception e2) {
                w.l("LatLngCorrectionActivity", e2);
            }
            C0().G.a(new com.google.android.gms.maps.i() { // from class: in.swiggy.android.feature.address.smartNudges.latLngCorrection.c
                @Override // com.google.android.gms.maps.i
                public final void a(com.google.android.gms.maps.g gVar) {
                    String str = LatLngCorrectionActivity.t;
                    LatLngCorrectionActivity latLngCorrectionActivity = this.f47701a;
                    latLngCorrectionActivity.p = gVar;
                    latLngCorrectionActivity.D0().f47630d = gVar;
                    in.swiggy.android.accounts.fragmentservices.impl.e eVar = latLngCorrectionActivity.n;
                    if (eVar == null) {
                        Intrinsics.l("suggestedMarkersHandler");
                        throw null;
                    }
                    h hVar = new h(latLngCorrectionActivity, 6);
                    eVar.f29600e = gVar;
                    gVar.p(new com.phonepe.intent.sdk.api.c(8, eVar, hVar));
                    gVar.j(MapStyleOptions.a(latLngCorrectionActivity, l.google_maps_style));
                    i iVarE1 = latLngCorrectionActivity.E0();
                    i iVarE2 = latLngCorrectionActivity.E0();
                    iVarE2.getClass();
                    androidx.navigation.i iVar = new androidx.navigation.i();
                    iVar.f10993c = gVar;
                    iVar.f10994d = iVarE2;
                    iVar.b = true;
                    k kVar = iVarE1.f47710d;
                    iVarE1.f47718l = iVar;
                    gVar.k(false);
                    gVar.h().H(false);
                    gVar.h().K(false);
                    gVar.h().E(false);
                    gVar.h().F(false);
                    gVar.h().J(true);
                    e1 e1VarH = gVar.h();
                    e1VarH.getClass();
                    try {
                        com.google.android.gms.maps.internal.b bVar = (com.google.android.gms.maps.internal.b) e1VarH.f57568a;
                        Parcel parcelZza = bVar.zza();
                        int i4 = zzc.zza;
                        parcelZza.writeInt(1);
                        bVar.zzc(8, parcelZza);
                        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                        int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                        androidx.navigation.i iVar2 = iVarE1.f47718l;
                        if (iVar2 != null) {
                            ((com.google.android.gms.maps.g) iVar2.f10993c).q(iN2, iN, iN2, iN);
                        }
                        iVarE1.T3();
                        if (iVarE1.s != null) {
                            ((MutableLiveData) iVarE1.f47715i.f9034g).setValue(LatLngCorrectionMarkerState.EXPANDED);
                        }
                    } catch (RemoteException e3) {
                        com.google.android.exoplayer2.extractor.mp3.d.i(e3);
                    }
                }
            });
            C0().G.b(bundle);
        }
        Nudge nudge2 = this.s;
        if (nudge2 != null && (f60499e = nudge2.getF60499e()) != null) {
            E0().O3(this.s, f60499e);
        }
        androidx.constraintlayout.core.motion.utils.f fVarL3 = E0().L3();
        fVarL3.i().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, 1)));
        fVarL3.j().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, i3)));
        fVarL3.d().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, i2)));
        this.q.d().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, 4)));
        E0().L3().l().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, 5)));
        E0().L3().k().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, 6)));
        E0().L3().m().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, 7)));
        E0().L3().f().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, 8)));
        E0().L3().g().observe(this, new com.moengage.sdk.debugger.e(18, new b(this, 9)));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0().G.c();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        C0().G.e();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        C0().G.f();
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.getClass();
        persistableBundle.getClass();
        super.onSaveInstanceState(bundle, persistableBundle);
        C0().G.g(bundle);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        C0().G.h();
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        C0().G.i();
    }
}
