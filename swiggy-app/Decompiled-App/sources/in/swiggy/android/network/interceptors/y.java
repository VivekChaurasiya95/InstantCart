package in.swiggy.android.network.interceptors;

import android.os.Build;
import com.newrelic.agent.android.NewRelic;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import com.newrelic.agent.android.util.Constants;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f60265a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f60266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f60267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.api.a f60268e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.address.a f60269f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f60270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.feature.loyalty.a f60271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f60272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f60273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f60274k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f60275l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f60276m;

    public y(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.commons.utils.a aVar2, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.tejas.api.a aVar3, in.swiggy.android.repositories.address.a aVar4, IFeatureFlags iFeatureFlags, in.swiggy.android.feature.loyalty.a aVar5) {
        aVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        cVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        iFeatureFlags.getClass();
        aVar5.getClass();
        this.f60265a = aVar;
        this.b = aVar2;
        this.f60266c = bVar;
        this.f60267d = cVar;
        this.f60268e = aVar3;
        this.f60269f = aVar4;
        this.f60270g = iFeatureFlags;
        this.f60271h = aVar5;
        final int i2 = 0;
        this.f60274k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.interceptors.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                IFeatureFlags iFeatureFlags2;
                String str;
                int i3 = i2;
                y yVar = this.b;
                switch (i3) {
                    case 0:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "location_context_caching_enabled";
                        break;
                    case 1:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "android_loyalty_caching_enabled";
                        break;
                    default:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "android_discovery_context_header_enabled";
                        break;
                }
                return com.airbnb.lottie.compose.a.h(iFeatureFlags2, str, false);
            }
        });
        final int i3 = 1;
        this.f60275l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.interceptors.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                IFeatureFlags iFeatureFlags2;
                String str;
                int i4 = i3;
                y yVar = this.b;
                switch (i4) {
                    case 0:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "location_context_caching_enabled";
                        break;
                    case 1:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "android_loyalty_caching_enabled";
                        break;
                    default:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "android_discovery_context_header_enabled";
                        break;
                }
                return com.airbnb.lottie.compose.a.h(iFeatureFlags2, str, false);
            }
        });
        final int i4 = 2;
        this.f60276m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.network.interceptors.x
            public final /* synthetic */ y b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                IFeatureFlags iFeatureFlags2;
                String str;
                int i5 = i4;
                y yVar = this.b;
                switch (i5) {
                    case 0:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "location_context_caching_enabled";
                        break;
                    case 1:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "android_loyalty_caching_enabled";
                        break;
                    default:
                        iFeatureFlags2 = yVar.f60270g;
                        str = "android_discovery_context_header_enabled";
                        break;
                }
                return com.airbnb.lottie.compose.a.h(iFeatureFlags2, str, false);
            }
        });
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        String str;
        String string;
        String string2;
        boolean zK;
        String string3;
        String str2;
        String strK;
        chain.getClass();
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f60266c).f85010f.getValue()).f84864a;
        String strValueOf = String.valueOf(eVar.f85061a);
        String strValueOf2 = String.valueOf(eVar.b);
        in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) this.f60266c).f85012h.getValue();
        String str3 = null;
        String strValueOf3 = String.valueOf(aVar != null ? Double.valueOf(aVar.f84847a.f85061a) : null);
        in.swiggy.koordinates.compass.core.dataModels.a aVar2 = (in.swiggy.koordinates.compass.core.dataModels.a) ((in.swiggy.koordinates.compass.impl.c) this.f60266c).f85012h.getValue();
        String strValueOf4 = String.valueOf(aVar2 != null ? Double.valueOf(aVar2.f84847a.b) : null);
        String strB = (((Boolean) this.f60274k.getF87262a()).booleanValue() && (((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f60266c).f85010f.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.l)) ? this.f60269f.b(((in.swiggy.koordinates.compass.core.dataModels.l) ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f60266c).f85010f.getValue()).b).a()) : null;
        if (((Boolean) this.f60275l.getF87262a()).booleanValue()) {
            in.swiggy.android.feature.loyalty.a aVar3 = this.f60271h;
            synchronized (aVar3.f49567a) {
                try {
                    if (aVar3.b == null) {
                        String string4 = aVar3.b().getString("loyalty_context", "");
                        if (string4 == null) {
                            string4 = "";
                        }
                        aVar3.b = string4;
                    }
                    str = aVar3.b;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            str = null;
        }
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f60267d;
        in.swiggy.android.commons.utils.j jVar = bVar.b;
        Integer num = jVar.f32010j;
        Integer numValueOf = num != null ? Integer.valueOf(kotlin.math.c.b(bVar.N(num.intValue()))) : null;
        Integer num2 = jVar.f32011k;
        Integer numValueOf2 = num2 != null ? Integer.valueOf(kotlin.math.c.b(((in.swiggy.android.commons.utils.contextservice.b) this.f60267d).N(num2.intValue()))) : null;
        in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        iVar.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, Constants.Network.USER_AGENT_HEADER, "Swiggy-Android");
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, Constants.Network.CONTENT_TYPE_HEADER, "application/json; charset=utf-8");
        if (!((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).l() || (strK = ((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).K()) == null || (string = StringsKt.u0(strK).toString()) == null) {
            string = "";
        }
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "Tid", string);
        String strG = ((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).G();
        if (strG == null || (string2 = StringsKt.u0(strG).toString()) == null) {
            string2 = "";
        }
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "sid", string2);
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-device-width", String.valueOf(numValueOf));
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-device-height", String.valueOf(numValueOf2));
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "version-code", String.valueOf(((in.swiggy.android.dependencyconfig.d) this.b).b()));
        ((in.swiggy.android.dependencyconfig.d) this.b).f41467a.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "app-version", "4.122.0");
        String str4 = Build.VERSION.RELEASE;
        str4.getClass();
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "os-version", StringsKt.u0(str4).toString());
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "Connection", "keep-alive");
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, strValueOf);
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, strValueOf2);
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "os-version", StringsKt.u0(str4).toString());
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "accessibility_enabled", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) this.f60267d).H()));
        in.swiggy.android.perfkit.perfprofiling.a aVar4 = in.swiggy.android.perfkit.perfprofiling.a.f61960a;
        boolean z = true;
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-device-frame", in.swiggy.android.perfkit.perfprofiling.a.b(1).name());
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-device-memory", in.swiggy.android.perfkit.perfprofiling.a.b(2).name());
        in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "x-device-network", in.swiggy.android.perfkit.perfprofiling.a.b(4).name());
        if (!Intrinsics.e(strB, this.f60272i)) {
            boolean z2 = !(strB == null || StringsKt.T(strB));
            if (in.swiggy.android.analytics.newrelic.m.a()) {
                try {
                    NewRelic.setAttribute("location_context_present", z2);
                } catch (Throwable unused) {
                }
            }
            this.f60272i = strB;
        }
        if (str != null && !str.equals(this.f60273j)) {
            in.swiggy.android.analytics.newrelic.m.b("loyalty_context", str);
            this.f60273j = str;
        }
        String str5 = this.f60272i;
        if (str5 != null && !StringsKt.T(str5)) {
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "encoded-location-context", str5);
        }
        String str6 = this.f60273j;
        if (str6 != null && !StringsKt.T(str6)) {
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "encoded-loyalty-context", str6);
        }
        if (!strValueOf3.equals("null") && !strValueOf4.equals("null")) {
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "current-latitude", strValueOf3);
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "current-longitude", strValueOf4);
        }
        String strC = ((in.swiggy.android.dependencyconfig.d) this.b).c();
        if (StringsKt.T(strC)) {
            String strJ = ((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).J();
            strJ.getClass();
            if (strJ.length() > 0) {
                String strJ2 = ((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).J();
                strJ2.getClass();
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "swuid", StringsKt.u0(strJ2).toString());
            }
        } else {
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "swuid", strC);
        }
        String strL = ((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).L();
        strL.getClass();
        if (strL.length() > 0) {
            String strL2 = ((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).L();
            strL2.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, StringsKt.u0(strL2).toString());
        }
        if (!StringsKt.T(strC)) {
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, CLConstants.SALT_FIELD_DEVICE_ID, strC);
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "Accept-Encoding", "gzip");
        } else if (((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).k()) {
            String strU = ((in.swiggy.android.repositories.saveablecontexts.f) this.f60265a).u();
            strU.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, CLConstants.SALT_FIELD_DEVICE_ID, StringsKt.u0(strU).toString());
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "Accept-Encoding", "gzip");
        }
        if (((in.swiggy.android.dependencyconfig.d) this.b).f()) {
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, LogSubCategory.Context.DEVICE, "swiggy_qa");
        }
        in.swiggy.android.tejas.utils.c cVar = in.swiggy.android.tejas.utils.c.INSTANCE;
        in.swiggy.android.tejas.api.a aVar5 = this.f60268e;
        Request request = chain.request();
        cVar.getClass();
        aVar5.getClass();
        request.getClass();
        try {
            ((in.swiggy.android.dependencyconfig.b) aVar5).b.getClass();
            zK = StringsKt.K("https://chkout.swiggy.com", request.getUrl().getHost(), false);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("CheckoutHeaderUtils", e2);
            zK = false;
        }
        if (zK) {
            in.swiggy.android.tejas.network.utils.i.INSTANCE.getClass();
            in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.CLIENT_ID, "Swiggy-Android");
        }
        if (((Boolean) this.f60276m.getF87262a()).booleanValue() && (str2 = in.swiggy.android.feature.logout.a.f49548f) != null) {
            builderNewBuilder.header("X-Discovery-Context", str2);
        }
        Response responseProceed = chain.proceed(OkHttp3Instrumentation.build(builderNewBuilder));
        if (((Boolean) this.f60276m.getF87262a()).booleanValue()) {
            String strHeader$default = Response.header$default(responseProceed, "X-Discovery-Context", null, 2, null);
            if (strHeader$default != null && !StringsKt.T(strHeader$default)) {
                z = false;
            }
            if (!z) {
                if (strHeader$default != null && (string3 = StringsKt.u0(strHeader$default).toString()) != null && string3.length() > 0) {
                    str3 = string3;
                }
                in.swiggy.android.feature.logout.a.f49548f = str3;
            }
        }
        return responseProceed;
    }
}
