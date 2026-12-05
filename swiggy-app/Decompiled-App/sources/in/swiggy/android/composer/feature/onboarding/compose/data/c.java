package in.swiggy.android.composer.feature.onboarding.compose.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38019a;

    public c(String str) {
        this.f38019a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f38019a, ((c) obj).f38019a);
    }

    public final int hashCode() {
        String str = this.f38019a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("Error(text=", this.f38019a, ")");
    }
}
