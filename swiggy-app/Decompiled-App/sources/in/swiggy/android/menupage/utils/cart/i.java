package in.swiggy.android.menupage.utils.cart;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56762a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f56763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.serialization.json.l f56764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.serialization.json.l f56765e;

    public /* synthetic */ i(int i2, String str, String str2, String str3, kotlinx.serialization.json.l lVar, kotlinx.serialization.json.l lVar2) {
        if ((i2 & 1) == 0) {
            this.f56762a = null;
        } else {
            this.f56762a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f56763c = null;
        } else {
            this.f56763c = str3;
        }
        if ((i2 & 8) == 0) {
            this.f56764d = null;
        } else {
            this.f56764d = lVar;
        }
        if ((i2 & 16) == 0) {
            this.f56765e = null;
        } else {
            this.f56765e = lVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f56762a, iVar.f56762a) && Intrinsics.e(this.b, iVar.b) && Intrinsics.e(this.f56763c, iVar.f56763c) && Intrinsics.e(this.f56764d, iVar.f56764d) && Intrinsics.e(this.f56765e, iVar.f56765e);
    }

    public final int hashCode() {
        String str = this.f56762a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f56763c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        kotlinx.serialization.json.l lVar = this.f56764d;
        int iHashCode4 = (iHashCode3 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        kotlinx.serialization.json.l lVar2 = this.f56765e;
        return iHashCode4 + (lVar2 != null ? lVar2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CartPrefetchWpConfigRaw(enabled=", this.f56762a, ", cacheTtlMs=", this.b, ", debounceMs=");
        sbW.append(this.f56763c);
        sbW.append(", networkGatingEnabled=");
        sbW.append(this.f56764d);
        sbW.append(", networkGatingSpeeds=");
        sbW.append(this.f56765e);
        sbW.append(")");
        return sbW.toString();
    }
}
