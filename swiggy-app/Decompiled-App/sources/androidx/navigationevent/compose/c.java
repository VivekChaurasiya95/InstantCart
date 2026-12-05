package androidx.navigationevent.compose;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.StatFs;
import androidx.compose.runtime.z2;
import coil3.compose.l;
import coil3.compose.p;
import coil3.disk.h;
import coil3.network.n;
import com.google.mlkit.genai.common.GenAiException;
import com.mixpanel.android.sessionreplay.models.b0;
import com.mixpanel.android.sessionreplay.models.c0;
import com.mixpanel.android.sessionreplay.models.j;
import com.mixpanel.android.sessionreplay.models.t;
import com.mixpanel.android.sessionreplay.models.v;
import com.mixpanel.android.sessionreplay.models.w;
import com.mixpanel.android.sessionreplay.models.y;
import com.mixpanel.android.sessionreplay.models.z;
import com.mixpanel.android.sessionreplay.tracking.g;
import java.io.File;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.ServiceConfigurationError;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.r;
import kotlin.sequences.q;
import kotlin.sequences.s;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.o0;
import okio.e0;
import okio.o;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11229a;

    public /* synthetic */ c(int i2) {
        this.f11229a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = 2;
        switch (this.f11229a) {
            case 0:
                return Unit.f87273a;
            case 1:
                return new kotlinx.serialization.internal.e(o0.f88561a, 0);
            case 2:
                z2 z2Var = p.f13519a;
                return coil3.compose.b.f13472a;
            case 3:
                return l.f13507a;
            case 4:
                o oVar = o.SYSTEM;
                EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f87364a;
                e0 e0VarE = o.SYSTEM_TEMPORARY_DIRECTORY.e("coil3_disk_cache");
                long jF = 10485760;
                try {
                    File file = e0VarE.toFile();
                    file.mkdir();
                    StatFs statFs = new StatFs(file.getAbsolutePath());
                    jF = r.f((long) (0.02d * statFs.getBlockSizeLong() * statFs.getBlockCountLong()), 10485760L, 262144000L);
                    break;
                } catch (Exception unused) {
                }
                return new h(jF, e0VarE, oVar, emptyCoroutineContext);
            case 5:
                return coil3.network.c.f13719a;
            case 6:
                return n.f13765a;
            case 7:
                io.ktor.client.e.f85827a.getClass();
                io.ktor.client.c cVar = new io.ktor.client.c();
                io.ktor.client.b bVar = (io.ktor.client.b) cVar.f85805f;
                bVar.getClass();
                io.ktor.client.engine.okhttp.b bVar2 = new io.ktor.client.engine.okhttp.b();
                bVar2.f85868a = new io.ktor.client.b(i2);
                bVar.invoke(bVar2);
                return new coil3.network.ktor3.internal.a(new io.ktor.client.a(new io.ktor.client.engine.okhttp.c(bVar2), cVar));
            case 8:
                try {
                    return in.swiggy.android.orderdetails.utils.b.j0(s.o(q.b(Arrays.asList(new coil3.network.ktor3.internal.b()).iterator())));
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            case 9:
                try {
                    return in.swiggy.android.orderdetails.utils.b.j0(s.o(q.b(Arrays.asList(new coil3.svg.internal.b()).iterator())));
                } catch (Throwable th2) {
                    throw new ServiceConfigurationError(th2.getMessage(), th2);
                }
            case 10:
                return new Handler(Looper.getMainLooper());
            case 11:
                return Unit.f87273a;
            case 12:
                return new kotlinx.serialization.f("com.mixpanel.android.sessionreplay.models.SessionEventData", kotlin.jvm.internal.q.a(c0.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(com.mixpanel.android.sessionreplay.models.o.class), kotlin.jvm.internal.q.a(com.mixpanel.android.sessionreplay.models.s.class), kotlin.jvm.internal.q.a(v.class), kotlin.jvm.internal.q.a(y.class), kotlin.jvm.internal.q.a(b0.class)}, new KSerializer[]{j.f23680a, com.mixpanel.android.sessionreplay.models.q.f23693a, t.f23699a, w.f23702a, z.f23704a}, new Annotation[0]);
            case 13:
                return Unit.f87273a;
            case 14:
                HandlerThread handlerThread = new HandlerThread("PixelCopyHelper");
                handlerThread.start();
                return handlerThread;
            case 15:
                return new Handler(((HandlerThread) g.f23809d.getF87262a()).getLooper());
            case 16:
                return "Core_SessionHandler deleteUserSession() : ";
            case 17:
                return "Core_SessionHandler onNotificationClicked() : ";
            case 18:
                return "Core_SessionHandler onNotificationClickedForAnotherInstance() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_SessionHandler onSdkDisabled() : ";
            case 20:
                return "Core_SessionHandler onAppClose() : ";
            case 21:
                return "Core_SessionHandler createNewSession() : ";
            case 22:
                return "CAMPAIGNS_CORE_1.4.0_CampaignsStateObserver deInitialiseModule(): ";
            case 23:
                return "CAMPAIGNS_CORE_1.4.0_CampaignsStateObserver deInitialiseModule() : ";
            case 24:
                return "CAMPAIGNS_CORE_1.4.0_DatabaseMigrationHelper migrateUniversalLinkDataPointsTable(): started";
            case 25:
                return "CAMPAIGNS_CORE_1.4.0_DatabaseMigrationHelper migrateUniversalLinkDataPointsTable(): completed";
            case 26:
                return "CAMPAIGNS_CORE_1.4.0_DatabaseMigrationHelper migrateUniversalLinkDataPointsTable(): ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "CAMPAIGNS_CORE_1.4.0_LocalRepositoryImpl addUniversalLinkClick(): ";
            case 28:
                return "CAMPAIGNS_CORE_1.4.0_LocalRepositoryImpl deleteUniversalLinkClick(): ";
            default:
                return "CAMPAIGNS_CORE_1.4.0_LocalRepositoryImpl updateUniversalLinkClick(): ";
        }
    }

    public /* synthetic */ c(Object obj, int i2) {
        this.f11229a = i2;
    }
}
