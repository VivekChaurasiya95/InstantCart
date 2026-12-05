package in.swiggy.android.commonapp.search.compose.suggestion;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f31816a;

    public z(List list) {
        list.getClass();
        this.f31816a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Intrinsics.e(this.f31816a, ((z) obj).f31816a);
    }

    public final int hashCode() {
        return ((this.f31816a.hashCode() * 31) + 2163806) * 29791;
    }

    public final String toString() {
        return androidx.activity.a.k("SearchSuggestionRequestProfile(tabId=, marketplaces=", ", categoryPage=FOOD, flowType=null, source=null, autoSuggestLimit=null)", this.f31816a);
    }
}
