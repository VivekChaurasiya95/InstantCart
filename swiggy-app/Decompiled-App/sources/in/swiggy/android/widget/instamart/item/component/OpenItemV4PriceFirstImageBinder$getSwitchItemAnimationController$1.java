package in.swiggy.android.widget.instamart.item.component;

import in.swiggy.android.widget.instamart.item.component.carousel.ListingMediaPagerView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OpenItemV4PriceFirstImageBinder$getSwitchItemAnimationController$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((ListingMediaPagerView) this.receiver).setPlaybackPausedForOverlay(((Boolean) obj).booleanValue());
        return Unit.f87273a;
    }
}
