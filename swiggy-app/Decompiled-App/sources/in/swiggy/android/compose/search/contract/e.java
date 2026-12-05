package in.swiggy.android.compose.search.contract;

import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36049a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f36050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f36051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f36052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f36053f;

    public e(String str, String str2, boolean z, List list, List list2, List list3) {
        str.getClass();
        str2.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.f36049a = str;
        this.b = str2;
        this.f36050c = z;
        this.f36051d = list;
        this.f36052e = list2;
        this.f36053f = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f36049a, eVar.f36049a) && Intrinsics.e(this.b, eVar.b) && this.f36050c == eVar.f36050c && Intrinsics.e(this.f36051d, eVar.f36051d) && Intrinsics.e(this.f36052e, eVar.f36052e) && Intrinsics.e(this.f36053f, eVar.f36053f);
    }

    public final int hashCode() {
        return this.f36053f.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(w.c(w.b(this.f36049a.hashCode() * 31, 31, this.b), 31, this.f36050c), 31, this.f36051d), 31, this.f36052e);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ResultDisplayed(query=", this.f36049a, ", selectedTabId=", this.b, ", areResultsLoaded=");
        com.airbnb.lottie.compose.a.z(sbW, this.f36050c, ", restoIdList=", this.f36051d, ", dishRestoIdList=");
        sbW.append(this.f36052e);
        sbW.append(", dishItemIdList=");
        sbW.append(this.f36053f);
        sbW.append(")");
        return sbW.toString();
    }
}
