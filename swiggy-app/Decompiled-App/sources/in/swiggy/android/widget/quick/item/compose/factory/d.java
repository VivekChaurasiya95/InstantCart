package in.swiggy.android.widget.quick.item.compose.factory;

import in.swiggy.android.compose.screen.host.ud;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.Map;
import java.util.Set;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ud f76511a;
    public final String b;

    public d(ud udVar, String str) {
        str.getClass();
        this.f76511a = udVar;
        this.b = str;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.discovery.c.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.discovery.c cVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.discovery.c ? (in.swiggy.android.tejas.feature.discovery.c) listingCardEntity : null;
        if (cVar == null || cVar.getWidgetType() != WidgetType.WIDGET_TYPE_QUICKS) {
            return null;
        }
        ItemCollectionModel itemCollectionModelA = cVar.a();
        int i2 = hVar.f69877a;
        RequestContextMetadata contextMetadata = cVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        k2 k2Var = new k2(1.0f);
        Map mapC = p0.c();
        String str = hVar.f69878c;
        String str2 = StringsKt.T(str) ? null : str;
        if (str2 == null) {
            str2 = this.b;
        }
        c cVar2 = new c(itemCollectionModelA, i2, requestId, k2Var, l2.b, false, 16.0f, "", mapC, null, str2, this.f76511a);
        cVar2.init();
        return new h0(cVar2.x, new QuickItemComposeWidgetFactory$toItemSlots$1(1, cVar2, c.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new QuickItemComposeWidgetFactory$toItemSlots$2(0, cVar2, c.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
