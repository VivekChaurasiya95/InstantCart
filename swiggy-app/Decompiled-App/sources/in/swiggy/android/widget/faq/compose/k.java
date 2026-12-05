package in.swiggy.android.widget.faq.compose;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f71441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f71442f;

    public k(String str, String str2, ArrayList arrayList, a aVar) {
        str.getClass();
        this.f71439c = str;
        this.f71440d = str2;
        this.f71441e = arrayList;
        this.f71442f = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f71439c, kVar.f71439c) && Intrinsics.e(this.f71440d, kVar.f71440d) && Intrinsics.e(this.f71441e, kVar.f71441e) && Intrinsics.e(this.f71442f, kVar.f71442f);
    }

    public final int hashCode() {
        return this.f71442f.hashCode() + androidx.activity.a.c(this.f71441e, w.b(this.f71439c.hashCode() * 31, 31, this.f71440d), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f71439c;
    }

    public final String toString() {
        StringBuilder sbW = w.w("FaqUiItem(id=", this.f71439c, ", title=", this.f71440d, ", items=");
        sbW.append(this.f71441e);
        sbW.append(", onItemImpression=");
        sbW.append(this.f71442f);
        sbW.append(")");
        return sbW.toString();
    }
}
