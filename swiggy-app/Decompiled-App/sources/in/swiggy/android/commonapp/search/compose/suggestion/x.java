package in.swiggy.android.commonapp.search.compose.suggestion;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.h0;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31810a = 0;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f31811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.internal.f f31812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.compose.kit.f f31813e;

    public x(in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory.b bVar, a0 a0Var, a aVar) {
        a0Var.getClass();
        aVar.getClass();
        this.f31813e = bVar;
        this.b = a0Var;
        this.f31811c = aVar;
        this.f31812d = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.search.suggestions.model.f.class);
    }

    @Override // in.swiggy.android.commonapp.search.compose.suggestion.s
    public final kotlin.jvm.internal.f a() {
        switch (this.f31810a) {
            case 0:
                break;
        }
        return this.f31812d;
    }

    @Override // in.swiggy.android.commonapp.search.compose.suggestion.s
    public final r b(ListingCardEntity listingCardEntity, q qVar) {
        int i2 = this.f31810a;
        in.swiggy.android.widget.compose.kit.f fVar = this.f31813e;
        r rVar = null;
        a0 a0Var = this.b;
        listingCardEntity.getClass();
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.search.suggestions.model.f fVar2 = listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestions.model.f ? (in.swiggy.android.tejas.feature.search.suggestions.model.f) listingCardEntity : null;
                if (fVar2 != null) {
                    int i3 = qVar.f31799e;
                    h0 h0VarF = ((in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory.b) fVar).f(fVar2, new in.swiggy.android.widget.compose.kit.h(i3, i3 + 1, a0Var.f31750c, false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554424), new in.swiggy.android.widget.searchsuggestion.itemnew.compose.factory.e(a0Var.f31749a, qVar.f31796a, qVar.b, a0Var.b, qVar.f31797c, Integer.valueOf(qVar.f31799e), new com.phonepe.intent.sdk.api.c(4, this, qVar), 32));
                    if (h0VarF != null) {
                        String strS = fVar2.a().S();
                        if (strS == null) {
                            strS = "";
                        }
                        rVar = new r(h0VarF, strS, new in.swiggy.android.accounts.components.ui.header.m(14, this, fVar2, qVar));
                    }
                }
                return rVar;
            default:
                in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestionnudge.model.b ? (in.swiggy.android.tejas.feature.search.suggestionnudge.model.b) listingCardEntity : null;
                if (bVar == null) {
                    return null;
                }
                int i4 = qVar.f31799e;
                h0 h0VarE = ((in.swiggy.android.widget.searchsuggestion.nudge.compose.factory.c) fVar).e(bVar, new in.swiggy.android.widget.compose.kit.h(i4, i4 + 1, a0Var.f31750c, false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554424), new in.swiggy.android.widget.searchsuggestion.nudge.compose.factory.e(a0Var.f31749a, a0Var.b, new y(this, bVar, qVar), new y(this, bVar, qVar)));
                if (h0VarE == null) {
                    return null;
                }
                return new r(h0VarE, new in.swiggy.android.accounts.components.ui.header.m(15, this, bVar, qVar), 2);
        }
    }

    @Override // in.swiggy.android.commonapp.search.compose.suggestion.s
    public final h0 c(ListingCardEntity listingCardEntity, q qVar) {
        int i2 = this.f31810a;
        listingCardEntity.getClass();
        switch (i2) {
            case 0:
                r rVarB = b(listingCardEntity, qVar);
                if (rVarB != null) {
                    return rVarB.f31801a;
                }
                return null;
            default:
                r rVarB2 = b(listingCardEntity, qVar);
                if (rVarB2 != null) {
                    return rVarB2.f31801a;
                }
                return null;
        }
    }

    public x(in.swiggy.android.widget.searchsuggestion.nudge.compose.factory.c cVar, a0 a0Var, a aVar) {
        a0Var.getClass();
        aVar.getClass();
        this.f31813e = cVar;
        this.b = a0Var;
        this.f31811c = aVar;
        this.f31812d = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.search.suggestionnudge.model.b.class);
    }
}
