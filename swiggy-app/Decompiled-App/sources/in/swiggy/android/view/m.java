package in.swiggy.android.view;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68271a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.discovery.usecases.j f68273d;

    public m(String str, Integer num, String str2, in.swiggy.android.discovery.usecases.j jVar) {
        str.getClass();
        this.f68271a = str;
        this.b = num;
        this.f68272c = str2;
        this.f68273d = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            return Intrinsics.e(this.f68271a, mVar.f68271a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f68272c, mVar.f68272c) && this.f68273d == mVar.f68273d;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f68271a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f68272c;
        return this.f68273d.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM = com.appsflyer.internal.k.m("Icon(iconUrl=", this.f68271a, ", backgroundColor=", ", contentDescription=", this.b);
        sbM.append(this.f68272c);
        sbM.append(", onClick=");
        sbM.append(this.f68273d);
        sbM.append(")");
        return sbM.toString();
    }
}
