package in.swiggy.android.dagger;

import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.nux.loginsignup.notificationpermission.fragment.NotificationPermissionFragment;
import in.swiggy.android.nux.loginsignup.phonenumber.PhoneNumberFragmentV3;
import in.swiggy.android.nux.loginsignup.sharedlogin.SharedLoginOnboardingFragment;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.nux.loginsignup.ui.username.SignUpFragmentV3;

/* JADX INFO: loaded from: classes.dex */
public final class b3 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39360a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e4 f39361c;

    public /* synthetic */ b3(w1 w1Var, e4 e4Var, int i2) {
        this.f39360a = i2;
        this.b = w1Var;
        this.f39361c = e4Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39360a;
        e4 e4Var = this.f39361c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                GiftIntrigueFragment giftIntrigueFragment = (GiftIntrigueFragment) obj;
                giftIntrigueFragment.getClass();
                return new l(w1Var, e4Var, giftIntrigueFragment);
            case 1:
                GiftRevealFragment giftRevealFragment = (GiftRevealFragment) obj;
                giftRevealFragment.getClass();
                return new q0(w1Var, e4Var, giftRevealFragment);
            case 2:
                NotificationPermissionFragment notificationPermissionFragment = (NotificationPermissionFragment) obj;
                notificationPermissionFragment.getClass();
                return new x(w1Var, e4Var, notificationPermissionFragment);
            case 3:
                OtpFragmentV3 otpFragmentV3 = (OtpFragmentV3) obj;
                otpFragmentV3.getClass();
                return new s0(w1Var, e4Var, otpFragmentV3);
            case 4:
                PhoneNumberFragmentV3 phoneNumberFragmentV3 = (PhoneNumberFragmentV3) obj;
                phoneNumberFragmentV3.getClass();
                return new w4(w1Var, e4Var, phoneNumberFragmentV3);
            case 5:
                SharedLoginOnboardingFragment sharedLoginOnboardingFragment = (SharedLoginOnboardingFragment) obj;
                sharedLoginOnboardingFragment.getClass();
                return new v4(w1Var, e4Var, sharedLoginOnboardingFragment);
            default:
                SignUpFragmentV3 signUpFragmentV3 = (SignUpFragmentV3) obj;
                signUpFragmentV3.getClass();
                return new l(w1Var, e4Var, signUpFragmentV3);
        }
    }
}
