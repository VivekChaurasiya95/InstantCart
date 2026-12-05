package in.swiggy.android.reels.viewmodel;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mxn.feature.dineout.viewModels.services.c;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.widget.restaurant.commons.services.i;
import in.swiggy.android.widget_item_dinersone_restaurant_kit.d;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BytesViewModel$asDataModel$11 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        b bVar = (b) this.receiver;
        in.swiggy.android.mxn.feature.reels.analytics.b bVar2 = bVar.q;
        ReelListingEntity reelListingEntity = bVar.f62513i;
        String strE = reelListingEntity.getData().e();
        int i2 = bVar.f62514j;
        String strQ = reelListingEntity.getData().q();
        String str2 = bVar.f62516l.f59134a;
        ObservableBoolean observableBoolean = bVar.y;
        boolean z = observableBoolean.b;
        bVar2.getClass();
        strE.getClass();
        strQ.getClass();
        str2.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = bVar2.b;
        aVar.d(aVar.s(bVar2.f59124a, "reels_click_favorite", strE, i2, "-", p0.g(new Pair("reel_id", strQ), new Pair("source", str2), new Pair("favorite", !z ? "add" : "remove"))));
        in.swiggy.android.reels.usecase.b bVar3 = bVar.p;
        String strE2 = reelListingEntity.getData().e();
        BusinessLine businessLine = BusinessLine.Dineout;
        HashMap map = bVar3.f62504i;
        HashMap map2 = bVar3.f62505j;
        strE2.getClass();
        businessLine.getClass();
        int i3 = in.swiggy.android.reels.usecase.a.f62496a[businessLine.ordinal()];
        if (i3 == 1) {
            d dVar = (d) map.get(strE2);
            if (dVar == null) {
                dagger.a aVar2 = bVar3.f62502g;
                if (aVar2 == null) {
                    Intrinsics.l("dineoutFavouriteService");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                dVar = new d(observableBoolean, strE2, (c) obj, bVar3.b, bVar3.f62497a, bVar3.f62498c, bVar3.f62499d, null);
            }
            map.put(strE2, dVar);
            dVar.a();
            dVar.b();
        } else if (i3 == 2) {
            in.swiggy.android.rx.favorite.usecase.c cVar = (in.swiggy.android.rx.favorite.usecase.c) map2.get(strE2);
            if (cVar == null) {
                dagger.a aVar3 = bVar3.f62503h;
                if (aVar3 == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                Object obj2 = aVar3.get();
                obj2.getClass();
                i iVar = (i) obj2;
                in.swiggy.android.repositories.interfaces.a aVar4 = bVar3.b;
                in.swiggy.android.analytics.interfaces.a aVar5 = bVar3.f62497a;
                k kVar = bVar3.f62498c;
                io.reactivex.internal.disposables.a aVar6 = bVar3.f62499d;
                r1 r1Var = new r1(new ObservableField(""), new ObservableField(""), bVar3.f62500e);
                in.swiggy.android.feature.collection.compose.b bVar4 = new in.swiggy.android.feature.collection.compose.b(29, bVar3, strE2, observableBoolean);
                str = strE2;
                in.swiggy.android.rx.favorite.usecase.c cVar2 = new in.swiggy.android.rx.favorite.usecase.c(observableBoolean, str, iVar, aVar4, aVar5, kVar, aVar6, r1Var, null, bVar4, null, 1280);
                cVar2.a();
                cVar = cVar2;
            } else {
                str = strE2;
            }
            map2.put(str, cVar);
            cVar.a();
            cVar.b();
        }
        return Unit.f87273a;
    }
}
