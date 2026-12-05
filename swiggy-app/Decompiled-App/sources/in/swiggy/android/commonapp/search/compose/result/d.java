package in.swiggy.android.commonapp.search.compose.result;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.j2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f31477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f31478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f31479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j2 f31480f;

    public d(Map map, in.swiggy.android.commonsui.utils.dls.j jVar) {
        map.getClass();
        jVar.getClass();
        this.f31477c = "food_ai_search_loader";
        this.f31478d = map;
        this.f31479e = jVar;
        this.f31480f = new j2(1.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f31477c, dVar.f31477c) && Intrinsics.e(this.f31478d, dVar.f31478d) && Intrinsics.e(this.f31479e, dVar.f31479e);
    }

    public final int hashCode() {
        return this.f31479e.hashCode() + androidx.activity.a.d(this.f31478d, this.f31477c.hashCode() * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f31480f;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f31477c;
    }

    public final String toString() {
        return "AiSearchLoaderUiItem(id=" + this.f31477c + ", imageReplacements=" + this.f31478d + ", dlsImageUrlBuilder=" + this.f31479e + ")";
    }
}
