package in.swiggy.android.tejas.im.stackedDiscovery;

import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.im.v1.ItemDetail;
import com.swiggy.im.v1.StackedDiscoveryEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.im.grid.transformers.InstamartItemsCollectionTransformer;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryItemEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c analyticsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemCollectionTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar, InstamartItemsCollectionTransformer instamartItemsCollectionTransformer, in.swiggy.android.tejas.commons.transformers.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.analyticsTransformer = cVar;
        this.itemCollectionTransformer = instamartItemsCollectionTransformer;
        this.ctaTransformer = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r7v1, types: [in.swiggy.android.tejas.commons.transformers.c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ItemCollectionCard item_collection_card;
        StackedDiscoveryEntity stackedDiscoveryEntity = (StackedDiscoveryEntity) obj;
        stackedDiscoveryEntity.getClass();
        ?? r3 = 0;
        r3 = 0;
        r3 = 0;
        if (Intrinsics.e(stackedDiscoveryEntity, new StackedDiscoveryEntity(r3, null, null, null, null, null, null, null, 255, null))) {
            return null;
        }
        ItemCollectionCard items = stackedDiscoveryEntity.getItems();
        ?? itemCollectionCard = items;
        if (items == null) {
            ItemDetail item_details = stackedDiscoveryEntity.getItem_details();
            if (item_details != null && (item_collection_card = item_details.getItem_collection_card()) != null && !item_collection_card.equals(new ItemCollectionCard(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null))) {
                r3 = item_collection_card;
            }
            itemCollectionCard = r3 == 0 ? new ItemCollectionCard(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null) : r3;
        }
        String entity_title = stackedDiscoveryEntity.getEntity_title();
        String entity_id = stackedDiscoveryEntity.getEntity_id();
        String entity_asset_id = stackedDiscoveryEntity.getEntity_asset_id();
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = (in.swiggy.android.tejas.commons.instamart.grid.models.a) this.itemCollectionTransformer.transform(itemCollectionCard);
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaTransformer;
        Cta cta = stackedDiscoveryEntity.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        CTA cta2 = (CTA) cVar.transform(cta);
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.analyticsTransformer;
        Analytics analytics = stackedDiscoveryEntity.getAnalytics();
        if (analytics == null) {
            analytics = new Analytics(null, null, null, null, null, null, null, 0, null, 511, null);
        }
        return new StackedDiscoveryItemEntity(entity_title, entity_id, entity_asset_id, aVar, cta2, (AnalyticsData) cVar2.transform(analytics));
    }
}
