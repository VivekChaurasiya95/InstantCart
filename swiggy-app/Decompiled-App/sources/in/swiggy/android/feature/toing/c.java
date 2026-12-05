package in.swiggy.android.feature.toing;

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
    public final String f50536a;

    public /* synthetic */ c(int i2, String str) {
        if ((i2 & 1) == 0) {
            this.f50536a = "";
        } else {
            this.f50536a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f50536a, ((c) obj).f50536a);
    }

    public final int hashCode() {
        return this.f50536a.hashCode();
    }

    public final String toString() {
        return w.D("ToingReferralStaticConfigs(referLeadingIcon=", this.f50536a, ")");
    }
}
