package in.swiggy.grouporder.states;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84551a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f84553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f84554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.grouporder.e f84555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.grouporder.e f84556g;

    public d(String str, String str2, String str3, a aVar, a aVar2, in.swiggy.grouporder.e eVar, in.swiggy.grouporder.e eVar2) {
        str2.getClass();
        this.f84551a = str;
        this.b = str2;
        this.f84552c = str3;
        this.f84553d = aVar;
        this.f84554e = aVar2;
        this.f84555f = eVar;
        this.f84556g = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return Intrinsics.e(this.f84551a, dVar.f84551a) && Intrinsics.e(this.b, dVar.b) && this.f84552c.equals(dVar.f84552c) && this.f84553d.equals(dVar.f84553d) && this.f84554e.equals(dVar.f84554e) && this.f84555f == dVar.f84555f && this.f84556g == dVar.f84556g;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f84551a;
        return this.f84556g.hashCode() + ((this.f84555f.hashCode() + ((this.f84554e.hashCode() + ((this.f84553d.hashCode() + w.b(w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f84552c)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CreateGroupQRState(qrCode=", this.f84551a, ", title=", this.b, ", subtitle=");
        sbW.append(this.f84552c);
        sbW.append(", primaryCta=");
        sbW.append(this.f84553d);
        sbW.append(", secondaryCta=");
        sbW.append(this.f84554e);
        sbW.append(", expandQR=");
        sbW.append(this.f84555f);
        sbW.append(", closeButtonClick=");
        sbW.append(this.f84556g);
        sbW.append(")");
        return sbW.toString();
    }
}
