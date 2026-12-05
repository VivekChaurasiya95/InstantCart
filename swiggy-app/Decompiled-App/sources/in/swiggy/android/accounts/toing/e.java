package in.swiggy.android.accounts.toing;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29695a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29698e;

    public /* synthetic */ e(int i2, String str, String str2, String str3, String str4, String str5) {
        if (31 != (i2 & 31)) {
            a2.b(i2, 31, c.f29694a.getDescriptor());
            throw null;
        }
        this.f29695a = str;
        this.b = str2;
        this.f29696c = str3;
        this.f29697d = str4;
        this.f29698e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f29695a, eVar.f29695a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f29696c, eVar.f29696c) && Intrinsics.e(this.f29697d, eVar.f29697d) && Intrinsics.e(this.f29698e, eVar.f29698e);
    }

    public final int hashCode() {
        return this.f29698e.hashCode() + w.b(w.b(w.b(this.f29695a.hashCode() * 31, 31, this.b), 31, this.f29696c), 31, this.f29697d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ToingReferralConfig(message=", this.f29695a, ", referralImageId=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f29696c, ", sectionTitle=", this.f29697d, ", sectionSubTitle=");
        return l.v(sbW, this.f29698e, ")");
    }
}
