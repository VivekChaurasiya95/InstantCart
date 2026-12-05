package in.swiggy.android.widget.searchsuggestion.itemnew.compose;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j f78218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f78219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f78220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f78221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f78222h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f78223i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f78224j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f78225k;

    public l(String str, j jVar, h hVar, e eVar, c cVar, List list, boolean z, f fVar, b bVar) {
        list.getClass();
        this.f78217c = str;
        this.f78218d = jVar;
        this.f78219e = hVar;
        this.f78220f = eVar;
        this.f78221g = cVar;
        this.f78222h = list;
        this.f78223i = z;
        this.f78224j = fVar;
        this.f78225k = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f78217c, lVar.f78217c) && Intrinsics.e(this.f78218d, lVar.f78218d) && Intrinsics.e(this.f78219e, lVar.f78219e) && Intrinsics.e(this.f78220f, lVar.f78220f) && Intrinsics.e(this.f78221g, lVar.f78221g) && Intrinsics.e(this.f78222h, lVar.f78222h) && this.f78223i == lVar.f78223i && Intrinsics.e(this.f78224j, lVar.f78224j) && Intrinsics.e(this.f78225k, lVar.f78225k);
    }

    public final int hashCode() {
        int iHashCode = (this.f78219e.hashCode() + ((this.f78218d.hashCode() + (this.f78217c.hashCode() * 31)) * 31)) * 31;
        e eVar = this.f78220f;
        int iHashCode2 = (iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31;
        c cVar = this.f78221g;
        int iC = w.c(androidx.camera.camera2.internal.l.d((iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.f78222h), 31, this.f78223i);
        f fVar = this.f78224j;
        return this.f78225k.hashCode() + ((iC + (fVar != null ? fVar.hashCode() : 0)) * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "search_suggestion_item_new";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78217c;
    }

    public final String toString() {
        return "SearchSuggestionItemNewUiItem(id=" + this.f78217c + ", title=" + this.f78218d + ", primaryMedia=" + this.f78219e + ", leadingMedia=" + this.f78220f + ", communication=" + this.f78221g + ", facts=" + this.f78222h + ", similarRestaurantsVisible=" + this.f78223i + ", offer=" + this.f78224j + ", background=" + this.f78225k + ")";
    }
}
