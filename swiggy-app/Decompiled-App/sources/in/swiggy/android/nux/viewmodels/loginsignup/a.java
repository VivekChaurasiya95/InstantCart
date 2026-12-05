package in.swiggy.android.nux.viewmodels.loginsignup;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.widget.a1;
import androidx.fragment.app.q1;
import in.swiggy.android.nux.fragments.V2ForgotPasswordOtpFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.base.g {
    public final in.swiggy.android.nux.interfaces.impl.a D;

    public a(in.swiggy.android.mvvm.services.j jVar) {
        jVar.getClass();
        this.D = (in.swiggy.android.nux.interfaces.impl.a) jVar;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment;
        in.swiggy.android.nux.interfaces.impl.a aVar = this.D;
        V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment2 = aVar.f60595e;
        if (!Intrinsics.e(v2ForgotPasswordOtpFragment2 != null ? Boolean.valueOf(v2ForgotPasswordOtpFragment2.isVisible()) : null, Boolean.TRUE) || (v2ForgotPasswordOtpFragment = aVar.f60595e) == null) {
            return;
        }
        v2ForgotPasswordOtpFragment.onActivityResult(i2, i3, intent);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    public final void p4(String str, String str2, String str3) {
        in.swiggy.android.nux.interfaces.impl.a aVar = this.D;
        aVar.getClass();
        int i2 = V2ForgotPasswordOtpFragment.C0;
        Bundle bundleG = a1.g("userPhoneNumber", str, "userCountryCode", str2);
        bundleG.putString("comingFrom", str3);
        V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment = new V2ForgotPasswordOtpFragment();
        v2ForgotPasswordOtpFragment.setArguments(bundleG);
        aVar.f60595e = v2ForgotPasswordOtpFragment;
        q1 q1VarBeginTransaction = ((in.swiggy.android.mvvm.services.m) aVar.f12629a).getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(in.swiggy.android.nux.f.forgotPasswordActivityContainer, v2ForgotPasswordOtpFragment, null);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    public final Boolean q4() {
        boolean z;
        in.swiggy.android.nux.interfaces.impl.a aVar = this.D;
        V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment = aVar.f60595e;
        Boolean boolValueOf = v2ForgotPasswordOtpFragment != null ? Boolean.valueOf(((n) v2ForgotPasswordOtpFragment.u1()).e2) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolValueOf, bool)) {
            z = true;
        } else {
            V2ForgotPasswordOtpFragment v2ForgotPasswordOtpFragment2 = aVar.f60595e;
            if (Intrinsics.e(v2ForgotPasswordOtpFragment2 != null ? Boolean.valueOf(((n) v2ForgotPasswordOtpFragment2.u1()).g2) : null, bool)) {
                z = true;
            } else {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
