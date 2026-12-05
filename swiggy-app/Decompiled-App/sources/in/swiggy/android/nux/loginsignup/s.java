package in.swiggy.android.nux.loginsignup;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class s {

    @NotNull
    public static final r Companion = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60800a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f60803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f60804f;

    public /* synthetic */ s(int i2, String str, String str2, String str3, String str4, v vVar, String str5) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, q.f60799a.getDescriptor());
            throw null;
        }
        this.f60800a = str;
        this.b = str2;
        this.f60801c = str3;
        this.f60802d = str4;
        this.f60803e = vVar;
        this.f60804f = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.e(this.f60800a, sVar.f60800a) && Intrinsics.e(this.b, sVar.b) && Intrinsics.e(this.f60801c, sVar.f60801c) && Intrinsics.e(this.f60802d, sVar.f60802d) && Intrinsics.e(this.f60803e, sVar.f60803e) && Intrinsics.e(this.f60804f, sVar.f60804f);
    }

    public final int hashCode() {
        return this.f60804f.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f60800a.hashCode() * 31, 31, this.b), 31, this.f60801c), 31, this.f60802d), 31, this.f60803e.f60858a);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("PhoneNumberScreen(progressText=", this.f60800a, ", countryCode=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f60801c, ", button=", this.f60802d, ", error=");
        sbW.append(this.f60803e);
        sbW.append(", phoneNumberField=");
        sbW.append(this.f60804f);
        sbW.append(")");
        return sbW.toString();
    }
}
