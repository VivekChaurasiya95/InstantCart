package in.swiggy.address.searchLocation.sources.searchAddress;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.address.searchLocation.sources.data.h;
import in.swiggy.address.searchLocation.sources.searchAddress.state.d;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.commons.exceptions.NetworkConnectionException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylocation.base.AddressIconSize;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.impl.c;
import in.swiggy.koordinates.core.e;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f28608a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f28609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b f28610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.recommends.b f28611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f28612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f28613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f28614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d0 f28615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f28616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e0 f28617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f28618l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f28619m;
    public u1 n;

    public b(SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b bVar2, in.swiggy.android.tejas.feature.recommends.b bVar3, k kVar, in.swiggy.android.swiggylocation.base.a aVar) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f28608a = sharedPreferences;
        this.b = iFeatureFlags;
        this.f28609c = bVar;
        this.f28610d = bVar2;
        this.f28611e = bVar3;
        this.f28612f = kVar;
        this.f28613g = aVar;
        final int i2 = 0;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f28614h = j0VarB;
        this.f28615i = i.c(j0VarB);
        q0 q0VarA = i.a(d.f28623a);
        this.f28616j = q0VarA;
        this.f28617k = i.d(q0VarA);
        this.f28618l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.searchLocation.sources.searchAddress.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar4 = this.b;
                switch (i3) {
                    case 0:
                        return bVar4.f28608a.getString("places_auto_complete_api_radius_in_metres", "15000");
                    default:
                        String value = bVar4.b.getValue("places_autocomplete_location_type_filters");
                        if (value == null) {
                            value = "country,political,administrative_area_level_1,administrative_area_level_2,administrative_area_level_3,administrative_area_level_4,administrative_area_level_5,locality";
                        }
                        List listSplit$default = StringsKt__StringsKt.split$default(value, new String[]{","}, false, 0, 6, null);
                        Iterator it = listSplit$default.iterator();
                        while (it.hasNext()) {
                            StringsKt.u0((String) it.next()).toString();
                        }
                        return CollectionsKt.I0(listSplit$default);
                }
            }
        });
        final int i3 = 1;
        this.f28619m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.searchLocation.sources.searchAddress.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar4 = this.b;
                switch (i4) {
                    case 0:
                        return bVar4.f28608a.getString("places_auto_complete_api_radius_in_metres", "15000");
                    default:
                        String value = bVar4.b.getValue("places_autocomplete_location_type_filters");
                        if (value == null) {
                            value = "country,political,administrative_area_level_1,administrative_area_level_2,administrative_area_level_3,administrative_area_level_4,administrative_area_level_5,locality";
                        }
                        List listSplit$default = StringsKt__StringsKt.split$default(value, new String[]{","}, false, 0, 6, null);
                        Iterator it = listSplit$default.iterator();
                        while (it.hasNext()) {
                            StringsKt.u0((String) it.next()).toString();
                        }
                        return CollectionsKt.I0(listSplit$default);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:14:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:8:0x0025  */
    public static final void a(b bVar, in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar2, in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar) {
        String strL;
        bVar.getClass();
        e eVar = new e(bVar2.g(), bVar2.h());
        aVar.getClass();
        String strE = aVar.e();
        String str = null;
        if (strE == null) {
            strE = bVar2.d();
            if (strE != null || StringsKt.T(strE)) {
                strE = null;
            }
            if (strE == null) {
                strE = bVar2.k();
                if (strE != null || StringsKt.T(strE)) {
                    strE = null;
                }
                if (strE == null) {
                    strL = bVar2.l();
                    if (strL != null && !StringsKt.T(strL)) {
                        str = strL;
                    }
                    if (str == null) {
                        strE = "";
                    } else {
                        strE = str;
                    }
                }
            }
        } else {
            if (StringsKt.T(strE)) {
                strE = null;
            }
            if (strE == null) {
                strE = bVar2.d();
                if (strE != null) {
                    strE = null;
                } else {
                    strE = null;
                }
                if (strE == null) {
                    strE = bVar2.k();
                    if (strE != null) {
                        strE = null;
                    } else {
                        strE = null;
                    }
                    if (strE == null) {
                        strL = bVar2.l();
                        if (strL != null) {
                            str = strL;
                        }
                        if (str == null) {
                            strE = "";
                        } else {
                            strE = str;
                        }
                    }
                }
            }
        }
        String strE2 = bVar2.e();
        if (strE2 == null) {
            strE2 = "";
        }
        String strC = bVar2.c();
        ((c) bVar.f28609c).h(eVar, new in.swiggy.koordinates.compass.core.dataModels.k(strE, strE2, strC != null ? strC : "", strE));
    }

    public static final void b(b bVar, String str, kotlinx.coroutines.d0 d0Var) {
        k kVar = bVar.f28612f;
        Drawable drawableMutate = kVar.f(in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp).mutate();
        drawableMutate.getClass();
        drawableMutate.setTint(kVar.a(g.errorRed1));
        bVar.f(new in.swiggy.address.searchLocation.sources.searchAddress.state.i(new in.swiggy.dls.componentkit.snackbar.datamodels.g(str, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawableMutate, new com.swiggy.sand.badges.v1.a(22)), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 2500L, false, (in.swiggy.android.dls.a) null, 84)), d0Var);
    }

    public final h c(in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar, ItemBackground itemBackground, int i2) {
        in.swiggy.android.dls.icon.compose.b bVar = new in.swiggy.android.dls.icon.compose.b(((in.swiggy.address.utils.c) this.f28613g).i(AddressIconSize.size16, true).getResId());
        String strE = aVar.e();
        String str = strE == null ? "" : strE;
        String strD = aVar.d();
        return new h(aVar, str, strD == null ? "" : strD, bVar, i2, itemBackground, itemBackground == ItemBackground.TOP_ROUNDED || itemBackground == ItemBackground.CENTER);
    }

    public final void d(in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar, String str, SearchLocationV3MetaData searchLocationV3MetaData, kotlinx.coroutines.d0 d0Var, z zVar) {
        aVar.getClass();
        str.getClass();
        searchLocationV3MetaData.getClass();
        d0Var.getClass();
        zVar.getClass();
        String strE = aVar.e();
        if (strE == null) {
            strE = "";
        }
        String strD = aVar.d();
        SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration = new SearchedLocationUiDataConfiguration(strE, strD != null ? strD : "");
        if (searchLocationV3MetaData.getFromPinPage()) {
            f(new in.swiggy.address.searchLocation.sources.searchAddress.state.h(aVar.getPlaceId(), m.t().c(searchedLocationUiDataConfiguration), str), d0Var);
        } else if (searchLocationV3MetaData.getFromNux()) {
            this.n = n.w(d0Var, zVar, null, new SearchAddressSource$makeRGCallForPlace$1(this, aVar, d0Var, null), 2);
        } else {
            f(new in.swiggy.address.searchLocation.sources.searchAddress.state.g(aVar.getPlaceId(), searchedLocationUiDataConfiguration, str), d0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable e(String str, ContinuationImpl continuationImpl) {
        SearchAddressSource$search$1 searchAddressSource$search$1;
        Object obj;
        int i2;
        String str2;
        if (continuationImpl instanceof SearchAddressSource$search$1) {
            searchAddressSource$search$1 = (SearchAddressSource$search$1) continuationImpl;
            int i3 = searchAddressSource$search$1.f28604c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                searchAddressSource$search$1.f28604c = i3 - Integer.MIN_VALUE;
            } else {
                searchAddressSource$search$1 = new SearchAddressSource$search$1(this, continuationImpl);
            }
        } else {
            searchAddressSource$search$1 = new SearchAddressSource$search$1(this, continuationImpl);
        }
        SearchAddressSource$search$1 searchAddressSource$search$2 = searchAddressSource$search$1;
        Object obj2 = searchAddressSource$search$2.f28603a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = searchAddressSource$search$2.f28604c;
        q0 q0Var = this.f28616j;
        try {
            if (i4 == 0) {
                l.b(obj2);
                e eVar = ((j) ((c) this.f28609c).f85010f.getValue()).f84864a;
                double dDoubleValue = new BigDecimal(eVar.f85061a).setScale(4, 4).doubleValue();
                double dDoubleValue2 = new BigDecimal(eVar.b).setScale(4, 4).doubleValue();
                in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b bVar = this.f28610d;
                Double d2 = new Double(dDoubleValue);
                Double d3 = new Double(dDoubleValue2);
                String str3 = (String) this.f28618l.getF87262a();
                searchAddressSource$search$2.f28604c = 1;
                Serializable serializableA = bVar.a(str, d2, d3, str3, "cx-android", searchAddressSource$search$2);
                obj = serializableA;
                if (serializableA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i4 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj2);
                obj = obj2;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Iterable) obj).iterator();
            while (true) {
                i2 = 0;
                zContains = false;
                boolean zContains = false;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                in.swiggy.android.tejas.feature.google.googleplacesearch.model.a aVar = (in.swiggy.android.tejas.feature.google.googleplacesearch.model.a) next;
                Set set = (Set) this.f28619m.getF87262a();
                aVar.getClass();
                set.getClass();
                List types = aVar.getTypes();
                if (types != null && (str2 = (String) CollectionsKt.W(0, types)) != null) {
                    zContains = set.contains(str2);
                }
                if (!zContains) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            for (Object obj3 : arrayList) {
                int i5 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                arrayList2.add(c((in.swiggy.android.tejas.feature.google.googleplacesearch.model.a) obj3, in.swiggy.android.feature.egregiouscart.d.O(i2, arrayList.size()), i2));
                i2 = i5;
            }
            if (arrayList2.isEmpty()) {
                in.swiggy.address.searchLocation.sources.searchAddress.state.b bVar2 = in.swiggy.address.searchLocation.sources.searchAddress.state.b.f28621a;
                q0Var.getClass();
                q0Var.l(null, bVar2);
            }
            return arrayList2;
        } catch (NetworkConnectionException unused) {
            q0Var.getClass();
            q0Var.l(null, in.swiggy.address.searchLocation.sources.searchAddress.state.c.f28622a);
            return EmptyList.f87280a;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused2) {
            q0Var.getClass();
            q0Var.l(null, in.swiggy.address.searchLocation.sources.searchAddress.state.a.f28620a);
            return EmptyList.f87280a;
        }
    }

    public final void f(in.swiggy.address.searchLocation.sources.searchAddress.state.j jVar, kotlinx.coroutines.d0 d0Var) {
        n.w(d0Var, null, null, new SearchAddressSource$setSearchAddressSourceState$1(this, jVar, null), 3);
    }
}
