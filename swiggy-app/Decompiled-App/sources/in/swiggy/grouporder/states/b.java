package in.swiggy.grouporder.states;

import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84543a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f84545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f84546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f84547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AssetType f84548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f84549h;

    public b(String str, String str2, String str3, a aVar, a aVar2, Function0 function0, AssetType assetType, t tVar) {
        str2.getClass();
        assetType.getClass();
        this.f84543a = str;
        this.b = str2;
        this.f84544c = str3;
        this.f84545d = aVar;
        this.f84546e = aVar2;
        this.f84547f = function0;
        this.f84548g = assetType;
        this.f84549h = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f84543a.equals(bVar.f84543a) && Intrinsics.e(this.b, bVar.b) && this.f84544c.equals(bVar.f84544c) && this.f84545d.equals(bVar.f84545d) && Intrinsics.e(this.f84546e, bVar.f84546e) && this.f84547f.equals(bVar.f84547f) && this.f84548g == bVar.f84548g && Intrinsics.e(this.f84549h, bVar.f84549h);
    }

    public final int hashCode() {
        int iHashCode = (this.f84545d.hashCode() + w.b(w.b(this.f84543a.hashCode() * 31, 31, this.b), 31, this.f84544c)) * 31;
        a aVar = this.f84546e;
        int iHashCode2 = (this.f84548g.hashCode() + androidx.activity.a.e(this.f84547f, (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31, 31)) * 31;
        t tVar = this.f84549h;
        return iHashCode2 + (tVar != null ? tVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CreateGroupFTUEState(asset=", this.f84543a, ", title=", this.b, ", subtitle=");
        sbW.append(this.f84544c);
        sbW.append(", primaryCta=");
        sbW.append(this.f84545d);
        sbW.append(", secondaryCta=");
        sbW.append(this.f84546e);
        sbW.append(", closeButtonClick=");
        sbW.append(this.f84547f);
        sbW.append(", assetType=");
        sbW.append(this.f84548g);
        sbW.append(", videoState=");
        sbW.append(this.f84549h);
        sbW.append(")");
        return sbW.toString();
    }
}
