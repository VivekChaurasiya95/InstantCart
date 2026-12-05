package in.swiggy.android.imOverlay.multivariant.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52541a;

    public /* synthetic */ c(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.f52541a = null;
        } else {
            this.f52541a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f52541a, ((c) obj).f52541a);
    }

    public final int hashCode() {
        String str = this.f52541a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("AnalyticsContextPayload(adTrackingId=", this.f52541a, ")");
    }
}
