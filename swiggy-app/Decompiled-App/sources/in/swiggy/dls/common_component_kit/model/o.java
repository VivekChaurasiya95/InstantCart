package in.swiggy.dls.common_component_kit.model;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79676a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.compose.filterchip.c f79677c;

    public o(String str, String str2, in.swiggy.android.dls.compose.filterchip.c cVar) {
        this.f79676a = str;
        this.b = str2;
        this.f79677c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            return this.f79676a.equals(oVar.f79676a) && this.b.equals(oVar.b) && this.f79677c == oVar.f79677c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f79677c.hashCode() + w.b(this.f79676a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ReminderNote(title=", this.f79676a, ", subtitle=", this.b, ", onClick=");
        sbW.append(this.f79677c);
        sbW.append(")");
        return sbW.toString();
    }
}
