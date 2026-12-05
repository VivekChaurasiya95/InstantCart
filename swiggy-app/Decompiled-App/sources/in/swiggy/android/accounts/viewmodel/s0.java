package in.swiggy.android.accounts.viewmodel;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.accounts.components.data.header.ReferAndEarnUiMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class s0 extends in.swiggy.android.base.h {
    public final int A;
    public final Integer B;
    public final Function0 C;
    public final Function0 D;
    public final boolean E;
    public final boolean F;
    public final swiggy.android.tejas.feature.referral.model.a G;
    public final boolean H;
    public final String I;
    public final ReferAndEarnUiMode J;
    public final String v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public s0(String str, String str2, String str3, String str4, String str5, int i2, Integer num, Function0 function0, Function0 function1, boolean z, swiggy.android.tejas.feature.referral.model.a aVar, boolean z2, String str6, ReferAndEarnUiMode referAndEarnUiMode, int i3) {
        str3 = (i3 & 4) != 0 ? null : str3;
        str4 = (i3 & 8) != 0 ? null : str4;
        swiggy.android.tejas.feature.referral.model.a aVar2 = (i3 & Barcode.FORMAT_PDF417) == 0 ? aVar : null;
        boolean z3 = (i3 & 4096) != 0 ? false : z2;
        String str7 = (i3 & 8192) != 0 ? "" : str6;
        ReferAndEarnUiMode referAndEarnUiMode2 = (i3 & 16384) != 0 ? ReferAndEarnUiMode.V1 : referAndEarnUiMode;
        str.getClass();
        str2.getClass();
        str7.getClass();
        referAndEarnUiMode2.getClass();
        this.v = str;
        this.w = str2;
        this.x = str3;
        this.y = str4;
        this.z = str5;
        this.A = i2;
        this.B = num;
        this.C = function0;
        this.D = function1;
        this.E = z;
        this.F = true;
        this.G = aVar2;
        this.H = z3;
        this.I = str7;
        this.J = referAndEarnUiMode2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
