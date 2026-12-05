package in.swiggy.dls.im.componentkit.items;

import androidx.databinding.ObservableBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f84182a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableBoolean f84183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f84184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f84185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f84186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f84187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f84188h;

    public w(Integer num, boolean z, ObservableBoolean observableBoolean, Function1 function1, Function0 function0, boolean z2, String str, boolean z3, int i2) {
        z = (i2 & 2) != 0 ? false : z;
        observableBoolean = (i2 & 4) != 0 ? new ObservableBoolean(false) : observableBoolean;
        function1 = (i2 & 8) != 0 ? null : function1;
        function0 = (i2 & 16) != 0 ? null : function0;
        z2 = (i2 & 32) != 0 ? true : z2;
        str = (i2 & 64) != 0 ? null : str;
        z3 = (i2 & 128) != 0 ? false : z3;
        observableBoolean.getClass();
        this.f84182a = num;
        this.b = z;
        this.f84183c = observableBoolean;
        this.f84184d = function1;
        this.f84185e = function0;
        this.f84186f = z2;
        this.f84187g = str;
        this.f84188h = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f84182a.equals(wVar.f84182a) && this.b == wVar.b && this.f84183c.equals(wVar.f84183c) && Intrinsics.e(this.f84184d, wVar.f84184d) && Intrinsics.e(this.f84185e, wVar.f84185e) && this.f84186f == wVar.f84186f && Intrinsics.e(this.f84187g, wVar.f84187g) && this.f84188h == wVar.f84188h;
    }

    public final int hashCode() {
        int iHashCode = (this.f84183c.hashCode() + defpackage.w.c(this.f84182a.hashCode() * 31, 31, this.b)) * 31;
        Function1 function1 = this.f84184d;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0 function0 = this.f84185e;
        int iC = defpackage.w.c((iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31, 31, this.f84186f);
        String str = this.f84187g;
        return Boolean.hashCode(this.f84188h) + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ItemPassDataModel(passPrice=");
        sb.append(this.f84182a);
        sb.append(", isSelected=");
        sb.append(this.b);
        sb.append(", passSelectionDisabled=");
        sb.append(this.f84183c);
        sb.append(", onPassSelectionChanged=");
        sb.append(this.f84184d);
        sb.append(", onDisabledButtonClick=");
        sb.append(this.f84185e);
        sb.append(", isAvailable=");
        sb.append(this.f84186f);
        sb.append(", salePricePpu=");
        return com.swiggy.assure.v1.x0.n(sb, this.f84187g, ", isCurrentPriceVariant=", this.f84188h, ")");
    }
}
