package in.swiggy.android.feature.header.location;

import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import coil.f;
import in.swiggy.android.base.h;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.network.interceptors.v;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends h {
    public final io.reactivex.processors.a A;
    public in.swiggy.koordinates.core.e B;
    public u1 C;
    public final in.swiggy.android.commonapp_kit.feature.header.location.a v;
    public final in.swiggy.android.swiggylocation.reverseGeocode.a w;
    public String x;
    public in.swiggy.android.analytics.firebase.b y;
    public final ObservableField z;

    public e(in.swiggy.android.commonapp_kit.feature.header.location.a aVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar2, String str) {
        aVar.getClass();
        aVar2.getClass();
        str.getClass();
        this.v = aVar;
        this.w = aVar2;
        this.x = str;
        this.z = new ObservableField();
        this.A = new io.reactivex.processors.a();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.z.z(new d(this));
        d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.C = n.w(viewModelScope, m.f88127a.plus(new f(a0.f87708a, 14)), null, new LocationHeaderViewModel$subscribeToLocationChanges$2(this, null), 2);
        v.t(a4(), "location_hint_listing", "true");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        u1 u1Var = this.C;
        if (u1Var != null) {
            p.c(u1Var);
        }
    }
}
