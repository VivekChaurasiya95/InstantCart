package in.swiggy.android.accounts.viewmodel;

import androidx.databinding.ObservableField;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends in.swiggy.android.base.h {
    public final boolean A;
    public final boolean B;
    public final Function0 C;
    public final Function0 D;
    public final boolean E;
    public final boolean F;
    public final int G;
    public final ObservableField H;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final boolean z;

    public a0(String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, Function0 function0, f fVar, boolean z4, boolean z5, int i2) {
        fVar.getClass();
        this.v = str;
        this.w = str2;
        this.x = str3;
        this.y = str4;
        this.z = z;
        this.A = z2;
        this.B = z3;
        this.C = function0;
        this.D = fVar;
        this.E = z4;
        this.F = z5;
        this.G = i2;
        this.H = new ObservableField(0);
    }

    public final boolean h4(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.dataencryption.userdetails.g gVar) {
        gVar.getClass();
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        return !(this.v + this.w + this.x + this.y + this.z + this.B).equals(gVar.e() + "+91 - " + gVar.f() + gVar.d() + fVar.N() + fVar.X() + fVar.O());
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
