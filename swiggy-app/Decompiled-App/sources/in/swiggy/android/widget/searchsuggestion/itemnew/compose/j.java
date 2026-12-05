package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78214a;
    public final SearchSuggestionItemNewTitlePresentation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f78215c;

    public j(String str, SearchSuggestionItemNewTitlePresentation searchSuggestionItemNewTitlePresentation, List list) {
        searchSuggestionItemNewTitlePresentation.getClass();
        list.getClass();
        this.f78214a = str;
        this.b = searchSuggestionItemNewTitlePresentation;
        this.f78215c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f78214a.equals(jVar.f78214a) && this.b == jVar.b && Intrinsics.e(this.f78215c, jVar.f78215c);
    }

    public final int hashCode() {
        return this.f78215c.hashCode() + ((this.b.hashCode() + (this.f78214a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchSuggestionItemNewTitle(plainText=");
        sb.append(this.f78214a);
        sb.append(", presentation=");
        sb.append(this.b);
        sb.append(", segments=");
        return a1.m(sb, this.f78215c, ")");
    }
}
