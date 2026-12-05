package in.swiggy.android.tejas.rating;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.type.Money;
import com.swiggy.sf.foundation.gateway.v1.MetaEntity;
import com.swiggy.sf.foundation.gateway.v1.MetaInfoResponseV2;
import com.swiggy.sf.foundation.gateway.v1.ModuleV2;
import com.swiggy.sf.foundation.gateway.v1.OrderInfo;
import com.swiggy.sf.foundation.gateway.v1.RatingsMetaInfoResponseV2;
import com.swiggy.sf.foundation.gateway.v1.ReviewInfo;
import com.swiggy.ugc.rnr.v1.Entity;
import com.swiggy.ugc.rnr.v1.RatingDisposition;
import in.swiggy.android.tejas.feature.edm.model.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends in.swiggy.android.tejas.coroutineUtils.d {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c moneyTransformer;

    public f(in.swiggy.android.tejas.generic.a aVar) {
        this.moneyTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        RatingsMetaInfoResponseV2 ratingsMetaInfoResponseV2 = (RatingsMetaInfoResponseV2) obj;
        ratingsMetaInfoResponseV2.getClass();
        return new f0(new RatingMetaTransformer$execute$1(ratingsMetaInfoResponseV2, this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final b c(RatingsMetaInfoResponseV2 ratingsMetaInfoResponseV2) {
        MetaInfoResponseV2 metaInfoResponseV2;
        String str;
        in.swiggy.android.tejas.feature.edm.model.g gVar;
        in.swiggy.android.tejas.feature.edm.model.f fVar;
        Entity.InstamartInfo instamart_info;
        RatingDisposition rating_disposition;
        ratingsMetaInfoResponseV2.getClass();
        MetaInfoResponseV2 meta_info = ratingsMetaInfoResponseV2.getMeta_info();
        if (meta_info == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<ModuleV2> modules = meta_info.getModules();
        if (modules != null && !modules.isEmpty()) {
            for (ModuleV2 moduleV2 : modules) {
                ArrayList arrayList2 = new ArrayList();
                List<MetaEntity> entities = moduleV2.getEntities();
                if (entities != null && !entities.isEmpty()) {
                    for (MetaEntity metaEntity : entities) {
                        ReviewInfo review_info = metaEntity.getReview_info();
                        float rating = review_info != null ? review_info.getRating() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        ReviewInfo review_info2 = metaEntity.getReview_info();
                        String review = review_info2 != null ? review_info2.getReview() : null;
                        if (review == null) {
                            review = "";
                        }
                        i iVar = new i(rating, review);
                        Entity entity_info = metaEntity.getEntity_info();
                        if (entity_info == null || (rating_disposition = entity_info.getRating_disposition()) == null) {
                            metaInfoResponseV2 = meta_info;
                            str = null;
                            gVar = null;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            List<RatingDisposition.Disposition> dispositions = rating_disposition.getDispositions();
                            if (dispositions != null && !dispositions.isEmpty()) {
                                for (RatingDisposition.Disposition disposition : dispositions) {
                                    String id = disposition.getId();
                                    String text = disposition.getText();
                                    List<RatingDisposition.Disposition.PossibleRatings> possible_ratings = disposition.getPossible_ratings();
                                    MetaInfoResponseV2 metaInfoResponseV3 = meta_info;
                                    ArrayList arrayList4 = new ArrayList(b0.q(possible_ratings, 10));
                                    Iterator<T> it = possible_ratings.iterator();
                                    while (it.hasNext()) {
                                        arrayList4.add(Integer.valueOf(((RatingDisposition.Disposition.PossibleRatings) it.next()).getF26798a()));
                                    }
                                    arrayList3.add(new in.swiggy.android.tejas.feature.edm.model.a(id, text, arrayList4));
                                    meta_info = metaInfoResponseV3;
                                }
                            }
                            metaInfoResponseV2 = meta_info;
                            str = null;
                            gVar = new in.swiggy.android.tejas.feature.edm.model.g(rating_disposition.getType().getF26798a(), arrayList3);
                        }
                        Entity entity_info2 = metaEntity.getEntity_info();
                        if (entity_info2 == null || (instamart_info = entity_info2.getInstamart_info()) == null) {
                            fVar = str;
                        } else {
                            in.swiggy.android.tejas.commons.transformers.c cVar = this.moneyTransformer;
                            Money amount = instamart_info.getAmount();
                            if (amount == null) {
                                amount = new Money(null, 0L, 0, null, 15, null);
                            }
                            in.swiggy.android.tejas.generic.datamodel.a aVar = (in.swiggy.android.tejas.generic.datamodel.a) cVar.transform(amount);
                            fVar = new in.swiggy.android.tejas.feature.edm.model.f(instamart_info.getQuantity(), instamart_info.getText(), aVar != null ? aVar.a() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, instamart_info.getProduct_id());
                        }
                        Entity entity_info3 = metaEntity.getEntity_info();
                        String entity_id = entity_info3 != null ? entity_info3.getEntity_id() : str;
                        String str2 = entity_id == null ? "" : entity_id;
                        Entity entity_info4 = metaEntity.getEntity_info();
                        String strValueOf = String.valueOf(entity_info4 != null ? entity_info4.getEntity_type() : str);
                        Entity entity_info5 = metaEntity.getEntity_info();
                        String entity_name = entity_info5 != null ? entity_info5.getEntity_name() : str;
                        String str3 = entity_name == null ? "" : entity_name;
                        Entity entity_info6 = metaEntity.getEntity_info();
                        String entity_icon = entity_info6 != null ? entity_info6.getEntity_icon() : str;
                        arrayList2.add(new a(new e(str2, strValueOf, str3, entity_icon == null ? "" : entity_icon, gVar, fVar), iVar));
                        meta_info = metaInfoResponseV2;
                    }
                }
                arrayList.add(new c(moduleV2.getModule_type().toString(), moduleV2.getHeading(), moduleV2.getDescription(), arrayList2));
                meta_info = meta_info;
            }
        }
        MetaInfoResponseV2 metaInfoResponseV4 = meta_info;
        OrderInfo order_info = metaInfoResponseV4.getOrder_info();
        return new b(arrayList, metaInfoResponseV4.getTitle(), metaInfoResponseV4.getDescription(), order_info != null ? new d(order_info.getOrder_id(), order_info.getOrder_total(), order_info.getItem_count(), order_info.getTitle()) : null);
    }
}
