package in.swiggy.android.dagger.location.impl;

import android.app.Application;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.CellIdentity;
import android.telephony.CellIdentityNr;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoTdscdma;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.koordinates.compass.core.dataModels.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.l;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class f implements in.swiggy.koordinates.compass.core.a {
    public static final in.swiggy.android.tejas.utils.b o = new in.swiggy.android.tejas.utils.b(0, Integer.parseInt("0"), 1);
    public static final in.swiggy.android.tejas.utils.b p = new in.swiggy.android.tejas.utils.b(1, 0, 2);
    public static final in.swiggy.android.tejas.utils.b q = new in.swiggy.android.tejas.utils.b(2, 0, 2);
    public static final in.swiggy.android.tejas.utils.b r = new in.swiggy.android.tejas.utils.b(3, 0, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.moengage.core.internal.utils.f f39946a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f39947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f39948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f39949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Application f39950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.address.a f39951g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f39952h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f39953i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f39954j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f39955k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f39956l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f39957m;
    public final Lazy n;

    public f(com.moengage.core.internal.utils.f fVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, Application application, in.swiggy.android.repositories.address.a aVar) {
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        bVar2.getClass();
        application.getClass();
        aVar.getClass();
        this.f39946a = fVar;
        this.b = sharedPreferences;
        this.f39947c = iFeatureFlags;
        this.f39948d = bVar;
        this.f39949e = bVar2;
        this.f39950f = application;
        this.f39951g = aVar;
        final int i2 = 0;
        this.f39952h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dagger.location.impl.a
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                f fVar2 = this.b;
                switch (i3) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar2.f39947c, "enable_location_heuristics", true);
                    case 1:
                        return Boolean.valueOf(j.O(((h) fVar2.f39948d).b("enable_location_heuristics_intercept_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                    case 2:
                        return new in.swiggy.android.tejas.utils.b(0, j.S(f.o.a(), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_flags", "0")), 1);
                    case 3:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.p));
                    case 4:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.q));
                    case 5:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.r));
                    default:
                        return Float.valueOf(j.R(Float.parseFloat("0"), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_accuracy_threshold_meters_v2", "0")));
                }
            }
        });
        final int i3 = 1;
        this.f39953i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dagger.location.impl.a
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                f fVar2 = this.b;
                switch (i4) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar2.f39947c, "enable_location_heuristics", true);
                    case 1:
                        return Boolean.valueOf(j.O(((h) fVar2.f39948d).b("enable_location_heuristics_intercept_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                    case 2:
                        return new in.swiggy.android.tejas.utils.b(0, j.S(f.o.a(), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_flags", "0")), 1);
                    case 3:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.p));
                    case 4:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.q));
                    case 5:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.r));
                    default:
                        return Float.valueOf(j.R(Float.parseFloat("0"), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_accuracy_threshold_meters_v2", "0")));
                }
            }
        });
        final int i4 = 2;
        this.f39954j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dagger.location.impl.a
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                f fVar2 = this.b;
                switch (i5) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar2.f39947c, "enable_location_heuristics", true);
                    case 1:
                        return Boolean.valueOf(j.O(((h) fVar2.f39948d).b("enable_location_heuristics_intercept_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                    case 2:
                        return new in.swiggy.android.tejas.utils.b(0, j.S(f.o.a(), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_flags", "0")), 1);
                    case 3:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.p));
                    case 4:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.q));
                    case 5:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.r));
                    default:
                        return Float.valueOf(j.R(Float.parseFloat("0"), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_accuracy_threshold_meters_v2", "0")));
                }
            }
        });
        final int i5 = 3;
        this.f39955k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dagger.location.impl.a
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                f fVar2 = this.b;
                switch (i6) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar2.f39947c, "enable_location_heuristics", true);
                    case 1:
                        return Boolean.valueOf(j.O(((h) fVar2.f39948d).b("enable_location_heuristics_intercept_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                    case 2:
                        return new in.swiggy.android.tejas.utils.b(0, j.S(f.o.a(), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_flags", "0")), 1);
                    case 3:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.p));
                    case 4:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.q));
                    case 5:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.r));
                    default:
                        return Float.valueOf(j.R(Float.parseFloat("0"), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_accuracy_threshold_meters_v2", "0")));
                }
            }
        });
        final int i6 = 4;
        this.f39956l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dagger.location.impl.a
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                f fVar2 = this.b;
                switch (i7) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar2.f39947c, "enable_location_heuristics", true);
                    case 1:
                        return Boolean.valueOf(j.O(((h) fVar2.f39948d).b("enable_location_heuristics_intercept_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                    case 2:
                        return new in.swiggy.android.tejas.utils.b(0, j.S(f.o.a(), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_flags", "0")), 1);
                    case 3:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.p));
                    case 4:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.q));
                    case 5:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.r));
                    default:
                        return Float.valueOf(j.R(Float.parseFloat("0"), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_accuracy_threshold_meters_v2", "0")));
                }
            }
        });
        final int i7 = 5;
        this.f39957m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dagger.location.impl.a
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                f fVar2 = this.b;
                switch (i8) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar2.f39947c, "enable_location_heuristics", true);
                    case 1:
                        return Boolean.valueOf(j.O(((h) fVar2.f39948d).b("enable_location_heuristics_intercept_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                    case 2:
                        return new in.swiggy.android.tejas.utils.b(0, j.S(f.o.a(), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_flags", "0")), 1);
                    case 3:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.p));
                    case 4:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.q));
                    case 5:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.r));
                    default:
                        return Float.valueOf(j.R(Float.parseFloat("0"), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_accuracy_threshold_meters_v2", "0")));
                }
            }
        });
        final int i8 = 6;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dagger.location.impl.a
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                f fVar2 = this.b;
                switch (i9) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar2.f39947c, "enable_location_heuristics", true);
                    case 1:
                        return Boolean.valueOf(j.O(((h) fVar2.f39948d).b("enable_location_heuristics_intercept_v2", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                    case 2:
                        return new in.swiggy.android.tejas.utils.b(0, j.S(f.o.a(), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_flags", "0")), 1);
                    case 3:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.p));
                    case 4:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.q));
                    case 5:
                        return Boolean.valueOf(com.google.android.play.core.appupdate.b.r0((in.swiggy.android.tejas.utils.b) fVar2.f39954j.getF87262a(), f.r));
                    default:
                        return Float.valueOf(j.R(Float.parseFloat("0"), ((h) fVar2.f39948d).b("consumer_android_location_heuristics_accuracy_threshold_meters_v2", "0")));
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:173:0x0309  */
    /* JADX WARN: Code duplicated, block: B:174:0x030c  */
    /* JADX WARN: Code duplicated, block: B:185:0x033b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0342  */
    /* JADX WARN: Code duplicated, block: B:189:0x034d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0354  */
    /* JADX WARN: Code duplicated, block: B:193:0x035f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0375  */
    /* JADX WARN: Code duplicated, block: B:199:0x037c  */
    /* JADX WARN: Code duplicated, block: B:203:0x0395 A[LOOP:0: B:201:0x038f->B:203:0x0395, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:206:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:211:0x0411 A[LOOP:2: B:207:0x03c4->B:211:0x0411, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:220:0x0443  */
    /* JADX WARN: Code duplicated, block: B:227:0x045d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0478  */
    /* JADX WARN: Code duplicated, block: B:255:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:257:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:258:0x04de  */
    /* JADX WARN: Code duplicated, block: B:260:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:261:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:263:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:264:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:268:0x050e  */
    /* JADX WARN: Code duplicated, block: B:310:0x040e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // in.swiggy.koordinates.compass.core.a
    public final Object a(in.swiggy.koordinates.compass.core.dataModels.b bVar, ContinuationImpl continuationImpl) {
        LocationHeuristicsLocationResolver$getCurrentGpsLocation$1 locationHeuristicsLocationResolver$getCurrentGpsLocation$1;
        String bssid;
        d dVar;
        d dVar2;
        boolean z;
        c cVarD;
        String strA;
        c cVarD2;
        String strB;
        c cVarD3;
        float fFloatValue;
        in.swiggy.android.repositories.address.a aVar;
        Iterable iterable;
        ArrayList arrayList;
        Iterator it;
        long j2;
        int size;
        int i2;
        String str;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str2;
        in.swiggy.koordinates.compass.core.dataModels.f fVarB;
        in.swiggy.koordinates.compass.core.dataModels.f fVarB2;
        in.swiggy.koordinates.compass.core.dataModels.f fVarB3;
        long j3;
        Object eVar;
        int i3;
        int size2;
        int i4;
        int i5;
        int i6;
        Location location;
        int i7;
        int i8;
        Location location2;
        List<CellInfo> allCellInfo;
        CellInfo cellInfo;
        d dVar3;
        WifiInfo connectionInfo;
        String strB2;
        String strA2;
        if (continuationImpl instanceof LocationHeuristicsLocationResolver$getCurrentGpsLocation$1) {
            locationHeuristicsLocationResolver$getCurrentGpsLocation$1 = (LocationHeuristicsLocationResolver$getCurrentGpsLocation$1) continuationImpl;
            int i9 = locationHeuristicsLocationResolver$getCurrentGpsLocation$1.f39927d;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                locationHeuristicsLocationResolver$getCurrentGpsLocation$1.f39927d = i9 - Integer.MIN_VALUE;
            } else {
                locationHeuristicsLocationResolver$getCurrentGpsLocation$1 = new LocationHeuristicsLocationResolver$getCurrentGpsLocation$1(this, continuationImpl);
            }
        } else {
            locationHeuristicsLocationResolver$getCurrentGpsLocation$1 = new LocationHeuristicsLocationResolver$getCurrentGpsLocation$1(this, continuationImpl);
        }
        LocationHeuristicsLocationResolver$getCurrentGpsLocation$1 locationHeuristicsLocationResolver$getCurrentGpsLocation$2 = locationHeuristicsLocationResolver$getCurrentGpsLocation$1;
        Object objC = locationHeuristicsLocationResolver$getCurrentGpsLocation$2.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = locationHeuristicsLocationResolver$getCurrentGpsLocation$2.f39927d;
        Lazy lazy = this.f39953i;
        if (i10 == 0) {
            l.b(objC);
            if (((Boolean) this.f39952h.getF87262a()).booleanValue()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                locationHeuristicsLocationResolver$getCurrentGpsLocation$2.f39925a = jCurrentTimeMillis;
                locationHeuristicsLocationResolver$getCurrentGpsLocation$2.f39927d = 2;
                Application application = this.f39950f;
                try {
                    try {
                        Object systemService = application.getSystemService("wifi");
                        WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
                        bssid = (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) ? null : connectionInfo.getBSSID();
                        loop1: while (true) {
                            if (i2 < size) {
                                str = bssid;
                                z2 = false;
                                break;
                            }
                            i3 = i2 + 1;
                            size2 = arrayList.size();
                            i4 = i3;
                            while (i4 < size2) {
                                i5 = size;
                                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) arrayList.get(i2);
                                i6 = i2;
                                in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) arrayList.get(i4);
                                eVar2.getClass();
                                eVar3.getClass();
                                i7 = i3;
                                location = new Location("");
                                i8 = size2;
                                str = bssid;
                                location.setLatitude(eVar2.f85061a);
                                location.setLongitude(eVar2.b);
                                location2 = new Location("");
                                location2.setLatitude(eVar3.f85061a);
                                location2.setLongitude(eVar3.b);
                                if (location.distanceTo(location2) < fFloatValue) {
                                    z2 = true;
                                    break loop1;
                                }
                                i4++;
                                i3 = i7;
                                size = i5;
                                i2 = i6;
                                bssid = str;
                                size2 = i8;
                            }
                            i2 = i3;
                        }
                    } catch (Exception unused) {
                    }
                    Object systemService2 = application.getSystemService(EditReceiverDetailsProcessor.KEY_RECEIVER_NUMBER);
                    TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
                    if (telephonyManager == null || (allCellInfo = telephonyManager.getAllCellInfo()) == null || (cellInfo = (CellInfo) CollectionsKt.firstOrNull(allCellInfo)) == null) {
                        dVar = new d(null, null);
                    } else {
                        if (cellInfo instanceof CellInfoLte) {
                            Integer numValueOf = ((CellInfoLte) cellInfo).getCellIdentity().getCi() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoLte) cellInfo).getCellIdentity().getCi());
                            Integer numValueOf2 = ((CellInfoLte) cellInfo).getCellIdentity().getTac() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoLte) cellInfo).getCellIdentity().getTac());
                            dVar3 = new d(numValueOf != null ? String.valueOf(numValueOf.intValue()) : null, numValueOf2 != null ? String.valueOf(numValueOf2.intValue()) : null);
                        } else if (cellInfo instanceof CellInfoGsm) {
                            Integer numValueOf3 = ((CellInfoGsm) cellInfo).getCellIdentity().getCid() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoGsm) cellInfo).getCellIdentity().getCid());
                            Integer numValueOf4 = ((CellInfoGsm) cellInfo).getCellIdentity().getLac() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoGsm) cellInfo).getCellIdentity().getLac());
                            dVar3 = new d(numValueOf3 != null ? String.valueOf(numValueOf3.intValue()) : null, numValueOf4 != null ? String.valueOf(numValueOf4.intValue()) : null);
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            Integer numValueOf5 = ((CellInfoWcdma) cellInfo).getCellIdentity().getCid() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoWcdma) cellInfo).getCellIdentity().getCid());
                            Integer numValueOf6 = ((CellInfoWcdma) cellInfo).getCellIdentity().getLac() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoWcdma) cellInfo).getCellIdentity().getLac());
                            dVar3 = new d(numValueOf5 != null ? String.valueOf(numValueOf5.intValue()) : null, numValueOf6 != null ? String.valueOf(numValueOf6.intValue()) : null);
                        } else if (cellInfo instanceof CellInfoCdma) {
                            Integer numValueOf7 = ((CellInfoCdma) cellInfo).getCellIdentity().getBasestationId() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoCdma) cellInfo).getCellIdentity().getBasestationId());
                            Integer numValueOf8 = ((CellInfoCdma) cellInfo).getCellIdentity().getNetworkId() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoCdma) cellInfo).getCellIdentity().getNetworkId());
                            dVar3 = new d(numValueOf7 != null ? String.valueOf(numValueOf7.intValue()) : null, numValueOf8 != null ? String.valueOf(numValueOf8.intValue()) : null);
                        } else {
                            int i11 = Build.VERSION.SDK_INT;
                            if (i11 >= 29 && (cellInfo instanceof CellInfoTdscdma)) {
                                Integer numValueOf9 = ((CellInfoTdscdma) cellInfo).getCellIdentity().getCid() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoTdscdma) cellInfo).getCellIdentity().getCid());
                                Integer numValueOf10 = ((CellInfoTdscdma) cellInfo).getCellIdentity().getLac() == Integer.MAX_VALUE ? null : Integer.valueOf(((CellInfoTdscdma) cellInfo).getCellIdentity().getLac());
                                dVar3 = new d(numValueOf9 != null ? String.valueOf(numValueOf9.intValue()) : null, numValueOf10 != null ? String.valueOf(numValueOf10.intValue()) : null);
                            } else if (i11 < 29 || !(cellInfo instanceof CellInfoNr)) {
                                dVar = new d(null, null);
                            } else {
                                CellIdentity cellIdentity = ((CellInfoNr) cellInfo).getCellIdentity();
                                CellIdentityNr cellIdentityNr = cellIdentity instanceof CellIdentityNr ? (CellIdentityNr) cellIdentity : null;
                                Integer numValueOf11 = ((cellIdentityNr == null || cellIdentityNr.getPci() != Integer.MAX_VALUE) && cellIdentityNr != null) ? Integer.valueOf(cellIdentityNr.getPci()) : null;
                                Integer numValueOf12 = ((cellIdentityNr == null || cellIdentityNr.getTac() != Integer.MAX_VALUE) && cellIdentityNr != null) ? Integer.valueOf(cellIdentityNr.getTac()) : null;
                                dVar3 = new d(numValueOf11 != null ? String.valueOf(numValueOf11.intValue()) : null, numValueOf12 != null ? String.valueOf(numValueOf12.intValue()) : null);
                            }
                        }
                        dVar2 = dVar3;
                        if (bVar.f84856c <= 1000) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (bssid != null || StringsKt.T(bssid) || bssid.equals("02:00:00:00:00:00") || bssid.equals("00:00:00:00:00:00")) {
                            cVarD = null;
                        } else {
                            cVarD = d("location_heuristics_" + bssid);
                        }
                        strA = dVar2.a();
                        if (strA != null) {
                            cVarD2 = d("location_heuristics_cell_id_".concat(strA));
                        } else {
                            cVarD2 = null;
                        }
                        strB = dVar2.b();
                        if (strB != null) {
                            cVarD3 = d("location_heuristics_cell_lac_".concat(strB));
                        } else {
                            cVarD3 = null;
                        }
                        fFloatValue = ((Number) this.n.getF87262a()).floatValue() * 2.0f;
                        aVar = this.f39951g;
                        if (aVar.f62734h == null) {
                            aVar.a();
                        }
                        iterable = aVar.f62734h;
                        if (iterable == null) {
                            iterable = EmptyList.f87280a;
                        }
                        Iterable iterable2 = iterable;
                        arrayList = new ArrayList(b0.q(iterable2, 10));
                        it = iterable2.iterator();
                        while (it.hasNext()) {
                            Address address = (Address) it.next();
                            arrayList.add(new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude()));
                            it = it;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                        }
                        j2 = jCurrentTimeMillis;
                        size = arrayList.size();
                        i2 = 0;
                        loop1: while (true) {
                            if (i2 < size) {
                                str = bssid;
                                z2 = false;
                                break;
                            }
                            i3 = i2 + 1;
                            size2 = arrayList.size();
                            i4 = i3;
                            while (i4 < size2) {
                                i5 = size;
                                in.swiggy.koordinates.core.e eVar4 = (in.swiggy.koordinates.core.e) arrayList.get(i2);
                                i6 = i2;
                                in.swiggy.koordinates.core.e eVar5 = (in.swiggy.koordinates.core.e) arrayList.get(i4);
                                eVar4.getClass();
                                eVar5.getClass();
                                i7 = i3;
                                location = new Location("");
                                i8 = size2;
                                str = bssid;
                                location.setLatitude(eVar4.f85061a);
                                location.setLongitude(eVar4.b);
                                location2 = new Location("");
                                location2.setLatitude(eVar5.f85061a);
                                location2.setLongitude(eVar5.b);
                                if (location.distanceTo(location2) < fFloatValue) {
                                    z2 = true;
                                    break loop1;
                                }
                                i4++;
                                i3 = i7;
                                size = i5;
                                i2 = i6;
                                bssid = str;
                                size2 = i8;
                            }
                            i2 = i3;
                        }
                        if (((Boolean) this.f39955k.getF87262a()).booleanValue() || z || !e(cVarD)) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (((Boolean) this.f39956l.getF87262a()).booleanValue() || z || !e(cVarD2)) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (((Boolean) this.f39957m.getF87262a()).booleanValue() || z || !e(cVarD3)) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        boolean z6 = (!z3 || z4 || z5) && !z2;
                        if (((Boolean) lazy.getF87262a()).booleanValue() || !z6) {
                            str2 = str;
                        } else {
                            if (!z3 || cVarD == null) {
                                str2 = str;
                                if (!z4 || cVarD2 == 0) {
                                    if (z5 && cVarD3 != 0) {
                                        eVar = new e(cVarD3.b(), b.f39930d, z, null, dVar2, z2, 8112);
                                    }
                                    if (objC != obj) {
                                        j3 = j2;
                                    }
                                } else {
                                    eVar = new e(cVarD2.b(), b.f39929c, z, null, dVar2, z2, 8112);
                                }
                            } else {
                                eVar = new e(cVarD.b(), b.b, z, str, null, z2, 8144);
                            }
                            objC = eVar;
                            if (objC != obj) {
                                j3 = j2;
                            }
                        }
                        if (cVarD != null) {
                            fVarB = cVarD.b();
                        } else {
                            fVarB = null;
                        }
                        if (cVarD2 != 0) {
                            fVarB2 = cVarD2.b();
                        } else {
                            fVarB2 = null;
                        }
                        if (cVarD3 != 0) {
                            fVarB3 = cVarD3.b();
                        } else {
                            fVarB3 = null;
                        }
                        objC = c(str2, z, bVar, dVar2, fVarB, fVarB2, fVarB3, z3, z4, z5, z2, locationHeuristicsLocationResolver$getCurrentGpsLocation$2);
                        if (objC != obj) {
                            j3 = j2;
                        }
                    }
                } catch (Exception unused2) {
                    dVar = new d(null, null);
                }
                dVar2 = dVar;
                if (bVar.f84856c <= 1000) {
                    z = true;
                } else {
                    z = false;
                }
                if (bssid != null) {
                    cVarD = null;
                } else {
                    cVarD = null;
                }
                strA = dVar2.a();
                if (strA != null) {
                    cVarD2 = d("location_heuristics_cell_id_".concat(strA));
                } else {
                    cVarD2 = null;
                }
                strB = dVar2.b();
                if (strB != null) {
                    cVarD3 = d("location_heuristics_cell_lac_".concat(strB));
                } else {
                    cVarD3 = null;
                }
                fFloatValue = ((Number) this.n.getF87262a()).floatValue() * 2.0f;
                aVar = this.f39951g;
                if (aVar.f62734h == null) {
                    aVar.a();
                }
                iterable = aVar.f62734h;
                if (iterable == null) {
                    iterable = EmptyList.f87280a;
                }
                Iterable iterable3 = iterable;
                arrayList = new ArrayList(b0.q(iterable3, 10));
                it = iterable3.iterator();
                while (it.hasNext()) {
                    Address address2 = (Address) it.next();
                    arrayList.add(new in.swiggy.koordinates.core.e(address2.getLatitude(), address2.getLongitude()));
                    it = it;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                }
                j2 = jCurrentTimeMillis;
                size = arrayList.size();
                i2 = 0;
                if (((Boolean) this.f39955k.getF87262a()).booleanValue()) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (((Boolean) this.f39956l.getF87262a()).booleanValue()) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (((Boolean) this.f39957m.getF87262a()).booleanValue()) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (z3) {
                }
                if (((Boolean) lazy.getF87262a()).booleanValue()) {
                    str2 = str;
                    if (cVarD != null) {
                        fVarB = cVarD.b();
                    } else {
                        fVarB = null;
                    }
                    if (cVarD2 != 0) {
                        fVarB2 = cVarD2.b();
                    } else {
                        fVarB2 = null;
                    }
                    if (cVarD3 != 0) {
                        fVarB3 = cVarD3.b();
                    } else {
                        fVarB3 = null;
                    }
                    objC = c(str2, z, bVar, dVar2, fVarB, fVarB2, fVarB3, z3, z4, z5, z2, locationHeuristicsLocationResolver$getCurrentGpsLocation$2);
                } else {
                    str2 = str;
                    if (cVarD != null) {
                        fVarB = cVarD.b();
                    } else {
                        fVarB = null;
                    }
                    if (cVarD2 != 0) {
                        fVarB2 = cVarD2.b();
                    } else {
                        fVarB2 = null;
                    }
                    if (cVarD3 != 0) {
                        fVarB3 = cVarD3.b();
                    } else {
                        fVarB3 = null;
                    }
                    objC = c(str2, z, bVar, dVar2, fVarB, fVarB2, fVarB3, z3, z4, z5, z2, locationHeuristicsLocationResolver$getCurrentGpsLocation$2);
                }
                if (objC != obj) {
                    j3 = j2;
                }
            } else {
                locationHeuristicsLocationResolver$getCurrentGpsLocation$2.f39927d = 1;
                Object objA = this.f39946a.a(bVar, locationHeuristicsLocationResolver$getCurrentGpsLocation$2);
                if (objA != obj) {
                    return objA;
                }
            }
            return obj;
        }
        if (i10 == 1) {
            l.b(objC);
            return objC;
        }
        if (i10 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = locationHeuristicsLocationResolver$getCurrentGpsLocation$2.f39925a;
        l.b(objC);
        e eVar6 = (e) objC;
        Pair pair = new Pair("load_time_ms", Long.valueOf(System.currentTimeMillis() - j3));
        Pair pair2 = new Pair("cache_hit", Boolean.valueOf(eVar6.c()));
        Pair pair3 = new Pair("cache_strategy", eVar6.d().a());
        Boolean bool = (Boolean) lazy.getF87262a();
        bool.getClass();
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, pair3, new Pair("should_intercept", bool), new Pair("force_refresh", Boolean.valueOf(eVar6.i())), new Pair("ambiguous_saved_addresses", Boolean.valueOf(eVar6.a())));
        Long lK = eVar6.k();
        if (lK != null) {
            linkedHashMapI.put("parent_load_time_ms", Long.valueOf(lK.longValue()));
        }
        String strB3 = eVar6.b();
        if (strB3 != null) {
            linkedHashMapI.put("bssid", strB3);
        }
        Float fH = eVar6.h();
        if (fH != null) {
            linkedHashMapI.put("delta_meters_wifi", Float.valueOf(fH.floatValue()));
        }
        Float f2 = eVar6.f();
        if (f2 != null) {
            linkedHashMapI.put("delta_meters_cell_id", Float.valueOf(f2.floatValue()));
        }
        Float fG = eVar6.g();
        if (fG != null) {
            linkedHashMapI.put("delta_meters_cell_lac", Float.valueOf(fG.floatValue()));
        }
        Boolean boolN = eVar6.n();
        if (boolN != null) {
            linkedHashMapI.put("would_have_cache_hit_wifi", boolN);
        }
        Boolean boolL = eVar6.l();
        if (boolL != null) {
            linkedHashMapI.put("would_have_cache_hit_cell_id", boolL);
        }
        Boolean boolM = eVar6.m();
        if (boolM != null) {
            linkedHashMapI.put("would_have_cache_hit_cell_lac", boolM);
        }
        d dVarE = eVar6.e();
        if (dVarE != null && (strA2 = dVarE.a()) != null) {
            linkedHashMapI.put("cell_id", strA2);
        }
        d dVarE2 = eVar6.e();
        if (dVarE2 != null && (strB2 = dVarE2.b()) != null) {
            linkedHashMapI.put("cell_lac", strB2);
        }
        this.f39949e.a("location_heuristics", linkedHashMapI);
        LogInstrumentation.d("LocationHeuristicsLocationResolver", "trackEvent: " + linkedHashMapI);
        return eVar6.j();
    }

    public final void b(String str, in.swiggy.koordinates.compass.core.dataModels.a aVar, Float f2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lat", aVar.f84847a.f85061a);
            jSONObject.put("lng", aVar.f84847a.b);
            jSONObject.put("accuracy", aVar.b);
            if (f2 != null) {
                jSONObject.put("cached_delta_meters", Float.valueOf(f2.floatValue()));
            }
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            SharedPreferences.Editor editorEdit = this.b.edit();
            editorEdit.putString(str, string);
            editorEdit.apply();
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object c(String str, boolean z, in.swiggy.koordinates.compass.core.dataModels.b bVar, d dVar, in.swiggy.koordinates.compass.core.dataModels.f fVar, in.swiggy.koordinates.compass.core.dataModels.f fVar2, in.swiggy.koordinates.compass.core.dataModels.f fVar3, boolean z2, boolean z3, boolean z4, boolean z5, ContinuationImpl continuationImpl) {
        LocationHeuristicsLocationResolver$getAndCacheResult$1 locationHeuristicsLocationResolver$getAndCacheResult$1;
        in.swiggy.koordinates.compass.core.dataModels.f fVar4;
        in.swiggy.koordinates.compass.core.dataModels.f fVar5;
        in.swiggy.koordinates.compass.core.dataModels.f fVar6;
        Object obj;
        d dVar2;
        boolean z6;
        long j2;
        boolean z7;
        boolean z8;
        boolean z9;
        String str2;
        boolean z10;
        Float f2;
        Float f3;
        Float f4;
        Float f5;
        Float f6;
        Float f7;
        if (continuationImpl instanceof LocationHeuristicsLocationResolver$getAndCacheResult$1) {
            locationHeuristicsLocationResolver$getAndCacheResult$1 = (LocationHeuristicsLocationResolver$getAndCacheResult$1) continuationImpl;
            int i2 = locationHeuristicsLocationResolver$getAndCacheResult$1.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                locationHeuristicsLocationResolver$getAndCacheResult$1.n = i2 - Integer.MIN_VALUE;
            } else {
                locationHeuristicsLocationResolver$getAndCacheResult$1 = new LocationHeuristicsLocationResolver$getAndCacheResult$1(this, continuationImpl);
            }
        } else {
            locationHeuristicsLocationResolver$getAndCacheResult$1 = new LocationHeuristicsLocationResolver$getAndCacheResult$1(this, continuationImpl);
        }
        Object obj2 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39923l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = locationHeuristicsLocationResolver$getAndCacheResult$1.n;
        if (i3 == 0) {
            l.b(obj2);
            long jCurrentTimeMillis = System.currentTimeMillis();
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39913a = str;
            locationHeuristicsLocationResolver$getAndCacheResult$1.b = dVar;
            fVar4 = fVar;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39914c = fVar4;
            fVar5 = fVar2;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39915d = fVar5;
            fVar6 = fVar3;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39916e = fVar6;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39917f = z;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39918g = z2;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39919h = z3;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39920i = z4;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39921j = z5;
            locationHeuristicsLocationResolver$getAndCacheResult$1.f39922k = jCurrentTimeMillis;
            locationHeuristicsLocationResolver$getAndCacheResult$1.n = 1;
            Object objA = this.f39946a.a(bVar, locationHeuristicsLocationResolver$getAndCacheResult$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objA;
            dVar2 = dVar;
            z6 = z5;
            j2 = jCurrentTimeMillis;
            z7 = z2;
            z8 = z3;
            z9 = z4;
            str2 = str;
            z10 = z;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39922k;
            boolean z11 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39921j;
            z9 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39920i;
            z8 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39919h;
            boolean z12 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39918g;
            boolean z13 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39917f;
            fVar6 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39916e;
            in.swiggy.koordinates.compass.core.dataModels.f fVar7 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39915d;
            in.swiggy.koordinates.compass.core.dataModels.f fVar8 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39914c;
            d dVar3 = locationHeuristicsLocationResolver$getAndCacheResult$1.b;
            String str3 = locationHeuristicsLocationResolver$getAndCacheResult$1.f39913a;
            l.b(obj2);
            str2 = str3;
            z6 = z11;
            dVar2 = dVar3;
            obj = obj2;
            z7 = z12;
            fVar4 = fVar8;
            z10 = z13;
            fVar5 = fVar7;
        }
        i iVar = (i) obj;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j2;
        if (iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f) {
            if (fVar4 != null) {
                in.swiggy.koordinates.core.e eVar = fVar4.a().f84847a;
                in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).a().f84847a;
                Location location = new Location("");
                location.setLatitude(eVar.f85061a);
                location.setLongitude(eVar.b);
                Location location2 = new Location("");
                location2.setLatitude(eVar2.f85061a);
                location2.setLongitude(eVar2.b);
                f5 = new Float(location.distanceTo(location2));
            } else {
                f5 = null;
            }
            if (fVar5 != null) {
                in.swiggy.koordinates.core.e eVar3 = fVar5.a().f84847a;
                in.swiggy.koordinates.core.e eVar4 = ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).a().f84847a;
                Location location3 = new Location("");
                location3.setLatitude(eVar3.f85061a);
                location3.setLongitude(eVar3.b);
                Location location4 = new Location("");
                location4.setLatitude(eVar4.f85061a);
                location4.setLongitude(eVar4.b);
                f6 = new Float(location3.distanceTo(location4));
            } else {
                f6 = null;
            }
            if (fVar6 != null) {
                in.swiggy.koordinates.core.e eVar5 = fVar6.a().f84847a;
                in.swiggy.koordinates.core.e eVar6 = ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).a().f84847a;
                Location location5 = new Location("");
                location5.setLatitude(eVar5.f85061a);
                location5.setLongitude(eVar5.b);
                Location location6 = new Location("");
                location6.setLatitude(eVar6.f85061a);
                location6.setLongitude(eVar6.b);
                f7 = new Float(location5.distanceTo(location6));
            } else {
                f7 = null;
            }
            if (str2 != null && !StringsKt.T(str2) && !str2.equals("02:00:00:00:00:00") && !str2.equals("00:00:00:00:00:00")) {
                b(w.k("location_heuristics_", str2), ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).a(), f5);
            }
            String strA = dVar2.a();
            if (strA != null) {
                b("location_heuristics_cell_id_".concat(strA), ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).a(), f6);
            }
            String strB = dVar2.b();
            if (strB != null) {
                b("location_heuristics_cell_lac_".concat(strB), ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).a(), f7);
            }
            f2 = f5;
            f4 = f7;
            f3 = f6;
        } else {
            z7 = z7;
            iVar = iVar;
            z9 = z9;
            z8 = z8;
            f2 = null;
            f3 = null;
            f4 = null;
        }
        return new e(iVar, false, b.f39931e, z10, new Long(jCurrentTimeMillis2), str2, dVar2, f2, f3, f4, Boolean.valueOf(z7), Boolean.valueOf(z8), Boolean.valueOf(z9), z6);
    }

    public final c d(String str) {
        try {
            String string = this.b.getString(str, null);
            if (string != null) {
                JSONObject jSONObject = new JSONObject(string);
                return new c(new in.swiggy.koordinates.compass.core.dataModels.f(new in.swiggy.koordinates.compass.core.dataModels.a(new in.swiggy.koordinates.core.e(jSONObject.getDouble("lat"), jSONObject.getDouble("lng")), jSONObject.getDouble("accuracy"), System.currentTimeMillis(), 0L, 0, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false)), jSONObject.has("cached_delta_meters") ? Float.valueOf((float) jSONObject.getDouble("cached_delta_meters")) : null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final boolean e(c cVar) {
        Float fA;
        return (cVar == null || (fA = cVar.a()) == null || fA.floatValue() >= ((Number) this.n.getF87262a()).floatValue()) ? false : true;
    }
}
