package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f33687a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33689d;

    public h(String str, String str2, ArrayList arrayList, ArrayList arrayList2) {
        this.f33687a = arrayList;
        this.b = arrayList2;
        this.f33688c = str;
        this.f33689d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f33687a.equals(hVar.f33687a) && Intrinsics.e(this.b, hVar.b) && this.f33688c.equals(hVar.f33688c) && Intrinsics.e(this.f33689d, hVar.f33689d);
    }

    public final int hashCode() {
        int iHashCode = this.f33687a.hashCode() * 31;
        ArrayList arrayList = this.b;
        int iB = defpackage.w.b((iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31, 31, this.f33688c);
        String str = this.f33689d;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchPrintPreview(validatedDocuments=");
        sb.append(this.f33687a);
        sb.append(", documentStatuses=");
        sb.append(this.b);
        sb.append(", storeId=");
        return androidx.camera.camera2.internal.l.w(sb, this.f33688c, ", docIdInFocus=", this.f33689d, ")");
    }
}
