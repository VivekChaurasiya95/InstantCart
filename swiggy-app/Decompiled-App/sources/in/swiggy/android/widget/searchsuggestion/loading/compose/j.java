package in.swiggy.android.widget.searchsuggestion.loading.compose;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78248a;
    public final i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f78249c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.thirdparty.moengage.a f78250d;

    public j(String str, i iVar, boolean z, in.swiggy.android.analytics.thirdparty.moengage.a aVar) {
        iVar.getClass();
        this.f78248a = str;
        this.b = iVar;
        this.f78249c = z;
        this.f78250d = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            return this.f78248a.equals(jVar.f78248a) && Intrinsics.e(this.b, jVar.b) && this.f78249c == jVar.f78249c && this.f78250d == jVar.f78250d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f78250d.hashCode() + w.c((this.b.hashCode() + (this.f78248a.hashCode() * 31)) * 31, 31, this.f78249c);
    }

    public final String toString() {
        return "SearchSuggestionLoadingSlotRequest(id=" + this.f78248a + ", presentation=" + this.b + ", shouldApplyConditionalTopPadding=" + this.f78249c + ", onLottieLoadFailure=" + this.f78250d + ")";
    }
}
