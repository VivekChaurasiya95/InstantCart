package in.swiggy.android.feature.search.facets;

import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50286a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.listing.facets.model.e f50287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Facet f50288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f50289e;

    public /* synthetic */ c(f fVar, in.swiggy.android.tejas.feature.listing.facets.model.e eVar, Facet facet, Map map, int i2) {
        this.f50286a = i2;
        this.b = fVar;
        this.f50287c = eVar;
        this.f50288d = facet;
        this.f50289e = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50286a;
        Map map = this.f50289e;
        Facet facet = this.f50288d;
        in.swiggy.android.tejas.feature.listing.facets.model.e eVar = this.f50287c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.z1(eVar, facet, map);
                break;
            case 1:
                fVar.z1(eVar, facet, map);
                break;
            default:
                fVar.z1(eVar, facet, map);
                break;
        }
        return Unit.f87273a;
    }
}
