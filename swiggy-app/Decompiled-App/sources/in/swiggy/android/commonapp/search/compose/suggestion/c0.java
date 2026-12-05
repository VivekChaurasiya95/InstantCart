package in.swiggy.android.commonapp.search.compose.suggestion;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.widget.compose.kit.h0;
import kotlin.Pair;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31760a = 2;
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f31761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.internal.f f31762d;

    public c0(in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory.b bVar, a0 a0Var, a aVar) {
        a0Var.getClass();
        aVar.getClass();
        this.b = a0Var;
        this.f31761c = aVar;
        this.f31762d = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b.class);
    }

    @Override // in.swiggy.android.commonapp.search.compose.suggestion.s
    public final kotlin.jvm.internal.f a() {
        switch (this.f31760a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f31762d;
    }

    @Override // in.swiggy.android.commonapp.search.compose.suggestion.s
    public final r b(ListingCardEntity listingCardEntity, q qVar) {
        int i2 = this.f31760a;
        a0 a0Var = this.b;
        int i3 = 6;
        in.swiggy.android.accounts.components.ui.header.m mVar = null;
        listingCardEntity.getClass();
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.feature.listing.cta.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a ? (in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity : null;
                if (aVar == null) {
                    return null;
                }
                int i4 = qVar.f31799e;
                h0 h0VarE = in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory.b.e(aVar, new in.swiggy.android.widget.compose.kit.h(i4, i4 + 1, a0Var.f31750c, false, o0.b(new Pair(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class), "VARIANT_SEARCH")), null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554408), new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory.d(a0Var.f31749a, a0Var.b, new b0(this, qVar), new b0(this, qVar)));
                if (h0VarE == null) {
                    return null;
                }
                return new r(h0VarE, mVar, i3);
            case 1:
                in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b ? (in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b) listingCardEntity : null;
                if (bVar == null) {
                    return null;
                }
                int i5 = qVar.f31799e;
                h0 h0VarE2 = in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory.b.e(bVar, new in.swiggy.android.widget.compose.kit.h(i5, i5 + 1, a0Var.f31750c, false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554424), new in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory.d(a0Var.f31749a, a0Var.b, new d0(this, qVar), new d0(this, qVar)));
                if (h0VarE2 == null) {
                    return null;
                }
                return new r(h0VarE2, mVar, i3);
            default:
                h0 h0VarC = c(listingCardEntity, qVar);
                if (h0VarC != null) {
                    return new r(h0VarC, mVar, i3);
                }
                return null;
        }
    }

    @Override // in.swiggy.android.commonapp.search.compose.suggestion.s
    public final h0 c(ListingCardEntity listingCardEntity, q qVar) {
        switch (this.f31760a) {
            case 0:
                listingCardEntity.getClass();
                r rVarB = b(listingCardEntity, qVar);
                if (rVarB != null) {
                    return rVarB.f31801a;
                }
                return null;
            case 1:
                listingCardEntity.getClass();
                r rVarB2 = b(listingCardEntity, qVar);
                if (rVarB2 != null) {
                    return rVarB2.f31801a;
                }
                return null;
            default:
                listingCardEntity.getClass();
                LabelEntity labelEntity = listingCardEntity instanceof LabelEntity ? (LabelEntity) listingCardEntity : null;
                if (labelEntity == null) {
                    return null;
                }
                in.swiggy.android.widget.label.compose.factory.b bVar = (in.swiggy.android.widget.label.compose.factory.b) this.f31761c;
                int i2 = qVar.f31799e;
                a0 a0Var = this.b;
                return bVar.e(labelEntity, new in.swiggy.android.widget.compose.kit.h(i2, i2 + 1, a0Var.f31750c, false, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33554424), new in.swiggy.android.widget.label.compose.factory.c(a0Var.f31749a));
        }
    }

    public c0(in.swiggy.android.widget.label.compose.factory.b bVar, a0 a0Var) {
        a0Var.getClass();
        this.f31761c = bVar;
        this.b = a0Var;
        this.f31762d = kotlin.jvm.internal.q.a(LabelEntity.class);
    }

    public c0(in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory.b bVar, a0 a0Var, a aVar) {
        a0Var.getClass();
        aVar.getClass();
        this.b = a0Var;
        this.f31761c = aVar;
        this.f31762d = kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class);
    }
}
