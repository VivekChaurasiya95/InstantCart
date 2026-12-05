package in.swiggy.android.nux.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.d0;
import androidx.activity.u;
import androidx.databinding.z;
import com.facebook.appevents.j;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commoninterfaces.a;
import in.swiggy.android.constants.h;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.nux.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/nux/activities/ForgotPasswordOTPActivityV2;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ForgotPasswordOTPActivityV2 extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int D = 0;
    public a A;
    public in.swiggy.android.nux.viewmodels.loginsignup.a B;
    public boolean C;

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    public static Unit K0(ForgotPasswordOTPActivityV2 forgotPasswordOTPActivityV2, d0 d0Var) {
        d0Var.getClass();
        if (forgotPasswordOTPActivityV2.C) {
            in.swiggy.android.nux.viewmodels.loginsignup.a aVar = forgotPasswordOTPActivityV2.B;
            if (j.C(aVar != null ? aVar.q4() : null)) {
                Context applicationContext = forgotPasswordOTPActivityV2.getApplicationContext();
                if (forgotPasswordOTPActivityV2.A == null) {
                    Intrinsics.l("activityAndFragmentKClassProvider");
                    throw null;
                }
                Intent intent = new Intent(applicationContext, (Class<?>) HomeActivity.class);
                intent.addFlags(67108864);
                forgotPasswordOTPActivityV2.startActivity(intent);
            } else {
                d0Var.setEnabled(false);
                super.onBackPressed();
            }
        } else {
            d0Var.setEnabled(false);
            super.onBackPressed();
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.B == null) {
            if (this.w == null) {
                this.w = new in.swiggy.android.nux.interfaces.impl.a(this);
            }
            androidx.work.impl.model.j jVar = this.w;
            jVar.getClass();
            this.B = new in.swiggy.android.nux.viewmodels.loginsignup.a(jVar);
        }
        in.swiggy.android.nux.viewmodels.loginsignup.a aVar = this.B;
        aVar.getClass();
        return aVar;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return g.activity_forgot_password_otp_layout_v2;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return h.a("ForgotPasswordOTPActivityV2");
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u.b(this);
        z zVar = this.f57526l;
        zVar.getClass();
        Intent intent = getIntent();
        intent.getClass();
        onNewIntent(intent);
        s.d(this, new in.swiggy.android.menupage.service.a(this, 25));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString("userPhoneNumber") : null;
        String string2 = extras != null ? extras.getString("userCountryCode") : null;
        String string3 = extras != null ? extras.getString("comingFrom") : null;
        this.C = Intrinsics.e(extras != null ? extras.getString("extras") : null, "forgot_password_deeplink_scenario");
        in.swiggy.android.nux.viewmodels.loginsignup.a aVar = this.B;
        if (aVar != null) {
            aVar.p4(string, string2, string3);
        }
    }
}
