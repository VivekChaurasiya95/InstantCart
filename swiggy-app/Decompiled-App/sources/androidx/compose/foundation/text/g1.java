package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g1 f4721g = new g1((Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, 63);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f4722a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f4723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f4724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f4725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f4726f;

    public /* synthetic */ g1(Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, int i2) {
        this((i2 & 1) != 0 ? null : function1, (i2 & 2) != 0 ? null : function2, (i2 & 4) != 0 ? null : function3, (in.swiggy.android.dls.compose.inputfield.core.e) null, (i2 & 16) != 0 ? null : function4, (i2 & 32) != 0 ? null : function5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f4722a == g1Var.f4722a && this.b == g1Var.b && this.f4723c == g1Var.f4723c && this.f4724d == g1Var.f4724d && this.f4725e == g1Var.f4725e && this.f4726f == g1Var.f4726f;
    }

    public final int hashCode() {
        Function1 function1 = this.f4722a;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function2 = this.b;
        int iHashCode2 = (iHashCode + (function2 != null ? function2.hashCode() : 0)) * 31;
        Function1 function3 = this.f4723c;
        int iHashCode3 = (iHashCode2 + (function3 != null ? function3.hashCode() : 0)) * 31;
        Function1 function4 = this.f4724d;
        int iHashCode4 = (iHashCode3 + (function4 != null ? function4.hashCode() : 0)) * 31;
        Function1 function5 = this.f4725e;
        int iHashCode5 = (iHashCode4 + (function5 != null ? function5.hashCode() : 0)) * 31;
        Function1 function6 = this.f4726f;
        return iHashCode5 + (function6 != null ? function6.hashCode() : 0);
    }

    public g1(Function1 function1, Function1 function2, Function1 function3, in.swiggy.android.dls.compose.inputfield.core.e eVar, Function1 function4, Function1 function5) {
        this.f4722a = function1;
        this.b = function2;
        this.f4723c = function3;
        this.f4724d = eVar;
        this.f4725e = function4;
        this.f4726f = function5;
    }
}
