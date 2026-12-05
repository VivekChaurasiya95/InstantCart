package in.swiggy.android.nux.loginsignup.phonenumber;

import android.view.View;
import in.swiggy.android.nux.databinding.u;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class f implements in.swiggy.android.nux.onboarding.services.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PhoneNumberFragmentV3 f60781a;
    public in.swiggy.android.view.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f60782c;

    public f(PhoneNumberFragmentV3 phoneNumberFragmentV3) {
        phoneNumberFragmentV3.getClass();
        this.f60781a = phoneNumberFragmentV3;
        this.f60782c = LazyKt.lazy(new e(this, 1));
    }

    @Override // in.swiggy.android.nux.onboarding.services.interfaces.a
    public final void a(String str) {
        str.getClass();
        in.swiggy.android.view.l lVar = this.b;
        View view = ((u) this.f60782c.getF87262a()).f10142e;
        view.getClass();
        this.b = in.swiggy.android.notificationkit.processors.b.I(lVar, view, str, 0);
    }
}
