package in.swiggy.android.activities;

import android.os.Bundle;
import android.view.View;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.lifecycle.LifecycleOwnerKt;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.q4;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\f²\u0006\u0012\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\b\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\t8\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/activities/RequestAddressActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", "", "Lin/swiggy/address/requestAddress/data/d;", "dataSet", "", "selectedAddressId", "", "isLoading", "isShareAddressVisible", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RequestAddressActivity extends DaggerAppCompatActivity {
    public static final /* synthetic */ int s = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IFeatureFlags f29812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.moengage.core.internal.repository.e f29813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public q4 f29814m;
    public in.swiggy.android.commons.utils.a n;
    public in.swiggy.dls.componentkit.snackbar.helpers.e o;
    public final Lazy p;
    public final Lazy q;
    public final androidx.activity.result.b r;

    public RequestAddressActivity() {
        n0 n0Var = new n0(this, kotlin.jvm.internal.q.a(in.swiggy.address.requestAddress.b.class), this);
        Lazy lazy = in.swiggy.android.commons.utils.p.f32020a;
        this.p = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) n0Var);
        this.q = LazyKt.lazy(new g(this, 2));
        this.r = registerForActivityResult(new androidx.activity.result.contract.k(2), new d(this, 3));
    }

    public final in.swiggy.address.requestAddress.b C0() {
        return (in.swiggy.address.requestAddress.b) this.p.getF87262a();
    }

    public final void D0(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1906730511);
        int i3 = (i0Var.i(this) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float fA = z2.h(androidx.compose.foundation.layout.c.d(i0Var), i0Var).a();
            boolean zD = i0Var.d(fA);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zD || objU == w0Var) {
                objU = Float.valueOf(dVar.v0(fA) + dVar.v0(90.0f));
                i0Var.t0(objU);
            }
            float fFloatValue = ((Number) objU).floatValue();
            Float fValueOf = Float.valueOf(fFloatValue);
            boolean zI = i0Var.i(this) | i0Var.i(view) | i0Var.d(fFloatValue);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new RequestAddressActivity$observeActionStateChanges$1$1(this, view, fFloatValue, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, fValueOf, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m0(this, i2);
        }
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        androidx.activity.u.b(this);
        C0().init();
        com.facebook.appevents.c.b0(getWindow(), false);
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, true);
        in.swiggy.android.commons.utils.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        androidx.activity.compose.m.a(this, new androidx.compose.runtime.internal.f(new l0(this, in.swiggy.android.apputils.c.k(12, ((in.swiggy.android.dependencyconfig.d) aVar).a(), null)), true, 1064031685));
        kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new RequestAddressActivity$observeNavigationStateChanges$1(this, null), 3);
    }
}
