package in.swiggy.android.splashcommon.usecase;

import android.content.SharedPreferences;
import com.facebook.appevents.j;
import com.google.android.gms.maps.model.LatLng;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Type f64562h = new IMReverseGeocodingUseCase$Companion$storedEntryListType$1().getType();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppType f64563a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f64564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f64565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f64566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f64567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f64568g;

    public b(AppType appType, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences) {
        appType.getClass();
        iFeatureFlags.getClass();
        this.f64563a = appType;
        this.b = iFeatureFlags;
        this.f64564c = sharedPreferences;
        this.f64565d = LazyKt.lazy(new in.swiggy.android.searchresults.aisearchloader.b(5));
        final int i2 = 0;
        this.f64567f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.splashcommon.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = bVar.b;
                        boolean z = false;
                        boolean zO = j.O(iFeatureFlags2.getValue("im_reverse_geocoding_improvement_xp"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                        boolean zO2 = j.O(iFeatureFlags2.getValue("android_im_reverse_geocoding_improvement"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                        if (zO && zO2 && com.bumptech.glide.d.c0(bVar.f64563a)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        return Integer.valueOf(j.S(j.S(-1, "50"), bVar.b.getValue("im_reverse_geocoding_distance_threshold_meters")));
                }
            }
        });
        final int i3 = 1;
        this.f64568g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.splashcommon.usecase.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = bVar.b;
                        boolean z = false;
                        boolean zO = j.O(iFeatureFlags2.getValue("im_reverse_geocoding_improvement_xp"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                        boolean zO2 = j.O(iFeatureFlags2.getValue("android_im_reverse_geocoding_improvement"), j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                        if (zO && zO2 && com.bumptech.glide.d.c0(bVar.f64563a)) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    default:
                        return Integer.valueOf(j.S(j.S(-1, "50"), bVar.b.getValue("im_reverse_geocoding_distance_threshold_meters")));
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(b bVar, List list, ContinuationImpl continuationImpl) {
        IMReverseGeocodingUseCase$saveList$1 iMReverseGeocodingUseCase$saveList$1;
        String name;
        kotlinx.coroutines.sync.a aVar;
        bVar.getClass();
        if (continuationImpl instanceof IMReverseGeocodingUseCase$saveList$1) {
            iMReverseGeocodingUseCase$saveList$1 = (IMReverseGeocodingUseCase$saveList$1) continuationImpl;
            int i2 = iMReverseGeocodingUseCase$saveList$1.f64557e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMReverseGeocodingUseCase$saveList$1.f64557e = i2 - Integer.MIN_VALUE;
            } else {
                iMReverseGeocodingUseCase$saveList$1 = new IMReverseGeocodingUseCase$saveList$1(bVar, continuationImpl);
            }
        } else {
            iMReverseGeocodingUseCase$saveList$1 = new IMReverseGeocodingUseCase$saveList$1(bVar, continuationImpl);
        }
        Object obj = iMReverseGeocodingUseCase$saveList$1.f64555c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMReverseGeocodingUseCase$saveList$1.f64557e;
        try {
            if (i3 == 0) {
                l.b(obj);
                SharedPreferences.Editor editorEdit = bVar.f64564c.edit();
                editorEdit.putString("im_reverse_geocode_mapping_list", m.t().c(list));
                editorEdit.apply();
                aVar = (kotlinx.coroutines.sync.a) bVar.f64565d.getF87262a();
                iMReverseGeocodingUseCase$saveList$1.f64554a = list;
                iMReverseGeocodingUseCase$saveList$1.b = aVar;
                iMReverseGeocodingUseCase$saveList$1.f64557e = 1;
                if (aVar.a(iMReverseGeocodingUseCase$saveList$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlinx.coroutines.sync.a aVar2 = iMReverseGeocodingUseCase$saveList$1.b;
                List list2 = iMReverseGeocodingUseCase$saveList$1.f64554a;
                l.b(obj);
                aVar = aVar2;
                list = list2;
            }
            try {
                bVar.f64566e = list;
            } finally {
                aVar.e(null);
            }
        } catch (Exception e2) {
            if (b.class.isAnonymousClass()) {
                name = b.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = b.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
        }
        return Unit.f87273a;
    }

    public final Object b(kotlin.coroutines.d dVar) throws Throwable {
        if (!((Boolean) this.f64567f.getF87262a()).booleanValue()) {
            return Unit.f87273a;
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new IMReverseGeocodingUseCase$deleteOldMapping$2(this, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        if (r12 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(LatLng latLng, double d2, ContinuationImpl continuationImpl) {
        IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1 iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1;
        if (continuationImpl instanceof IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1) {
            iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1 = (IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1) continuationImpl;
            int i2 = iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.f64548d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.f64548d = i2 - Integer.MIN_VALUE;
            } else {
                iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1 = new IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1(this, continuationImpl);
            }
        } else {
            iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1 = new IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1(this, continuationImpl);
        }
        Object objH = iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.f64548d;
        if (i3 != 0) {
            if (i3 == 1) {
                d2 = iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.f64546a;
                l.b(objH);
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objH);
            }
            return new c(null, ((List) objH).size(), true);
        }
        l.b(objH);
        if (!((Boolean) this.f64567f.getF87262a()).booleanValue() || d2 < 10.0d) {
            return new c(null, 0, false);
        }
        IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1 iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1 = new IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1(this, latLng, null);
        iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.f64546a = d2;
        iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.f64548d = 1;
        objH = f0.h(300L, iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$timed$1, iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1);
        if (objH != obj) {
        }
        return obj;
        c cVar = (c) objH;
        if (cVar != null) {
            return cVar;
        }
        iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.f64546a = d2;
        iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1.f64548d = 2;
        objH = d(iMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object d(ContinuationImpl continuationImpl) {
        IMReverseGeocodingUseCase$getStoredList$1 iMReverseGeocodingUseCase$getStoredList$1;
        kotlinx.coroutines.sync.a aVar;
        String name;
        if (continuationImpl instanceof IMReverseGeocodingUseCase$getStoredList$1) {
            iMReverseGeocodingUseCase$getStoredList$1 = (IMReverseGeocodingUseCase$getStoredList$1) continuationImpl;
            int i2 = iMReverseGeocodingUseCase$getStoredList$1.f64553d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMReverseGeocodingUseCase$getStoredList$1.f64553d = i2 - Integer.MIN_VALUE;
            } else {
                iMReverseGeocodingUseCase$getStoredList$1 = new IMReverseGeocodingUseCase$getStoredList$1(this, continuationImpl);
            }
        } else {
            iMReverseGeocodingUseCase$getStoredList$1 = new IMReverseGeocodingUseCase$getStoredList$1(this, continuationImpl);
        }
        Object obj = iMReverseGeocodingUseCase$getStoredList$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMReverseGeocodingUseCase$getStoredList$1.f64553d;
        if (i3 == 0) {
            l.b(obj);
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) this.f64565d.getF87262a();
            iMReverseGeocodingUseCase$getStoredList$1.f64551a = aVar2;
            iMReverseGeocodingUseCase$getStoredList$1.f64553d = 1;
            if (aVar2.a(iMReverseGeocodingUseCase$getStoredList$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = aVar2;
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar = iMReverseGeocodingUseCase$getStoredList$1.f64551a;
            l.b(obj);
        }
        try {
            List list = this.f64566e;
            if (list == null) {
                String string = this.f64564c.getString("im_reverse_geocode_mapping_list", null);
                if (string == null) {
                    string = "";
                }
                if (string.length() == 0) {
                    list = EmptyList.f87280a;
                    this.f64566e = list;
                } else {
                    try {
                        list = (List) m.t().b(string, f64562h);
                        if (list == null) {
                            list = EmptyList.f87280a;
                        }
                    } catch (Exception e2) {
                        if (b.class.isAnonymousClass()) {
                            name = b.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = b.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        LogInstrumentation.e(name, "Failed to parse stored geocode list", e2);
                        list = EmptyList.f87280a;
                    }
                    this.f64566e = list;
                }
            }
            aVar.e(null);
            return list;
        } catch (Throwable th) {
            aVar.e(null);
            throw th;
        }
    }

    public final Object e(LatLng latLng, in.swiggy.koordinates.core.c cVar, double d2, kotlin.coroutines.d dVar) throws Throwable {
        if (!((Boolean) this.f64567f.getF87262a()).booleanValue() || d2 < 10.0d) {
            return Unit.f87273a;
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        Object objD = n.D(kotlinx.coroutines.scheduling.d.f88225a, new IMReverseGeocodingUseCase$storeMapping$2(this, cVar, latLng, null), dVar);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
    }
}
