package in.swiggy.android.accounts.viewmodel;

import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 extends in.swiggy.android.base.h {
    public final Integer A;
    public final MutableLiveData B;
    public final int v;
    public final String w;
    public final Function0 x;
    public final LiveData y;
    public final boolean z;

    public j0(int i2, String str, Function0 function0, MutableLiveData mutableLiveData, ObservableField observableField, Integer num, int i3) {
        observableField = (i3 & 16) != 0 ? new ObservableField("") : observableField;
        int i4 = 0;
        boolean z = (i3 & 32) == 0;
        str.getClass();
        mutableLiveData.getClass();
        observableField.getClass();
        this.v = i2;
        this.w = str;
        this.x = function0;
        this.y = mutableLiveData;
        this.z = z;
        this.A = num;
        MutableLiveData mutableLiveData2 = new MutableLiveData("");
        this.B = mutableLiveData2;
        mutableLiveData2.postValue(observableField.e());
        observableField.z(new in.swiggy.android.composer.common.m(i4, mutableLiveData2, observableField));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
