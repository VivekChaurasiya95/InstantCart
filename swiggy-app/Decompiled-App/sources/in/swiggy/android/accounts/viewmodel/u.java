package in.swiggy.android.accounts.viewmodel;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends in.swiggy.android.base.h {
    public final String v;
    public final String w;
    public final Function0 x;
    public String y;
    public final ObservableField z;

    public u(String str, String str2, Function0 function0) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        this.v = str;
        this.w = str2;
        this.x = function0;
        ObservableField observableField = new ObservableField();
        this.z = observableField;
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(observableField.b);
        observableField.z(new in.swiggy.android.composer.common.m(0, mutableLiveData, observableField));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
