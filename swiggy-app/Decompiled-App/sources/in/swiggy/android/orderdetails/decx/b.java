package in.swiggy.android.orderdetails.decx;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61181a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f61182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f61183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f61184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f61185f;

    public b(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f61181a = str;
        this.b = str2;
        this.f61182c = str3;
        this.f61183d = str4;
        this.f61184e = str5;
        this.f61185f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f61181a.equals(bVar.f61181a) && this.b.equals(bVar.b) && this.f61182c.equals(bVar.f61182c) && this.f61183d.equals(bVar.f61183d) && Intrinsics.e(this.f61184e, bVar.f61184e) && Intrinsics.e(this.f61185f, bVar.f61185f);
    }

    public final int hashCode() {
        int iB = w.b(w.b(w.b(this.f61181a.hashCode() * 31, 31, this.b), 31, this.f61182c), 31, this.f61183d);
        String str = this.f61184e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f61185f;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DecxChatEntry(title=", this.f61181a, ", subtitle=", this.b, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbW, this.f61182c, ", deeplink=", this.f61183d, ", avatarUrl=");
        return l.w(sbW, this.f61184e, ", iconUrl=", this.f61185f, ")");
    }
}
