package androidx.core.os;

import android.os.LocaleList;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f9806a;

    public j(LocaleList localeList) {
        this.f9806a = localeList;
    }

    public final boolean equals(Object obj) {
        return this.f9806a.equals(((j) obj).f9806a);
    }

    public final int hashCode() {
        return this.f9806a.hashCode();
    }

    public final String toString() {
        return this.f9806a.toString();
    }
}
