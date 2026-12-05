package in.swiggy.android.notificationkit.iconshortcuts;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60365a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60367d;

    public b(String str, String str2, String str3, String str4) {
        this.f60365a = str;
        this.b = str2;
        this.f60366c = str3;
        this.f60367d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f60365a, bVar.f60365a) && Intrinsics.e(this.b, bVar.b) && this.f60366c.equals(bVar.f60366c) && Intrinsics.e(this.f60367d, bVar.f60367d);
    }

    public final int hashCode() {
        String str = this.f60365a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iB = w.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f60366c);
        String str3 = this.f60367d;
        return iB + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return l.w(w.w("SlotInput(itemId=", this.f60365a, ", imageUrl=", this.b, ", actionValue="), this.f60366c, ", label=", this.f60367d, ")");
    }
}
