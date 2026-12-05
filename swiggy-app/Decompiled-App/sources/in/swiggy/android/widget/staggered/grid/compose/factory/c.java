package in.swiggy.android.widget.staggered.grid.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2 f78692a;
    public final in.swiggy.android.analytics.interfaces.a b;

    public c(in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var) {
        b2Var.getClass();
        aVar.getClass();
        this.f78692a = b2Var;
        this.b = aVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.home.model.staggeredgrid.d.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d ? (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity : null;
        if (dVar == null) {
            return null;
        }
        String strD = dVar.a().d();
        int i2 = hVar.f69877a;
        RequestContextMetadata contextMetadata = dVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        b bVar = new b(com.airbnb.lottie.compose.a.k(i2, "staggered_grid_", "_", strD, requestId), dVar, this.f78692a, this.b, hVar.f69886k);
        return new h0(bVar.f78691i, new StaggeredGridComposeWidgetFactory$toItemSlots$1(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new StaggeredGridComposeWidgetFactory$toItemSlots$2(0, bVar, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
