package in.swiggy.android.accounts.viewmodel;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 extends in.swiggy.android.base.h {
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final f z;

    public v0(String str, String str2, String str3, String str4, f fVar) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.v = str;
        this.w = str2;
        this.x = str3;
        this.y = str4;
        this.z = fVar;
    }

    public final boolean h4(in.swiggy.android.repositories.interfaces.a aVar) {
        String strM = defpackage.w.m(this.v, this.w, this.x);
        in.swiggy.android.tejas.feature.user.m mVarM = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).M();
        return !strM.equals(mVarM != null ? defpackage.w.m(mVarM.getTitle(), mVarM.getDescription(), mVarM.getWalletMessage()) : null);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
