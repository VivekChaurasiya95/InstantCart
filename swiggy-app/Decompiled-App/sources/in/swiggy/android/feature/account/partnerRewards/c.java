package in.swiggy.android.feature.account.partnerRewards;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47617a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f47618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f47619d;

    public /* synthetic */ c(String str, String str2, int i2, String str3, boolean z) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.f47616a.getDescriptor());
            throw null;
        }
        this.f47617a = str;
        this.b = str2;
        this.f47618c = z;
        if ((i2 & 8) == 0) {
            this.f47619d = null;
        } else {
            this.f47619d = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f47617a, cVar.f47617a) && Intrinsics.e(this.b, cVar.b) && this.f47618c == cVar.f47618c && Intrinsics.e(this.f47619d, cVar.f47619d);
    }

    public final int hashCode() {
        int iC = w.c(w.b(this.f47617a.hashCode() * 31, 31, this.b), 31, this.f47618c);
        String str = this.f47619d;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = w.w("PartnerRewardsConfig(title=", this.f47617a, ", subtitle=", this.b, ", newTagValid=");
        sbW.append(this.f47618c);
        sbW.append(", deeplink=");
        sbW.append(this.f47619d);
        sbW.append(")");
        return sbW.toString();
    }

    public c(String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        this.f47617a = str;
        this.b = str2;
        this.f47618c = z;
        this.f47619d = str3;
    }
}
