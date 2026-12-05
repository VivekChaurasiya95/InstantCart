package in.swiggy.grouporder.states;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84579a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.grouporder.e f84580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.grouporder.e f84581d;

    public r(String str, String str2, in.swiggy.grouporder.e eVar, in.swiggy.grouporder.e eVar2) {
        this.f84579a = str;
        this.b = str2;
        this.f84580c = eVar;
        this.f84581d = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r) {
            r rVar = (r) obj;
            return this.f84579a.equals(rVar.f84579a) && this.b.equals(rVar.b) && this.f84580c == rVar.f84580c && this.f84581d == rVar.f84581d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f84581d.hashCode() + ((this.f84580c.hashCode() + w.b(this.f84579a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ShowReplaceCartDialogState(oldRestaurantName=", this.f84579a, ", newRestaurantName=", this.b, ", onReplace=");
        sbW.append(this.f84580c);
        sbW.append(", onCancel=");
        sbW.append(this.f84581d);
        sbW.append(")");
        return sbW.toString();
    }
}
