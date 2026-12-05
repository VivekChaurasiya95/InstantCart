package in.swiggy.android.launchApi.consumers;

import in.swiggy.android.services.c;
import in.swiggy.android.tejas.feature.edm.model.EdmPostableRating;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FeedbackViewmodel$imRatingCroutonUIData$2$1 extends FunctionReferenceImpl implements Function2<String, Boolean, Unit> {
    public final void e(String str, boolean z) {
        str.getClass();
        b bVar = (b) this.receiver;
        Object obj = bVar.f55398d.get();
        obj.getClass();
        in.swiggy.android.overlays.imRatingCrouton.util.a.c((in.swiggy.android.analytics.interfaces.a) obj, bVar.y);
        if (!z) {
            EdmPostableRating.a aVar = new EdmPostableRating.a();
            aVar.d(EdmRatingType.spin);
            aVar.c(str);
            aVar.e();
            aVar.b();
            EdmPostableRating edmPostableRatingA = aVar.a();
            c cVar = (c) bVar.f55404j.getF87262a();
            if (cVar != null) {
                cVar.b(edmPostableRatingA);
            }
        }
        n.w(bVar.H, null, null, new FeedbackViewmodel$onCloseImRatingClicked$1(bVar, null), 3);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        e((String) obj, ((Boolean) obj2).booleanValue());
        return Unit.f87273a;
    }
}
