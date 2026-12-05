package in.swiggy.android.dls.compose.filterchip.model;

import defpackage.w;
import in.swiggy.android.widget.multisizemxn.item.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.commons.utils.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f44271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n f44272f;

    public c(String str, String str2, n nVar) {
        str.getClass();
        str2.getClass();
        this.f44270d = str;
        this.f44271e = str2;
        this.f44272f = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f44270d, cVar.f44270d) && this.f44271e.equals(cVar.f44271e) && Intrinsics.e(this.f44272f, cVar.f44272f);
    }

    public final int hashCode() {
        int iB = w.b(this.f44270d.hashCode() * 31, 31, this.f44271e);
        n nVar = this.f44272f;
        return (iB + (nVar == null ? 0 : nVar.hashCode())) * 1742810335;
    }

    public final String toString() {
        StringBuilder sbW = w.w("More(label=", this.f44270d, ", hint=", this.f44271e, ", icon=");
        sbW.append(this.f44272f);
        sbW.append(", onTextChanged=null, onTextCleared=null, onExpanded=null, onConvertedToInline=null, onExpandStart=null, onCollapseEnd=null, onExpandRequested=null)");
        return sbW.toString();
    }
}
