package in.swiggy.android.composer.feature.onboarding.compose.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38020a;

    public d(String str) {
        this.f38020a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f38020a, ((d) obj).f38020a);
    }

    public final int hashCode() {
        String str = this.f38020a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("Loading(text=", this.f38020a, ")");
    }
}
