package in.swiggy.android.tejas.feature.listing.facets.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    @NotNull
    private final String icon;

    @NotNull
    private final String label;

    @NotNull
    private final String placeholder;
    private final long threshold;

    public k(long j2, String str, String str2, String str3) {
        this.label = str;
        this.icon = str2;
        this.placeholder = str3;
        this.threshold = j2;
    }

    public final String a() {
        return this.icon;
    }

    public final String b() {
        return this.label;
    }

    public final String c() {
        return this.placeholder;
    }

    public final long d() {
        return this.threshold;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.label, kVar.label) && Intrinsics.e(this.icon, kVar.icon) && Intrinsics.e(this.placeholder, kVar.placeholder) && this.threshold == kVar.threshold;
    }

    public final int hashCode() {
        return Long.hashCode(this.threshold) + w.b(w.b(this.label.hashCode() * 31, 31, this.icon), 31, this.placeholder);
    }

    public final String toString() {
        String str = this.label;
        String str2 = this.icon;
        String str3 = this.placeholder;
        long j2 = this.threshold;
        StringBuilder sbW = w.w("MoreFilter(label=", str, ", icon=", str2, ", placeholder=");
        com.appsflyer.internal.k.r(j2, str3, ", threshold=", sbW);
        sbW.append(")");
        return sbW.toString();
    }
}
