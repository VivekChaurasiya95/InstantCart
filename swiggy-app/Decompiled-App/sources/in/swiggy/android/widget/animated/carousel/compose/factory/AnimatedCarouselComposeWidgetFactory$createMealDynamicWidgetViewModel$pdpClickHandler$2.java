package in.swiggy.android.widget.animated.carousel.compose.factory;

import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AnimatedCarouselComposeWidgetFactory$createMealDynamicWidgetViewModel$pdpClickHandler$2 extends FunctionReferenceImpl implements Function1<ListingCardEntity<?>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
        listingCardEntity.getClass();
        ((in.swiggy.android.dish.impl.a) this.receiver).d(listingCardEntity);
        return Unit.f87273a;
    }
}
