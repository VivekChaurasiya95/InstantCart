package in.swiggy.android.accounts.viewmodel;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends in.swiggy.android.base.h {
    public final int A;
    public final Integer B;
    public final Function0 C;
    public final boolean D;
    public final String v;
    public final String w;
    public final String x;
    public final boolean y;
    public boolean z;

    public s(String str, String str2, String str3, boolean z, int i2, Integer num, Function0 function0, boolean z2, int i3) {
        z2 = (i3 & 512) != 0 ? false : z2;
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.v = str;
        this.w = str2;
        this.x = str3;
        this.y = z;
        this.z = true;
        this.A = i2;
        this.B = num;
        this.C = function0;
        this.D = z2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
