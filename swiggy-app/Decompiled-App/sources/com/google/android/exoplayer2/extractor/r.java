package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f17526a;
    public final t b;

    public r(t tVar, t tVar2) {
        this.f17526a = tVar;
        this.b = tVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f17526a.equals(rVar.f17526a) && this.b.equals(rVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f17526a.hashCode() * 31);
    }

    public final String toString() {
        String string;
        t tVar = this.f17526a;
        String strValueOf = String.valueOf(tVar);
        t tVar2 = this.b;
        if (tVar.equals(tVar2)) {
            string = "";
        } else {
            String strValueOf2 = String.valueOf(tVar2);
            StringBuilder sb = new StringBuilder(strValueOf2.length() + 2);
            sb.append(", ");
            sb.append(strValueOf2);
            string = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder(string.length() + strValueOf.length() + 2);
        sb2.append("[");
        sb2.append(strValueOf);
        sb2.append(string);
        sb2.append("]");
        return sb2.toString();
    }
}
