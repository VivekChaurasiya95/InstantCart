package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static final i b = new i(new j(new LocaleList(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f9805a;

    public i(j jVar) {
        this.f9805a = jVar;
    }

    public static i a(String str) {
        if (str == null || str.isEmpty()) {
            return b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = strArrSplit[i2];
            int i3 = h.f9804a;
            localeArr[i2] = Locale.forLanguageTag(str2);
        }
        return new i(new j(new LocaleList(localeArr)));
    }

    public final Locale b(int i2) {
        return this.f9805a.f9806a.get(i2);
    }

    public final int c() {
        return this.f9805a.f9806a.size();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f9805a.equals(((i) obj).f9805a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9805a.f9806a.hashCode();
    }

    public final String toString() {
        return this.f9805a.f9806a.toString();
    }
}
