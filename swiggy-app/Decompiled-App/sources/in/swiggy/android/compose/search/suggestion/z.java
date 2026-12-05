package in.swiggy.android.compose.search.suggestion;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes5.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37617a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37618c;

    public z(boolean z, boolean z2, boolean z3) {
        this.f37617a = z;
        this.b = z2;
        this.f37618c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f37617a == zVar.f37617a && this.b == zVar.b && this.f37618c == zVar.f37618c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37618c) + defpackage.w.c(Boolean.hashCode(this.f37617a) * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.q(x0.q("SearchSuggestionImePolicy(blockWhileSuggestionOwnerActive=", ", useFirstSuggestion=", ", launchFoodAiSearchWhenWidgetPresent=", this.f37617a, this.b), this.f37618c, ")");
    }
}
