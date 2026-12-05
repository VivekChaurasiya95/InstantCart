package in.swiggy.android.widget.searchsuggestion.loading.compose;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f78252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f78253e;

    public k(String str, i iVar, boolean z) {
        iVar.getClass();
        this.f78251c = str;
        this.f78252d = iVar;
        this.f78253e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f78251c, kVar.f78251c) && Intrinsics.e(this.f78252d, kVar.f78252d) && this.f78253e == kVar.f78253e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f78253e) + ((this.f78252d.hashCode() + (this.f78251c.hashCode() * 31)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "search_suggestion_loading";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78251c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchSuggestionLoadingUiItem(id=");
        sb.append(this.f78251c);
        sb.append(", presentation=");
        sb.append(this.f78252d);
        sb.append(", shouldApplyConditionalTopPadding=");
        return w.q(sb, this.f78253e, ")");
    }
}
