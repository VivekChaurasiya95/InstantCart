package in.swiggy.android.launchApi.consumers;

import com.facebook.appevents.j;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import in.swiggy.android.overlays.imRatingCrouton.ui.c;
import in.swiggy.android.tejas.feature.edm.model.d;
import in.swiggy.android.tejas.feature.edm.model.e;
import in.swiggy.android.tejas.feature.edm.model.h;
import in.swiggy.android.tejas.feature.edm.model.i;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FeedbackViewmodel$updateImRatingCroutonUIData$1$1$1 extends FunctionReferenceImpl implements Function1<c, Unit> {
    public final void e(c cVar) {
        IMRatingManager$IMRatingAction iMRatingManager$IMRatingActionY;
        List imRatingItems;
        cVar.getClass();
        b bVar = (b) this.receiver;
        LinkedHashMap linkedHashMap = bVar.D;
        int size = 0;
        e eVar = new e(cVar.f61411e, bVar.x, OrderInfo.JOB_TYPE_INSTAMART, z.c(new d(new h(cVar.f61408a, "ENTITY_TYPE_SPIN", cVar.b, cVar.f61409c, null, null), new i(cVar.f61410d, 2), false)));
        in.swiggy.android.services.c cVar2 = (in.swiggy.android.services.c) bVar.f55404j.getF87262a();
        if (cVar2 != null) {
            cVar2.c(eVar);
        }
        if (j.O(bVar.f55402h.getValue("android_im_rating_config_kill_switch"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            return;
        }
        linkedHashMap.put(cVar.f61408a, Float.valueOf(cVar.f61410d));
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar = bVar.A;
        if (aVar != null && (imRatingItems = aVar.getImRatingItems()) != null) {
            size = imRatingItems.size();
        }
        if (size <= 0 || linkedHashMap.size() < size) {
            return;
        }
        Collection collectionValues = linkedHashMap.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).floatValue() < 4.0f) {
                    return;
                }
            }
        }
        if (!com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) bVar.f55401g).a()) || (iMRatingManager$IMRatingActionY = l.Y(bVar.f55400f)) == IMRatingManager$IMRatingAction.SUPPRESS) {
            return;
        }
        l.f22821a = true;
        n.w(bVar.H, null, null, new FeedbackViewmodel$onImRatingClick$1(bVar, iMRatingManager$IMRatingActionY, null), 3);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((c) obj);
        return Unit.f87273a;
    }
}
