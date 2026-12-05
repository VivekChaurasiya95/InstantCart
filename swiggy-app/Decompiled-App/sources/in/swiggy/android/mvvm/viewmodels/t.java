package in.swiggy.android.mvvm.viewmodels;

import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.mndutils.locationhalfcard.LocationGPSFragmentDataHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class t implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58221a;
    public final /* synthetic */ u b;

    public /* synthetic */ t(u uVar, int i2) {
        this.f58221a = i2;
        this.b = uVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f58221a;
        u uVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.fragments.locationgps.a aVar = uVar.f58226g;
                if (aVar != null) {
                    aVar.invoke();
                }
                MutableLiveData mutableLiveData = uVar.f58227h;
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData != null) {
                        mutableLiveData.setValue(bool);
                    }
                } else if (mutableLiveData != null) {
                    mutableLiveData.postValue(bool);
                }
                return Unit.f87273a;
            case 1:
                return new in.swiggy.android.dls.button.c(ButtonType.Primary, ((LocationGPSFragmentDataHolder) uVar.f58224e.getValue(uVar, u.f58222j[0])).f57178d, null, null, true, null, 224);
            default:
                in.swiggy.android.fragments.locationgps.a aVar2 = uVar.f58225f;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                MutableLiveData mutableLiveData2 = uVar.f58227h;
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.setValue(bool2);
                    }
                } else if (mutableLiveData2 != null) {
                    mutableLiveData2.postValue(bool2);
                }
                return Unit.f87273a;
        }
    }
}
