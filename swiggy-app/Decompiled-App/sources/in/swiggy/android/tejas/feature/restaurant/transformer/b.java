package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.CollectionMasthead;
import com.swiggy.gandalf.widgets.v2.CollectionMastheadType;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.NavBarConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.restaurant.model.CollectionMastHeadType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.ctaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CollectionMasthead collectionMasthead = (CollectionMasthead) obj;
        collectionMasthead.getClass();
        if (collectionMasthead.equals(new CollectionMasthead(null, null, null, null, null, null, null, null, null, null, 1023, null)) || Intrinsics.e(collectionMasthead.getType(), CollectionMastheadType.COLLECTION_MASTHEAD_TYPE_INVALID.INSTANCE) || (collectionMasthead.getType() instanceof CollectionMastheadType.Unrecognized)) {
            return null;
        }
        CollectionMastheadType type = collectionMasthead.getType();
        type.getClass();
        CollectionMastHeadType collectionMastHeadTypeValueOf = CollectionMastHeadType.valueOf(type instanceof CollectionMastheadType.Unrecognized ? "UNRECOGNIZED" : type.toString());
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = collectionMasthead.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        String collection_id = collectionMasthead.getCollection_id();
        String image_id = collectionMasthead.getImage_id();
        String title = collectionMasthead.getTitle();
        String description = collectionMasthead.getDescription();
        String aspect_ratio = collectionMasthead.getAspect_ratio();
        NavBarConfig nav_bar_config = collectionMasthead.getNav_bar_config();
        if (nav_bar_config == null) {
            nav_bar_config = new NavBarConfig(null, null, 3, null);
        }
        return new in.swiggy.android.tejas.feature.restaurant.model.b(new in.swiggy.android.tejas.feature.restaurant.model.c(collection_id, image_id, title, description, aspect_ratio, collectionMastHeadTypeValueOf, cta2, nav_bar_config), collectionMasthead.getCollection_id());
    }
}
