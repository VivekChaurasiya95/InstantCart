package in.swiggy.address.v5.ui.map;

import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.AddressMapManager$makeRGCallForPlaceID$1", f = "AddressMapManager.kt", l = {222}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressMapManager$makeRGCallForPlaceID$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29097a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.gestures.h f29098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f29099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SearchedLocationUiDataConfiguration f29100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f29101f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressMapManager$makeRGCallForPlaceID$1(b bVar, androidx.compose.foundation.gestures.h hVar, Function1 function1, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f29098c = hVar;
        this.f29099d = function1;
        this.f29100e = searchedLocationUiDataConfiguration;
        this.f29101f = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressMapManager$makeRGCallForPlaceID$1(this.b, this.f29098c, this.f29099d, this.f29100e, this.f29101f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressMapManager$makeRGCallForPlaceID$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29097a;
        androidx.compose.foundation.gestures.h hVar = this.f29098c;
        b bVar = this.b;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                z zVar = bVar.b;
                AddressMapManager$makeRGCallForPlaceID$1$geocodeData$1 addressMapManager$makeRGCallForPlaceID$1$geocodeData$1 = new AddressMapManager$makeRGCallForPlaceID$1$geocodeData$1(bVar, this.f29101f, null);
                this.f29097a = 1;
                obj = kotlinx.coroutines.n.D(zVar, addressMapManager$makeRGCallForPlaceID$1$geocodeData$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            List list = (List) obj;
            if (CollectionsKt.firstOrNull(list) == null) {
                hVar.invoke();
                return Unit.f87273a;
            }
            bVar.j(this.f29099d, null, (in.swiggy.android.compass.reverseGeocode.p) CollectionsKt.firstOrNull(list), true, this.f29100e, null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            in.swiggy.android.swiggylynx.utils.f fVar = bVar.w.f29076i;
            in.swiggy.address.v5.ui.n nVar = fVar instanceof in.swiggy.address.v5.ui.n ? (in.swiggy.address.v5.ui.n) fVar : null;
            if (nVar != null) {
                str = nVar.f29199a;
            } else {
                SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = this.f29100e;
                String placeSearchTitle = searchedLocationUiDataConfiguration != null ? searchedLocationUiDataConfiguration.getPlaceSearchTitle() : null;
                str = placeSearchTitle == null ? "" : placeSearchTitle;
            }
            String strR = com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
            in.swiggy.android.analytics.interfaces.a aVar = bVar.f29144e;
            aVar.a(aVar.s("pin-selection-screen", "impression-search-filled", bVar.d(o0.b(new Pair("selected_label_id", bVar.p()))), 9999, strR, bVar.f29151l));
            return Unit.f87273a;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            hVar.invoke();
            throw e3;
        }
    }
}
