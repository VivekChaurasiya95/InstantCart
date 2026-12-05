package in.swiggy.android.nux.loginsignup;

import android.os.Bundle;
import androidx.appcompat.widget.a1;
import androidx.fragment.app.q1;
import in.swiggy.android.nux.fragments.V2SignUpFragment;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends in.swiggy.android.base.g {
    public final in.swiggy.android.nux.interfaces.impl.b D;

    public z(in.swiggy.android.mvvm.services.j jVar) {
        jVar.getClass();
        this.D = (in.swiggy.android.nux.interfaces.impl.b) jVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    public final void p4(String str, String str2, String str3, boolean z) {
        in.swiggy.android.nux.interfaces.impl.b bVar = this.D;
        bVar.getClass();
        int i2 = V2SignUpFragment.c1;
        Bundle bundleG = a1.g("userPhoneNumber", str, "userName", str2);
        bundleG.putString("userEmail", str3);
        bundleG.putBoolean("isSignupPoweredViaTruecaller", z);
        V2SignUpFragment v2SignUpFragment = new V2SignUpFragment();
        v2SignUpFragment.setArguments(bundleG);
        q1 q1VarBeginTransaction = bVar.f60596e.getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(in.swiggy.android.nux.f.signUpActivityContainer, v2SignUpFragment, null);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }

    public final void q4(String str) {
        in.swiggy.android.analytics.gtm.c cVarT = b4().t(str, "click-back-button", "-", 9999);
        cVarT.getClass();
        b4().d(cVarT);
    }
}
