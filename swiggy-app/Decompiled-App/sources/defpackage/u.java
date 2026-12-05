package defpackage;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f91097a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f91098c;

    public u(String str, String str2, String str3) {
        a.u(str, str2, str3);
        this.f91097a = str;
        this.b = str2;
        this.f91098c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.e(this.f91097a, uVar.f91097a) && Intrinsics.e(this.b, uVar.b) && Intrinsics.e(this.f91098c, uVar.f91098c);
    }

    public final int hashCode() {
        return this.f91098c.hashCode() + w.b(this.f91097a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(w.w("ProxyCookieSubmissionFields(cId=", this.f91097a, ", nce=", this.b, ", pnh="), this.f91098c, ")");
    }
}
