package in.swiggy.android.nux.loginsignup.giftreveal;

import android.view.View;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.notificationkit.processors.b;
import in.swiggy.android.nux.databinding.m;
import in.swiggy.android.nux.databinding.p;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftIntrigueFragment;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.nux.loginsignup.ui.otp.OtpFragmentV3;
import in.swiggy.android.view.l;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.nux.onboarding.services.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60663a = 0;
    public l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f60664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BaseFragment f60665d;

    public a(GiftIntrigueFragment giftIntrigueFragment) {
        giftIntrigueFragment.getClass();
        this.f60665d = giftIntrigueFragment;
        this.f60664c = LazyKt.lazy(new x(this, 26));
    }

    @Override // in.swiggy.android.nux.onboarding.services.interfaces.a
    public final void a(String str) {
        int i2 = this.f60663a;
        Lazy lazy = this.f60664c;
        str.getClass();
        switch (i2) {
            case 0:
                l lVar = this.b;
                View view = ((in.swiggy.android.nux.databinding.l) lazy.getF87262a()).f10142e;
                view.getClass();
                this.b = b.I(lVar, view, str, 0);
                break;
            case 1:
                l lVar2 = this.b;
                View view2 = ((m) lazy.getF87262a()).f10142e;
                view2.getClass();
                this.b = b.I(lVar2, view2, str, 0);
                break;
            default:
                l lVar3 = this.b;
                View view3 = ((p) lazy.getF87262a()).f10142e;
                view3.getClass();
                this.b = b.I(lVar3, view3, str, 0);
                break;
        }
    }

    public a(OtpFragmentV3 otpFragmentV3) {
        otpFragmentV3.getClass();
        this.f60665d = otpFragmentV3;
        this.f60664c = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 0));
    }

    public a(GiftRevealFragment giftRevealFragment) {
        giftRevealFragment.getClass();
        this.f60665d = giftRevealFragment;
        this.f60664c = LazyKt.lazy(new x(this, 27));
    }
}
