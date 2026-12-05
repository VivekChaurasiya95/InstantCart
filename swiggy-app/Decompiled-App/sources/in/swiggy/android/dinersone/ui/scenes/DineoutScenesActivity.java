package in.swiggy.android.dinersone.ui.scenes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.u;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.q1;
import dagger.android.support.DaggerAppCompatActivity;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.t;
import in.swiggy.android.utils.f0;
import in.swiggy.android.utils.g0;
import in.swiggy.android.utils.m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/dinersone/ui/scenes/DineoutScenesActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "Lin/swiggy/android/utils/g0;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutScenesActivity extends DaggerAppCompatActivity implements g0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.databinding.b f41574k;

    public final void C0(Intent intent) {
        Bundle extras = intent.getExtras();
        int i2 = DineoutScenesFragment.C1;
        DineoutScenesFragment dineoutScenesFragmentU = l.u();
        if (extras != null) {
            extras.putBoolean("SCENES_SHOW_BACK_BUTTON", true);
        }
        dineoutScenesFragmentU.setArguments(extras);
        in.swiggy.android.databinding.b bVar = this.f41574k;
        if (bVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        FrameLayout frameLayout = bVar.w;
        Integer numValueOf = frameLayout != null ? Integer.valueOf(frameLayout.getId()) : null;
        if (numValueOf != null) {
            q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
            q1VarBeginTransaction.g(numValueOf.intValue(), dineoutScenesFragmentU, "DineoutScenesFragment", 1);
            q1VarBeginTransaction.d("DineoutScenesFragment");
            ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
        }
    }

    @Override // in.swiggy.android.utils.g0
    public final void a(int i2, boolean z) {
        f0.b(this, z);
        in.swiggy.android.databinding.b bVar = this.f41574k;
        if (bVar == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        FrameLayout frameLayout = bVar.y;
        frameLayout.getClass();
        in.swiggy.android.databinding.b bVar2 = this.f41574k;
        if (bVar2 == null) {
            Intrinsics.l(CLConstants.CRED_TYPE_BINDING);
            throw null;
        }
        View view = bVar2.x;
        view.getClass();
        f0.a(frameLayout, view, i2);
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u.b(this);
        z zVarE = h.e(this, t.activity_dineout_scenes);
        zVarE.getClass();
        this.f41574k = (in.swiggy.android.databinding.b) zVarE;
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(this, true);
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, false);
        Intent intent = getIntent();
        intent.getClass();
        C0(intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        m.c(this);
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        C0(intent);
    }
}
