package in.swiggy.android.network.waf;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.concurrent.futures.q;
import com.amazonaws.waf.mobilesdk.publicmodel.SDKError;
import com.amazonaws.waf.mobilesdk.publicmodel.WAFToken;
import com.amazonaws.waf.mobilesdk.token.WAFConfiguration;
import com.amazonaws.waf.mobilesdk.token.WAFTokenProvider;
import com.amazonaws.waf.mobilesdk.token.WAFTokenResultCallback;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.viewmodels.y;
import in.swiggy.koordinates.compass.core.dataModels.p;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f60290a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f60291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.d f60292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f60293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f60294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f60295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f60296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f60297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f60298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ConcurrentHashMap f60299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f60300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f60301m;
    public final Lazy n;

    public d(Context context, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.commoninterfaces.d dVar, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.repositories.interfaces.a aVar2, SharedPreferences sharedPreferences) {
        context.getClass();
        this.f60290a = context;
        this.b = iFeatureFlags;
        this.f60291c = bVar;
        this.f60292d = dVar;
        this.f60293e = aVar;
        this.f60294f = aVar2;
        this.f60295g = sharedPreferences;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f60296h = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
        this.f60297i = new ConcurrentHashMap();
        this.f60298j = new ConcurrentHashMap();
        this.f60299k = new ConcurrentHashMap();
        final int i2 = 0;
        this.f60300l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.waf.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i3 = i2;
                d dVar2 = this.b;
                switch (i3) {
                    case 0:
                        value = dVar2.b.getValue("android_aws_waf_enabled");
                        break;
                    case 1:
                        value = dVar2.b.getValue("android_aws_waf_202_403_redirect_enabled");
                        break;
                    default:
                        return new e(dVar2.f60291c, dVar2.f60292d);
                }
                return com.airbnb.lottie.compose.a.i("true", value, false);
            }
        });
        final int i3 = 1;
        this.f60301m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.waf.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i4 = i3;
                d dVar2 = this.b;
                switch (i4) {
                    case 0:
                        value = dVar2.b.getValue("android_aws_waf_enabled");
                        break;
                    case 1:
                        value = dVar2.b.getValue("android_aws_waf_202_403_redirect_enabled");
                        break;
                    default:
                        return new e(dVar2.f60291c, dVar2.f60292d);
                }
                return com.airbnb.lottie.compose.a.i("true", value, false);
            }
        });
        final int i4 = 2;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.waf.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                int i5 = i4;
                d dVar2 = this.b;
                switch (i5) {
                    case 0:
                        value = dVar2.b.getValue("android_aws_waf_enabled");
                        break;
                    case 1:
                        value = dVar2.b.getValue("android_aws_waf_202_403_redirect_enabled");
                        break;
                    default:
                        return new e(dVar2.f60291c, dVar2.f60292d);
                }
                return com.airbnb.lottie.compose.a.i("true", value, false);
            }
        });
    }

    public static final void a(final d dVar, String str, final String str2) {
        dVar.getClass();
        final long jUptimeMillis = SystemClock.uptimeMillis();
        f fVar = (f) dVar.f60298j.get(str2);
        if (fVar == null) {
            fVar = new f(dVar.b());
            dVar.f60298j.put(str2, fVar);
        }
        final f fVar2 = fVar;
        fVar2.b = jUptimeMillis;
        dVar.f60299k.put(str2, Long.valueOf(jUptimeMillis));
        final WAFTokenProvider wAFTokenProvider = new WAFTokenProvider(dVar.f60290a, WAFConfiguration.builder().applicationIntegrationURL(new URL(str)).domainName(str2).deviceIdProvider(new y(dVar, 3)).build());
        wAFTokenProvider.setTokenRefreshObserver(fVar2);
        wAFTokenProvider.onTokenReady(new WAFTokenResultCallback() { // from class: in.swiggy.android.network.waf.c
            @Override // com.amazonaws.waf.mobilesdk.token.WAFTokenResultCallback
            public final void onTokenResult(WAFToken wAFToken, SDKError sDKError) {
                String string;
                d dVar2 = this.f60286a;
                String str3 = str2;
                WAFTokenProvider wAFTokenProvider2 = wAFTokenProvider;
                long j2 = jUptimeMillis;
                f fVar3 = fVar2;
                dVar2.f60297i.put(str3, wAFTokenProvider2);
                long jUptimeMillis2 = SystemClock.uptimeMillis() - j2;
                boolean z = sDKError != null;
                if (sDKError == null || (string = sDKError.toString()) == null) {
                    string = "";
                }
                e eVarB = dVar2.b();
                LinkedHashMap linkedHashMapI = p0.i(new Pair("refreshStartTime", Long.valueOf(fVar3.f60304c)), new Pair("refreshEndTime", Long.valueOf(fVar3.b(fVar3.f60305d))), new Pair("refreshFailedTime", Long.valueOf(fVar3.b(fVar3.f60306e))), new Pair("challengeAcquiredTime", Long.valueOf(fVar3.b(fVar3.f60307f))), new Pair("challengeSolvedTime", Long.valueOf(fVar3.b(fVar3.f60308g))), new Pair("challengeVerifiedTime", Long.valueOf(fVar3.b(fVar3.f60309h))));
                synchronized (eVarB) {
                    str3.getClass();
                    LinkedHashMap linkedHashMapI2 = p0.i(new Pair("domain", str3), new Pair("loadTime", Long.valueOf(jUptimeMillis2)), new Pair("isError", Boolean.valueOf(z)), new Pair("error", string), new Pair("tokenReadyType", CLConstants.MODE_INITIAL));
                    linkedHashMapI2.putAll(linkedHashMapI);
                    eVarB.f60302a.a("aws_waf_token_provider_token_ready", linkedHashMapI2);
                }
            }
        });
    }

    public final e b() {
        return (e) this.n.getF87262a();
    }

    public final void c() {
        Boolean bool = (Boolean) this.f60300l.getF87262a();
        bool.booleanValue();
        if (j.C(bool)) {
            return;
        }
        IFeatureFlags iFeatureFlags = this.b;
        String value = iFeatureFlags.getValue("disc_waf_integration_url");
        if (value == null) {
            value = "https://b67f7794189c.edge.sdk.awswaf.com/b67f7794189c/81993554fef1/";
        }
        String value2 = iFeatureFlags.getValue("dash_waf_integration_url");
        if (value2 == null) {
            value2 = "https://b67f7794189c.edge.sdk.awswaf.com/b67f7794189c/7b9f3ea016ba/";
        }
        String value3 = iFeatureFlags.getValue("profile_waf_integration_url");
        if (value3 == null) {
            value3 = "https://b67f7794189c.edge.sdk.awswaf.com/b67f7794189c/344426cad026/";
        }
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("disc.swiggy.com", value);
        mapBuilder.put("dash.swiggy.com", value2);
        mapBuilder.put("profile.swiggy.com", value3);
        MapBuilder mapBuilderB = mapBuilder.b();
        SharedPreferences sharedPreferences = this.f60295g;
        List listJ = (sharedPreferences.getBoolean("nuxLocationSetupInProgress", false) || sharedPreferences.getBoolean("nuxGiftRevealSetupInProgress", false) || (!((in.swiggy.android.repositories.saveablecontexts.f) this.f60294f).T() && (x.X(sharedPreferences).b instanceof p))) ? a0.j("profile.swiggy.com", "disc.swiggy.com", "dash.swiggy.com") : a0.j("disc.swiggy.com", "profile.swiggy.com", "dash.swiggy.com");
        ArrayList<Pair> arrayList = new ArrayList();
        Iterator it = listJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            String str2 = (String) mapBuilderB.get(str);
            Pair pair = str2 != null ? new Pair(str, str2) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        for (Pair pair2 : arrayList) {
            n.w(this.f60296h, null, null, new AwsWafHandler$generateTokenProviders$1(this, (String) pair2.b, (String) pair2.f87263a, null), 3);
        }
    }
}
