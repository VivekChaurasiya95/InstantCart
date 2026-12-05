package in.swiggy.android.swiggylocation.reverseGeocode;

import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.GeocodedAddress;
import in.swiggy.android.tejas.feature.google.googlereversegeocode.model.g;
import in.swiggy.android.tejas.feature.recommends.b;
import in.swiggy.android.tejas.feature.recommends.i;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.j;
import in.swiggy.koordinates.compass.reverseGeocode.transformer.c;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.l;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.sync.d;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f64810a;
    public final in.swiggy.android.tejas.feature.swiggygoogle.googlePlacesSdk.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f64811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f64812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f64813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f64814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f64815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f64816h;

    public a(b bVar, in.swiggy.android.tejas.feature.swiggygoogle.googlePlacesSdk.a aVar, IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f64810a = bVar;
        this.b = aVar;
        this.f64811c = iFeatureFlags;
        this.f64812d = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 29));
        this.f64813e = new HashMap();
        this.f64814f = new c();
        this.f64815g = d.a();
        this.f64816h = new LinkedHashMap();
    }

    public static in.swiggy.koordinates.core.c a(LatLng latLng, String str, GeocodedAddress geocodedAddress) {
        e eVar = new e(latLng.f21233a, latLng.b);
        String strP = in.swiggy.android.utils.toolargetool.d.p(geocodedAddress);
        String strE = geocodedAddress.e();
        String str2 = strE == null ? "" : strE;
        String strF = geocodedAddress.f();
        String str3 = strF == null ? "" : strF;
        String strB = geocodedAddress.b();
        String city = geocodedAddress.getCity();
        String postalCode = geocodedAddress.getPostalCode();
        EmptyList emptyList = EmptyList.f87280a;
        return new in.swiggy.koordinates.core.c(eVar, str, strP, str2, str3, strB, city, postalCode, null, emptyList, emptyList, emptyList);
    }

    public static GeocodedAddress h(i iVar) {
        in.swiggy.android.tejas.feature.recommends.e location;
        in.swiggy.android.tejas.feature.recommends.e location2;
        List places = iVar.getPlaces();
        in.swiggy.android.tejas.feature.recommends.c cVar = places != null ? (in.swiggy.android.tejas.feature.recommends.c) CollectionsKt.W(0, places) : null;
        if (cVar == null) {
            return null;
        }
        in.swiggy.android.tejas.feature.recommends.d geometry = cVar.getGeometry();
        double lng = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double lat = (geometry == null || (location2 = geometry.getLocation()) == null) ? 0.0d : location2.getLat();
        in.swiggy.android.tejas.feature.recommends.d geometry2 = cVar.getGeometry();
        if (geometry2 != null && (location = geometry2.getLocation()) != null) {
            lng = location.getLng();
        }
        g gVar = new g(lat, lng);
        ArrayList arrayList = new ArrayList();
        List<in.swiggy.android.tejas.feature.recommends.a> addressComponents = cVar.getAddressComponents();
        if (addressComponents != null) {
            for (in.swiggy.android.tejas.feature.recommends.a aVar : addressComponents) {
                arrayList.add(new in.swiggy.android.tejas.feature.google.googlereversegeocode.model.c(aVar.getLongName(), aVar.getShortName(), aVar.getTypes()));
            }
        }
        in.swiggy.android.tejas.feature.recommends.d geometry3 = cVar.getGeometry();
        return new GeocodedAddress(new in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b(arrayList, cVar.getAddress(), new in.swiggy.android.tejas.feature.google.googlereversegeocode.model.e(gVar, geometry3 != null ? geometry3.getLocationType() : null), cVar.getPlaceId()));
    }

    public final Object b(LatLng latLng, ContinuationImpl continuationImpl) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new ReverseGeoCodeManager$getGeoCodedPlaceFromSDK$2(this, latLng, null), continuationImpl);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
    
        if (r2 == r4) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(LatLng latLng, String str, ContinuationImpl continuationImpl) {
        ReverseGeoCodeManager$getGeocodeAddressInternal$1 reverseGeoCodeManager$getGeocodeAddressInternal$1;
        String placeId;
        in.swiggy.android.tejas.feature.recommends.c cVar;
        LatLng latLng2 = latLng;
        if (continuationImpl instanceof ReverseGeoCodeManager$getGeocodeAddressInternal$1) {
            reverseGeoCodeManager$getGeocodeAddressInternal$1 = (ReverseGeoCodeManager$getGeocodeAddressInternal$1) continuationImpl;
            int i2 = reverseGeoCodeManager$getGeocodeAddressInternal$1.f64796d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reverseGeoCodeManager$getGeocodeAddressInternal$1.f64796d = i2 - Integer.MIN_VALUE;
            } else {
                reverseGeoCodeManager$getGeocodeAddressInternal$1 = new ReverseGeoCodeManager$getGeocodeAddressInternal$1(this, continuationImpl);
            }
        } else {
            reverseGeoCodeManager$getGeocodeAddressInternal$1 = new ReverseGeoCodeManager$getGeocodeAddressInternal$1(this, continuationImpl);
        }
        Object objB = reverseGeoCodeManager$getGeocodeAddressInternal$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = reverseGeoCodeManager$getGeocodeAddressInternal$1.f64796d;
        in.swiggy.koordinates.core.c cVarA = null;
        try {
            if (i3 == 0) {
                l.b(objB);
                String str2 = latLng2.f21233a + "," + latLng2.b;
                b bVar = this.f64810a;
                reverseGeoCodeManager$getGeocodeAddressInternal$1.f64794a = latLng2;
                reverseGeoCodeManager$getGeocodeAddressInternal$1.f64796d = 1;
                objB = bVar.c(str2, str, reverseGeoCodeManager$getGeocodeAddressInternal$1);
                if (objB == obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                latLng2 = reverseGeoCodeManager$getGeocodeAddressInternal$1.f64794a;
                l.b(objB);
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    latLng2 = reverseGeoCodeManager$getGeocodeAddressInternal$1.f64794a;
                    l.b(objB);
                    cVarA = (in.swiggy.koordinates.core.c) objB;
                    if (cVarA != null) {
                        this.f64813e.put(latLng2, cVarA);
                        return cVarA;
                    }
                    e eVar = new e(latLng2.f21233a, latLng2.b);
                    EmptyList emptyList = EmptyList.f87280a;
                    return new in.swiggy.koordinates.core.c(eVar, null, "", "", "", null, null, null, null, emptyList, emptyList, emptyList);
                }
                latLng2 = reverseGeoCodeManager$getGeocodeAddressInternal$1.f64794a;
                l.b(objB);
            }
            cVarA = (in.swiggy.koordinates.core.c) objB;
            if (cVarA != null) {
                this.f64813e.put(latLng2, cVarA);
                return cVarA;
            }
            e eVar2 = new e(latLng2.f21233a, latLng2.b);
            EmptyList emptyList2 = EmptyList.f87280a;
            return new in.swiggy.koordinates.core.c(eVar2, null, "", "", "", null, null, null, null, emptyList2, emptyList2, emptyList2);
            Response response = (Response) objB;
            if (response.isSuccessful()) {
                i iVar = (i) response.body();
                GeocodedAddress geocodedAddressH = iVar != null ? h(iVar) : null;
                if (geocodedAddressH != null) {
                    List places = iVar.getPlaces();
                    if (places == null || (cVar = (in.swiggy.android.tejas.feature.recommends.c) places.get(0)) == null || (placeId = cVar.getPlaceId()) == null) {
                        placeId = "";
                    }
                    cVarA = a(latLng2, placeId, geocodedAddressH);
                }
            } else {
                reverseGeoCodeManager$getGeocodeAddressInternal$1.f64794a = latLng2;
                reverseGeoCodeManager$getGeocodeAddressInternal$1.f64796d = 2;
                objB = b(latLng2, reverseGeoCodeManager$getGeocodeAddressInternal$1);
                if (objB == obj) {
                    return obj;
                }
                cVarA = (in.swiggy.koordinates.core.c) objB;
            }
        } catch (Exception unused) {
            reverseGeoCodeManager$getGeocodeAddressInternal$1.f64794a = latLng2;
            reverseGeoCodeManager$getGeocodeAddressInternal$1.f64796d = 3;
            objB = b(latLng2, reverseGeoCodeManager$getGeocodeAddressInternal$1);
        }
        if (cVarA != null) {
            this.f64813e.put(latLng2, cVarA);
            return cVarA;
        }
        e eVar3 = new e(latLng2.f21233a, latLng2.b);
        EmptyList emptyList3 = EmptyList.f87280a;
        return new in.swiggy.koordinates.core.c(eVar3, null, "", "", "", null, null, null, null, emptyList3, emptyList3, emptyList3);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object d(LatLng latLng, String str, ContinuationImpl continuationImpl) {
        ReverseGeoCodeManager$getGeocodeAddressKmm$1 reverseGeoCodeManager$getGeocodeAddressKmm$1;
        LatLng latLng2;
        LatLng latLng3 = latLng;
        if (continuationImpl instanceof ReverseGeoCodeManager$getGeocodeAddressKmm$1) {
            reverseGeoCodeManager$getGeocodeAddressKmm$1 = (ReverseGeoCodeManager$getGeocodeAddressKmm$1) continuationImpl;
            int i2 = reverseGeoCodeManager$getGeocodeAddressKmm$1.f64799d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reverseGeoCodeManager$getGeocodeAddressKmm$1.f64799d = i2 - Integer.MIN_VALUE;
            } else {
                reverseGeoCodeManager$getGeocodeAddressKmm$1 = new ReverseGeoCodeManager$getGeocodeAddressKmm$1(this, continuationImpl);
            }
        } else {
            reverseGeoCodeManager$getGeocodeAddressKmm$1 = new ReverseGeoCodeManager$getGeocodeAddressKmm$1(this, continuationImpl);
        }
        Object objB = reverseGeoCodeManager$getGeocodeAddressKmm$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = reverseGeoCodeManager$getGeocodeAddressKmm$1.f64799d;
        HashMap map = this.f64813e;
        in.swiggy.koordinates.core.c cVarC = null;
        try {
            if (i3 == 0) {
                l.b(objB);
                String str2 = latLng3.f21233a + "," + latLng3.b;
                b bVar = this.f64810a;
                reverseGeoCodeManager$getGeocodeAddressKmm$1.f64797a = latLng3;
                reverseGeoCodeManager$getGeocodeAddressKmm$1.f64799d = 1;
                objB = bVar.f(str2, str, reverseGeoCodeManager$getGeocodeAddressKmm$1);
                if (objB == obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                latLng3 = reverseGeoCodeManager$getGeocodeAddressKmm$1.f64797a;
                l.b(objB);
            } else {
                if (i3 != 2) {
                    if (i3 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    latLng2 = reverseGeoCodeManager$getGeocodeAddressKmm$1.f64797a;
                    l.b(objB);
                    cVarC = (in.swiggy.koordinates.core.c) objB;
                    latLng3 = latLng2;
                    if (cVarC != null) {
                        map.put(latLng3, cVarC);
                        return cVarC;
                    }
                    e eVar = new e(latLng3.f21233a, latLng3.b);
                    EmptyList emptyList = EmptyList.f87280a;
                    return new in.swiggy.koordinates.core.c(eVar, null, "", "", "", null, null, null, null, emptyList, emptyList, emptyList);
                }
                latLng3 = reverseGeoCodeManager$getGeocodeAddressKmm$1.f64797a;
                l.b(objB);
            }
            cVarC = (in.swiggy.koordinates.core.c) objB;
            if (cVarC != null) {
                map.put(latLng3, cVarC);
                return cVarC;
            }
            e eVar2 = new e(latLng3.f21233a, latLng3.b);
            EmptyList emptyList2 = EmptyList.f87280a;
            return new in.swiggy.koordinates.core.c(eVar2, null, "", "", "", null, null, null, null, emptyList2, emptyList2, emptyList2);
            Response response = (Response) objB;
            if (response.isSuccessful()) {
                j jVar = (j) response.body();
                if (jVar != null) {
                    cVarC = this.f64814f.c(new e(latLng3.f21233a, latLng3.b), jVar);
                    map.put(latLng3, cVarC);
                }
            } else {
                reverseGeoCodeManager$getGeocodeAddressKmm$1.f64797a = latLng3;
                reverseGeoCodeManager$getGeocodeAddressKmm$1.f64799d = 2;
                objB = b(latLng3, reverseGeoCodeManager$getGeocodeAddressKmm$1);
                if (objB == obj) {
                    return obj;
                }
                cVarC = (in.swiggy.koordinates.core.c) objB;
            }
        } catch (Exception e2) {
            w.e("Location.ReverseGeoCodeManager", "getGeocodeAddressKmm: " + e2.getMessage());
            reverseGeoCodeManager$getGeocodeAddressKmm$1.f64797a = latLng3;
            reverseGeoCodeManager$getGeocodeAddressKmm$1.f64799d = 3;
            objB = b(latLng3, reverseGeoCodeManager$getGeocodeAddressKmm$1);
            if (objB != obj) {
                latLng2 = latLng3;
            }
            return obj;
        }
        if (cVarC != null) {
            map.put(latLng3, cVarC);
            return cVarC;
        }
        e eVar3 = new e(latLng3.f21233a, latLng3.b);
        EmptyList emptyList3 = EmptyList.f87280a;
        return new in.swiggy.koordinates.core.c(eVar3, null, "", "", "", null, null, null, null, emptyList3, emptyList3, emptyList3);
    }

    public final Object e(LatLng latLng, SuspendLambda suspendLambda) {
        HashMap map = this.f64813e;
        in.swiggy.koordinates.core.c cVar = (in.swiggy.koordinates.core.c) map.get(latLng);
        if (cVar == null) {
            return com.facebook.appevents.j.O(this.f64811c.getValue("enable_kmm_rg_api"), false) ? d(latLng, null, suspendLambda) : c(latLng, null, suspendLambda);
        }
        map.put(latLng, cVar);
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
    
        if (r8.a(r0) == r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010f, code lost:
    
        if (r8.a(r0) == r1) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(LatLng latLng, d0 d0Var, ContinuationImpl continuationImpl) throws Throwable {
        ReverseGeoCodeManager$getGeocodedAddressV2$1 reverseGeoCodeManager$getGeocodedAddressV2$1;
        d0 d0Var2;
        kotlinx.coroutines.sync.a aVar;
        i0 i0VarE;
        LatLng latLng2;
        i0 i0Var;
        in.swiggy.koordinates.core.c cVar;
        if (continuationImpl instanceof ReverseGeoCodeManager$getGeocodedAddressV2$1) {
            reverseGeoCodeManager$getGeocodedAddressV2$1 = (ReverseGeoCodeManager$getGeocodedAddressV2$1) continuationImpl;
            int i2 = reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h = i2 - Integer.MIN_VALUE;
            } else {
                reverseGeoCodeManager$getGeocodedAddressV2$1 = new ReverseGeoCodeManager$getGeocodedAddressV2$1(this, continuationImpl);
            }
        } else {
            reverseGeoCodeManager$getGeocodedAddressV2$1 = new ReverseGeoCodeManager$getGeocodedAddressV2$1(this, continuationImpl);
        }
        Object objS = reverseGeoCodeManager$getGeocodedAddressV2$1.f64804f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h;
        kotlinx.coroutines.sync.c cVar2 = this.f64815g;
        LinkedHashMap linkedHashMap = this.f64816h;
        try {
            try {
                if (i3 == 0) {
                    l.b(objS);
                    HashMap map = this.f64813e;
                    in.swiggy.koordinates.core.c cVar3 = (in.swiggy.koordinates.core.c) map.get(latLng);
                    if (cVar3 != null) {
                        map.put(latLng, cVar3);
                        return cVar3;
                    }
                    reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a = latLng;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.b = d0Var;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c = cVar2;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h = 1;
                    if (cVar2.a(reverseGeoCodeManager$getGeocodedAddressV2$1) != coroutineSingletons) {
                        d0Var2 = d0Var;
                        aVar = cVar2;
                    }
                    return coroutineSingletons;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        i0 i0Var2 = (i0) reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c;
                        LatLng latLng3 = reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a;
                        try {
                            l.b(objS);
                            latLng2 = latLng3;
                            i0Var = i0Var2;
                            try {
                                cVar = (in.swiggy.koordinates.core.c) objS;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a = latLng2;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.b = null;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c = i0Var;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64802d = cVar;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64803e = cVar2;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h = 3;
                            } catch (Throwable th) {
                                th = th;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a = latLng2;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.b = null;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c = i0Var;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64802d = th;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64803e = cVar2;
                                reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h = 4;
                            }
                        } catch (Throwable th2) {
                            i0Var = i0Var2;
                            th = th2;
                            latLng2 = latLng3;
                            reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a = latLng2;
                            reverseGeoCodeManager$getGeocodedAddressV2$1.b = null;
                            reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c = i0Var;
                            reverseGeoCodeManager$getGeocodedAddressV2$1.f64802d = th;
                            reverseGeoCodeManager$getGeocodedAddressV2$1.f64803e = cVar2;
                            reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h = 4;
                        }
                    } else {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            cVar2 = reverseGeoCodeManager$getGeocodedAddressV2$1.f64803e;
                            th = (Throwable) reverseGeoCodeManager$getGeocodedAddressV2$1.f64802d;
                            i0Var = (i0) reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c;
                            latLng2 = reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a;
                            l.b(objS);
                            try {
                                if (linkedHashMap.get(latLng2) == i0Var) {
                                    linkedHashMap.remove(latLng2);
                                }
                                throw th;
                            } finally {
                                cVar2.e(null);
                            }
                        }
                        cVar2 = reverseGeoCodeManager$getGeocodedAddressV2$1.f64803e;
                        cVar = (in.swiggy.koordinates.core.c) reverseGeoCodeManager$getGeocodedAddressV2$1.f64802d;
                        i0Var = (i0) reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c;
                        latLng2 = reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a;
                        l.b(objS);
                    }
                    try {
                        if (linkedHashMap.get(latLng2) == i0Var) {
                            linkedHashMap.remove(latLng2);
                        }
                        return cVar;
                    } finally {
                        cVar2.e(null);
                    }
                }
                kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c;
                d0 d0Var3 = reverseGeoCodeManager$getGeocodedAddressV2$1.b;
                LatLng latLng4 = reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a;
                l.b(objS);
                d0Var2 = d0Var3;
                aVar = aVar2;
                latLng = latLng4;
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a = latLng;
                reverseGeoCodeManager$getGeocodedAddressV2$1.b = null;
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c = i0VarE;
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h = 2;
                objS = i0VarE.s(reverseGeoCodeManager$getGeocodedAddressV2$1);
                if (objS != coroutineSingletons) {
                    latLng2 = latLng;
                    i0Var = i0VarE;
                    cVar = (in.swiggy.koordinates.core.c) objS;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a = latLng2;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.b = null;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c = i0Var;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.f64802d = cVar;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.f64803e = cVar2;
                    reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h = 3;
                }
            } catch (Throwable th3) {
                th = th3;
                latLng2 = latLng;
                i0Var = i0VarE;
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64800a = latLng2;
                reverseGeoCodeManager$getGeocodedAddressV2$1.b = null;
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64801c = i0Var;
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64802d = th;
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64803e = cVar2;
                reverseGeoCodeManager$getGeocodedAddressV2$1.f64806h = 4;
            }
            i0VarE = (i0) linkedHashMap.get(latLng);
            if (i0VarE == null) {
                i0VarE = n.e(d0Var2, null, CoroutineStart.LAZY, new ReverseGeoCodeManager$getGeocodedAddressV2$deferred$1$1(this, latLng, null, null), 1);
                linkedHashMap.put(latLng, i0VarE);
                i0VarE.start();
            }
            aVar.e(null);
            return coroutineSingletons;
        } catch (Throwable th4) {
            aVar.e(null);
            throw th4;
        }
    }

    public final boolean g() {
        return ((Boolean) this.f64812d.getF87262a()).booleanValue();
    }
}
