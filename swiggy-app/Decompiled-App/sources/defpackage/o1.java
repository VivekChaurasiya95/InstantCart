package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.bureau.analytics.AnalyticsService;
import com.bureau.backendconfig.BureauBackendConfigInternal;
import com.bureau.base.Environment;
import com.bureau.base.a;
import com.bureau.base.models.BureauConfig;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.google.gson.JsonObject;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IOCoroutineDispatcher f88794a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BureauBackendConfigInternal f88795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f88796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AnalyticsService f88797e;

    public o1(final t1 t1Var, Environment environment) {
        Deobfuscator$devicefingerprint$Release.getString(-7543813166467L);
        t1Var.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-7616827610499L);
        environment.getClass();
        this.f88796d = LazyKt.lazy(new Function0<String>() { // from class: protected$LPT9
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x004a  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                t1 t1Var2 = t1Var;
                if (t1Var2.c("flutter") || t1Var2.b("flutter_assets") || t1Var2.a("lib/arm64-v8a/libflutter.so") || t1Var2.a("assets/flutter_assets/isolate_snapshot_data")) {
                    z = true;
                } else {
                    Context context = t1Var2.f91096a;
                    try {
                        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                        applicationInfo.getClass();
                        Bundle bundle = applicationInfo.metaData;
                        if (bundle == null || !bundle.containsKey("flutterEmbedding")) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } catch (Throwable th) {
                        ExceptionSafeExecutorKt.logError(th);
                    }
                }
                boolean z2 = t1Var2.c("reactnativejni") || t1Var2.c("fbjni") || t1Var2.a("assets/index.android.bundle") || t1Var2.b("index.android.bundle");
                if (z) {
                    return "flutter";
                }
                return z2 ? "reactNative" : "native";
            }
        });
        this.f88797e = new AnalyticsService(environment);
    }

    public final void a(String str, JsonObject jsonObject) {
        Deobfuscator$devicefingerprint$Release.getString(-8308317345155L);
        str.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-8351267018115L);
        jsonObject.getClass();
        b2.z.getClass();
        b2 b2Var = b2.A;
        BureauConfig bureauConfig = b2Var != null ? new BureauConfig(b2Var.b, b2Var.f12937c, b2Var.f12936a, b2Var.f12938d) : null;
        b bVarC = in.swiggy.dls.componentkit.restaurantlist.usecase.a.c();
        IOCoroutineDispatcher iOCoroutineDispatcher = this.f88794a;
        if (iOCoroutineDispatcher != null) {
            IOCoroutineDispatcher.launch$default(iOCoroutineDispatcher, null, new protected$a0b1c2(this, bureauConfig, jsonObject, bVarC, str, null), 1, null);
        } else {
            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-7668367218051L));
            throw null;
        }
    }

    public final void b(String str, Throwable th) {
        Deobfuscator$devicefingerprint$Release.getString(-8020554536323L);
        str.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-8063504209283L);
        th.getClass();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-8106453882243L), (Number) 1432);
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-8149403555203L), th.getMessage());
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-8205238130051L), th.getLocalizedMessage());
        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-8261072704899L), e.b(th));
        a(str, jsonObject);
    }
}
