package in.swiggy.android.dls.filterchip.inline;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.nux.loginlimit.h f45135a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f45136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UIType f45137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f45138e;

    public /* synthetic */ p(in.swiggy.android.nux.loginlimit.h hVar, String str, UIType uIType, Function1 function1, int i2) {
        this(hVar, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0, (i2 & 8) != 0 ? UIType.DEFAULT : uIType, function1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f45135a, pVar.f45135a) && Intrinsics.e(this.b, pVar.b) && this.f45136c == pVar.f45136c && this.f45137d == pVar.f45137d && Intrinsics.e(this.f45138e, pVar.f45138e);
    }

    public final int hashCode() {
        int iHashCode = this.f45135a.hashCode() * 31;
        String str = this.b;
        return this.f45138e.hashCode() + ((this.f45137d.hashCode() + defpackage.w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f45136c)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InlineChipDataModel(type=");
        sb.append(this.f45135a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", showCrossInSelectedState=");
        sb.append(this.f45136c);
        sb.append(", uiType=");
        sb.append(this.f45137d);
        sb.append(", onSelectionChanged=");
        return androidx.activity.a.q(sb, this.f45138e, ")");
    }

    public p(in.swiggy.android.nux.loginlimit.h hVar, String str, boolean z, UIType uIType, Function1 function1) {
        uIType.getClass();
        function1.getClass();
        this.f45135a = hVar;
        this.b = str;
        this.f45136c = z;
        this.f45137d = uIType;
        this.f45138e = function1;
    }
}
