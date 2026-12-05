package in.swiggy.android.mvvm.viewmodels;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends in.swiggy.android.base.h {
    public final ObservableField v = new ObservableField(0);
    public final MutableLiveData w;
    public final MutableLiveData x;

    public q(String str) {
        MutableLiveData mutableLiveData = new MutableLiveData("");
        this.w = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.x = mutableLiveData2;
        mutableLiveData.setValue(str);
        mutableLiveData2.setValue(str.toLowerCase());
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
