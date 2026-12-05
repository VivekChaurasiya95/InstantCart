package in.swiggy.android.dagger;

import in.swiggy.android.accounts.fragment.AccountFragment;
import in.swiggy.android.dinersone.ui.bookingDeals.BookingCardListFragment;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import in.swiggy.android.feature.appUpdate.AppUpdateFragment;
import in.swiggy.android.feature.chatbubble.v2.ui.MultiChatV2BottomSheetFragment;
import in.swiggy.android.feature.fullscreenvideo.FullScreenVideoFragment;
import in.swiggy.android.feature.search.srp.improductdescription.InstamartProductDescriptionFragment;
import in.swiggy.android.foodcart.fragments.CartLynxFragment;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.instamartcommons.imReels.fragment.ImReelsFragment;
import in.swiggy.android.nux.fragments.V2ForgotPasswordOtpFragment;
import in.swiggy.android.nux.fragments.V2SignUpFragment;
import in.swiggy.android.nux.login.LoginFragment;
import in.swiggy.android.orderdetails.fragments.OrderDetailsFragment;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.systemcheck.ui.SystemCheckFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39958a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f39959c;

    public m(w1 w1Var, j1 j1Var, u2 u2Var) {
        this.f39958a = 3;
        this.b = w1Var;
        this.f39959c = u2Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f39958a;
        Object obj2 = this.f39959c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                AccountFragment accountFragment = (AccountFragment) obj;
                accountFragment.getClass();
                return new n(w1Var, (l) obj2, accountFragment);
            case 1:
                AddressFragment addressFragment = (AddressFragment) obj;
                addressFragment.getClass();
                return new w(w1Var, (r) obj2, addressFragment);
            case 2:
                BookingCardListFragment bookingCardListFragment = (BookingCardListFragment) obj;
                bookingCardListFragment.getClass();
                return new z(w1Var, (r) obj2, bookingCardListFragment);
            case 3:
                ((CartLynxFragment) obj).getClass();
                return new r(w1Var, (u2) obj2);
            case 4:
                ChatBotScreenFragment chatBotScreenFragment = (ChatBotScreenFragment) obj;
                chatBotScreenFragment.getClass();
                return new f1(w1Var, (z) obj2, chatBotScreenFragment);
            case 5:
                ((FaqBottomSheetFragment) obj).getClass();
                return new c1(w1Var, (c5) obj2);
            case 6:
                ((FaqBottomSheetFragment) obj).getClass();
                return new c1(w1Var, (q) obj2);
            case 7:
                FullScreenVideoFragment fullScreenVideoFragment = (FullScreenVideoFragment) obj;
                fullScreenVideoFragment.getClass();
                return new f0(w1Var, (c1) obj2, fullScreenVideoFragment);
            case 8:
                FullScreenVideoFragment fullScreenVideoFragment2 = (FullScreenVideoFragment) obj;
                fullScreenVideoFragment2.getClass();
                return new f0(w1Var, (c1) obj2, fullScreenVideoFragment2, (byte) 0);
            case 9:
                ((AppUpdateFragment) obj).getClass();
                return new c1(w1Var, (a0) obj2);
            case 10:
                ImReelsFragment imReelsFragment = (ImReelsFragment) obj;
                imReelsFragment.getClass();
                return new x3(w1Var, (w3) obj2, imReelsFragment);
            case 11:
                InstamartProductDescriptionFragment instamartProductDescriptionFragment = (InstamartProductDescriptionFragment) obj;
                instamartProductDescriptionFragment.getClass();
                return new x0(w1Var, (a0) obj2, instamartProductDescriptionFragment);
            case 12:
                ((LynxFragment) obj).getClass();
                return new o3(w1Var, (l) obj2);
            case 13:
                LoginFragment loginFragment = (LoginFragment) obj;
                loginFragment.getClass();
                return new x(w1Var, (l) obj2, loginFragment);
            case 14:
                ((MultiChatV2BottomSheetFragment) obj).getClass();
                return new s(w1Var, (k4) obj2, 21);
            case 15:
                OrderDetailsFragment orderDetailsFragment = (OrderDetailsFragment) obj;
                orderDetailsFragment.getClass();
                return new z(w1Var, (a0) obj2, orderDetailsFragment);
            case 16:
                ((SystemCheckFragment) obj).getClass();
                return new m5(w1Var, (m5) obj2);
            case 17:
                V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment = (V2ForgotPasswordOtpFragment) obj;
                v2ForgotPasswordOtpFragment.getClass();
                return new l(w1Var, (a0) obj2, v2ForgotPasswordOtpFragment);
            default:
                V2SignUpFragment v2SignUpFragment = (V2SignUpFragment) obj;
                v2SignUpFragment.getClass();
                return new x(w1Var, (a0) obj2, v2SignUpFragment);
        }
    }

    public /* synthetic */ m(w1 w1Var, dagger.android.b bVar, int i2) {
        this.f39958a = i2;
        this.b = w1Var;
        this.f39959c = bVar;
    }
}
