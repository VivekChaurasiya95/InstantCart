package in.swiggy.android.accounts.viewmodel;

import android.os.Bundle;
import androidx.fragment.app.q1;
import in.swiggy.android.accounts.fragment.AccountFragment;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends in.swiggy.android.base.g {
    public final in.swiggy.android.accounts.activityservices.impl.a D;
    public final in.swiggy.android.accounts.components.ui.header.c E = new in.swiggy.android.accounts.components.ui.header.c(this, 2);

    public a(in.swiggy.android.accounts.activityservices.impl.a aVar) {
        this.D = aVar;
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    public final void p4() {
        q1 q1VarBeginTransaction = ((in.swiggy.android.mvvm.services.m) this.D.f12629a).getSupportFragmentManager().beginTransaction();
        int i2 = in.swiggy.android.accounts.e.accounts_fragment_container;
        int i3 = AccountFragment.U1;
        Bundle bundleG = com.facebook.appevents.cloudbridge.c.g(new Pair("showBack", Boolean.TRUE));
        AccountFragment accountFragment = new AccountFragment();
        accountFragment.setArguments(bundleG);
        q1VarBeginTransaction.j(i2, accountFragment, null);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }
}
