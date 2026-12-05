package in.swiggy.android.dls.filterchip.inline;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.nux.loginlimit.h {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f45099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.feature.search.facets.a f45100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.search.facets.d f45101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.feature.search.facets.d f45102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.feature.search.facets.a f45103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.feature.home.b f45104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.feature.search.facets.d f45105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.feature.search.facets.d f45106k;

    public c(String str, String str2, r rVar, in.swiggy.android.feature.search.facets.a aVar, in.swiggy.android.feature.search.facets.d dVar, in.swiggy.android.feature.search.facets.d dVar2, in.swiggy.android.feature.search.facets.a aVar2, in.swiggy.android.feature.home.b bVar, in.swiggy.android.feature.search.facets.d dVar3, in.swiggy.android.feature.search.facets.d dVar4) {
        str.getClass();
        str2.getClass();
        this.b = str;
        this.f45098c = str2;
        this.f45099d = rVar;
        this.f45100e = aVar;
        this.f45101f = dVar;
        this.f45102g = dVar2;
        this.f45103h = aVar2;
        this.f45104i = bVar;
        this.f45105j = dVar3;
        this.f45106k = dVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            return Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f45098c, cVar.f45098c) && this.f45099d.equals(cVar.f45099d) && this.f45100e == cVar.f45100e && this.f45101f == cVar.f45101f && this.f45102g == cVar.f45102g && this.f45103h == cVar.f45103h && this.f45104i == cVar.f45104i && this.f45105j == cVar.f45105j && this.f45106k == cVar.f45106k;
        }
        return false;
    }

    public final int hashCode() {
        return this.f45106k.hashCode() + ((this.f45105j.hashCode() + ((this.f45104i.hashCode() + ((this.f45103h.hashCode() + ((this.f45102g.hashCode() + ((this.f45101f.hashCode() + ((this.f45100e.hashCode() + ((this.f45099d.hashCode() + defpackage.w.b(this.b.hashCode() * 31, 31, this.f45098c)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("More(label=", this.b, ", hint=", this.f45098c, ", icon=");
        sbW.append(this.f45099d);
        sbW.append(", onTextChanged=");
        sbW.append(this.f45100e);
        sbW.append(", onTextCleared=");
        sbW.append(this.f45101f);
        sbW.append(", onExpanded=");
        sbW.append(this.f45102g);
        sbW.append(", onConvertedToInline=");
        sbW.append(this.f45103h);
        sbW.append(", onExpandStart=");
        sbW.append(this.f45104i);
        sbW.append(", onCollapseEnd=");
        sbW.append(this.f45105j);
        sbW.append(", onExpandRequested=");
        sbW.append(this.f45106k);
        sbW.append(")");
        return sbW.toString();
    }
}
