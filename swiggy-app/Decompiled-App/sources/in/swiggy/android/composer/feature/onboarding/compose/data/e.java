package in.swiggy.android.composer.feature.onboarding.compose.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38021a;

    public e(String str) {
        this.f38021a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f38021a, ((e) obj).f38021a);
    }

    public final int hashCode() {
        String str = this.f38021a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("Success(text=", this.f38021a, ")");
    }
}
