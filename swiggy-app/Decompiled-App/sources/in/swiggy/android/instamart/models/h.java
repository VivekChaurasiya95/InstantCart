package in.swiggy.android.instamart.models;

import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53999a = null;
    public boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f54000c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54001d = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f53999a, hVar.f53999a) && this.b == hVar.b && this.f54000c == hVar.f54000c && this.f54001d == hVar.f54001d;
    }

    public final int hashCode() {
        String str = this.f53999a;
        return Boolean.hashCode(this.f54001d) + w.c(w.c(w.c((str == null ? 0 : str.hashCode()) * 31, 31, false), 31, this.b), 31, this.f54000c);
    }

    public final String toString() {
        String str = this.f53999a;
        boolean z = this.b;
        return k.k(com.airbnb.lottie.compose.a.r("InstamartSearchData(query=", str, ", autoSuggestShimmerFlag=false, isAISearchResults=", z, ", disableAISearchForQuery="), this.f54000c, ", hasSrpTabStrip=", this.f54001d, ")");
    }
}
