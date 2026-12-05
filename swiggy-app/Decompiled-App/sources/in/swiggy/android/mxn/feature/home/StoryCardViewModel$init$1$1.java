package in.swiggy.android.mxn.feature.home;

import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class StoryCardViewModel$init$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVar = (b) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f58957k;
        String str = bVar.f58959m;
        VideoCard videoCard = bVar.F;
        aVar.d(aVar.s(str, "click-image-card-item", videoCard != null ? videoCard.getId() : null, 1, bVar.n, bVar.f58956j));
        if (!Intrinsics.e(bVar.f58959m, "") && !Intrinsics.e(bVar.n, "")) {
            aVar.d(bVar.f58957k.s(bVar.f58959m, "click-preview-video", bVar.F0(), bVar.f58952f, bVar.n, bVar.f58956j));
        }
        return Unit.f87273a;
    }
}
