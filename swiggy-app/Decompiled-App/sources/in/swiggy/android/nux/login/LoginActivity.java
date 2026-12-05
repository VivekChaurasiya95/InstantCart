package in.swiggy.android.nux.login;

import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.z;
import androidx.fragment.app.q1;
import androidx.work.impl.model.j;
import in.swiggy.android.base.activities.MvvmSwiggyBaseActivity;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.menu.header.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/nux/login/LoginActivity;", "Lin/swiggy/android/base/activities/MvvmSwiggyBaseActivity;", "", "<init>", "()V", "in/swiggy/android/mxn_common/helpers/b", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LoginActivity extends MvvmSwiggyBaseActivity {
    public static final /* synthetic */ int I = 0;
    public in.swiggy.android.nux.loginsignup.g A;
    public LoginFragment B;
    public boolean C;
    public dagger.b D;
    public in.swiggy.android.commoninterfaces.a E;
    public in.swiggy.android.nux.network.b F;
    public IFeatureFlags G;
    public in.swiggy.android.commonapp.providers.b H;

    static {
        new in.swiggy.android.mxn_common.helpers.b(1);
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final in.swiggy.android.mvvm.base.a C0() {
        if (this.A == null) {
            if (this.w == null) {
                this.w = new j(this);
            }
            in.swiggy.android.nux.network.b bVar = this.F;
            if (bVar == null) {
                Intrinsics.l("nuxManager");
                throw null;
            }
            in.swiggy.android.nux.loginsignup.g gVar = new in.swiggy.android.nux.loginsignup.g(bVar, new LoginActivity$createViewModel$1(this), new LoginActivity$createViewModel$2(this));
            this.A = gVar;
            dagger.b bVar2 = this.D;
            if (bVar2 == null) {
                Intrinsics.l("loginActivityViewModelMembersInjector");
                throw null;
            }
            bVar2.injectMembers(gVar);
        }
        in.swiggy.android.nux.loginsignup.g gVar2 = this.A;
        gVar2.getClass();
        return gVar2;
    }

    @Override // in.swiggy.android.mvvm.base.MvvmActivity
    public final int D0() {
        return in.swiggy.android.nux.g.activity_login;
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity
    public final Transition J0() {
        return Transition.DEFAULT;
    }

    @Override // in.swiggy.android.commoninterfaces.b
    public final String l() {
        return in.swiggy.android.constants.h.a("LoginActivity");
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        LoginFragment loginFragment = this.B;
        if (loginFragment != null) {
            loginFragment.onActivityResult(i2, i3, intent);
        } else {
            Intrinsics.l("loginFragment");
            throw null;
        }
    }

    @Override // in.swiggy.android.base.activities.MvvmSwiggyBaseActivity, in.swiggy.android.mvvm.base.MvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        overridePendingTransition(in.swiggy.android.nux.b.login_activity_fade_in_animation, in.swiggy.android.commonsui.ui.b.activity_slide_down);
        z zVar = this.f57526l;
        zVar.getClass();
        int i2 = LoginFragment.e1;
        String stringExtra = getIntent().getStringExtra("LoginControllerViewModellaunchScenario");
        String stringExtra2 = getIntent().getStringExtra("comingFrom");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.B = in.swiggy.android.dovoucher.di.a.w(stringExtra, stringExtra2);
        q1 q1VarBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i3 = in.swiggy.android.nux.f.activity_fragment_container;
        LoginFragment loginFragment = this.B;
        if (loginFragment == null) {
            Intrinsics.l("loginFragment");
            throw null;
        }
        q1VarBeginTransaction.j(i3, loginFragment, "LoginFragment");
        q1VarBeginTransaction.d("LoginFragment");
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
        s.d(this, new in.swiggy.android.menupage.service.a(this, 28));
        if (Intrinsics.e(getIntent().getStringExtra("LoginControllerViewModellaunchScenario"), "LoginControllerViewModelLogin_Deeplink")) {
            this.C = true;
        }
    }
}
