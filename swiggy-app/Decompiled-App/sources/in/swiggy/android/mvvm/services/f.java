package in.swiggy.android.mvvm.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.a0;
import androidx.work.e0;
import androidx.work.impl.model.p;
import androidx.work.impl.model.z;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import androidx.work.y;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.bureau.devicefingerprint.models.EncryptedDeviceData;
import com.bureau.devicefingerprint.models.ErrorResponse;
import com.bureau.devicefingerprint.models.SubmitResponse;
import com.bureau.devicefingerprint.models.devicedataholder.Insights;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.google.android.play.core.splitinstall.o;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import defpackage.LPT3;
import defpackage.b2;
import defpackage.o1;
import defpackage.u;
import defpackage.verify$finally$LPT9;
import defpackage.z0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceClass;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.services.precache.AssetPreCacheWorker;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.widget.discovery.facets.compose.q;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.commonsui.ui.fragment.f, in.swiggy.android.dls.compose.filterchip.dropdown.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f57922a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f57923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f57924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f57925e;

    public f(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar) {
        jVar.getClass();
        iVar.getClass();
        this.f57922a = jVar;
        this.b = iVar;
        final int i2 = 0;
        this.f57923c = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.rating.compose.screen.d
            public final /* synthetic */ in.swiggy.android.mvvm.services.f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                in.swiggy.android.mvvm.services.f fVar = this.b;
                switch (i3) {
                    case 0:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) fVar.b, BucketKey$BucketKeyValue.PASSIVE, null, 2));
                    case 1:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, BusinessLine.Instamart, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) fVar.b, BucketKey$BucketKeyValue.PASSIVE, null, 2));
                    default:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, BusinessLine.Instamart, null, null, false, false, 990), ((in.swiggy.android.commonsui.utils.dls.i) fVar.b).a(BucketKey$BucketKeyValue.MODERATE_HIGH, Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)));
                }
            }
        });
        final int i3 = 1;
        this.f57924d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.rating.compose.screen.d
            public final /* synthetic */ in.swiggy.android.mvvm.services.f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                in.swiggy.android.mvvm.services.f fVar = this.b;
                switch (i4) {
                    case 0:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) fVar.b, BucketKey$BucketKeyValue.PASSIVE, null, 2));
                    case 1:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, BusinessLine.Instamart, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) fVar.b, BucketKey$BucketKeyValue.PASSIVE, null, 2));
                    default:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, BusinessLine.Instamart, null, null, false, false, 990), ((in.swiggy.android.commonsui.utils.dls.i) fVar.b).a(BucketKey$BucketKeyValue.MODERATE_HIGH, Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)));
                }
            }
        });
        final int i4 = 2;
        this.f57925e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.rating.compose.screen.d
            public final /* synthetic */ in.swiggy.android.mvvm.services.f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                in.swiggy.android.mvvm.services.f fVar = this.b;
                switch (i5) {
                    case 0:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) fVar.b, BucketKey$BucketKeyValue.PASSIVE, null, 2));
                    case 1:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, BusinessLine.Instamart, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.b((in.swiggy.android.commonsui.utils.dls.i) fVar.b, BucketKey$BucketKeyValue.PASSIVE, null, 2));
                    default:
                        return new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.a((in.swiggy.android.commonsui.utils.dls.j) fVar.f57922a, BusinessLine.Instamart, null, null, false, false, 990), ((in.swiggy.android.commonsui.utils.dls.i) fVar.b).a(BucketKey$BucketKeyValue.MODERATE_HIGH, Integer.valueOf(in.swiggy.android.commonsui.ui.h.image_placeholder)));
                }
            }
        });
    }

    public void a(String str, String str2) throws Throwable {
        SubmitResponse submitResponse;
        Object objFromJson;
        DataCallback dataCallback = (DataCallback) this.b;
        b2 b2Var = (b2) this.f57923c;
        u uVar = (u) this.f57922a;
        if (uVar != null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            n.z(kotlinx.coroutines.scheduling.d.f88225a, new verify$finally$LPT9(b2Var, uVar, null));
        }
        Object obj = this.f57924d;
        if (str == null || str2 == null) {
            if (str != null) {
                defpackage.d dVar = b2Var.v;
                if (dVar == null) {
                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-77040678983043L));
                    throw null;
                }
                Gson gson = dVar.f27345a;
                z0 z0Var = b2Var.u;
                if (z0Var == null) {
                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76877470225795L));
                    throw null;
                }
                defpackage.k kVar = z0Var.f91181a;
                String str3 = kVar.f87254g;
                if (str3 == null) {
                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-50124118939011L));
                    throw null;
                }
                if (z0Var == null) {
                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76877470225795L));
                    throw null;
                }
                String str4 = kVar.f87253f;
                if (str4 == null) {
                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-50051104494979L));
                    throw null;
                }
                try {
                    LinkedHashMap linkedHashMapM = o.m(str, str3, str4);
                    if (linkedHashMapM != null) {
                        String json = gson == null ? gson.toJson(linkedHashMapM) : GsonInstrumentation.toJson(gson, linkedHashMapM);
                        objFromJson = gson == null ? gson.fromJson(json, Insights.class) : GsonInstrumentation.fromJson(gson, json, Insights.class);
                    } else {
                        objFromJson = null;
                    }
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                }
                Insights insights = (Insights) objFromJson;
                if (dataCallback != null) {
                    submitResponse = new SubmitResponse(Deobfuscator$devicefingerprint$Release.getString(-61832199787907L), (String) obj, insights, null, null, 24, null);
                    dataCallback.onResult(submitResponse);
                }
            } else if (dataCallback != null) {
                submitResponse = new SubmitResponse(Deobfuscator$devicefingerprint$Release.getString(-61866559526275L), (String) obj, null, null, null, 28, null);
                dataCallback.onResult(submitResponse);
            }
        } else if (dataCallback != null) {
            submitResponse = new SubmitResponse(Deobfuscator$devicefingerprint$Release.getString(-61797840049539L), (String) obj, null, str, str2);
            dataCallback.onResult(submitResponse);
        }
        b2Var.w = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new LPT3(2, null), 1, null);
        if (b2Var.h()) {
            o1 o1VarG = b2Var.g();
            String string = Deobfuscator$devicefingerprint$Release.getString(-61900919264643L);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-61982523643267L), Long.valueOf(b2Var.r));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-62072717956483L), Long.valueOf(b2Var.s));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-62205861942659L), Long.valueOf(b2Var.p));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-62317531092355L), Long.valueOf(b2Var.o));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-62433495209347L), Long.valueOf(b2Var.q));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-62553754293635L), Long.valueOf(b2Var.t));
            o1VarG.a(string, jsonObject);
        }
    }

    @Override // in.swiggy.android.dls.compose.filterchip.dropdown.i
    public void b() {
        ((Function0) this.f57925e).invoke();
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void c() {
        g gVar = (g) this.f57922a;
        ICartService iCartServiceL = gVar.L();
        gVar.r = false;
        in.swiggy.android.constants.f.f39056d.clear();
        iCartServiceL.wipe();
        iCartServiceL.subscribeToFlushCart().onNext(Boolean.TRUE);
        iCartServiceL.switchCart(CartType.REGULAR);
        MenuItem menuItem = (MenuItem) this.b;
        Restaurant restaurant = (Restaurant) this.f57923c;
        gVar.j(menuItem, restaurant, MenuItem.NON_VEG);
        gVar.U((String) this.f57924d, restaurant, "click-replace-popup");
    }

    @Override // in.swiggy.android.dls.compose.filterchip.dropdown.i
    public void d(in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        ((Function1) this.f57923c).invoke(q.t(cVar, (List) this.f57924d));
    }

    @Override // in.swiggy.android.commonsui.ui.fragment.f
    public void e() {
        g gVar = (g) this.f57922a;
        gVar.U((String) this.f57924d, (Restaurant) this.f57923c, "click-show-more-popup");
        gVar.r = false;
        ((in.swiggy.android.customisationsheets.sheets.ui.f) this.f57925e).run();
    }

    @Override // in.swiggy.android.dls.compose.filterchip.dropdown.i
    public in.swiggy.android.widget.instamart.item.kit.marker.c f(in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) this.f57922a).t != null) {
            return null;
        }
        return cVar;
    }

    @Override // in.swiggy.android.dls.compose.filterchip.dropdown.i
    public in.swiggy.android.dls.compose.filterchip.dropdown.c g(in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) this.f57922a;
        if (bVar.t != null) {
            cVar = (in.swiggy.android.widget.instamart.item.kit.marker.c) this.b;
        }
        return q.q(bVar, cVar);
    }

    public void h(String str, String str2, Exception exc) {
        Throwable cause;
        b2 b2Var = (b2) this.f57923c;
        Deobfuscator$devicefingerprint$Release.getString(-62661128476035L);
        str2.getClass();
        DataCallback dataCallback = (DataCallback) this.b;
        if (dataCallback != null) {
            dataCallback.onError(new ErrorResponse(str == null ? Deobfuscator$devicefingerprint$Release.getString(-62704078148995L) : str, str2, (String) this.f57924d));
        }
        b2Var.w = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new LPT3(2, null), 1, null);
        Gson gson = new Gson();
        if (b2Var.h()) {
            o1 o1VarG = b2Var.g();
            String string = Deobfuscator$devicefingerprint$Release.getString(-62729847952771L);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-62811452331395L), Long.valueOf(b2Var.r));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-62901646644611L), Long.valueOf(b2Var.s));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63034790630787L), Long.valueOf(b2Var.p));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63146459780483L), Long.valueOf(b2Var.o));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63262423897475L), Long.valueOf(b2Var.q));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63382682981763L), Long.valueOf(b2Var.t));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63490057164163L), str2);
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63533006837123L), str);
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63614611215747L), exc != null ? exc.getMessage() : null);
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63670445790595L), (exc == null || (cause = exc.getCause()) == null) ? null : kotlin.e.b(cause));
            jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-63717690430851L), exc != null ? exc.getLocalizedMessage() : null);
            o1VarG.a(string, jsonObject);
            o1 o1VarG2 = b2Var.g();
            String string2 = Deobfuscator$devicefingerprint$Release.getString(-63812179711363L);
            JsonObject asJsonObject = ((JsonParser) b2Var.n.getF87262a()).parse(GsonInstrumentation.toJson(gson, (EncryptedDeviceData) this.f57925e)).getAsJsonObject();
            Deobfuscator$devicefingerprint$Release.getString(-63906668991875L);
            asJsonObject.getClass();
            o1VarG2.a(string2, asJsonObject);
        }
    }

    public in.swiggy.android.tejas.feature.dataplatform.model.a i(Map map) {
        String strC;
        String str;
        map.getClass();
        long jA = in.swiggy.android.analytics.gtm.c.a((SharedPreferences) this.f57922a);
        String strG = androidx.compose.ui.unit.a.g();
        long jCurrentTimeMillis = System.currentTimeMillis();
        in.swiggy.android.tejas.feature.dataplatform.model.c cVar = new in.swiggy.android.tejas.feature.dataplatform.model.c(jA, strG, "swiggy_consumer", jCurrentTimeMillis, "1.0.1", "PerfProfilingLogs");
        in.swiggy.android.commons.utils.a aVar = (in.swiggy.android.commons.utils.a) this.f57925e;
        in.swiggy.android.repositories.interfaces.a aVar2 = (in.swiggy.android.repositories.interfaces.a) this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PerformanceClass.Companion.getClass();
        Iterator it = in.swiggy.android.perfkit.perfprofiling.constants.a.b().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            PerformanceClass.Companion.getClass();
            String strA = in.swiggy.android.perfkit.perfprofiling.constants.a.a(iIntValue);
            in.swiggy.android.perfkit.perfprofiling.a aVar3 = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
            linkedHashMap.put(strA, in.swiggy.android.perfkit.perfprofiling.a.b(iIntValue).name());
        }
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar2;
        String strT = fVar.t();
        if (strT.length() == 0) {
            strT = "0";
        }
        String str2 = strT;
        if (map.isEmpty()) {
            strC = null;
        } else {
            try {
                strC = kotlin.jvm.internal.m.t().c(map);
            } catch (Exception unused) {
                strC = null;
            }
        }
        String str3 = (String) linkedHashMap.get("BATTERY");
        String str4 = (String) linkedHashMap.get("FRAME");
        String str5 = (String) linkedHashMap.get("LAUNCH");
        String str6 = (String) linkedHashMap.get("MEMORY");
        String str7 = (String) linkedHashMap.get("NETWORK");
        String str8 = (String) linkedHashMap.get("STORAGE");
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        String strValueOf = String.valueOf(dVar.b());
        int i2 = in.swiggy.android.services.perfprofiling.c.f64405a[dVar.a().ordinal()];
        if (i2 == 1) {
            str = "Swiggy-Consumer-Android";
        } else if (i2 == 2) {
            str = "Instamart-Consumer-Android";
        } else if (i2 == 3) {
            str = "Swiggy Toing Android";
        } else {
            if (i2 != 4) {
                p.j();
                return null;
            }
            str = "Dineout-Consumer-Android";
        }
        ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) this.f57923c)).u();
        String strS = z.s();
        String strJ = fVar.J();
        String str9 = Build.VERSION.RELEASE;
        String string = str9 != null ? StringsKt.u0(str9).toString() : null;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        String strG2 = fVar.G();
        String str10 = str;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str11 = simpleDateFormat.format(new Date(jCurrentTimeMillis));
        str11.getClass();
        return new in.swiggy.android.tejas.feature.dataplatform.model.a(cVar, new in.swiggy.android.services.perfprofiling.d(str3, str4, str5, str6, str7, str8, strValueOf, str10, strS, strJ, string, lValueOf, str2, strG2, str11, strG, (String) this.f57924d, strC));
    }

    public String j() {
        SharedPreferences sharedPreferences = ((in.swiggy.android.differentialapps.c) ((in.swiggy.android.differentialapps.b) this.f57923c)).f41487c;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("asset_precache_worker_payload_super_app", APIConstants.AUTHENTICATION_INFO_VALUE);
            return string == null ? APIConstants.AUTHENTICATION_INFO_VALUE : string;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public void k(HashMap map, String str, String str2, String str3, String str4, in.swiggy.android.logging.error.a aVar) throws JSONException {
        String str5;
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) this.f57925e;
        if (map == null) {
            in.swiggy.android.logging.error.b.b(aVar2, str, str2, str3, str4, aVar, null);
            return;
        }
        aVar2.getClass();
        if (aVar == null || (str5 = aVar.f55572a) == null) {
            str5 = "-";
        }
        if (str3 == null) {
            str3 = "-";
        }
        JSONObject jSONObjectPutOpt = new JSONObject().putOpt("error-title", str).putOpt("error-description", str2).putOpt("error-type", str4).putOpt("referrer", aVar != null ? aVar.b : null);
        for (Map.Entry entry : map.entrySet()) {
            jSONObjectPutOpt.putOpt((String) entry.getKey(), entry.getValue());
        }
        jSONObjectPutOpt.getClass();
        aVar2.d(aVar2.f(9999, str5, "click-error-cta", str3, v.q(jSONObjectPutOpt)));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:24:0x008c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    public void l() {
        Object f87262a;
        Lazy lazy = (Lazy) this.f57925e;
        SharedPreferences sharedPreferences = (SharedPreferences) this.b;
        String string = sharedPreferences.getString("ASSET_PRECACHE_WORKER_PAYLOAD_PREVIOUS", "");
        String str = string != null ? string : "";
        String strJ = j();
        if (!strJ.equals(str)) {
            com.facebook.appevents.internal.e.P(sharedPreferences, "ASSET_PRECACHE_WORKER_PAYLOAD_PREVIOUS", strJ);
        }
        String str2 = "RemoteConfigAssetPreCacheWorker";
        if (!strJ.equals(str) || com.facebook.appevents.j.O(sharedPreferences.getString("asset_precache_should_stop_worker", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
            f87262a = lazy.getF87262a();
            f87262a.getClass();
            w.e("AssetPreCacheWorker", "Work Stopped - RemoteConfigAssetPreCacheWorker");
            if (f87262a instanceof androidx.work.multiprocess.p) {
                ((androidx.work.multiprocess.p) f87262a).a("RemoteConfigAssetPreCacheWorker");
            } else if (f87262a instanceof e0) {
                androidx.work.impl.utils.d.d((androidx.work.impl.q) ((e0) f87262a), "RemoteConfigAssetPreCacheWorker");
            }
        } else {
            String strJ2 = j();
            if (strJ2.equals(APIConstants.AUTHENTICATION_INFO_VALUE) || StringsKt.T(strJ2)) {
                f87262a = lazy.getF87262a();
                f87262a.getClass();
                w.e("AssetPreCacheWorker", "Work Stopped - RemoteConfigAssetPreCacheWorker");
                if (f87262a instanceof androidx.work.multiprocess.p) {
                    ((androidx.work.multiprocess.p) f87262a).a("RemoteConfigAssetPreCacheWorker");
                } else if (f87262a instanceof e0) {
                    androidx.work.impl.utils.d.d((androidx.work.impl.q) ((e0) f87262a), "RemoteConfigAssetPreCacheWorker");
                }
            } else {
                long jU = com.facebook.appevents.j.U(Long.parseLong("-1"), sharedPreferences.getString("ASSET_PRECACHE_WORKER_INTERVAL_SECONDS_PREVIOUS", "-1"));
                long jU2 = com.facebook.appevents.j.U(Long.parseLong("86400"), sharedPreferences.getString("asset_precache_worker_interval_seconds", "86400"));
                if (jU2 != jU) {
                    com.facebook.appevents.internal.e.P(sharedPreferences, "ASSET_PRECACHE_WORKER_INTERVAL_SECONDS_PREVIOUS", String.valueOf(jU2));
                }
                if (jU2 != jU) {
                    f87262a = lazy.getF87262a();
                    f87262a.getClass();
                    w.e("AssetPreCacheWorker", "Work Stopped - RemoteConfigAssetPreCacheWorker");
                    if (f87262a instanceof androidx.work.multiprocess.p) {
                        ((androidx.work.multiprocess.p) f87262a).a("RemoteConfigAssetPreCacheWorker");
                    } else if (f87262a instanceof e0) {
                        androidx.work.impl.utils.d.d((androidx.work.impl.q) ((e0) f87262a), "RemoteConfigAssetPreCacheWorker");
                    }
                }
            }
        }
        boolean z = true;
        if (com.facebook.appevents.j.O(sharedPreferences.getString("asset_precache_should_run_worker", "true"), true)) {
            String strJ3 = j();
            if (!strJ3.equals(APIConstants.AUTHENTICATION_INFO_VALUE) && !StringsKt.T(strJ3)) {
                z = false;
            }
            if (com.facebook.appevents.j.C(Boolean.valueOf(z))) {
                Object f87262a2 = lazy.getF87262a();
                String strJ4 = j();
                long jU3 = com.facebook.appevents.j.U(Long.parseLong("20"), sharedPreferences.getString("asset_precache_worker_start_delay_seconds", "20"));
                long jU4 = com.facebook.appevents.j.U(Long.parseLong("86400"), sharedPreferences.getString("asset_precache_worker_interval_seconds", "86400"));
                f87262a2.getClass();
                w.e("AssetPreCacheWorker", "Work Requested - " + strJ4 + " - RemoteConfigAssetPreCacheWorker");
                NetworkType networkType = NetworkType.NOT_REQUIRED;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                NetworkType networkType2 = NetworkType.CONNECTED;
                androidx.work.e eVar = new androidx.work.e(com.airbnb.lottie.compose.a.e(networkType2, null), networkType2, false, false, true, false, -1L, -1L, CollectionsKt.I0(linkedHashSet));
                TimeUnit timeUnit = TimeUnit.SECONDS;
                androidx.work.z zVar = new androidx.work.z(AssetPreCacheWorker.class, jU4, timeUnit);
                Pair[] pairArr = {new Pair("JOB", strJ4)};
                y yVar = new y();
                Pair pair = pairArr[0];
                yVar.b((String) pair.f87263a, pair.b);
                zVar.f12388c.f12657e = yVar.a();
                zVar.f12388c.f12662j = eVar;
                a0 a0Var = (a0) ((androidx.work.z) zVar.f(jU3, timeUnit)).b();
                ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.KEEP;
                existingPeriodicWorkPolicy.getClass();
                if (!(f87262a2 instanceof androidx.work.multiprocess.p)) {
                    if (f87262a2 instanceof e0) {
                        ((e0) f87262a2).b("RemoteConfigAssetPreCacheWorker", existingPeriodicWorkPolicy, a0Var);
                    }
                } else {
                    RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) ((androidx.work.multiprocess.p) f87262a2);
                    if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.UPDATE) {
                        androidx.work.multiprocess.k.a(remoteWorkManagerClient.f(new androidx.camera.camera2.interop.d(12, a0Var, str2)), RemoteWorkManagerClient.f12850k, remoteWorkManagerClient.f12853d);
                    } else {
                        remoteWorkManagerClient.e(remoteWorkManagerClient.f12852c.d("RemoteConfigAssetPreCacheWorker", existingPeriodicWorkPolicy, a0Var));
                    }
                }
            }
        }
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f57922a = obj;
        this.b = obj2;
        this.f57923c = obj3;
        this.f57924d = obj4;
        this.f57925e = obj5;
    }

    public f(u uVar, DataCallback dataCallback, String str, b2 b2Var, EncryptedDeviceData encryptedDeviceData) {
        this.f57922a = uVar;
        this.b = dataCallback;
        this.f57924d = str;
        this.f57923c = b2Var;
        this.f57925e = encryptedDeviceData;
    }

    public f() {
        this.f57922a = new int[10];
        this.b = new int[10];
        this.f57923c = new int[10];
        this.f57924d = new int[10];
        this.f57925e = new int[10];
    }

    public f(SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar2, String str) {
        sharedPreferences.getClass();
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        this.f57922a = sharedPreferences;
        this.b = aVar;
        this.f57923c = cVar;
        this.f57925e = aVar2;
        this.f57924d = str;
    }

    public f(k kVar, SharedPreferences sharedPreferences, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.view.illustration.o oVar, in.swiggy.android.analytics.interfaces.a aVar) {
        kVar.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        oVar.getClass();
        aVar.getClass();
        this.f57922a = kVar;
        this.b = sharedPreferences;
        this.f57923c = cVar;
        this.f57924d = oVar;
        this.f57925e = aVar;
    }

    public f(Context context, SharedPreferences sharedPreferences, in.swiggy.android.differentialapps.b bVar, IFeatureFlags iFeatureFlags) {
        context.getClass();
        iFeatureFlags.getClass();
        this.f57922a = context;
        this.b = sharedPreferences;
        this.f57923c = bVar;
        this.f57924d = iFeatureFlags;
        this.f57925e = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 4));
    }
}
