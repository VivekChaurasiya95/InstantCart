package in.swiggy.android.mvvm.viewmodels.account;

import android.os.Bundle;
import androidx.fragment.app.q1;
import in.swiggy.android.fragments.AddressFragment;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.base.g {
    public final in.swiggy.android.activityservices.impl.a D;

    public d(in.swiggy.android.activityservices.impl.a aVar) {
        this.D = aVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    public final void p4() {
        q1 q1VarBeginTransaction = ((in.swiggy.android.mvvm.services.m) this.D.f12629a).getSupportFragmentManager().beginTransaction();
        q1VarBeginTransaction.j(in.swiggy.android.commonapp.h.address_activity__controller_container, new AddressFragment(), null);
        ((androidx.fragment.app.a) q1VarBeginTransaction).p(true);
    }
}
