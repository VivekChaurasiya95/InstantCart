package in.swiggy.android.track.v4.viewmodels.widgetvm;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f67680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.fyiscrollablebanner.model.a f67681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.b f67682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f67683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f67685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f67686j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f67687k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f67688l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f67689m;
    public final float n;
    public final float o;
    public final ObservableArrayList p;
    public final MutableLiveData q;
    public final d r;
    public final d s;

    public e(String str, in.swiggy.android.track.v4.data.fyiscrollablebanner.model.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar2, dagger.b bVar, in.swiggy.android.listingkit.interfaces.e eVar, in.swiggy.android.track.v4.navigation.a aVar3) {
        str.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        eVar.getClass();
        aVar3.getClass();
        this.f67680d = str;
        this.f67681e = aVar;
        this.f67682f = bVar;
        this.f67683g = eVar;
        this.f67684h = aVar3;
        this.f67685i = 7000;
        this.f67686j = new MutableLiveData(0);
        this.f67687k = new MutableLiveData(Boolean.FALSE);
        this.f67688l = new MutableLiveData(8);
        this.f67689m = new MutableLiveData();
        this.n = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
        this.o = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_neg_2dp);
        this.p = new ObservableArrayList();
        this.q = new MutableLiveData(0);
        this.r = new d(this, 0);
        this.s = new d(this, 1);
    }

    public final void R3(boolean z) {
        if (z) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new FyiScrollableViewModel$handleAutoScroll$$inlined$delayOnUiThread$1(null, this), 2);
        } else {
            this.f67687k.setValue(Boolean.FALSE);
        }
    }

    public final void S3() {
        ObservableArrayList observableArrayList = this.p;
        observableArrayList.clear();
        int i2 = 0;
        for (Object obj : this.f67681e.f66473a) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.fyibanner.model.b bVar = (in.swiggy.android.tejas.feature.fyibanner.model.b) obj;
            if (bVar != null) {
                AnalyticsData analyticsData = (AnalyticsData) this.f67683g.a(i2, bVar);
                in.swiggy.android.mxn.feature.discovery.viewmodels.d dVar = new in.swiggy.android.mxn.feature.discovery.viewmodels.d(bVar, analyticsData != null ? analyticsData.copyWithModifiedValue(this.f67680d) : null, this.s);
                this.f67682f.injectMembers(dVar);
                observableArrayList.add(dVar);
            }
            i2 = i3;
        }
        this.q.setValue(observableArrayList.isEmpty() ? 8 : 0);
        int size = this.f67681e.f66473a.size();
        MutableLiveData mutableLiveData = this.f67688l;
        MutableLiveData mutableLiveData2 = this.f67689m;
        if (size > 1) {
            mutableLiveData2.setValue(Float.valueOf(this.n));
            mutableLiveData.setValue(0);
            R3(true);
        } else {
            mutableLiveData2.setValue(Float.valueOf(this.o));
            mutableLiveData.setValue(8);
            R3(false);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        S3();
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.track.v4.data.fyiscrollablebanner.model.a) {
            in.swiggy.android.track.v4.data.fyiscrollablebanner.model.a aVar = (in.swiggy.android.track.v4.data.fyiscrollablebanner.model.a) obj;
            ArrayList arrayList = aVar.f66473a;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (true) {
                in.swiggy.android.tejas.feature.fyibanner.model.a aVarA = null;
                if (!it.hasNext()) {
                    break;
                }
                in.swiggy.android.tejas.feature.fyibanner.model.b bVar = (in.swiggy.android.tejas.feature.fyibanner.model.b) it.next();
                if (bVar != null) {
                    aVarA = bVar.a();
                }
                arrayList2.add(aVarA);
            }
            ArrayList<in.swiggy.android.tejas.feature.fyibanner.model.b> arrayList3 = this.f67681e.f66473a;
            ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(arrayList3, 10));
            for (in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 : arrayList3) {
                arrayList4.add(bVar2 != null ? bVar2.a() : null);
            }
            if (arrayList2.equals(arrayList4)) {
                return;
            }
            this.f67681e = aVar;
            S3();
        }
    }
}
