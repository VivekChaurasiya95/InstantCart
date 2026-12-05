package in.swiggy.android.nux.activities;

import android.os.Bundle;
import androidx.activity.d0;
import androidx.work.impl.model.j;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.constants.h;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mvvm.base.a;
import in.swiggy.android.nux.g;
import in.swiggy.android.nux.interfaces.impl.b;
import in.swiggy.android.nux.loginsignup.z;
import kotlin.Metadata;
import kotlin.Unit;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/nux/activities/SignUpActivityV2;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SignUpActivityV2 extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int F = 0;
    public z A;
    public String B;
    public String C;
    public String D;
    public boolean E;

    public static Unit K0(SignUpActivityV2 signUpActivityV2, d0 d0Var) {
        d0Var.getClass();
        z zVar = signUpActivityV2.A;
        if (zVar != null) {
            zVar.q4(h.a("SignUpActivityV2"));
        }
        d0Var.setEnabled(false);
        super.onBackPressed();
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final a C0() {
        if (this.A == null) {
            if (this.w == null) {
                this.w = new b(this);
            }
            j jVar = this.w;
            jVar.getClass();
            this.A = new z(jVar);
        }
        z zVar = this.A;
        zVar.getClass();
        return zVar;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return g.activity_sign_up_layout_v2;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return h.a("SignUpActivityV2");
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.B = extras.getString("userPhoneNumber");
            this.C = extras.getString("userName");
            this.D = extras.getString("userEmail");
            this.E = extras.getBoolean("isSignupPoweredViaTruecaller");
        }
        androidx.databinding.z zVar = this.f57526l;
        zVar.getClass();
        z zVar2 = this.A;
        if (zVar2 != null) {
            zVar2.p4(this.B, this.C, this.D, this.E);
        }
        s.d(this, new in.swiggy.android.menupage.service.a(this, 26));
    }
}
