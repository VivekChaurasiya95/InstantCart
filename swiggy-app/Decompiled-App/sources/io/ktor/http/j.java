package io.ktor.http;

import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86198a;
    public final String b;

    public j(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f86198a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.text.x.q(jVar.f86198a, this.f86198a, true) && kotlin.text.x.q(jVar.b, this.b, true);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f86198a.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.b.toLowerCase(locale);
        lowerCase2.getClass();
        return lowerCase2.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderValueParam(name=");
        sb.append(this.f86198a);
        sb.append(", value=");
        return androidx.camera.camera2.internal.l.v(sb, this.b, ", escapeValue=false)");
    }
}
