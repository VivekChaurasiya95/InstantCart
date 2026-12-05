package in.swiggy.android.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;

/* JADX INFO: loaded from: classes4.dex */
public final class w8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f40518a;
    public final /* synthetic */ j9 b;

    public w8(AppCompatActivity appCompatActivity, j9 j9Var) {
        this.f40518a = appCompatActivity;
        this.b = j9Var;
    }

    public final void a(PostableOfferRequest postableOfferRequest) {
        AppCompatActivity appCompatActivity = this.f40518a;
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (appCompatActivity.isFinishing() || supportFragmentManager.isDestroyed() || supportFragmentManager.findFragmentByTag("MenuV4CouponCardBottomSheetFragment") != null) {
            return;
        }
        MenuV4CouponCardBottomSheetFragment.a2.getClass();
        MenuV4CouponCardBottomSheetFragment menuV4CouponCardBottomSheetFragmentI = in.swiggy.android.commonapp.navigator.a.i(postableOfferRequest);
        menuV4CouponCardBottomSheetFragmentI.y1 = this.b;
        in.swiggy.android.dodineoutwidgets.di.a.M(menuV4CouponCardBottomSheetFragmentI, supportFragmentManager, "MenuV4CouponCardBottomSheetFragment", false);
    }
}
