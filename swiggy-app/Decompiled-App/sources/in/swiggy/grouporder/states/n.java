package in.swiggy.grouporder.states;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84568a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f84570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f84571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AssetType f84572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f84573g;

    public n(String str, String str2, String str3, a aVar, a aVar2, AssetType assetType, t tVar) {
        str2.getClass();
        assetType.getClass();
        this.f84568a = str;
        this.b = str2;
        this.f84569c = str3;
        this.f84570d = aVar;
        this.f84571e = aVar2;
        this.f84572f = assetType;
        this.f84573g = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f84568a.equals(nVar.f84568a) && Intrinsics.e(this.b, nVar.b) && this.f84569c.equals(nVar.f84569c) && this.f84570d.equals(nVar.f84570d) && this.f84571e.equals(nVar.f84571e) && this.f84572f == nVar.f84572f && Intrinsics.e(this.f84573g, nVar.f84573g);
    }

    public final int hashCode() {
        int iHashCode = (this.f84572f.hashCode() + ((this.f84571e.hashCode() + ((this.f84570d.hashCode() + w.b(w.b(this.f84568a.hashCode() * 31, 31, this.b), 31, this.f84569c)) * 31)) * 31)) * 31;
        t tVar = this.f84573g;
        return iHashCode + (tVar == null ? 0 : tVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("JoinGroupState(asset=", this.f84568a, ", title=", this.b, ", subtitle=");
        sbW.append(this.f84569c);
        sbW.append(", primaryCta=");
        sbW.append(this.f84570d);
        sbW.append(", secondaryCta=");
        sbW.append(this.f84571e);
        sbW.append(", assetType=");
        sbW.append(this.f84572f);
        sbW.append(", videoState=");
        sbW.append(this.f84573g);
        sbW.append(")");
        return sbW.toString();
    }
}
