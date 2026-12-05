package in.swiggy.android.network.interceptors;

import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.okhttp3.OkHttp3Instrumentation;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.e f60252a;
    public final in.swiggy.android.commons.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f60253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.d f60254d;

    public s(in.swiggy.android.commoninterfaces.e eVar, in.swiggy.android.commons.utils.a aVar, SharedPreferences sharedPreferences, in.swiggy.android.commoninterfaces.d dVar) {
        eVar.getClass();
        aVar.getClass();
        sharedPreferences.getClass();
        dVar.getClass();
        this.f60252a = eVar;
        this.b = aVar;
        this.f60253c = sharedPreferences;
        this.f60254d = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String string;
        boolean z;
        boolean z2;
        boolean zT;
        String string2;
        chain.getClass();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.b;
        boolean z3 = false;
        if (dVar.f()) {
            in.swiggy.android.commoninterfaces.d dVar2 = dVar.f41467a;
            SharedPreferences sharedPreferences = dVar.f41468c;
            if (!dVar.f() || sharedPreferences == null || (string2 = sharedPreferences.getString("geekstats_pl_version", "")) == null || string2.length() == 0) {
                dVar2.getClass();
                zT = false;
            } else {
                zT = v.t(sharedPreferences, "geekstats_pl_version", "");
            }
            if (zT) {
                this.f60254d.getClass();
                if (dVar.f()) {
                    string = this.f60253c.getString("geekstats_pl_version_number", "149");
                } else {
                    string = "149";
                }
                if (string == null) {
                    z = false;
                } else {
                    if (string.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (!z && !Intrinsics.e(string, "149")) {
                    z3 = true;
                }
                if (z3) {
                    in.swiggy.android.tejas.network.utils.i iVar = in.swiggy.android.tejas.network.utils.i.INSTANCE;
                    String strValueOf = String.valueOf(string);
                    iVar.getClass();
                    in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "pl-version", strValueOf);
                } else {
                    in.swiggy.android.tejas.network.utils.i iVar2 = in.swiggy.android.tejas.network.utils.i.INSTANCE;
                    String strValueOf2 = String.valueOf(((in.swiggy.android.config.c) this.f60252a).b("android_pl_version", 149L));
                    iVar2.getClass();
                    in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "pl-version", strValueOf2);
                }
            }
        } else {
            this.f60254d.getClass();
            if (dVar.f()) {
                string = this.f60253c.getString("geekstats_pl_version_number", "149");
            } else {
                string = "149";
            }
            if (string == null) {
                z = false;
            } else {
                if (string.length() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (!z) {
                z3 = true;
            }
            if (z3) {
                in.swiggy.android.tejas.network.utils.i iVar3 = in.swiggy.android.tejas.network.utils.i.INSTANCE;
                String strValueOf3 = String.valueOf(string);
                iVar3.getClass();
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "pl-version", strValueOf3);
            } else {
                in.swiggy.android.tejas.network.utils.i iVar4 = in.swiggy.android.tejas.network.utils.i.INSTANCE;
                String strValueOf4 = String.valueOf(((in.swiggy.android.config.c) this.f60252a).b("android_pl_version", 149L));
                iVar4.getClass();
                in.swiggy.android.tejas.network.utils.i.t(builderNewBuilder, "pl-version", strValueOf4);
            }
        }
        return chain.proceed(builderNewBuilder == null ? builderNewBuilder.build() : OkHttp3Instrumentation.build(builderNewBuilder));
    }
}
