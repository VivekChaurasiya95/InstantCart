package androidx.compose.ui.text.intl;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f8543a;

    public a(Locale locale) {
        this.f8543a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return Intrinsics.e(this.f8543a.toLanguageTag(), ((a) obj).f8543a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f8543a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f8543a.toLanguageTag();
    }
}
