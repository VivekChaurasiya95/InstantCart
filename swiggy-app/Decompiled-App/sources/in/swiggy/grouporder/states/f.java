package in.swiggy.grouporder.states;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84558a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f84559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f84560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.address.v5.ui.map.j f84561e;

    public f(String str, String str2, int i2, a aVar, in.swiggy.address.v5.ui.map.j jVar) {
        str.getClass();
        this.f84558a = str;
        this.b = str2;
        this.f84559c = i2;
        this.f84560d = aVar;
        this.f84561e = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            return Intrinsics.e(this.f84558a, fVar.f84558a) && this.b.equals(fVar.b) && this.f84559c == fVar.f84559c && this.f84560d.equals(fVar.f84560d) && this.f84561e == fVar.f84561e;
        }
        return false;
    }

    public final int hashCode() {
        return this.f84561e.hashCode() + ((this.f84560d.hashCode() + androidx.camera.camera2.internal.l.b(this.f84559c, w.b(this.f84558a.hashCode() * 31, 31, this.b), 31)) * 961);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ErrorState(error=", this.f84558a, ", title=", this.b, ", asset=");
        sbW.append(this.f84559c);
        sbW.append(", primaryCta=");
        sbW.append(this.f84560d);
        sbW.append(", secondaryCta=null, closeButtonClick=");
        sbW.append(this.f84561e);
        sbW.append(")");
        return sbW.toString();
    }
}
