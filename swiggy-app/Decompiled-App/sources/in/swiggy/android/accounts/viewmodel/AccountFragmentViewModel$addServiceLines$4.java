package in.swiggy.android.accounts.viewmodel;

import com.swiggy.gandalf.widgets.v2.PastOrderCTAEnum;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.feature.edm.model.RatingSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AccountFragmentViewModel$addServiceLines$4 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EdmRatingType edmRatingType;
        EdmRatingType edmRatingType2;
        in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b bVar = (in.swiggy.android.tejas.oldapi.network.responses.orderhistory.h.b) obj;
        EdmRatingType edmRatingType3 = (EdmRatingType) obj2;
        Integer num = (Integer) obj3;
        bVar.getClass();
        in.swiggy.android.accounts.fragmentservices.impl.f fVar = (in.swiggy.android.accounts.fragmentservices.impl.f) ((m) this.receiver).D;
        fVar.getClass();
        in.swiggy.android.tejas.feature.order.history.model.a aVarA = bVar.a();
        PastOrderCTAEnum pastOrderCTAEnumC = aVarA != null ? aVarA.c() : null;
        boolean z = Intrinsics.e(pastOrderCTAEnumC, PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_ORDER.INSTANCE) || Intrinsics.e(pastOrderCTAEnumC, PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_FOOD.INSTANCE);
        if (edmRatingType3 == null) {
            if (Intrinsics.e(pastOrderCTAEnumC, PastOrderCTAEnum.PAST_ORDER_CTA_ENUM_RATE_DELIVERY.INSTANCE)) {
                EdmRatingType.Companion companion = EdmRatingType.INSTANCE;
                edmRatingType2 = EdmRatingType.delivery;
                RatingSource ratingSource = RatingSource.ACCOUNT;
                companion.getClass();
                EdmRatingType.Companion.a(edmRatingType2, ratingSource);
            } else {
                EdmRatingType.Companion companion2 = EdmRatingType.INSTANCE;
                edmRatingType2 = EdmRatingType.restaurant;
                RatingSource ratingSource2 = RatingSource.ACCOUNT;
                companion2.getClass();
                EdmRatingType.Companion.a(edmRatingType2, ratingSource2);
            }
            edmRatingType = edmRatingType2;
        } else {
            edmRatingType = edmRatingType3;
        }
        in.swiggy.android.ratingkit.interfaces.a aVar = fVar.s;
        if (aVar != null) {
            ((in.swiggy.android.feature.rating.b) aVar).c(fVar.f29601l, bVar.b(), edmRatingType, num != null ? num.intValue() : 0, z);
            return Unit.f87273a;
        }
        Intrinsics.l("ratingLauncherUtility");
        throw null;
    }
}
