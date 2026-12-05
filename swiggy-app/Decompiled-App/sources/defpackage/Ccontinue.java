package defpackage;

import android.content.pm.PackageInfo;
import android.location.Location;
import androidx.compose.ui.graphics.layer.m;
import com.bureau.backendconfig.BureauBackendConfig;
import com.bureau.devicefingerprint.datacollectors.DrmSignalReport;
import com.bureau.devicefingerprint.datacollectors.MediaDrmInfo;
import com.bureau.devicefingerprint.datacollectors.b;
import com.bureau.devicefingerprint.models.PayLoadCallback;
import com.bureau.devicefingerprint.models.devicedataholder.AppSetId;
import com.bureau.devicefingerprint.models.devicedataholder.DeviceDataHolder;
import com.bureau.devicefingerprint.models.devicedataholder.InstallerSource;
import com.bureau.devicefingerprint.models.devicedataholder.LocationInfo;
import com.bureau.devicefingerprint.models.devicedataholder.LocationInfoHolder;
import com.bureau.devicefingerprint.models.devicedataholder.MediaDrmId;
import com.bureau.devicefingerprint.models.devicedataholder.PackageManagerInfo;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.bureauidx.globalfpid.GlobalFPID;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import in.swiggy.android.commonsui.ui.fragment.e;
import in.swiggy.dls.componentkit.restaurantlist.usecase.a;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.x;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlin.text.w;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.f;
import kotlinx.coroutines.g1;

/* JADX INFO: renamed from: continue, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
@c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3", f = "BureauAPIInternal.kt", l = {448, 466, 474, 579, 581, 587}, m = "invokeSuspend")
@Instrumented
public final class Ccontinue extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f27287a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ref$ObjectRef f27288c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$ObjectRef f27289d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ref$ObjectRef f27290e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f27291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b2 f27293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f27294i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f27295j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ DataCallback f27296k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ PayLoadCallback f27297l;

    /* JADX INFO: renamed from: continue$COM6 */
    @c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3$kbulbJob$1", f = "BureauAPIInternal.kt", l = {}, m = "invokeSuspend")
    public final class COM6 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b2 f27298a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public COM6(b2 b2Var, d dVar) {
            super(2, dVar);
            this.f27298a = b2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new COM6(this.f27298a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((COM6) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            b2 b2Var = this.f27298a;
            f0 f0VarA = b2Var.a();
            DeviceDataHolder deviceDataHolder = b2Var.f12940f;
            Deobfuscator$devicefingerprint$Release.getString(-60578069337475L);
            deviceDataHolder.getClass();
            try {
                f0VarA.R.getClass();
                String[] strArrH2 = GlobalFPID.h2();
                Deobfuscator$devicefingerprint$Release.getString(-49763341686147L);
                strArrH2.getClass();
                deviceDataHolder.setKbulb(x.S(strArrH2));
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: continue$LPT9 */
    @c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3$hInfoJob$1", f = "BureauAPIInternal.kt", l = {}, m = "invokeSuspend")
    public final class LPT9 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b2 f27299a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT9(b2 b2Var, d dVar) {
            super(2, dVar);
            this.f27299a = b2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new LPT9(this.f27299a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((LPT9) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            b2 b2Var = this.f27299a;
            f0 f0VarA = b2Var.a();
            DeviceDataHolder deviceDataHolder = b2Var.f12940f;
            Deobfuscator$devicefingerprint$Release.getString(-60505054893443L);
            deviceDataHolder.getClass();
            try {
                f0VarA.R.getClass();
                deviceDataHolder.setH1(Boolean.valueOf(GlobalFPID.h1()));
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: continue$a0b1c2 */
    @c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3$job1$1", f = "BureauAPIInternal.kt", l = {373}, m = "invokeSuspend")
    public final class a0b1c2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f27300a;
        public b2 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b2 f27302d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0b1c2(b2 b2Var, d dVar) {
            super(2, dVar);
            this.f27302d = b2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new a0b1c2(this.f27302d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((a0b1c2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b2 b2Var;
            long j2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f27301c;
            if (i2 == 0) {
                l.b(obj);
                b2 b2Var2 = this.f27302d;
                DeviceDataHolder deviceDataHolder = b2Var2.f12940f;
                long jCurrentTimeMillis = System.currentTimeMillis();
                f0 f0VarA = b2Var2.a();
                this.b = b2Var2;
                this.f27300a = jCurrentTimeMillis;
                this.f27301c = 1;
                if (f0VarA.a(deviceDataHolder, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                b2Var = b2Var2;
                j2 = jCurrentTimeMillis;
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-8785058715011L));
                    return null;
                }
                j2 = this.f27300a;
                b2Var = this.b;
                l.b(obj);
            }
            b2Var.o = System.currentTimeMillis() - j2;
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: continue$check */
    @c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3$job7$1", f = "BureauAPIInternal.kt", l = {427}, m = "invokeSuspend")
    public final class check extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f27303a;
        public Ref$ObjectRef b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b2 f27304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27305d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ b2 f27306e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f27307f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public check(b2 b2Var, Ref$ObjectRef ref$ObjectRef, d dVar) {
            super(2, dVar);
            this.f27306e = b2Var;
            this.f27307f = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new check(this.f27306e, this.f27307f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((check) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b2 b2Var;
            long j2;
            Ref$ObjectRef ref$ObjectRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f27305d;
            if (i2 == 0) {
                l.b(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                b2 b2Var2 = this.f27306e;
                f0 f0VarA = b2Var2.a();
                Ref$ObjectRef ref$ObjectRef2 = this.f27307f;
                this.b = ref$ObjectRef2;
                this.f27304c = b2Var2;
                this.f27303a = jCurrentTimeMillis;
                this.f27305d = 1;
                Object objE = f0VarA.e(this);
                if (objE == coroutineSingletons) {
                    return coroutineSingletons;
                }
                b2Var = b2Var2;
                j2 = jCurrentTimeMillis;
                obj = objE;
                ref$ObjectRef = ref$ObjectRef2;
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-8991217145219L));
                    return null;
                }
                j2 = this.f27303a;
                b2Var = this.f27304c;
                ref$ObjectRef = this.b;
                l.b(obj);
            }
            ref$ObjectRef.f87429a = obj;
            b2Var.t = System.currentTimeMillis() - j2;
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: continue$finally, reason: invalid class name */
    @c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3$job6$1", f = "BureauAPIInternal.kt", l = {}, m = "invokeSuspend")
    public final class Cfinally extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b2 f27308a;
        public final /* synthetic */ Ref$ObjectRef b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cfinally(b2 b2Var, Ref$ObjectRef ref$ObjectRef, d dVar) {
            super(2, dVar);
            this.f27308a = b2Var;
            this.b = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new Cfinally(this.f27308a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((Cfinally) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            b2 b2Var = this.f27308a;
            f0 f0VarA = b2Var.a();
            l1 l1Var = f0VarA.f27437i;
            PackageManagerInfo packageManagerInfo = new PackageManagerInfo(null, null, 0L, null, null, null, 63, null);
            try {
                l1Var.getClass();
                String string = Deobfuscator$devicefingerprint$Release.getString(-37548454696323L);
                try {
                    PackageInfo packageInfo = l1Var.b.getPackageInfo(l1Var.f88771a.getPackageName(), 0);
                    String string2 = packageInfo != null ? packageInfo.versionName : null;
                    if (string2 == null) {
                        string2 = Deobfuscator$devicefingerprint$Release.getString(-37552749663619L);
                    }
                    string = string2;
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                }
                String str = string;
                b bVar = f0VarA.n;
                bVar.getClass();
                try {
                    z = (bVar.f15724a.getApplicationInfo().flags & 2) != 0;
                } catch (Throwable th2) {
                    ExceptionSafeExecutorKt.logError(th2);
                }
                List listC = l1Var.c();
                List listA = l1Var.a();
                long j2 = -1;
                try {
                    PackageInfo packageInfo2 = l1Var.b.getPackageInfo(l1Var.f88771a.getPackageName(), 0);
                    if (packageInfo2 != null) {
                        j2 = packageInfo2.firstInstallTime;
                    }
                } catch (Throwable th3) {
                    ExceptionSafeExecutorKt.logError(th3);
                }
                packageManagerInfo = new PackageManagerInfo(Boolean.valueOf(z), str, j2, l1Var.b(), listC, listA);
            } catch (Throwable th4) {
                ExceptionSafeExecutorKt.logError(th4);
            }
            this.b.f87429a = packageManagerInfo;
            b2Var.s = System.currentTimeMillis() - jCurrentTimeMillis;
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: continue$key */
    @c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3$job2$1", f = "BureauAPIInternal.kt", l = {440}, m = "invokeSuspend")
    public final class key extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27309a;
        public final /* synthetic */ g1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b2 f27310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f27311d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public key(g1 g1Var, b2 b2Var, Ref$ObjectRef ref$ObjectRef, d dVar) {
            super(2, dVar);
            this.b = g1Var;
            this.f27310c = b2Var;
            this.f27311d = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new key(this.b, this.f27310c, this.f27311d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((key) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f27309a;
            String strQ1 = null;
            if (i2 == 0) {
                l.b(obj);
                this.f27309a = 1;
                if (this.b.M(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-69026270008707L));
                    return null;
                }
                l.b(obj);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            b2 b2Var = this.f27310c;
            f0 f0VarA = b2Var.a();
            MediaDrmInfo mediaDrmInfo = new MediaDrmInfo(Deobfuscator$devicefingerprint$Release.getString(-30869780551043L), null);
            try {
                mediaDrmInfo = m.c();
            } catch (Throwable th) {
                ExceptionSafeExecutorKt.logError(th);
            }
            String id = mediaDrmInfo.getId();
            if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getIgfpid().getEnabled()) {
                try {
                    f0VarA.R.getClass();
                    strQ1 = GlobalFPID.q1();
                } catch (Throwable th2) {
                    ExceptionSafeExecutorKt.logError(th2);
                }
            }
            this.f27311d.f87429a = new MediaDrmId(id, strQ1, mediaDrmInfo.getDsl());
            b2Var.p = System.currentTimeMillis() - jCurrentTimeMillis;
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: continue$public, reason: invalid class name */
    @c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3$job5$1", f = "BureauAPIInternal.kt", l = {411}, m = "invokeSuspend")
    public final class Cpublic extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f27312a;
        public Ref$ObjectRef b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b2 f27313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27314d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ b2 f27315e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f27316f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cpublic(b2 b2Var, Ref$ObjectRef ref$ObjectRef, d dVar) {
            super(2, dVar);
            this.f27315e = b2Var;
            this.f27316f = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new Cpublic(this.f27315e, this.f27316f, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((Cpublic) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b2 b2Var;
            long j2;
            Ref$ObjectRef ref$ObjectRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f27314d;
            if (i2 == 0) {
                l.b(obj);
                long jCurrentTimeMillis = System.currentTimeMillis();
                b2 b2Var2 = this.f27315e;
                f0 f0VarA = b2Var2.a();
                Ref$ObjectRef ref$ObjectRef2 = this.f27316f;
                this.b = ref$ObjectRef2;
                this.f27313c = b2Var2;
                this.f27312a = jCurrentTimeMillis;
                this.f27314d = 1;
                Object objD = f0VarA.d(this);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                b2Var = b2Var2;
                j2 = jCurrentTimeMillis;
                obj = objD;
                ref$ObjectRef = ref$ObjectRef2;
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-71263947969923L));
                    return null;
                }
                j2 = this.f27312a;
                b2Var = this.f27313c;
                ref$ObjectRef = this.b;
                l.b(obj);
            }
            ref$ObjectRef.f87429a = obj;
            b2Var.r = System.currentTimeMillis() - j2;
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: continue$while, reason: invalid class name */
    @c(c = "com.bureau.devicefingerprint.BureauAPIInternal$submitData$3$job4$1", f = "BureauAPIInternal.kt", l = {}, m = "invokeSuspend")
    public final class Cwhile extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b2 f27317a;
        public final /* synthetic */ Ref$BooleanRef b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cwhile(b2 b2Var, Ref$BooleanRef ref$BooleanRef, d dVar) {
            super(2, dVar);
            this.f27317a = b2Var;
            this.b = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new Cwhile(this.f27317a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((Cwhile) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            b2 b2Var = this.f27317a;
            boolean z = false;
            try {
                com.bureau.devicefingerprint.datacollectors.c cVar = b2Var.a().z;
                cVar.getClass();
                try {
                    if (cVar.f15725a.checkFrida() == 1) {
                        z = true;
                    }
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                }
            } catch (Throwable th2) {
                ExceptionSafeExecutorKt.logError(th2);
            }
            this.b.f87424a = z;
            b2Var.q = System.currentTimeMillis() - jCurrentTimeMillis;
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ccontinue(b2 b2Var, u uVar, PayLoadCallback payLoadCallback, DataCallback dataCallback, String str, d dVar) {
        super(2, dVar);
        this.f27293h = b2Var;
        this.f27294i = str;
        this.f27295j = uVar;
        this.f27296k = dataCallback;
        this.f27297l = payLoadCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        DataCallback dataCallback = this.f27296k;
        return new Ccontinue(this.f27293h, this.f27295j, this.f27297l, dataCallback, this.f27294i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Ccontinue) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:107:0x03f5 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0400  */
    /* JADX WARN: Code duplicated, block: B:111:0x0416 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:118:0x042d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0437 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0456 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:131:0x0461  */
    /* JADX WARN: Code duplicated, block: B:134:0x046f A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0489 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:138:0x04a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x04a7 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:143:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:147:0x0524 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0576 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:154:0x0580 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0270  */
    /* JADX WARN: Code duplicated, block: B:49:0x0281  */
    /* JADX WARN: Code duplicated, block: B:52:0x028f  */
    /* JADX WARN: Code duplicated, block: B:55:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x02a7 A[PHI: r3 r14 r16 r18 r19 r33
  0x02a7: PHI (r3v16 ??) = (r3v50 ??), (r3v51 ??) binds: [B:51:0x028d, B:56:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x02a7: PHI (r14v7 kotlin.jvm.internal.Ref$ObjectRef) = (r14v5 kotlin.jvm.internal.Ref$ObjectRef), (r14v9 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:51:0x028d, B:56:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x02a7: PHI (r16v3 long) = (r16v1 long), (r16v4 long) binds: [B:51:0x028d, B:56:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x02a7: PHI (r18v6 boolean) = (r18v4 boolean), (r18v7 boolean) binds: [B:51:0x028d, B:56:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x02a7: PHI (r19v5 int) = (r19v3 int), (r19v6 int) binds: [B:51:0x028d, B:56:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x02a7: PHI (r33v6 int) = (r33v4 int), (r33v7 int) binds: [B:51:0x028d, B:56:0x02a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:63:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x02de  */
    /* JADX WARN: Code duplicated, block: B:70:0x0307  */
    /* JADX WARN: Code duplicated, block: B:76:0x0357  */
    /* JADX WARN: Code duplicated, block: B:80:0x036c A[PHI: r8 r16 r18
  0x036c: PHI (r8v5 boolean) = (r8v3 boolean), (r8v6 boolean) binds: [B:78:0x0369, B:9:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x036c: PHI (r16v11 long) = (r16v9 long), (r16v12 long) binds: [B:78:0x0369, B:9:0x003f] A[DONT_GENERATE, DONT_INLINE]
  0x036c: PHI (r18v14 boolean) = (r18v12 boolean), (r18v15 boolean) binds: [B:78:0x0369, B:9:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:84:0x038f  */
    /* JADX WARN: Code duplicated, block: B:87:0x03af A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:94:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:97:0x03d2 A[Catch: all -> 0x058a, TryCatch #2 {all -> 0x058a, blocks: (B:7:0x002a, B:85:0x0390, B:87:0x03af, B:89:0x03b5, B:91:0x03bb, B:93:0x03c1, B:95:0x03c7, B:97:0x03d2, B:99:0x03d8, B:101:0x03de, B:103:0x03e4, B:105:0x03ea, B:107:0x03f5, B:109:0x0402, B:111:0x0416, B:113:0x041c, B:115:0x0422, B:117:0x0428, B:119:0x042e, B:121:0x0437, B:123:0x043d, B:125:0x0443, B:127:0x0449, B:128:0x044d, B:130:0x0456, B:132:0x0463, B:134:0x046f, B:136:0x0489, B:145:0x0510, B:147:0x0524, B:149:0x052e, B:151:0x0534, B:139:0x04a7, B:141:0x04ad, B:144:0x04ee, B:152:0x0576, B:153:0x057f, B:154:0x0580, B:155:0x0589, B:81:0x036e), top: B:164:0x000c }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16, types: [kotlinx.coroutines.g1] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j2;
        int i2;
        int i3;
        boolean z;
        int i4;
        Ref$BooleanRef ref$BooleanRef;
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        int i5;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        u uVar;
        Ref$ObjectRef ref$ObjectRef5;
        g1 g1Var;
        Ref$ObjectRef ref$ObjectRef6;
        ?? r3;
        ConcurrentHashMap concurrentHashMap;
        Iterator it;
        Ref$ObjectRef ref$ObjectRef7;
        Ref$ObjectRef ref$ObjectRef8;
        String str;
        boolean z2;
        g1[] g1VarArr;
        int i6;
        String id;
        Object obj2;
        Ref$ObjectRef ref$ObjectRef9;
        long jCurrentTimeMillis;
        Object objF;
        Ref$ObjectRef ref$ObjectRef10;
        long jCurrentTimeMillis2;
        Location location;
        LocationInfo locationInfo_;
        double dDoubleValue;
        double dDoubleValue2;
        LocationInfo locationInfo_2;
        double dDoubleValue3;
        LocationInfo locationInfo_3;
        boolean zE;
        Location location2;
        LocationInfo locationInfo;
        double dDoubleValue4;
        LocationInfo locationInfo2;
        LocationInfo locationInfo3;
        boolean zE2;
        JsonParser jsonParser;
        Gson gson;
        JsonObject asJsonObject;
        JsonParser jsonParser2;
        Gson gson2;
        JsonObject asJsonObject2;
        float fDistanceTo;
        LocationInfoHolder currentLocation_;
        String longitude_;
        Double dF;
        LocationInfoHolder currentLocation_2;
        String latitude_;
        Double dF2;
        LocationInfoHolder currentLocation_3;
        String longitude_2;
        Double dF3;
        LocationInfoHolder currentLocation_4;
        String latitude_2;
        Double dF4;
        b2 b2Var = this.f27293h;
        DeviceDataHolder deviceDataHolder = b2Var.f12940f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            switch (this.f27292g) {
                case 0:
                    j2 = -76417908725123L;
                    l.b(obj);
                    deviceDataHolder.setAppInstallerSource(new InstallerSource(b2Var.a().w.a()));
                    g1 g1VarLaunch$default = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new a0b1c2(b2Var, null), 1, null);
                    if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getCdri().getEnabled() && b2Var.h()) {
                        o1 o1VarG = b2Var.g();
                        String string = Deobfuscator$devicefingerprint$Release.getString(-69528781182339L);
                        JsonObject jsonObject = new JsonObject();
                        String string2 = Deobfuscator$devicefingerprint$Release.getString(-69545961051523L);
                        z = false;
                        Gson gson3 = b2Var.f12943i;
                        if (gson3 == null) {
                            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76417908725123L));
                            throw null;
                        }
                        i4 = 5;
                        Pair pairD = m.d();
                        jsonObject.addProperty(string2, GsonInstrumentation.toJson(gson3, pairD != null ? (DrmSignalReport) pairD.f87263a : null));
                        String string3 = Deobfuscator$devicefingerprint$Release.getString(-69567435888003L);
                        Pair pairD2 = m.d();
                        i2 = 4;
                        i3 = 2;
                        jsonObject.addProperty(string3, new Long(pairD2 != null ? ((Number) pairD2.b).longValue() : -1L));
                        o1VarG.a(string, jsonObject);
                    } else {
                        i2 = 4;
                        i3 = 2;
                        z = false;
                        i4 = 5;
                    }
                    ref$BooleanRef = new Ref$BooleanRef();
                    g1 g1VarLaunch$default2 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new Cwhile(b2Var, ref$BooleanRef, null), 1, null);
                    ref$ObjectRef = new Ref$ObjectRef();
                    ref$ObjectRef.f87429a = new AppSetId(null, null, 3, null);
                    g1 g1VarLaunch$default3 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new Cpublic(b2Var, ref$ObjectRef, null), 1, null);
                    Ref$ObjectRef ref$ObjectRef11 = new Ref$ObjectRef();
                    ref$ObjectRef11.f87429a = new PackageManagerInfo(null, null, 0L, null, null, null, 63, null);
                    g1 g1VarLaunch$default4 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new Cfinally(b2Var, ref$ObjectRef11, null), 1, null);
                    ref$ObjectRef2 = new Ref$ObjectRef();
                    i5 = i3;
                    ref$ObjectRef2.f87429a = new LocationInfo(null, null, null, null, null, 31, null);
                    g1 g1VarLaunch$default5 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new check(b2Var, ref$ObjectRef2, null), 1, null);
                    Ref$ObjectRef ref$ObjectRef12 = new Ref$ObjectRef();
                    g1 g1VarLaunch$default6 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new key(g1VarLaunch$default, b2Var, ref$ObjectRef12, null), 1, null);
                    g1[] g1VarArr2 = new g1[6];
                    g1VarArr2[z ? 1 : 0] = g1VarLaunch$default;
                    g1VarArr2[1] = g1VarLaunch$default2;
                    g1VarArr2[i5] = g1VarLaunch$default3;
                    g1VarArr2[3] = g1VarLaunch$default4;
                    g1VarArr2[i2] = g1VarLaunch$default5;
                    g1VarArr2[i4] = g1VarLaunch$default6;
                    this.f27287a = ref$BooleanRef;
                    this.b = ref$ObjectRef;
                    this.f27288c = ref$ObjectRef11;
                    this.f27289d = ref$ObjectRef2;
                    this.f27290e = ref$ObjectRef12;
                    this.f27292g = 1;
                    if (f.e(g1VarArr2, this) != coroutineSingletons) {
                        ref$ObjectRef3 = ref$ObjectRef12;
                        ref$ObjectRef4 = ref$ObjectRef11;
                        deviceDataHolder.setMediaDrmId_((MediaDrmId) ref$ObjectRef3.f87429a);
                        deviceDataHolder.setHookingDetected(ref$BooleanRef.f87424a);
                        deviceDataHolder.setAppSetId((AppSetId) ref$ObjectRef.f87429a);
                        b2.z.getClass();
                        deviceDataHolder.setUserId_((String) a.c().f12928d);
                        deviceDataHolder.setFlow_((String) a.c().f12929e);
                        deviceDataHolder.setSessionId_(this.f27294i);
                        deviceDataHolder.setPackageManagerInfo_((PackageManagerInfo) ref$ObjectRef4.f87429a);
                        uVar = this.f27295j;
                        if (uVar != null) {
                            deviceDataHolder.setCId(uVar.f91097a);
                            deviceDataHolder.setNce(uVar.b);
                            deviceDataHolder.setPnh(uVar.f91098c);
                            ref$ObjectRef5 = null;
                        } else {
                            ref$ObjectRef5 = null;
                            deviceDataHolder.setCId(null);
                            deviceDataHolder.setNce(null);
                            deviceDataHolder.setPnh(null);
                        }
                        g1Var = b2Var.w;
                        r3 = ref$ObjectRef5;
                        if (g1Var != null) {
                            this.f27287a = ref$ObjectRef2;
                            this.b = ref$ObjectRef5;
                            this.f27288c = ref$ObjectRef5;
                            this.f27289d = ref$ObjectRef5;
                            this.f27290e = ref$ObjectRef5;
                            this.f27292g = i5;
                            if (g1Var.M(this) != coroutineSingletons) {
                                ref$ObjectRef6 = ref$ObjectRef2;
                                ref$ObjectRef8 = ref$ObjectRef5;
                                ref$ObjectRef2 = ref$ObjectRef6;
                                r3 = ref$ObjectRef8;
                                b2Var.w = r3;
                                concurrentHashMap = b2.D;
                                if (concurrentHashMap.isEmpty()) {
                                    Deobfuscator$devicefingerprint$Release.getString(-70142961505667L);
                                    Deobfuscator$devicefingerprint$Release.getString(-70220270916995L);
                                } else {
                                    Collection collectionValues = concurrentHashMap.values();
                                    Deobfuscator$devicefingerprint$Release.getString(-69593205691779L);
                                    collectionValues.getClass();
                                    Ref$ObjectRef ref$ObjectRef13 = ref$ObjectRef2;
                                    it = collectionValues.iterator();
                                    ref$ObjectRef7 = ref$ObjectRef13;
                                    if (!it.hasNext()) {
                                        it.next().getClass();
                                        e.c();
                                        return null;
                                    }
                                    ref$ObjectRef2 = ref$ObjectRef7;
                                }
                                AdvertisingIdClient advertisingIdClient = b2Var.a().v.f12951a;
                                str = "";
                                try {
                                    advertisingIdClient.b(true);
                                    id = advertisingIdClient.d().getId();
                                    if (id != null) {
                                        str = id;
                                    }
                                } catch (Throwable th) {
                                    ExceptionSafeExecutorKt.logError(th);
                                }
                                deviceDataHolder.setAdvertisingID_(str);
                                deviceDataHolder.setLocationInfo_((LocationInfo) ref$ObjectRef2.f87429a);
                                z2 = true;
                                g1 g1VarLaunch$default7 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new LPT9(b2Var, null), 1, null);
                                g1 g1VarLaunch$default8 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new COM6(b2Var, null), 1, null);
                                b2Var.a();
                                deviceDataHolder.setHookingDetected(Boolean.TRUE);
                                g1VarArr = new g1[2];
                                g1VarArr[z ? 1 : 0] = g1VarLaunch$default7;
                                g1VarArr[1] = g1VarLaunch$default8;
                                this.f27287a = null;
                                this.b = null;
                                this.f27288c = null;
                                this.f27289d = null;
                                this.f27290e = null;
                                this.f27292g = i2;
                                if (f.e(g1VarArr, this) != coroutineSingletons) {
                                    i6 = i4;
                                    this.f27292g = i6;
                                    a aVar = b2.z;
                                    if (b2Var.c(this.f27296k, this.f27297l, this.f27295j, this.f27294i, this) != coroutineSingletons) {
                                        Unit unit = Unit.f87273a;
                                        ref$ObjectRef9 = new Ref$ObjectRef();
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        f0 f0VarA = b2Var.a();
                                        this.f27287a = b2Var;
                                        this.b = unit;
                                        this.f27288c = ref$ObjectRef9;
                                        this.f27289d = ref$ObjectRef9;
                                        this.f27291f = jCurrentTimeMillis;
                                        this.f27292g = 6;
                                        objF = f0VarA.f(this);
                                        if (objF != coroutineSingletons) {
                                            ref$ObjectRef10 = ref$ObjectRef9;
                                            ref$ObjectRef9.f87429a = objF;
                                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                            location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                                            locationInfo_ = b2Var.f12940f.getLocationInfo_();
                                            dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                            if (locationInfo_ != null || (currentLocation_4 = locationInfo_.getCurrentLocation_()) == null || (latitude_2 = currentLocation_4.getLatitude_()) == null || (dF4 = w.f(latitude_2)) == null) {
                                                dDoubleValue2 = 0.0d;
                                            } else {
                                                dDoubleValue2 = dF4.doubleValue();
                                            }
                                            location.setLatitude(dDoubleValue2);
                                            locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                                            if (locationInfo_2 != null || (currentLocation_3 = locationInfo_2.getCurrentLocation_()) == null || (longitude_2 = currentLocation_3.getLongitude_()) == null || (dF3 = w.f(longitude_2)) == null) {
                                                dDoubleValue3 = 0.0d;
                                            } else {
                                                dDoubleValue3 = dF3.doubleValue();
                                            }
                                            location.setLongitude(dDoubleValue3);
                                            locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                                            if (locationInfo_3 != null) {
                                                zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                                            } else {
                                                zE = z ? 1 : 0;
                                            }
                                            location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                                            locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                                            if (locationInfo != null || (currentLocation_2 = locationInfo.getCurrentLocation_()) == null || (latitude_ = currentLocation_2.getLatitude_()) == null || (dF2 = w.f(latitude_)) == null) {
                                                dDoubleValue4 = 0.0d;
                                            } else {
                                                dDoubleValue4 = dF2.doubleValue();
                                            }
                                            location2.setLatitude(dDoubleValue4);
                                            locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                                            if (locationInfo2 != null && (currentLocation_ = locationInfo2.getCurrentLocation_()) != null && (longitude_ = currentLocation_.getLongitude_()) != null && (dF = w.f(longitude_)) != null) {
                                                dDoubleValue = dF.doubleValue();
                                            }
                                            location2.setLongitude(dDoubleValue);
                                            locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                                            if (locationInfo3 != null) {
                                                zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                                            } else {
                                                zE2 = z ? 1 : 0;
                                            }
                                            jsonParser = (JsonParser) b2Var.n.getF87262a();
                                            gson = b2Var.f12943i;
                                            if (gson == null) {
                                                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                                throw null;
                                            }
                                            asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                                            jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                                            gson2 = b2Var.f12943i;
                                            if (gson2 == null) {
                                                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                                throw null;
                                            }
                                            asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                                            fDistanceTo = location.distanceTo(location2);
                                            if ((fDistanceTo <= 500.0f || zE != zE2) && b2Var.h()) {
                                                o1 o1VarG2 = b2Var.g();
                                                String string4 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                                JsonObject jsonObject2 = new JsonObject();
                                                jsonObject2.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                                jsonObject2.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                                String string5 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                                if (zE != zE2) {
                                                    z = z2;
                                                }
                                                jsonObject2.addProperty(string5, Boolean.valueOf(z));
                                                jsonObject2.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                                jsonObject2.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                                o1VarG2.a(string4, jsonObject2);
                                            }
                                            if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled() && !e.J().isEmpty() && b2Var.h()) {
                                                o1 o1VarG3 = b2Var.g();
                                                String string6 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                                                JsonObject jsonObject3 = new JsonObject();
                                                jsonObject3.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                                                jsonObject3.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                                                o1VarG3.a(string6, jsonObject3);
                                            }
                                            return Unit.f87273a;
                                        }
                                    }
                                }
                            }
                        } else {
                            b2Var.w = r3;
                            concurrentHashMap = b2.D;
                            if (concurrentHashMap.isEmpty()) {
                                Collection collectionValues2 = concurrentHashMap.values();
                                Deobfuscator$devicefingerprint$Release.getString(-69593205691779L);
                                collectionValues2.getClass();
                                Ref$ObjectRef ref$ObjectRef14 = ref$ObjectRef2;
                                it = collectionValues2.iterator();
                                ref$ObjectRef7 = ref$ObjectRef14;
                                if (!it.hasNext()) {
                                    it.next().getClass();
                                    e.c();
                                    return null;
                                }
                                ref$ObjectRef2 = ref$ObjectRef7;
                            } else {
                                Deobfuscator$devicefingerprint$Release.getString(-70142961505667L);
                                Deobfuscator$devicefingerprint$Release.getString(-70220270916995L);
                            }
                            AdvertisingIdClient advertisingIdClient2 = b2Var.a().v.f12951a;
                            str = "";
                            advertisingIdClient2.b(true);
                            id = advertisingIdClient2.d().getId();
                            if (id != null) {
                                str = id;
                            }
                            deviceDataHolder.setAdvertisingID_(str);
                            deviceDataHolder.setLocationInfo_((LocationInfo) ref$ObjectRef2.f87429a);
                            z2 = true;
                            g1 g1VarLaunch$default9 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new LPT9(b2Var, null), 1, null);
                            g1 g1VarLaunch$default10 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new COM6(b2Var, null), 1, null);
                            b2Var.a();
                            deviceDataHolder.setHookingDetected(Boolean.TRUE);
                            g1VarArr = new g1[2];
                            g1VarArr[z ? 1 : 0] = g1VarLaunch$default9;
                            g1VarArr[1] = g1VarLaunch$default10;
                            this.f27287a = null;
                            this.b = null;
                            this.f27288c = null;
                            this.f27289d = null;
                            this.f27290e = null;
                            this.f27292g = i2;
                            if (f.e(g1VarArr, this) != coroutineSingletons) {
                                i6 = i4;
                                this.f27292g = i6;
                                a aVar2 = b2.z;
                                if (b2Var.c(this.f27296k, this.f27297l, this.f27295j, this.f27294i, this) != coroutineSingletons) {
                                    Unit unit2 = Unit.f87273a;
                                    ref$ObjectRef9 = new Ref$ObjectRef();
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    f0 f0VarA2 = b2Var.a();
                                    this.f27287a = b2Var;
                                    this.b = unit2;
                                    this.f27288c = ref$ObjectRef9;
                                    this.f27289d = ref$ObjectRef9;
                                    this.f27291f = jCurrentTimeMillis;
                                    this.f27292g = 6;
                                    objF = f0VarA2.f(this);
                                    if (objF != coroutineSingletons) {
                                        ref$ObjectRef10 = ref$ObjectRef9;
                                        ref$ObjectRef9.f87429a = objF;
                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                                        locationInfo_ = b2Var.f12940f.getLocationInfo_();
                                        dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                        if (locationInfo_ != null) {
                                            dDoubleValue2 = 0.0d;
                                        } else {
                                            dDoubleValue2 = 0.0d;
                                        }
                                        location.setLatitude(dDoubleValue2);
                                        locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                                        if (locationInfo_2 != null) {
                                            dDoubleValue3 = 0.0d;
                                        } else {
                                            dDoubleValue3 = 0.0d;
                                        }
                                        location.setLongitude(dDoubleValue3);
                                        locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                                        if (locationInfo_3 != null) {
                                            zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                                        } else {
                                            zE = z ? 1 : 0;
                                        }
                                        location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                                        locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                                        if (locationInfo != null) {
                                            dDoubleValue4 = 0.0d;
                                        } else {
                                            dDoubleValue4 = 0.0d;
                                        }
                                        location2.setLatitude(dDoubleValue4);
                                        locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                                        if (locationInfo2 != null) {
                                            dDoubleValue = dF.doubleValue();
                                        }
                                        location2.setLongitude(dDoubleValue);
                                        locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                                        if (locationInfo3 != null) {
                                            zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                                        } else {
                                            zE2 = z ? 1 : 0;
                                        }
                                        jsonParser = (JsonParser) b2Var.n.getF87262a();
                                        gson = b2Var.f12943i;
                                        if (gson == null) {
                                            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                            throw null;
                                        }
                                        asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                                        jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                                        gson2 = b2Var.f12943i;
                                        if (gson2 == null) {
                                            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                            throw null;
                                        }
                                        asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                                        fDistanceTo = location.distanceTo(location2);
                                        if (fDistanceTo <= 500.0f) {
                                            o1 o1VarG4 = b2Var.g();
                                            String string7 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                            JsonObject jsonObject4 = new JsonObject();
                                            jsonObject4.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                            jsonObject4.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                            String string8 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                            if (zE != zE2) {
                                                z = z2;
                                            }
                                            jsonObject4.addProperty(string8, Boolean.valueOf(z));
                                            jsonObject4.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                            jsonObject4.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                            o1VarG4.a(string7, jsonObject4);
                                        } else {
                                            o1 o1VarG5 = b2Var.g();
                                            String string9 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                            JsonObject jsonObject5 = new JsonObject();
                                            jsonObject5.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                            jsonObject5.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                            String string10 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                            if (zE != zE2) {
                                                z = z2;
                                            }
                                            jsonObject5.addProperty(string10, Boolean.valueOf(z));
                                            jsonObject5.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                            jsonObject5.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                            o1VarG5.a(string9, jsonObject5);
                                        }
                                        if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled()) {
                                            o1 o1VarG6 = b2Var.g();
                                            String string11 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                                            JsonObject jsonObject6 = new JsonObject();
                                            jsonObject6.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                                            jsonObject6.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                                            o1VarG6.a(string11, jsonObject6);
                                        }
                                        return Unit.f87273a;
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 1:
                    ref$ObjectRef3 = this.f27290e;
                    ref$ObjectRef2 = this.f27289d;
                    ref$ObjectRef4 = this.f27288c;
                    j2 = -76417908725123L;
                    ref$ObjectRef = (Ref$ObjectRef) this.b;
                    ref$BooleanRef = (Ref$BooleanRef) this.f27287a;
                    l.b(obj);
                    i2 = 4;
                    z = false;
                    i4 = 5;
                    i5 = 2;
                    deviceDataHolder.setMediaDrmId_((MediaDrmId) ref$ObjectRef3.f87429a);
                    deviceDataHolder.setHookingDetected(ref$BooleanRef.f87424a);
                    deviceDataHolder.setAppSetId((AppSetId) ref$ObjectRef.f87429a);
                    b2.z.getClass();
                    deviceDataHolder.setUserId_((String) a.c().f12928d);
                    deviceDataHolder.setFlow_((String) a.c().f12929e);
                    deviceDataHolder.setSessionId_(this.f27294i);
                    deviceDataHolder.setPackageManagerInfo_((PackageManagerInfo) ref$ObjectRef4.f87429a);
                    uVar = this.f27295j;
                    if (uVar != null) {
                        deviceDataHolder.setCId(uVar.f91097a);
                        deviceDataHolder.setNce(uVar.b);
                        deviceDataHolder.setPnh(uVar.f91098c);
                        ref$ObjectRef5 = null;
                    } else {
                        ref$ObjectRef5 = null;
                        deviceDataHolder.setCId(null);
                        deviceDataHolder.setNce(null);
                        deviceDataHolder.setPnh(null);
                    }
                    g1Var = b2Var.w;
                    r3 = ref$ObjectRef5;
                    if (g1Var != null) {
                        this.f27287a = ref$ObjectRef2;
                        this.b = ref$ObjectRef5;
                        this.f27288c = ref$ObjectRef5;
                        this.f27289d = ref$ObjectRef5;
                        this.f27290e = ref$ObjectRef5;
                        this.f27292g = i5;
                        if (g1Var.M(this) != coroutineSingletons) {
                            ref$ObjectRef6 = ref$ObjectRef2;
                            ref$ObjectRef8 = ref$ObjectRef5;
                            ref$ObjectRef2 = ref$ObjectRef6;
                            r3 = ref$ObjectRef8;
                            b2Var.w = r3;
                            concurrentHashMap = b2.D;
                            if (concurrentHashMap.isEmpty()) {
                                Collection collectionValues3 = concurrentHashMap.values();
                                Deobfuscator$devicefingerprint$Release.getString(-69593205691779L);
                                collectionValues3.getClass();
                                Ref$ObjectRef ref$ObjectRef15 = ref$ObjectRef2;
                                it = collectionValues3.iterator();
                                ref$ObjectRef7 = ref$ObjectRef15;
                                if (!it.hasNext()) {
                                    it.next().getClass();
                                    e.c();
                                    return null;
                                }
                                ref$ObjectRef2 = ref$ObjectRef7;
                            } else {
                                Deobfuscator$devicefingerprint$Release.getString(-70142961505667L);
                                Deobfuscator$devicefingerprint$Release.getString(-70220270916995L);
                            }
                            AdvertisingIdClient advertisingIdClient3 = b2Var.a().v.f12951a;
                            str = "";
                            advertisingIdClient3.b(true);
                            id = advertisingIdClient3.d().getId();
                            if (id != null) {
                                str = id;
                            }
                            deviceDataHolder.setAdvertisingID_(str);
                            deviceDataHolder.setLocationInfo_((LocationInfo) ref$ObjectRef2.f87429a);
                            z2 = true;
                            g1 g1VarLaunch$default11 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new LPT9(b2Var, null), 1, null);
                            g1 g1VarLaunch$default12 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new COM6(b2Var, null), 1, null);
                            b2Var.a();
                            deviceDataHolder.setHookingDetected(Boolean.TRUE);
                            g1VarArr = new g1[2];
                            g1VarArr[z ? 1 : 0] = g1VarLaunch$default11;
                            g1VarArr[1] = g1VarLaunch$default12;
                            this.f27287a = null;
                            this.b = null;
                            this.f27288c = null;
                            this.f27289d = null;
                            this.f27290e = null;
                            this.f27292g = i2;
                            if (f.e(g1VarArr, this) != coroutineSingletons) {
                                i6 = i4;
                                this.f27292g = i6;
                                a aVar3 = b2.z;
                                if (b2Var.c(this.f27296k, this.f27297l, this.f27295j, this.f27294i, this) != coroutineSingletons) {
                                    Unit unit3 = Unit.f87273a;
                                    ref$ObjectRef9 = new Ref$ObjectRef();
                                    jCurrentTimeMillis = System.currentTimeMillis();
                                    f0 f0VarA3 = b2Var.a();
                                    this.f27287a = b2Var;
                                    this.b = unit3;
                                    this.f27288c = ref$ObjectRef9;
                                    this.f27289d = ref$ObjectRef9;
                                    this.f27291f = jCurrentTimeMillis;
                                    this.f27292g = 6;
                                    objF = f0VarA3.f(this);
                                    if (objF != coroutineSingletons) {
                                        ref$ObjectRef10 = ref$ObjectRef9;
                                        ref$ObjectRef9.f87429a = objF;
                                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                                        locationInfo_ = b2Var.f12940f.getLocationInfo_();
                                        dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                        if (locationInfo_ != null) {
                                            dDoubleValue2 = 0.0d;
                                        } else {
                                            dDoubleValue2 = 0.0d;
                                        }
                                        location.setLatitude(dDoubleValue2);
                                        locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                                        if (locationInfo_2 != null) {
                                            dDoubleValue3 = 0.0d;
                                        } else {
                                            dDoubleValue3 = 0.0d;
                                        }
                                        location.setLongitude(dDoubleValue3);
                                        locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                                        if (locationInfo_3 != null) {
                                            zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                                        } else {
                                            zE = z ? 1 : 0;
                                        }
                                        location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                                        locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                                        if (locationInfo != null) {
                                            dDoubleValue4 = 0.0d;
                                        } else {
                                            dDoubleValue4 = 0.0d;
                                        }
                                        location2.setLatitude(dDoubleValue4);
                                        locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                                        if (locationInfo2 != null) {
                                            dDoubleValue = dF.doubleValue();
                                        }
                                        location2.setLongitude(dDoubleValue);
                                        locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                                        if (locationInfo3 != null) {
                                            zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                                        } else {
                                            zE2 = z ? 1 : 0;
                                        }
                                        jsonParser = (JsonParser) b2Var.n.getF87262a();
                                        gson = b2Var.f12943i;
                                        if (gson == null) {
                                            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                            throw null;
                                        }
                                        asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                                        jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                                        gson2 = b2Var.f12943i;
                                        if (gson2 == null) {
                                            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                            throw null;
                                        }
                                        asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                                        fDistanceTo = location.distanceTo(location2);
                                        if (fDistanceTo <= 500.0f) {
                                            o1 o1VarG7 = b2Var.g();
                                            String string12 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                            JsonObject jsonObject7 = new JsonObject();
                                            jsonObject7.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                            jsonObject7.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                            String string13 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                            if (zE != zE2) {
                                                z = z2;
                                            }
                                            jsonObject7.addProperty(string13, Boolean.valueOf(z));
                                            jsonObject7.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                            jsonObject7.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                            o1VarG7.a(string12, jsonObject7);
                                        } else {
                                            o1 o1VarG8 = b2Var.g();
                                            String string14 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                            JsonObject jsonObject8 = new JsonObject();
                                            jsonObject8.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                            jsonObject8.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                            String string15 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                            if (zE != zE2) {
                                                z = z2;
                                            }
                                            jsonObject8.addProperty(string15, Boolean.valueOf(z));
                                            jsonObject8.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                            jsonObject8.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                            o1VarG8.a(string14, jsonObject8);
                                        }
                                        if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled()) {
                                            o1 o1VarG9 = b2Var.g();
                                            String string16 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                                            JsonObject jsonObject9 = new JsonObject();
                                            jsonObject9.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                                            jsonObject9.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                                            o1VarG9.a(string16, jsonObject9);
                                        }
                                        return Unit.f87273a;
                                    }
                                }
                            }
                        }
                    } else {
                        b2Var.w = r3;
                        concurrentHashMap = b2.D;
                        if (concurrentHashMap.isEmpty()) {
                            Collection collectionValues4 = concurrentHashMap.values();
                            Deobfuscator$devicefingerprint$Release.getString(-69593205691779L);
                            collectionValues4.getClass();
                            Ref$ObjectRef ref$ObjectRef16 = ref$ObjectRef2;
                            it = collectionValues4.iterator();
                            ref$ObjectRef7 = ref$ObjectRef16;
                            if (!it.hasNext()) {
                                it.next().getClass();
                                e.c();
                                return null;
                            }
                            ref$ObjectRef2 = ref$ObjectRef7;
                        } else {
                            Deobfuscator$devicefingerprint$Release.getString(-70142961505667L);
                            Deobfuscator$devicefingerprint$Release.getString(-70220270916995L);
                        }
                        AdvertisingIdClient advertisingIdClient4 = b2Var.a().v.f12951a;
                        str = "";
                        advertisingIdClient4.b(true);
                        id = advertisingIdClient4.d().getId();
                        if (id != null) {
                            str = id;
                        }
                        deviceDataHolder.setAdvertisingID_(str);
                        deviceDataHolder.setLocationInfo_((LocationInfo) ref$ObjectRef2.f87429a);
                        z2 = true;
                        g1 g1VarLaunch$default13 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new LPT9(b2Var, null), 1, null);
                        g1 g1VarLaunch$default14 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new COM6(b2Var, null), 1, null);
                        b2Var.a();
                        deviceDataHolder.setHookingDetected(Boolean.TRUE);
                        g1VarArr = new g1[2];
                        g1VarArr[z ? 1 : 0] = g1VarLaunch$default13;
                        g1VarArr[1] = g1VarLaunch$default14;
                        this.f27287a = null;
                        this.b = null;
                        this.f27288c = null;
                        this.f27289d = null;
                        this.f27290e = null;
                        this.f27292g = i2;
                        if (f.e(g1VarArr, this) != coroutineSingletons) {
                            i6 = i4;
                            this.f27292g = i6;
                            a aVar4 = b2.z;
                            if (b2Var.c(this.f27296k, this.f27297l, this.f27295j, this.f27294i, this) != coroutineSingletons) {
                                Unit unit4 = Unit.f87273a;
                                ref$ObjectRef9 = new Ref$ObjectRef();
                                jCurrentTimeMillis = System.currentTimeMillis();
                                f0 f0VarA4 = b2Var.a();
                                this.f27287a = b2Var;
                                this.b = unit4;
                                this.f27288c = ref$ObjectRef9;
                                this.f27289d = ref$ObjectRef9;
                                this.f27291f = jCurrentTimeMillis;
                                this.f27292g = 6;
                                objF = f0VarA4.f(this);
                                if (objF != coroutineSingletons) {
                                    ref$ObjectRef10 = ref$ObjectRef9;
                                    ref$ObjectRef9.f87429a = objF;
                                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                                    locationInfo_ = b2Var.f12940f.getLocationInfo_();
                                    dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                    if (locationInfo_ != null) {
                                        dDoubleValue2 = 0.0d;
                                    } else {
                                        dDoubleValue2 = 0.0d;
                                    }
                                    location.setLatitude(dDoubleValue2);
                                    locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                                    if (locationInfo_2 != null) {
                                        dDoubleValue3 = 0.0d;
                                    } else {
                                        dDoubleValue3 = 0.0d;
                                    }
                                    location.setLongitude(dDoubleValue3);
                                    locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                                    if (locationInfo_3 != null) {
                                        zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                                    } else {
                                        zE = z ? 1 : 0;
                                    }
                                    location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                                    locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                                    if (locationInfo != null) {
                                        dDoubleValue4 = 0.0d;
                                    } else {
                                        dDoubleValue4 = 0.0d;
                                    }
                                    location2.setLatitude(dDoubleValue4);
                                    locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                                    if (locationInfo2 != null) {
                                        dDoubleValue = dF.doubleValue();
                                    }
                                    location2.setLongitude(dDoubleValue);
                                    locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                                    if (locationInfo3 != null) {
                                        zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                                    } else {
                                        zE2 = z ? 1 : 0;
                                    }
                                    jsonParser = (JsonParser) b2Var.n.getF87262a();
                                    gson = b2Var.f12943i;
                                    if (gson == null) {
                                        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                        throw null;
                                    }
                                    asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                                    jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                                    gson2 = b2Var.f12943i;
                                    if (gson2 == null) {
                                        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                        throw null;
                                    }
                                    asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                                    fDistanceTo = location.distanceTo(location2);
                                    if (fDistanceTo <= 500.0f) {
                                        o1 o1VarG10 = b2Var.g();
                                        String string17 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                        JsonObject jsonObject10 = new JsonObject();
                                        jsonObject10.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                        jsonObject10.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                        String string18 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                        if (zE != zE2) {
                                            z = z2;
                                        }
                                        jsonObject10.addProperty(string18, Boolean.valueOf(z));
                                        jsonObject10.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                        jsonObject10.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                        o1VarG10.a(string17, jsonObject10);
                                    } else {
                                        o1 o1VarG11 = b2Var.g();
                                        String string19 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                        JsonObject jsonObject11 = new JsonObject();
                                        jsonObject11.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                        jsonObject11.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                        String string110 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                        if (zE != zE2) {
                                            z = z2;
                                        }
                                        jsonObject11.addProperty(string110, Boolean.valueOf(z));
                                        jsonObject11.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                        jsonObject11.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                        o1VarG11.a(string19, jsonObject11);
                                    }
                                    if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled()) {
                                        o1 o1VarG12 = b2Var.g();
                                        String string111 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                                        JsonObject jsonObject12 = new JsonObject();
                                        jsonObject12.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                                        jsonObject12.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                                        o1VarG12.a(string111, jsonObject12);
                                    }
                                    return Unit.f87273a;
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 2:
                    ref$ObjectRef6 = (Ref$ObjectRef) this.f27287a;
                    l.b(obj);
                    ref$ObjectRef8 = null;
                    i2 = 4;
                    j2 = -76417908725123L;
                    z = false;
                    i4 = 5;
                    ref$ObjectRef2 = ref$ObjectRef6;
                    r3 = ref$ObjectRef8;
                    b2Var.w = r3;
                    concurrentHashMap = b2.D;
                    if (concurrentHashMap.isEmpty()) {
                        Collection collectionValues5 = concurrentHashMap.values();
                        Deobfuscator$devicefingerprint$Release.getString(-69593205691779L);
                        collectionValues5.getClass();
                        Ref$ObjectRef ref$ObjectRef17 = ref$ObjectRef2;
                        it = collectionValues5.iterator();
                        ref$ObjectRef7 = ref$ObjectRef17;
                        if (!it.hasNext()) {
                            it.next().getClass();
                            e.c();
                            return null;
                        }
                        ref$ObjectRef2 = ref$ObjectRef7;
                    } else {
                        Deobfuscator$devicefingerprint$Release.getString(-70142961505667L);
                        Deobfuscator$devicefingerprint$Release.getString(-70220270916995L);
                    }
                    AdvertisingIdClient advertisingIdClient5 = b2Var.a().v.f12951a;
                    str = "";
                    advertisingIdClient5.b(true);
                    id = advertisingIdClient5.d().getId();
                    if (id != null) {
                        str = id;
                    }
                    deviceDataHolder.setAdvertisingID_(str);
                    deviceDataHolder.setLocationInfo_((LocationInfo) ref$ObjectRef2.f87429a);
                    z2 = true;
                    g1 g1VarLaunch$default15 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new LPT9(b2Var, null), 1, null);
                    g1 g1VarLaunch$default16 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new COM6(b2Var, null), 1, null);
                    b2Var.a();
                    deviceDataHolder.setHookingDetected(Boolean.TRUE);
                    g1VarArr = new g1[2];
                    g1VarArr[z ? 1 : 0] = g1VarLaunch$default15;
                    g1VarArr[1] = g1VarLaunch$default16;
                    this.f27287a = null;
                    this.b = null;
                    this.f27288c = null;
                    this.f27289d = null;
                    this.f27290e = null;
                    this.f27292g = i2;
                    if (f.e(g1VarArr, this) != coroutineSingletons) {
                        i6 = i4;
                        this.f27292g = i6;
                        a aVar5 = b2.z;
                        if (b2Var.c(this.f27296k, this.f27297l, this.f27295j, this.f27294i, this) != coroutineSingletons) {
                            Unit unit5 = Unit.f87273a;
                            ref$ObjectRef9 = new Ref$ObjectRef();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            f0 f0VarA5 = b2Var.a();
                            this.f27287a = b2Var;
                            this.b = unit5;
                            this.f27288c = ref$ObjectRef9;
                            this.f27289d = ref$ObjectRef9;
                            this.f27291f = jCurrentTimeMillis;
                            this.f27292g = 6;
                            objF = f0VarA5.f(this);
                            if (objF != coroutineSingletons) {
                                ref$ObjectRef10 = ref$ObjectRef9;
                                ref$ObjectRef9.f87429a = objF;
                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                                locationInfo_ = b2Var.f12940f.getLocationInfo_();
                                dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                if (locationInfo_ != null) {
                                    dDoubleValue2 = 0.0d;
                                } else {
                                    dDoubleValue2 = 0.0d;
                                }
                                location.setLatitude(dDoubleValue2);
                                locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                                if (locationInfo_2 != null) {
                                    dDoubleValue3 = 0.0d;
                                } else {
                                    dDoubleValue3 = 0.0d;
                                }
                                location.setLongitude(dDoubleValue3);
                                locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                                if (locationInfo_3 != null) {
                                    zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                                } else {
                                    zE = z ? 1 : 0;
                                }
                                location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                                locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                                if (locationInfo != null) {
                                    dDoubleValue4 = 0.0d;
                                } else {
                                    dDoubleValue4 = 0.0d;
                                }
                                location2.setLatitude(dDoubleValue4);
                                locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                                if (locationInfo2 != null) {
                                    dDoubleValue = dF.doubleValue();
                                }
                                location2.setLongitude(dDoubleValue);
                                locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                                if (locationInfo3 != null) {
                                    zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                                } else {
                                    zE2 = z ? 1 : 0;
                                }
                                jsonParser = (JsonParser) b2Var.n.getF87262a();
                                gson = b2Var.f12943i;
                                if (gson == null) {
                                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                    throw null;
                                }
                                asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                                jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                                gson2 = b2Var.f12943i;
                                if (gson2 == null) {
                                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                    throw null;
                                }
                                asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                                fDistanceTo = location.distanceTo(location2);
                                if (fDistanceTo <= 500.0f) {
                                    o1 o1VarG13 = b2Var.g();
                                    String string112 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                    JsonObject jsonObject13 = new JsonObject();
                                    jsonObject13.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                    jsonObject13.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                    String string113 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                    if (zE != zE2) {
                                        z = z2;
                                    }
                                    jsonObject13.addProperty(string113, Boolean.valueOf(z));
                                    jsonObject13.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                    jsonObject13.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                    o1VarG13.a(string112, jsonObject13);
                                } else {
                                    o1 o1VarG14 = b2Var.g();
                                    String string114 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                    JsonObject jsonObject14 = new JsonObject();
                                    jsonObject14.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                    jsonObject14.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                    String string115 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                    if (zE != zE2) {
                                        z = z2;
                                    }
                                    jsonObject14.addProperty(string115, Boolean.valueOf(z));
                                    jsonObject14.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                    jsonObject14.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                    o1VarG14.a(string114, jsonObject14);
                                }
                                if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled()) {
                                    o1 o1VarG15 = b2Var.g();
                                    String string116 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                                    JsonObject jsonObject15 = new JsonObject();
                                    jsonObject15.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                                    jsonObject15.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                                    o1VarG15.a(string116, jsonObject15);
                                }
                                return Unit.f87273a;
                            }
                        }
                    }
                    return coroutineSingletons;
                case 3:
                    androidx.activity.a.z(this.f27290e);
                    if (this.f27289d != null) {
                        e.c();
                        return null;
                    }
                    it = (Iterator) this.f27288c;
                    Ref$ObjectRef ref$ObjectRef18 = (Ref$ObjectRef) this.f27287a;
                    try {
                        l.b(obj);
                        obj2 = obj;
                    } catch (Throwable th2) {
                        ExceptionSafeExecutorKt.logError(th2);
                        obj2 = null;
                    }
                    androidx.activity.a.z(obj2);
                    ref$ObjectRef7 = ref$ObjectRef18;
                    i2 = 4;
                    j2 = -76417908725123L;
                    z = false;
                    i4 = 5;
                    if (!it.hasNext()) {
                        it.next().getClass();
                        e.c();
                        return null;
                    }
                    ref$ObjectRef2 = ref$ObjectRef7;
                    AdvertisingIdClient advertisingIdClient6 = b2Var.a().v.f12951a;
                    str = "";
                    advertisingIdClient6.b(true);
                    id = advertisingIdClient6.d().getId();
                    if (id != null) {
                        str = id;
                    }
                    deviceDataHolder.setAdvertisingID_(str);
                    deviceDataHolder.setLocationInfo_((LocationInfo) ref$ObjectRef2.f87429a);
                    z2 = true;
                    g1 g1VarLaunch$default17 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new LPT9(b2Var, null), 1, null);
                    g1 g1VarLaunch$default18 = IOCoroutineDispatcher.launch$default(b2Var.b(), null, new COM6(b2Var, null), 1, null);
                    b2Var.a();
                    deviceDataHolder.setHookingDetected(Boolean.TRUE);
                    g1VarArr = new g1[2];
                    g1VarArr[z ? 1 : 0] = g1VarLaunch$default17;
                    g1VarArr[1] = g1VarLaunch$default18;
                    this.f27287a = null;
                    this.b = null;
                    this.f27288c = null;
                    this.f27289d = null;
                    this.f27290e = null;
                    this.f27292g = i2;
                    if (f.e(g1VarArr, this) != coroutineSingletons) {
                        i6 = i4;
                        this.f27292g = i6;
                        a aVar6 = b2.z;
                        if (b2Var.c(this.f27296k, this.f27297l, this.f27295j, this.f27294i, this) != coroutineSingletons) {
                            Unit unit6 = Unit.f87273a;
                            ref$ObjectRef9 = new Ref$ObjectRef();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            f0 f0VarA6 = b2Var.a();
                            this.f27287a = b2Var;
                            this.b = unit6;
                            this.f27288c = ref$ObjectRef9;
                            this.f27289d = ref$ObjectRef9;
                            this.f27291f = jCurrentTimeMillis;
                            this.f27292g = 6;
                            objF = f0VarA6.f(this);
                            if (objF != coroutineSingletons) {
                                ref$ObjectRef10 = ref$ObjectRef9;
                                ref$ObjectRef9.f87429a = objF;
                                jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                                locationInfo_ = b2Var.f12940f.getLocationInfo_();
                                dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                if (locationInfo_ != null) {
                                    dDoubleValue2 = 0.0d;
                                } else {
                                    dDoubleValue2 = 0.0d;
                                }
                                location.setLatitude(dDoubleValue2);
                                locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                                if (locationInfo_2 != null) {
                                    dDoubleValue3 = 0.0d;
                                } else {
                                    dDoubleValue3 = 0.0d;
                                }
                                location.setLongitude(dDoubleValue3);
                                locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                                if (locationInfo_3 != null) {
                                    zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                                } else {
                                    zE = z ? 1 : 0;
                                }
                                location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                                locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                                if (locationInfo != null) {
                                    dDoubleValue4 = 0.0d;
                                } else {
                                    dDoubleValue4 = 0.0d;
                                }
                                location2.setLatitude(dDoubleValue4);
                                locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                                if (locationInfo2 != null) {
                                    dDoubleValue = dF.doubleValue();
                                }
                                location2.setLongitude(dDoubleValue);
                                locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                                if (locationInfo3 != null) {
                                    zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                                } else {
                                    zE2 = z ? 1 : 0;
                                }
                                jsonParser = (JsonParser) b2Var.n.getF87262a();
                                gson = b2Var.f12943i;
                                if (gson == null) {
                                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                    throw null;
                                }
                                asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                                jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                                gson2 = b2Var.f12943i;
                                if (gson2 == null) {
                                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                    throw null;
                                }
                                asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                                fDistanceTo = location.distanceTo(location2);
                                if (fDistanceTo <= 500.0f) {
                                    o1 o1VarG16 = b2Var.g();
                                    String string117 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                    JsonObject jsonObject16 = new JsonObject();
                                    jsonObject16.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                    jsonObject16.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                    String string118 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                    if (zE != zE2) {
                                        z = z2;
                                    }
                                    jsonObject16.addProperty(string118, Boolean.valueOf(z));
                                    jsonObject16.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                    jsonObject16.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                    o1VarG16.a(string117, jsonObject16);
                                } else {
                                    o1 o1VarG17 = b2Var.g();
                                    String string119 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                    JsonObject jsonObject17 = new JsonObject();
                                    jsonObject17.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                    jsonObject17.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                    String string1110 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                    if (zE != zE2) {
                                        z = z2;
                                    }
                                    jsonObject17.addProperty(string1110, Boolean.valueOf(z));
                                    jsonObject17.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                    jsonObject17.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                    o1VarG17.a(string119, jsonObject17);
                                }
                                if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled()) {
                                    o1 o1VarG18 = b2Var.g();
                                    String string1111 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                                    JsonObject jsonObject18 = new JsonObject();
                                    jsonObject18.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                                    jsonObject18.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                                    o1VarG18.a(string1111, jsonObject18);
                                }
                                return Unit.f87273a;
                            }
                        }
                    }
                    return coroutineSingletons;
                case 4:
                    l.b(obj);
                    z2 = true;
                    i6 = 5;
                    j2 = -76417908725123L;
                    z = false;
                    this.f27292g = i6;
                    a aVar7 = b2.z;
                    if (b2Var.c(this.f27296k, this.f27297l, this.f27295j, this.f27294i, this) != coroutineSingletons) {
                        Unit unit7 = Unit.f87273a;
                        ref$ObjectRef9 = new Ref$ObjectRef();
                        jCurrentTimeMillis = System.currentTimeMillis();
                        f0 f0VarA7 = b2Var.a();
                        this.f27287a = b2Var;
                        this.b = unit7;
                        this.f27288c = ref$ObjectRef9;
                        this.f27289d = ref$ObjectRef9;
                        this.f27291f = jCurrentTimeMillis;
                        this.f27292g = 6;
                        objF = f0VarA7.f(this);
                        if (objF != coroutineSingletons) {
                            ref$ObjectRef10 = ref$ObjectRef9;
                            ref$ObjectRef9.f87429a = objF;
                            jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                            locationInfo_ = b2Var.f12940f.getLocationInfo_();
                            dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                            if (locationInfo_ != null) {
                                dDoubleValue2 = 0.0d;
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            location.setLatitude(dDoubleValue2);
                            locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                            if (locationInfo_2 != null) {
                                dDoubleValue3 = 0.0d;
                            } else {
                                dDoubleValue3 = 0.0d;
                            }
                            location.setLongitude(dDoubleValue3);
                            locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                            if (locationInfo_3 != null) {
                                zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                            } else {
                                zE = z ? 1 : 0;
                            }
                            location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                            locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                            if (locationInfo != null) {
                                dDoubleValue4 = 0.0d;
                            } else {
                                dDoubleValue4 = 0.0d;
                            }
                            location2.setLatitude(dDoubleValue4);
                            locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                            if (locationInfo2 != null) {
                                dDoubleValue = dF.doubleValue();
                            }
                            location2.setLongitude(dDoubleValue);
                            locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                            if (locationInfo3 != null) {
                                zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                            } else {
                                zE2 = z ? 1 : 0;
                            }
                            jsonParser = (JsonParser) b2Var.n.getF87262a();
                            gson = b2Var.f12943i;
                            if (gson == null) {
                                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                throw null;
                            }
                            asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                            jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                            gson2 = b2Var.f12943i;
                            if (gson2 == null) {
                                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                                throw null;
                            }
                            asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                            fDistanceTo = location.distanceTo(location2);
                            if (fDistanceTo <= 500.0f) {
                                o1 o1VarG19 = b2Var.g();
                                String string1112 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                JsonObject jsonObject19 = new JsonObject();
                                jsonObject19.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                jsonObject19.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                String string1113 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                if (zE != zE2) {
                                    z = z2;
                                }
                                jsonObject19.addProperty(string1113, Boolean.valueOf(z));
                                jsonObject19.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                jsonObject19.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                o1VarG19.a(string1112, jsonObject19);
                            } else {
                                o1 o1VarG110 = b2Var.g();
                                String string1114 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                                JsonObject jsonObject110 = new JsonObject();
                                jsonObject110.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                                jsonObject110.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                                String string1115 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                                if (zE != zE2) {
                                    z = z2;
                                }
                                jsonObject110.addProperty(string1115, Boolean.valueOf(z));
                                jsonObject110.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                                jsonObject110.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                                o1VarG110.a(string1114, jsonObject110);
                            }
                            if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled()) {
                                o1 o1VarG111 = b2Var.g();
                                String string1116 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                                JsonObject jsonObject111 = new JsonObject();
                                jsonObject111.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                                jsonObject111.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                                o1VarG111.a(string1116, jsonObject111);
                            }
                            return Unit.f87273a;
                        }
                    }
                    return coroutineSingletons;
                case 5:
                    l.b(obj);
                    z2 = true;
                    j2 = -76417908725123L;
                    z = false;
                    Unit unit8 = Unit.f87273a;
                    ref$ObjectRef9 = new Ref$ObjectRef();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    f0 f0VarA8 = b2Var.a();
                    this.f27287a = b2Var;
                    this.b = unit8;
                    this.f27288c = ref$ObjectRef9;
                    this.f27289d = ref$ObjectRef9;
                    this.f27291f = jCurrentTimeMillis;
                    this.f27292g = 6;
                    objF = f0VarA8.f(this);
                    if (objF != coroutineSingletons) {
                        ref$ObjectRef10 = ref$ObjectRef9;
                        ref$ObjectRef9.f87429a = objF;
                        jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                        locationInfo_ = b2Var.f12940f.getLocationInfo_();
                        dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        if (locationInfo_ != null) {
                            dDoubleValue2 = 0.0d;
                        } else {
                            dDoubleValue2 = 0.0d;
                        }
                        location.setLatitude(dDoubleValue2);
                        locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                        if (locationInfo_2 != null) {
                            dDoubleValue3 = 0.0d;
                        } else {
                            dDoubleValue3 = 0.0d;
                        }
                        location.setLongitude(dDoubleValue3);
                        locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                        if (locationInfo_3 != null) {
                            zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                        } else {
                            zE = z ? 1 : 0;
                        }
                        location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                        locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                        if (locationInfo != null) {
                            dDoubleValue4 = 0.0d;
                        } else {
                            dDoubleValue4 = 0.0d;
                        }
                        location2.setLatitude(dDoubleValue4);
                        locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                        if (locationInfo2 != null) {
                            dDoubleValue = dF.doubleValue();
                        }
                        location2.setLongitude(dDoubleValue);
                        locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                        if (locationInfo3 != null) {
                            zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                        } else {
                            zE2 = z ? 1 : 0;
                        }
                        jsonParser = (JsonParser) b2Var.n.getF87262a();
                        gson = b2Var.f12943i;
                        if (gson == null) {
                            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                            throw null;
                        }
                        asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                        jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                        gson2 = b2Var.f12943i;
                        if (gson2 == null) {
                            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                            throw null;
                        }
                        asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                        fDistanceTo = location.distanceTo(location2);
                        if (fDistanceTo <= 500.0f) {
                            o1 o1VarG112 = b2Var.g();
                            String string1117 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                            JsonObject jsonObject112 = new JsonObject();
                            jsonObject112.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                            jsonObject112.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                            String string1118 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                            if (zE != zE2) {
                                z = z2;
                            }
                            jsonObject112.addProperty(string1118, Boolean.valueOf(z));
                            jsonObject112.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                            jsonObject112.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                            o1VarG112.a(string1117, jsonObject112);
                        } else {
                            o1 o1VarG113 = b2Var.g();
                            String string1119 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                            JsonObject jsonObject113 = new JsonObject();
                            jsonObject113.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                            jsonObject113.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                            String string11110 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                            if (zE != zE2) {
                                z = z2;
                            }
                            jsonObject113.addProperty(string11110, Boolean.valueOf(z));
                            jsonObject113.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                            jsonObject113.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                            o1VarG113.a(string1119, jsonObject113);
                        }
                        if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled()) {
                            o1 o1VarG114 = b2Var.g();
                            String string11111 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                            JsonObject jsonObject114 = new JsonObject();
                            jsonObject114.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                            jsonObject114.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                            o1VarG114.a(string11111, jsonObject114);
                        }
                        return Unit.f87273a;
                    }
                    return coroutineSingletons;
                case 6:
                    long j3 = this.f27291f;
                    ref$ObjectRef9 = this.f27289d;
                    Ref$ObjectRef ref$ObjectRef19 = this.f27288c;
                    b2 b2Var2 = (b2) this.f27287a;
                    l.b(obj);
                    ref$ObjectRef10 = ref$ObjectRef19;
                    z2 = true;
                    j2 = -76417908725123L;
                    z = false;
                    objF = obj;
                    b2Var = b2Var2;
                    jCurrentTimeMillis = j3;
                    ref$ObjectRef9.f87429a = objF;
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    location = new Location(Deobfuscator$devicefingerprint$Release.getString(-70293285361027L));
                    locationInfo_ = b2Var.f12940f.getLocationInfo_();
                    dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                    if (locationInfo_ != null) {
                        dDoubleValue2 = 0.0d;
                    } else {
                        dDoubleValue2 = 0.0d;
                    }
                    location.setLatitude(dDoubleValue2);
                    locationInfo_2 = b2Var.f12940f.getLocationInfo_();
                    if (locationInfo_2 != null) {
                        dDoubleValue3 = 0.0d;
                    } else {
                        dDoubleValue3 = 0.0d;
                    }
                    location.setLongitude(dDoubleValue3);
                    locationInfo_3 = b2Var.f12940f.getLocationInfo_();
                    if (locationInfo_3 != null) {
                        zE = Intrinsics.e(locationInfo_3.getIsMockGPS_(), Boolean.TRUE);
                    } else {
                        zE = z ? 1 : 0;
                    }
                    location2 = new Location(Deobfuscator$devicefingerprint$Release.getString(-70301875295619L));
                    locationInfo = (LocationInfo) ref$ObjectRef10.f87429a;
                    if (locationInfo != null) {
                        dDoubleValue4 = 0.0d;
                    } else {
                        dDoubleValue4 = 0.0d;
                    }
                    location2.setLatitude(dDoubleValue4);
                    locationInfo2 = (LocationInfo) ref$ObjectRef10.f87429a;
                    if (locationInfo2 != null) {
                        dDoubleValue = dF.doubleValue();
                    }
                    location2.setLongitude(dDoubleValue);
                    locationInfo3 = (LocationInfo) ref$ObjectRef10.f87429a;
                    if (locationInfo3 != null) {
                        zE2 = Intrinsics.e(locationInfo3.getIsMockGPS_(), Boolean.TRUE);
                    } else {
                        zE2 = z ? 1 : 0;
                    }
                    jsonParser = (JsonParser) b2Var.n.getF87262a();
                    gson = b2Var.f12943i;
                    if (gson == null) {
                        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                        throw null;
                    }
                    asJsonObject = jsonParser.parse(GsonInstrumentation.toJson(gson, ref$ObjectRef10.f87429a)).getAsJsonObject();
                    jsonParser2 = (JsonParser) b2Var.n.getF87262a();
                    gson2 = b2Var.f12943i;
                    if (gson2 == null) {
                        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(j2));
                        throw null;
                    }
                    asJsonObject2 = jsonParser2.parse(GsonInstrumentation.toJson(gson2, b2Var.f12940f.getLocationInfo_())).getAsJsonObject();
                    fDistanceTo = location.distanceTo(location2);
                    if (fDistanceTo <= 500.0f) {
                        o1 o1VarG115 = b2Var.g();
                        String string11112 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                        JsonObject jsonObject115 = new JsonObject();
                        jsonObject115.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                        jsonObject115.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                        String string11113 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                        if (zE != zE2) {
                            z = z2;
                        }
                        jsonObject115.addProperty(string11113, Boolean.valueOf(z));
                        jsonObject115.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                        jsonObject115.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                        o1VarG115.a(string11112, jsonObject115);
                    } else {
                        o1 o1VarG116 = b2Var.g();
                        String string11114 = Deobfuscator$devicefingerprint$Release.getString(-70310465230211L);
                        JsonObject jsonObject116 = new JsonObject();
                        jsonObject116.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70439314249091L), new Long(jCurrentTimeMillis2));
                        jsonObject116.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70533803529603L), new Float(fDistanceTo));
                        String string11115 = Deobfuscator$devicefingerprint$Release.getString(-70623997842819L);
                        if (zE != zE2) {
                            z = z2;
                        }
                        jsonObject116.addProperty(string11115, Boolean.valueOf(z));
                        jsonObject116.add(Deobfuscator$devicefingerprint$Release.getString(-70731372025219L), asJsonObject);
                        jsonObject116.add(Deobfuscator$devicefingerprint$Release.getString(-70804386469251L), asJsonObject2);
                        o1VarG116.a(string11114, jsonObject116);
                    }
                    if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getNtz().getEnabled()) {
                        o1 o1VarG117 = b2Var.g();
                        String string11116 = Deobfuscator$devicefingerprint$Release.getString(-70860221044099L);
                        JsonObject jsonObject117 = new JsonObject();
                        jsonObject117.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70903170717059L), (String) CollectionsKt.firstOrNull(e.J()));
                        jsonObject117.addProperty(Deobfuscator$devicefingerprint$Release.getString(-70963300259203L), (String) CollectionsKt.d0(e.J()));
                        o1VarG117.a(string11116, jsonObject117);
                    }
                    return Unit.f87273a;
                default:
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-71057789539715L));
                    return null;
            }
        } catch (Throwable th3) {
            ExceptionSafeExecutorKt.logError(th3);
        }
    }
}
