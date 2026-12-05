package in.swiggy.android.commonapp.search.compose.suggestion;

import in.swiggy.android.widget.compose.kit.c2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.label.compose.f f31794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f31795e;

    public p(String str, in.swiggy.android.widget.label.compose.f fVar, ArrayList arrayList) {
        this.f31793c = str;
        this.f31794d = fVar;
        this.f31795e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f31793c, pVar.f31793c) && Intrinsics.e(this.f31794d, pVar.f31794d) && Intrinsics.e(this.f31795e, pVar.f31795e);
    }

    public final int hashCode() {
        int iHashCode = this.f31793c.hashCode() * 31;
        in.swiggy.android.widget.label.compose.f fVar = this.f31794d;
        return this.f31795e.hashCode() + ((iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "search-ai-suggestions";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f31793c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchAiSuggestionsUiItem(id=");
        sb.append(this.f31793c);
        sb.append(", header=");
        sb.append(this.f31794d);
        sb.append(", rows=");
        return androidx.activity.a.l(")", sb, this.f31795e);
    }
}
