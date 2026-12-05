package in.swiggy.android.mvvm.viewmodels;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58229a;
    public final /* synthetic */ w b;

    public /* synthetic */ v(w wVar, int i2) {
        this.f58229a = i2;
        this.b = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58229a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                return new MutableLiveData((in.swiggy.android.dls.button.c) wVar.f58237k.getF87262a());
            case 1:
                return new MutableLiveData((in.swiggy.android.dls.button.c) wVar.f58237k.getF87262a());
            case 2:
                kotlin.jvm.functions.c cVar = wVar.f58238l;
                if (cVar != null) {
                    cVar.invoke((Address) wVar.f58231e.getValue(wVar, w.o[0]), wVar.S3(), 1);
                }
                MutableLiveData mutableLiveData = wVar.f58239m;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData != null) {
                        mutableLiveData.setValue(bool);
                    }
                } else if (mutableLiveData != null) {
                    mutableLiveData.postValue(bool);
                }
                wVar.U3(Intrinsics.e(wVar.n, "0") ? "click-add-receiver-details" : "click-add-receiver-number");
                return Unit.f87273a;
            default:
                kotlin.jvm.functions.c cVar2 = wVar.f58238l;
                if (cVar2 != null) {
                    cVar2.invoke((Address) wVar.f58231e.getValue(wVar, w.o[0]), wVar.S3(), 2);
                }
                MutableLiveData mutableLiveData2 = wVar.f58239m;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.setValue(bool2);
                    }
                } else if (mutableLiveData2 != null) {
                    mutableLiveData2.postValue(bool2);
                }
                wVar.U3("click-use-my-number");
                return Unit.f87273a;
        }
    }
}
