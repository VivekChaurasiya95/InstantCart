package in.swiggy.android.accounts.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends in.swiggy.android.base.h {
    public final boolean A;
    public final boolean B;
    public final LiveData C;
    public final LiveData D;
    public final h E;
    public final String v;
    public final String w;
    public final String x;
    public final ArrayList y;
    public final String z;

    public q0(String str, String str2, String str3, ArrayList arrayList, String str4, boolean z, boolean z2, MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, h hVar) {
        str2.getClass();
        str3.getClass();
        mutableLiveData.getClass();
        mutableLiveData2.getClass();
        this.v = str;
        this.w = str2;
        this.x = str3;
        this.y = arrayList;
        this.z = str4;
        this.A = z;
        this.B = z2;
        this.C = mutableLiveData;
        this.D = mutableLiveData2;
        this.E = hVar;
    }

    public final boolean h4(in.swiggy.android.repositories.interfaces.a aVar) {
        String str = this.v + this.w + this.x + this.A;
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        in.swiggy.android.tejas.feature.user.a0 a0VarI = fVar.I();
        String title = a0VarI != null ? a0VarI.getTitle() : null;
        in.swiggy.android.tejas.feature.user.a0 a0VarI2 = fVar.I();
        String subTitle = a0VarI2 != null ? a0VarI2.getSubTitle() : null;
        in.swiggy.android.tejas.feature.user.a0 a0VarI3 = fVar.I();
        return !str.equals(title + subTitle + (a0VarI3 != null ? a0VarI3.getTag() : null) + fVar.O());
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
