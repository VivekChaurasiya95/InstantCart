package in.swiggy.android.mndutils.navigation;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57370a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.collection.compose.b f57372d;

    public r3(String str, ArrayList arrayList, String str2, in.swiggy.android.feature.collection.compose.b bVar) {
        this.f57370a = str;
        this.b = arrayList;
        this.f57371c = str2;
        this.f57372d = bVar;
    }

    public final String a() {
        return this.f57371c;
    }

    public final Function0 b() {
        return this.f57372d;
    }

    public final String c() {
        return this.f57370a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r3) {
            r3 r3Var = (r3) obj;
            return this.f57370a.equals(r3Var.f57370a) && Intrinsics.e(this.b, r3Var.b) && Intrinsics.e(this.f57371c, r3Var.f57371c) && this.f57372d == r3Var.f57372d;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f57370a.hashCode() * 31;
        ArrayList arrayList = this.b;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str = this.f57371c;
        return this.f57372d.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ShowItemPassInvalidHalfCard(screenName=" + this.f57370a + ", parentData=" + this.b + ", itemId=" + this.f57371c + ", onCtaClick=" + this.f57372d + ")";
    }
}
