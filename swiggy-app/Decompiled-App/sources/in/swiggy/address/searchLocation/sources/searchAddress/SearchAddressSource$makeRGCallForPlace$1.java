package in.swiggy.address.searchLocation.sources.searchAddress;

import com.google.android.gms.maps.model.LatLng;
import defpackage.e;
import in.swiggy.address.searchLocation.sources.searchAddress.state.f;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import in.swiggy.android.tejas.feature.recommends.i;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.address.searchLocation.sources.searchAddress.SearchAddressSource$makeRGCallForPlace$1", f = "SearchAddressSource.kt", l = {186}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchAddressSource$makeRGCallForPlace$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28599a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f28600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.google.googleplacesearch.model.a f28601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f28602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAddressSource$makeRGCallForPlace$1(b bVar, in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar, d0 d0Var, d dVar) {
        super(2, dVar);
        this.f28600c = bVar;
        this.f28601d = aVar;
        this.f28602e = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        SearchAddressSource$makeRGCallForPlace$1 searchAddressSource$makeRGCallForPlace$1 = new SearchAddressSource$makeRGCallForPlace$1(this.f28600c, this.f28601d, this.f28602e, dVar);
        searchAddressSource$makeRGCallForPlace$1.b = obj;
        return searchAddressSource$makeRGCallForPlace$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchAddressSource$makeRGCallForPlace$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objE;
        in.swiggy.android.tejas.feature.recommends.c cVar;
        String shortName;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28599a;
        in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar = this.f28601d;
        d0 d0Var2 = this.f28602e;
        b bVar = this.f28600c;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.tejas.feature.recommends.b bVar2 = bVar.f28611e;
                String placeId = aVar.getPlaceId();
                if (placeId == null) {
                    placeId = "";
                }
                this.b = d0Var;
                this.f28599a = 1;
                objE = bVar2.e(placeId, "", this);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
                objE = obj;
            }
            List places = ((i) objE).getPlaces();
            if (places != null && (cVar = (in.swiggy.android.tejas.feature.recommends.c) CollectionsKt.firstOrNull(places)) != null) {
                in.swiggy.android.tejas.feature.recommends.d geometry = cVar.getGeometry();
                in.swiggy.android.tejas.feature.recommends.e location = geometry != null ? geometry.getLocation() : null;
                if (location != null) {
                    LatLng latLng = new LatLng(location.getLat(), location.getLng());
                    HashMap mapE = in.swiggy.android.instamart_widgets.di.a.E(cVar.getAddressComponents());
                    String strN = in.swiggy.android.instamart_widgets.di.a.n(mapE);
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    String address = cVar.getAddress();
                    in.swiggy.android.tejas.feature.recommends.a aVar2 = (in.swiggy.android.tejas.feature.recommends.a) mapE.get(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY);
                    String shortName2 = aVar2 != null ? aVar2.getShortName() : null;
                    if (address != null && shortName2 != null) {
                        in.swiggy.android.tejas.feature.recommends.a aVar3 = (in.swiggy.android.tejas.feature.recommends.a) mapE.get("postal_code");
                        ref$ObjectRef.f87429a = new GeocodedAddress(latLng, address, shortName2, strN, (aVar3 == null || (shortName = aVar3.getShortName()) == null) ? "" : shortName);
                    }
                    Object obj2 = ref$ObjectRef.f87429a;
                    if (obj2 == null) {
                        b.b(bVar, "Oops! Something went wrong. Please try again later.", d0Var2);
                        return Unit.f87273a;
                    }
                    b.a(bVar, ((GeocodedAddress) obj2).n(), aVar);
                    bVar.f(f.f28624a, d0Var2);
                } else {
                    b.b(bVar, "Oops! Something went wrong. Please try again later.", d0Var2);
                }
                return Unit.f87273a;
            }
            b.b(bVar, "Oops! Something went wrong. Please try again later.", d0Var2);
            return Unit.f87273a;
        } catch (NetworkConnectionException unused) {
            b.b(bVar, "Looks like you are offline. Please check your internet connection and try again.", d0Var2);
        } catch (Exception unused2) {
            b.b(bVar, "Oops! Something went wrong. Please try again later.", d0Var2);
        }
    }
}
