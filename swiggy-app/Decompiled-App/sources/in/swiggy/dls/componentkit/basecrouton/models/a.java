package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f79981a;
    public final o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f79982c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f79983d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f79984e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f79985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f79986g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f79987h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Float f79988i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f79989j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f79990k;

    public /* synthetic */ a(o0 o0Var, o0 o0Var2, Function0 function0, Integer num, int i2) {
        this(o0Var, (i2 & 2) != 0 ? null : o0Var2, function0, (i2 & 8) != 0 ? null : num, null, null, null, null, null, null, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f79981a, aVar.f79981a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f79982c, aVar.f79982c) && Intrinsics.e(this.f79983d, aVar.f79983d) && Intrinsics.e(this.f79984e, aVar.f79984e) && Intrinsics.e(this.f79985f, aVar.f79985f) && Intrinsics.e(this.f79986g, aVar.f79986g) && Intrinsics.e(this.f79987h, aVar.f79987h) && Intrinsics.e(this.f79988i, aVar.f79988i) && Intrinsics.e(this.f79989j, aVar.f79989j) && this.f79990k == aVar.f79990k;
    }

    public final int hashCode() {
        int iHashCode = this.f79981a.hashCode() * 31;
        o0 o0Var = this.b;
        int iE = androidx.activity.a.e(this.f79982c, (iHashCode + (o0Var == null ? 0 : o0Var.hashCode())) * 31, 31);
        Integer num = this.f79983d;
        int iHashCode2 = (iE + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f79984e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        b bVar = this.f79985f;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        Integer num2 = this.f79986g;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        c cVar = this.f79987h;
        int iHashCode6 = (iHashCode5 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Float f2 = this.f79988i;
        int iHashCode7 = (iHashCode6 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str2 = this.f79989j;
        return Boolean.hashCode(this.f79990k) + ((iHashCode7 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ButtonConfig(title=");
        sb.append(this.f79981a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", onClick=");
        sb.append(this.f79982c);
        sb.append(", backgroundDrawableRes=");
        sb.append(this.f79983d);
        sb.append(", backgroundColorHex=");
        sb.append(this.f79984e);
        sb.append(", iconAsset=");
        sb.append(this.f79985f);
        sb.append(", heightDp=");
        sb.append(this.f79986g);
        sb.append(", padding=");
        sb.append(this.f79987h);
        sb.append(", cornerRadiusDp=");
        sb.append(this.f79988i);
        sb.append(", borderColorHex=");
        sb.append(this.f79989j);
        sb.append(", hugContent=");
        return defpackage.w.q(sb, this.f79990k, ")");
    }

    public a(o0 o0Var, o0 o0Var2, Function0 function0, Integer num, String str, b bVar, Integer num2, c cVar, Float f2, String str2, boolean z) {
        function0.getClass();
        this.f79981a = o0Var;
        this.b = o0Var2;
        this.f79982c = function0;
        this.f79983d = num;
        this.f79984e = str;
        this.f79985f = bVar;
        this.f79986g = num2;
        this.f79987h = cVar;
        this.f79988i = f2;
        this.f79989j = str2;
        this.f79990k = z;
    }
}
