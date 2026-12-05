package in.swiggy.android.mvvm.viewmodels.account;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.utils.w;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends in.swiggy.android.base.h {
    public MutableLiveData A;
    public MutableLiveData B;
    public MutableLiveData C;
    public MutableLiveData D;
    public MutableLiveData E;
    public MutableLiveData F;
    public MutableLiveData G;
    public Boolean H;
    public j I;
    public j J;
    public j K;
    public in.swiggy.android.commons.utils.a L;
    public Address v;
    public com.google.android.gms.dynamic.d w;
    public boolean x;
    public in.swiggy.android.swiggylocation.base.a y;
    public MutableLiveData z;

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return ((k) obj).v.getId().equals(this.v.getId());
        }
        return false;
    }

    public final int hashCode() {
        return this.v.getId().hashCode() * 31;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        MutableLiveData mutableLiveData = this.z;
        in.swiggy.android.swiggylocation.base.a aVar = this.y;
        Address address = this.v;
        in.swiggy.address.utils.c cVar = (in.swiggy.address.utils.c) aVar;
        cVar.getClass();
        address.getClass();
        mutableLiveData.setValue(address.x());
        this.A.setValue(address.J());
        MutableLiveData mutableLiveData2 = this.C;
        AddressIconSize addressIconSize = AddressIconSize.size20;
        mutableLiveData2.setValue(cVar.e(address, addressIconSize, true));
        this.D.setValue(cVar.f(address, addressIconSize, true));
        if (!this.x && com.bumptech.glide.d.e0(address.getContactNumber())) {
            this.B.setValue(this.f30505m.d(in.swiggy.android.commonapp.m.address_phone_number_s, !TextUtils.isEmpty(address.getAlternateNumber()) ? address.getAlternateNumber() : address.getContactNumber()));
        }
        MutableLiveData mutableLiveData3 = this.F;
        SharedPreferences sharedPreferences = this.f30503k;
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.L).a();
        boolean z = w.f68107g;
        mutableLiveData3.setValue(Boolean.valueOf(com.facebook.appevents.j.E(sharedPreferences, appTypeA)));
        if (!this.H.booleanValue() || address.getAddressAccuracy() == null) {
            return;
        }
        this.G.setValue(Boolean.valueOf(address.getAddressAccuracy().equals(1)));
    }
}
