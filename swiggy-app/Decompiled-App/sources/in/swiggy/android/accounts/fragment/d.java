package in.swiggy.android.accounts.fragment;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.q1;
import com.moengage.richnotification.internal.builder.e;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.accounts.viewmodel.m;
import in.swiggy.android.base.fragments.arch.NetworkComponentBaseFragment;
import in.swiggy.android.commoninterfaces.j;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.ui.fragment.CustomDialog;
import in.swiggy.android.mxn.grid.nativemxn.i;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentV3;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.nux.loginsignup.ui.username.SignUpFragmentV3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements in.swiggy.android.tejas.network.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29585a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ d(BaseFragment baseFragment, int i2) {
        this.f29585a = i2;
        this.b = baseFragment;
    }

    @Override // in.swiggy.android.tejas.network.c
    public final boolean A() {
        int i2 = this.f29585a;
        BaseFragment baseFragment = this.b;
        switch (i2) {
            case 0:
                ((m) ((AccountFragment) baseFragment).u1()).h5();
                return true;
            case 1:
                NetworkComponentBaseFragment networkComponentBaseFragment = (NetworkComponentBaseFragment) baseFragment;
                Context f30397e = networkComponentBaseFragment.getF30397e();
                Object applicationContext = f30397e != null ? f30397e.getApplicationContext() : null;
                j jVar = applicationContext instanceof j ? (j) applicationContext : null;
                if (jVar != null) {
                    FragmentManager supportFragmentManager = networkComponentBaseFragment.getSupportFragmentManager();
                    CommonAppApplication commonAppApplication = (CommonAppApplication) jVar;
                    if (supportFragmentManager != null) {
                        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("sessionExpiredDialogTag");
                        if (fragmentFindFragmentByTag != null) {
                            q1 q1VarBeginTransaction = supportFragmentManager.beginTransaction();
                            q1VarBeginTransaction.i(fragmentFindFragmentByTag);
                            ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
                            supportFragmentManager.executePendingTransactions();
                        }
                        String string = commonAppApplication.getString(in.swiggy.android.commonapp.m.login_expired);
                        String string2 = commonAppApplication.getString(in.swiggy.android.commonapp.m.login_expired_description);
                        String string3 = commonAppApplication.getString(in.swiggy.android.commonapp.m.ok);
                        dagger.a aVar = commonAppApplication.f29222h;
                        if (aVar == null) {
                            Intrinsics.l("appBuildDetailsLazy");
                            throw null;
                        }
                        CustomDialog customDialogU = in.swiggy.android.commonapp.navigator.a.u(1, string, string2, null, null, string3, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a(), BusinessLine.Food);
                        try {
                            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogU, supportFragmentManager, "sessionExpiredDialogTag", false);
                            customDialogU.Y = new e(networkComponentBaseFragment, 25);
                        } catch (Exception e2) {
                            w.l("NetworkComponentBaseFragment", e2);
                        }
                    }
                    break;
                }
                return true;
            case 2:
                GiftIntrigueFragment giftIntrigueFragment = (GiftIntrigueFragment) baseFragment;
                Fragment fragmentFindFragmentByTag2 = giftIntrigueFragment.getParentFragmentManager().findFragmentByTag("sessionExpiredDialogTag");
                if (fragmentFindFragmentByTag2 != null) {
                    q1 q1VarBeginTransaction2 = giftIntrigueFragment.getParentFragmentManager().beginTransaction();
                    q1VarBeginTransaction2.getClass();
                    q1VarBeginTransaction2.i(fragmentFindFragmentByTag2);
                    ((androidx.fragment.app.a) q1VarBeginTransaction2).p(true);
                    giftIntrigueFragment.getParentFragmentManager().executePendingTransactions();
                }
                giftIntrigueFragment.z1(giftIntrigueFragment.getString(in.swiggy.android.nux_kit.c.login_expired), giftIntrigueFragment.getString(in.swiggy.android.nux_kit.c.login_expired_description), giftIntrigueFragment.getString(in.swiggy.android.nux_kit.c.ok), new i(13));
                return true;
            case 3:
                GiftRevealFragment giftRevealFragment = (GiftRevealFragment) baseFragment;
                Fragment fragmentFindFragmentByTag3 = giftRevealFragment.getParentFragmentManager().findFragmentByTag("sessionExpiredDialogTag");
                if (fragmentFindFragmentByTag3 != null) {
                    q1 q1VarBeginTransaction3 = giftRevealFragment.getParentFragmentManager().beginTransaction();
                    q1VarBeginTransaction3.getClass();
                    q1VarBeginTransaction3.i(fragmentFindFragmentByTag3);
                    ((androidx.fragment.app.a) q1VarBeginTransaction3).p(true);
                    giftRevealFragment.getParentFragmentManager().executePendingTransactions();
                }
                giftRevealFragment.z1(giftRevealFragment.getString(in.swiggy.android.nux_kit.c.login_expired), giftRevealFragment.getString(in.swiggy.android.nux_kit.c.login_expired_description), giftRevealFragment.getString(in.swiggy.android.nux_kit.c.ok), null);
                return true;
            case 4:
                PhoneNumberFragmentV3 phoneNumberFragmentV3 = (PhoneNumberFragmentV3) baseFragment;
                Fragment fragmentFindFragmentByTag4 = phoneNumberFragmentV3.getParentFragmentManager().findFragmentByTag("sessionExpiredDialogTag");
                if (fragmentFindFragmentByTag4 != null) {
                    q1 q1VarBeginTransaction4 = phoneNumberFragmentV3.getParentFragmentManager().beginTransaction();
                    q1VarBeginTransaction4.getClass();
                    q1VarBeginTransaction4.i(fragmentFindFragmentByTag4);
                    ((androidx.fragment.app.a) q1VarBeginTransaction4).p(true);
                    phoneNumberFragmentV3.getParentFragmentManager().executePendingTransactions();
                }
                phoneNumberFragmentV3.z1(phoneNumberFragmentV3.getString(in.swiggy.android.nux_kit.c.login_expired), phoneNumberFragmentV3.getString(in.swiggy.android.nux_kit.c.login_expired_description), phoneNumberFragmentV3.getString(in.swiggy.android.nux_kit.c.ok), new i(16));
                return true;
            case 5:
                OtpFragmentV3 otpFragmentV3 = (OtpFragmentV3) baseFragment;
                Fragment fragmentFindFragmentByTag5 = otpFragmentV3.getParentFragmentManager().findFragmentByTag("sessionExpiredDialogTag");
                if (fragmentFindFragmentByTag5 != null) {
                    q1 q1VarBeginTransaction5 = otpFragmentV3.getParentFragmentManager().beginTransaction();
                    q1VarBeginTransaction5.getClass();
                    q1VarBeginTransaction5.i(fragmentFindFragmentByTag5);
                    ((androidx.fragment.app.a) q1VarBeginTransaction5).p(true);
                    otpFragmentV3.getParentFragmentManager().executePendingTransactions();
                }
                otpFragmentV3.z1(otpFragmentV3.getString(in.swiggy.android.nux_kit.c.login_expired), otpFragmentV3.getString(in.swiggy.android.nux_kit.c.login_expired_description), otpFragmentV3.getString(in.swiggy.android.nux_kit.c.ok), new i(18));
                return true;
            default:
                SignUpFragmentV3 signUpFragmentV3 = (SignUpFragmentV3) baseFragment;
                Fragment fragmentFindFragmentByTag6 = signUpFragmentV3.getParentFragmentManager().findFragmentByTag("sessionExpiredDialogTag");
                if (fragmentFindFragmentByTag6 != null) {
                    q1 q1VarBeginTransaction6 = signUpFragmentV3.getParentFragmentManager().beginTransaction();
                    q1VarBeginTransaction6.getClass();
                    q1VarBeginTransaction6.i(fragmentFindFragmentByTag6);
                    ((androidx.fragment.app.a) q1VarBeginTransaction6).p(true);
                    signUpFragmentV3.getParentFragmentManager().executePendingTransactions();
                }
                signUpFragmentV3.z1(signUpFragmentV3.getString(in.swiggy.android.nux_kit.c.login_expired), signUpFragmentV3.getString(in.swiggy.android.nux_kit.c.login_expired_description), signUpFragmentV3.getString(in.swiggy.android.nux_kit.c.ok), new i(19));
                return true;
        }
    }

    @Override // in.swiggy.android.tejas.network.c
    public final boolean S() {
        switch (this.f29585a) {
        }
        return false;
    }
}
