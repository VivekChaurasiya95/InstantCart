package in.swiggy.android.widget.page.header.compose.factory;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f76021a;

    public b(c cVar) {
        cVar.getClass();
        this.f76021a = cVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.pageheader.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.listing.pageheader.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.pageheader.model.a ? (in.swiggy.android.tejas.feature.listing.pageheader.model.a) listingCardEntity : null;
        if (aVar == null) {
            return null;
        }
        a aVar2 = new a(aVar, this.f76021a);
        return new h0(aVar2.f76020a, new PageHeaderComposeWidgetFactory$toItemSlots$1(1, aVar2, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new PageHeaderComposeWidgetFactory$toItemSlots$2(0, aVar2, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
