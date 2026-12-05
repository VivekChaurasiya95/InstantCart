package in.swiggy.android.widget.entity.masthead.compose.factory;

import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.EntityInfoWithMastheadEntity;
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
    public final b2 f71285a;
    public final in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f71286c;

    public c(b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.apputils.configurablerating.b bVar) {
        b2Var.getClass();
        aVar.getClass();
        this.f71285a = b2Var;
        this.b = aVar;
        this.f71286c = bVar;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(EntityInfoWithMastheadEntity.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        EntityInfoWithMastheadEntity entityInfoWithMastheadEntity = listingCardEntity instanceof EntityInfoWithMastheadEntity ? (EntityInfoWithMastheadEntity) listingCardEntity : null;
        if (entityInfoWithMastheadEntity == null) {
            return null;
        }
        String scrollAnchorId = entityInfoWithMastheadEntity.getScrollAnchorId();
        if (scrollAnchorId == null) {
            scrollAnchorId = "";
        }
        int i2 = hVar.f69877a;
        RequestContextMetadata contextMetadata = entityInfoWithMastheadEntity.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        b bVar = new b(com.airbnb.lottie.compose.a.k(i2, "do_entity_masthead_", "_", scrollAnchorId, requestId != null ? requestId : ""), entityInfoWithMastheadEntity.getData(), this.f71285a, this.b, this.f71286c);
        return new h0(bVar.f71284h, new EntityMastheadComposeWidgetFactory$toItemSlots$1(1, bVar, b.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new EntityMastheadComposeWidgetFactory$toItemSlots$2(0, bVar, b.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }
}
