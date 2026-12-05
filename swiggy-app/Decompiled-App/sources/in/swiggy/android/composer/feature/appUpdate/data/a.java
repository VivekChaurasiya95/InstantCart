package in.swiggy.android.composer.feature.appUpdate.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37812a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f37814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37815e;

    public a(String str, String str2, String str3, List list, boolean z) {
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.f37812a = str;
        this.b = str2;
        this.f37813c = str3;
        this.f37814d = list;
        this.f37815e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f37812a.equals(aVar.f37812a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f37813c, aVar.f37813c) && Intrinsics.e(this.f37814d, aVar.f37814d) && this.f37815e == aVar.f37815e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37815e) + l.d(w.b(w.b(this.f37812a.hashCode() * 31, 31, this.b), 31, this.f37813c), 31, this.f37814d);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AppUpdatePopupUiData(imageUrl=", this.f37812a, ", title=", this.b, ", subtitle=");
        androidx.activity.a.A(sbW, this.f37813c, ", messageList=", this.f37814d, ", isOptional=");
        return w.q(sbW, this.f37815e, ")");
    }
}
