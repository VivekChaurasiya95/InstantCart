package in.swiggy.android.accounts.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends in.swiggy.android.base.h {
    public final boolean A;
    public final LiveData B;
    public final LiveData C;
    public final h D;
    public final String v;
    public final String w;
    public final String x;
    public final ArrayList y;
    public final String z;

    public c0(String str, String str2, String str3, ArrayList arrayList, String str4, boolean z, MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, h hVar) {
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
        this.B = mutableLiveData;
        this.C = mutableLiveData2;
        this.D = hVar;
    }

    public final boolean h4(in.swiggy.android.repositories.interfaces.a aVar) {
        String strM = defpackage.w.m(this.v, this.w, this.x);
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        in.swiggy.android.tejas.feature.user.a0 a0VarI = fVar.I();
        String title = a0VarI != null ? a0VarI.getTitle() : null;
        in.swiggy.android.tejas.feature.user.a0 a0VarI2 = fVar.I();
        String subTitle = a0VarI2 != null ? a0VarI2.getSubTitle() : null;
        in.swiggy.android.tejas.feature.user.a0 a0VarI3 = fVar.I();
        return !strM.equals(title + subTitle + (a0VarI3 != null ? a0VarI3.getTag() : null));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
