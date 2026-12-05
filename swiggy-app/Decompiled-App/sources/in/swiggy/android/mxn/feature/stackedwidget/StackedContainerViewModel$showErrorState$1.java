package in.swiggy.android.mxn.feature.stackedwidget;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class StackedContainerViewModel$showErrorState$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        in.swiggy.android.listingkit.handlers.c cVar;
        g gVar = (g) this.receiver;
        if (gVar.H == StackedContainerViewModel$LazyLoadingState.ERROR) {
            Iterator it = gVar.o.M.l().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((TabEntity) next).getData().getId(), gVar.f59160h.g()));
            TabEntity tabEntity = (TabEntity) next;
            Tab data = tabEntity != null ? tabEntity.getData() : null;
            if (data != null) {
                CTA cta = data.getCta();
                String link = cta != null ? cta.getLink() : null;
                if (link != null && link.length() != 0 && (cVar = gVar.y) != null) {
                    cVar.I2(new in.swiggy.android.mxn.feature.stackedwidget.lazyload.a(data, gVar.f59159g), gVar);
                }
            }
        }
        return Unit.f87273a;
    }
}
