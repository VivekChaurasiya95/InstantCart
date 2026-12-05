package in.swiggy.android.feature.explicitSignals.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.foodcommons.i;
import in.swiggy.android.mndutils.model.FtuePopupDataItem;
import in.swiggy.android.mvvm.services.k;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableArrayList f48678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f48679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f48680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f48681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f48682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f48683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f48684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f48685k;

    public b(k kVar) {
        kVar.getClass();
        this.f48678d = new ObservableArrayList();
        this.f48679e = new ObservableField();
        this.f48680f = kVar.getString(i.explicit_ftue_title);
        this.f48681g = new ObservableField(0);
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.f48682h = mutableLiveData;
        this.f48683i = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData(bool);
        this.f48684j = mutableLiveData2;
        this.f48685k = mutableLiveData2;
    }

    public final ObservableField R3() {
        return this.f48681g;
    }

    public final LiveData S3() {
        return this.f48683i;
    }

    public final MutableLiveData T3() {
        return this.f48685k;
    }

    public final void U3(in.swiggy.android.dls.a aVar) {
        aVar.getClass();
        this.f48679e.f(aVar);
    }

    public final void V3(List list) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            FtuePopupDataItem ftuePopupDataItem = (FtuePopupDataItem) it.next();
            this.f48678d.add(new a(ftuePopupDataItem.f57185a, ftuePopupDataItem.b));
        }
    }
}
