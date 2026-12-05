package in.swiggy.android.feature.home.helpers;

import android.content.SharedPreferences;
import android.location.Location;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.core.e;
import io.reactivex.internal.operators.single.d;
import io.reactivex.internal.operators.single.f;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49039a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f49039a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f49039a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ((Long) obj).getClass();
                List listJ = a0.j("SWIGGY_DASH", "CITY_INFO");
                c cVar2 = this.b;
                in.swiggy.koordinates.compass.core.b bVar = cVar2.f49045d;
                if (bVar == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
                return new f(new d(new io.reactivex.internal.operators.single.b(new io.reactivex.internal.operators.maybe.e(new com.airbnb.lottie.e(9, cVar2, eVar), 4), new in.swiggy.android.feature.collection.compose.d(new b(cVar2, eVar.f85061a, eVar.b, listJ), 10), 0).e(io.reactivex.schedulers.f.f86927c), io.reactivex.android.schedulers.b.a(), 0));
            case 1:
                cVar.b();
                return Unit.f87273a;
            default:
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    String str = (String) entry.getKey();
                    if (Intrinsics.e(str, "SWIGGY_DASH")) {
                        Object value = entry.getValue();
                        value.getClass();
                        boolean zA = ((in.swiggy.android.tejas.feature.locationbased.dash.a) value).a();
                        SharedPreferences sharedPreferences = cVar.f49044c;
                        if (sharedPreferences == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putBoolean("SWIGGY_DASH_AVAILABLE", zA);
                        editorEdit.apply();
                    } else if (Intrinsics.e(str, "CITY_INFO")) {
                        Object value2 = entry.getValue();
                        value2.getClass();
                        in.swiggy.android.tejas.feature.locationbased.cityinfo.a aVar = (in.swiggy.android.tejas.feature.locationbased.cityinfo.a) value2;
                        in.swiggy.android.analytics.firebase.b bVar2 = cVar.f49046e;
                        if (bVar2 == null) {
                            Intrinsics.l("firebaseAnalyticsUtils");
                            throw null;
                        }
                        bVar2.d("city_id", String.valueOf(aVar.getCityId()));
                        in.swiggy.android.analytics.firebase.b bVar3 = cVar.f49046e;
                        if (bVar3 == null) {
                            Intrinsics.l("firebaseAnalyticsUtils");
                            throw null;
                        }
                        bVar3.d("swiggy_city_name", aVar.getCityName());
                        SharedPreferences sharedPreferences2 = cVar.f49044c;
                        if (sharedPreferences2 == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                        editorEdit2.putString("current_city_id", String.valueOf(aVar.getCityId()));
                        editorEdit2.putString("current_city_name", aVar.getCityName());
                        editorEdit2.apply();
                        io.reactivex.processors.a aVar2 = cVar.b;
                        if (aVar2 == null) {
                            Intrinsics.l("citySubject");
                            throw null;
                        }
                        aVar2.onNext(aVar);
                        in.swiggy.koordinates.compass.core.b bVar4 = cVar.f49045d;
                        if (bVar4 == null) {
                            Intrinsics.l("locationContext");
                            throw null;
                        }
                        e eVar2 = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar4).f85010f.getValue()).f84864a;
                        Location location = new Location("");
                        location.setLatitude(eVar2.f85061a);
                        location.setLongitude(eVar2.b);
                        in.swiggy.android.feature.splash.a aVar3 = cVar.f49048g;
                        if (aVar3 == null) {
                            Intrinsics.l("splashDataManager");
                            throw null;
                        }
                        com.bumptech.glide.f.O(new in.swiggy.android.feature.home.b(12, aVar3, location));
                        cVar.b();
                        if (aVar.getCityId() == 0) {
                            in.swiggy.android.analytics.newrelic.b bVar5 = cVar.f49049h;
                            if (bVar5 == null) {
                                Intrinsics.l("newrelicUtils");
                                throw null;
                            }
                            bVar5.a("city_id_zero", null);
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                return Unit.f87273a;
        }
    }
}
