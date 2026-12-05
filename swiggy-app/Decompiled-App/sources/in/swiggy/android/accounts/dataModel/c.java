package in.swiggy.android.accounts.dataModel;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29576a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f29577c;

    public /* synthetic */ c(int i2, boolean z, g gVar, g gVar2) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.f29575a.getDescriptor());
            throw null;
        }
        this.f29576a = z;
        this.b = gVar;
        this.f29577c = gVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f29576a == cVar.f29576a && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f29577c, cVar.f29577c);
    }

    public final int hashCode() {
        return this.f29577c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.f29576a) * 31)) * 31);
    }

    public final String toString() {
        return "AccountReferAndEarnData(enableReferralFlow=" + this.f29576a + ", accountEntryPointTitle=" + this.b + ", accountEntryPointSubTitle=" + this.f29577c + ")";
    }
}
