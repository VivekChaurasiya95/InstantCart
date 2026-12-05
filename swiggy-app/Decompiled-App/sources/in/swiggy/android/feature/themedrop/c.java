package in.swiggy.android.feature.themedrop;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f50529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f50530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData f50531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f50532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f50533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f50534i;

    public c(in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        this.f50529d = cVar;
        this.f50530e = new MutableLiveData();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f50531f = mutableLiveData;
        this.f50532g = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.f50533h = mutableLiveData2;
        this.f50534i = mutableLiveData2;
    }

    public final MutableLiveData R3() {
        return this.f50534i;
    }

    public final MutableLiveData S3() {
        return this.f50532g;
    }

    public final void T3(PopupInfo popupInfo) {
        popupInfo.getClass();
        this.f50530e.postValue(popupInfo);
    }
}
