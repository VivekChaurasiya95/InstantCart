package defpackage;

import android.app.Application;
import com.bureau.backendconfig.BureauBackendConfig;
import com.bureau.backendconfig.BureauBackendConfigInternal;
import com.bureau.backendconfig.di.BackendConfigComponent;
import com.bureau.backendconfig.di.DaggerBackendConfigComponent;
import com.bureau.backendconfig.models.BackendConfig;
import com.bureau.base.Environment;
import com.bureau.devicefingerprint.models.EncryptedDeviceData;
import com.bureau.devicefingerprint.models.ErrorResponse;
import com.bureau.devicefingerprint.models.ErrorResponsePayloadCallback;
import com.bureau.devicefingerprint.models.GetPayloadError;
import com.bureau.devicefingerprint.models.PayLoadCallback;
import com.bureau.devicefingerprint.models.devicedataholder.DeviceDataHolder;
import com.bureau.devicefingerprint.models.devicedataholder.MaxDeviceDataHolder;
import com.bureau.devicefingerprint.security.SecureJNI;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher;
import com.bureau.devicefingerprint.usecases.KeyCheckFailedException;
import com.google.android.gms.auth.api.signin.internal.h;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import i.c;
import in.swiggy.android.mvvm.services.f;
import in.swiggy.dls.componentkit.restaurantlist.usecase.a;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes5.dex */
public final class b2 {
    public static volatile b2 A;
    public static final Object B;
    public static o1 C;
    public static final ConcurrentHashMap D;
    public static b E;
    public static boolean F;
    public static volatile verify$LPT9$LPT9 G;
    public static final a z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f12936a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Environment f12937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g0 f12939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DeviceDataHolder f12940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f0 f12941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IOCoroutineDispatcher f12942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Gson f12943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public o1 f12944j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public BureauBackendConfigInternal f12945k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d2 f12946l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f12947m;
    public final Lazy n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public z0 u;
    public d v;
    public g1 w;
    public final g1 x;
    public Boolean y;

    static {
        Deobfuscator$devicefingerprint$Release.getString(-80858904909187L);
        z = new a(18);
        B = new Object();
        D = new ConcurrentHashMap();
        G = verify$LPT9$LPT9.f91131a;
    }

    public b2(String str, Environment environment, Application application, boolean z2) {
        DeviceDataHolder deviceDataHolder;
        this.f12936a = application;
        this.b = str;
        this.f12937c = environment;
        this.f12938d = z2;
        if (BureauBackendConfig.INSTANCE.getBackendConfig().getFeatureFlags().getMsp().getEnabled()) {
            deviceDataHolder = new MaxDeviceDataHolder(null, null, null, null, null, null, null, 127, null);
        } else {
            deviceDataHolder = new DeviceDataHolder(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 8388607, null);
        }
        this.f12940f = deviceDataHolder;
        this.f12947m = new Object();
        this.n = LazyKt.lazy(verify$while.b);
        try {
            BackendConfigComponent backendConfigComponentCreate = DaggerBackendConfigComponent.factory().create(application, str, environment);
            backendConfigComponentCreate.getClass();
            application.getClass();
            environment.getClass();
            str.getClass();
            new l0(new l(), backendConfigComponentCreate, application, environment, Boolean.valueOf(z2)).inject(this);
            C = g();
            if (str.length() == 0) {
                throw new IllegalArgumentException(Deobfuscator$devicefingerprint$Release.getString(-75747893826947L));
            }
            G = verify$LPT9$LPT9.b;
            this.x = IOCoroutineDispatcher.launch$default(b(), null, new verify$a0b1c2(this, null), 1, null);
            if (h()) {
                o1 o1VarG = g();
                String string = Deobfuscator$devicefingerprint$Release.getString(-75893922715011L);
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-76009886832003L), str);
                jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-76048541537667L), environment.name());
                o1VarG.a(string, jsonObject);
            }
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00db  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object f(b2 b2Var, u uVar, PayLoadCallback payLoadCallback, DataCallback dataCallback, String str, ContinuationImpl continuationImpl) {
        COM9 com9;
        PayLoadCallback payLoadCallback2;
        u uVar2;
        b2 b2Var2;
        String str2;
        DataCallback dataCallback2;
        String str3;
        BureauBackendConfig bureauBackendConfig;
        u uVar3;
        d dVar;
        x9y8z7 x9y8z7Var;
        String str4;
        u uVar4;
        PayLoadCallback payLoadCallback3;
        DataCallback dataCallback3;
        b2 b2Var3;
        b2Var.getClass();
        if (continuationImpl instanceof COM9) {
            com9 = (COM9) continuationImpl;
            int i2 = com9.f30i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                com9.f30i = i2 - Integer.MIN_VALUE;
            } else {
                com9 = new COM9(b2Var, continuationImpl);
            }
        } else {
            com9 = new COM9(b2Var, continuationImpl);
        }
        Object obj = com9.f28g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = com9.f30i;
        if (i3 == 0) {
            l.b(obj);
            com9.f23a = b2Var;
            com9.b = dataCallback;
            com9.f24c = payLoadCallback;
            com9.f25d = uVar;
            com9.f26e = str;
            com9.f30i = 1;
            if (b2Var.e(com9) != coroutineSingletons) {
                payLoadCallback2 = payLoadCallback;
                uVar2 = uVar;
                b2Var2 = b2Var;
                str2 = str;
                dataCallback2 = dataCallback;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            str2 = com9.f26e;
            uVar2 = com9.f25d;
            payLoadCallback2 = com9.f24c;
            dataCallback2 = com9.b;
            b2Var2 = com9.f23a;
            l.b(obj);
        } else {
            if (i3 == 2) {
                bureauBackendConfig = com9.f27f;
                str3 = com9.f26e;
                uVar3 = com9.f25d;
                payLoadCallback2 = com9.f24c;
                dataCallback2 = com9.b;
                b2Var2 = com9.f23a;
                l.b(obj);
                bureauBackendConfig.setBackendConfig((BackendConfig) obj);
                e eVar = o0.f88175a;
                dVar = d.f88225a;
                x9y8z7Var = new x9y8z7(b2Var2, null);
                com9.f23a = b2Var2;
                com9.b = dataCallback2;
                com9.f24c = payLoadCallback2;
                com9.f25d = uVar3;
                com9.f26e = str3;
                com9.f27f = null;
                com9.f30i = 3;
                if (n.D(dVar, x9y8z7Var, com9) != coroutineSingletons) {
                    str4 = str3;
                    uVar4 = uVar3;
                    payLoadCallback3 = payLoadCallback2;
                    dataCallback3 = dataCallback2;
                    b2Var3 = b2Var2;
                }
                return coroutineSingletons;
            }
            if (i3 != 3) {
                e.f(Deobfuscator$devicefingerprint$Release.getString(-78913284724099L));
                return null;
            }
            String str5 = com9.f26e;
            u uVar5 = com9.f25d;
            PayLoadCallback payLoadCallback4 = com9.f24c;
            DataCallback dataCallback4 = com9.b;
            b2 b2Var4 = com9.f23a;
            l.b(obj);
            str4 = str5;
            b2Var3 = b2Var4;
            uVar4 = uVar5;
            payLoadCallback3 = payLoadCallback4;
            dataCallback3 = dataCallback4;
        }
        IOCoroutineDispatcher.launch$default(b2Var3.b(), null, new Ccontinue(b2Var3, uVar4, payLoadCallback3, dataCallback3, str4, null), 1, null);
        return Unit.f87273a;
        BureauBackendConfig bureauBackendConfig2 = BureauBackendConfig.INSTANCE;
        BureauBackendConfigInternal bureauBackendConfigInternal = b2Var2.f12945k;
        if (bureauBackendConfigInternal == null) {
            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76606887286147L));
            throw null;
        }
        com9.f23a = b2Var2;
        com9.b = dataCallback2;
        com9.f24c = payLoadCallback2;
        com9.f25d = uVar2;
        com9.f26e = str2;
        com9.f27f = bureauBackendConfig2;
        com9.f30i = 2;
        Object backendConfigFromCache = bureauBackendConfigInternal.getBackendConfigFromCache(com9);
        if (backendConfigFromCache != coroutineSingletons) {
            u uVar6 = uVar2;
            str3 = str2;
            bureauBackendConfig = bureauBackendConfig2;
            obj = backendConfigFromCache;
            uVar3 = uVar6;
            bureauBackendConfig.setBackendConfig((BackendConfig) obj);
            e eVar2 = o0.f88175a;
            dVar = d.f88225a;
            x9y8z7Var = new x9y8z7(b2Var2, null);
            com9.f23a = b2Var2;
            com9.b = dataCallback2;
            com9.f24c = payLoadCallback2;
            com9.f25d = uVar3;
            com9.f26e = str3;
            com9.f27f = null;
            com9.f30i = 3;
            if (n.D(dVar, x9y8z7Var, com9) != coroutineSingletons) {
                str4 = str3;
                uVar4 = uVar3;
                payLoadCallback3 = payLoadCallback2;
                dataCallback3 = dataCallback2;
                b2Var3 = b2Var2;
                IOCoroutineDispatcher.launch$default(b2Var3.b(), null, new Ccontinue(b2Var3, uVar4, payLoadCallback3, dataCallback3, str4, null), 1, null);
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }

    public final f0 a() {
        f0 f0Var = this.f12941g;
        if (f0Var != null) {
            return f0Var;
        }
        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76207455327619L));
        throw null;
    }

    public final IOCoroutineDispatcher b() {
        IOCoroutineDispatcher iOCoroutineDispatcher = this.f12942h;
        if (iOCoroutineDispatcher != null) {
            return iOCoroutineDispatcher;
        }
        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76289059706243L));
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01d7, code lost:
    
        if (r0.a(r4, r2, r6) == r7) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [kotlin.coroutines.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(DataCallback dataCallback, PayLoadCallback payLoadCallback, u uVar, String str, ContinuationImpl continuationImpl) throws Throwable {
        verify$public verify_public;
        Throwable th;
        Object dVar;
        EncryptedDeviceData encryptedDeviceData;
        String str2;
        boolean key;
        PayLoadCallback payLoadCallback2 = payLoadCallback;
        if (continuationImpl instanceof verify$public) {
            verify_public = (verify$public) continuationImpl;
            int i2 = verify_public.f91149f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                verify_public.f91149f = i2 - Integer.MIN_VALUE;
            } else {
                verify_public = new verify$public(this, continuationImpl);
            }
        } else {
            verify_public = new verify$public(this, continuationImpl);
        }
        verify$public verify_public2 = verify_public;
        Object obj = verify_public2.f91147d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = verify_public2.f91149f;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = w.z(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            z0 z0Var = this.u;
            if (z0Var == null) {
                Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76877470225795L));
                throw null;
            }
            DeviceDataHolder deviceDataHolder = this.f12940f;
            c cVar = z0Var.b;
            k kVar = z0Var.f91181a;
            try {
                kVar.b.getClass();
                String strP = in.swiggy.android.commonsui.ui.fragment.e.P(16);
                Deobfuscator$devicefingerprint$Release.getString(-50089759200643L);
                kVar.f87253f = strP;
                String strP2 = in.swiggy.android.commonsui.ui.fragment.e.P(32);
                Deobfuscator$devicefingerprint$Release.getString(-50171363579267L);
                kVar.f87254g = strP2;
                th = null;
                try {
                    try {
                        key = SecureJNI.f15735a.getKey(in.swiggy.android.discovery.sheets.a.G());
                    } catch (Throwable th2) {
                        ExceptionSafeExecutorKt.logError(th2);
                        key = false;
                    }
                    if (!key) {
                        throw new KeyCheckFailedException();
                    }
                    String strA = kVar.a(deviceDataHolder);
                    String str3 = kVar.f87254g;
                    if (str3 == null) {
                        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-50124118939011L));
                        throw null;
                    }
                    String strK = cVar.K(str3);
                    String str4 = kVar.f87253f;
                    if (str4 == null) {
                        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-50051104494979L));
                        throw null;
                    }
                    dVar = new com.bureau.base.e(new EncryptedDeviceData(strA, strK, cVar.K(str4)));
                    ref$ObjectRefZ.f87429a = dVar;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    if (h()) {
                        o1 o1VarG = g();
                        String string = Deobfuscator$devicefingerprint$Release.getString(-79119443154307L);
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-79213932434819L), new Long(this.r));
                        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-79304126748035L), new Long(this.s));
                        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-79437270734211L), new Long(this.p));
                        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-79548939883907L), new Long(this.o));
                        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-79664904000899L), new Long(this.q));
                        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-79785163085187L), new Long(jCurrentTimeMillis2));
                        jsonObject.addProperty(Deobfuscator$devicefingerprint$Release.getString(-79935486940547L), new Long(this.t));
                        o1VarG.a(string, jsonObject);
                    }
                    Object obj2 = ref$ObjectRefZ.f87429a;
                    if (!(obj2 instanceof com.bureau.base.e)) {
                        if (obj2 instanceof com.bureau.base.d) {
                            if (dataCallback != null) {
                                dataCallback.onError(new ErrorResponse(w.k("Error in encryption: ", ((com.bureau.base.d) obj2).f15671e.getMessage()), Deobfuscator$devicefingerprint$Release.getString(-80528192427395L), str));
                            }
                            this.w = IOCoroutineDispatcher.launch$default(b(), null, new LPT3(2, null), 1, null);
                            if (h()) {
                                g().b(Deobfuscator$devicefingerprint$Release.getString(-80549667263875L), ((com.bureau.base.d) ref$ObjectRefZ.f87429a).f15671e);
                            }
                        }
                        return Unit.f87273a;
                    }
                    encryptedDeviceData = ((com.bureau.base.e) obj2).f15672e;
                    if (!(encryptedDeviceData.getEaIV().length() == 0)) {
                        if (!(encryptedDeviceData.getEaKey().length() == 0)) {
                            if (payLoadCallback2 != null) {
                                if (uVar != null) {
                                    d2 d2Var = this.f12946l;
                                    if (d2Var == null) {
                                        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76761506108803L));
                                        throw th;
                                    }
                                    String str5 = uVar.f91097a;
                                    String str6 = uVar.b;
                                    verify_public2.f91145a = payLoadCallback2;
                                    verify_public2.b = str;
                                    verify_public2.f91146c = encryptedDeviceData;
                                    verify_public2.f91149f = 1;
                                }
                                str2 = str;
                            } else {
                                if (h()) {
                                    g().a(Deobfuscator$devicefingerprint$Release.getString(-80420818244995L), new JsonObject());
                                }
                                g0 g0Var = this.f12939e;
                                if (g0Var == null) {
                                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76100081145219L));
                                    throw null;
                                }
                                f fVar = new f(uVar, dataCallback, str, this, encryptedDeviceData);
                                verify_public2.f91149f = 2;
                                g0Var.f27478a.launch(new z(fVar, th), new a0(g0Var, encryptedDeviceData, this.b, fVar, null));
                                Unit unit = Unit.f87273a;
                                if (unit != coroutineSingletons) {
                                    return unit;
                                }
                            }
                            return coroutineSingletons;
                        }
                    }
                    if (h()) {
                        o1 o1VarG2 = g();
                        String string2 = Deobfuscator$devicefingerprint$Release.getString(-80042861122947L);
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty(Deobfuscator$devicefingerprint$Release.getString(-80145940338051L), new Integer(1434));
                        jsonObject2.addProperty(Deobfuscator$devicefingerprint$Release.getString(-80188890011011L), Deobfuscator$devicefingerprint$Release.getString(-80244724585859L));
                        o1VarG2.a(string2, jsonObject2);
                    }
                    if (payLoadCallback2 != null) {
                        payLoadCallback2.onError(new ErrorResponsePayloadCallback(GetPayloadError.PAYLOAD_ENCRYPTION_ERROR, null));
                        return Unit.f87273a;
                    }
                    if (dataCallback != null) {
                        dataCallback.onError(new ErrorResponse(Deobfuscator$devicefingerprint$Release.getString(-80343508833667L), Deobfuscator$devicefingerprint$Release.getString(-80399343408515L), str));
                    }
                    this.w = IOCoroutineDispatcher.launch$default(b(), null, new LPT3(2, null), 1, null);
                    return Unit.f87273a;
                } catch (Throwable th3) {
                    th = th3;
                    ExceptionSafeExecutorKt.logError(th);
                    dVar = new com.bureau.base.d(th);
                }
            } catch (Throwable th4) {
                th = th4;
                th = null;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    l.b(obj);
                    return obj;
                }
                e.f(Deobfuscator$devicefingerprint$Release.getString(-80652746478979L));
                return null;
            }
            EncryptedDeviceData encryptedDeviceData2 = verify_public2.f91146c;
            str2 = verify_public2.b;
            PayLoadCallback payLoadCallback3 = verify_public2.f91145a;
            l.b(obj);
            encryptedDeviceData = encryptedDeviceData2;
            payLoadCallback2 = payLoadCallback3;
        }
        payLoadCallback2.onResult(str2, encryptedDeviceData);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0193  */
    /* JADX WARN: Code duplicated, block: B:87:0x0199  */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b0  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0115, code lost:
    
        if (r13 == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0149, code lost:
    
        if (f(r1, r2, r3, r4, r5, r6) == r0) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(DataCallback dataCallback, h hVar, String str, ContinuationImpl continuationImpl) {
        verify$key verify_key;
        Ref$ObjectRef ref$ObjectRefZ;
        o1 o1VarG;
        long j2;
        Throwable th;
        Ref$ObjectRef ref$ObjectRef;
        Object objD;
        PayLoadCallback payLoadCallback;
        b2 b2Var;
        DataCallback dataCallback2;
        Ref$ObjectRef ref$ObjectRef2;
        PayLoadCallback payLoadCallback2;
        PayLoadCallback payLoadCallback3;
        PayLoadCallback payLoadCallback4;
        PayLoadCallback payLoadCallback5;
        b2 b2Var2;
        DataCallback dataCallback3;
        PayLoadCallback payLoadCallback6;
        if (continuationImpl instanceof verify$key) {
            verify_key = (verify$key) continuationImpl;
            int i2 = verify_key.f91144g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                verify_key.f91144g = i2 - Integer.MIN_VALUE;
            } else {
                verify_key = new verify$key(this, continuationImpl);
            }
        } else {
            verify_key = new verify$key(this, continuationImpl);
        }
        verify$key verify_key2 = verify_key;
        Object obj = verify_key2.f91142e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = verify_key2.f91144g;
        u uVar = null;
        try {
            try {
                try {
                    try {
                        if (i3 != 0) {
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    e.f(Deobfuscator$devicefingerprint$Release.getString(-78423658452355L));
                                    return null;
                                }
                                ref$ObjectRef2 = verify_key2.f91141d;
                                payLoadCallback6 = verify_key2.f91140c;
                                dataCallback3 = verify_key2.b;
                                b2Var2 = verify_key2.f91139a;
                                try {
                                    l.b(obj);
                                } catch (Throwable th2) {
                                    th = th2;
                                    th = th;
                                    DataCallback dataCallback4 = dataCallback3;
                                    payLoadCallback3 = payLoadCallback6;
                                    dataCallback = dataCallback4;
                                    b2Var = b2Var2;
                                    ref$ObjectRef = ref$ObjectRef2;
                                    this = b2Var;
                                    payLoadCallback5 = payLoadCallback3;
                                    ExceptionSafeExecutorKt.logError(th);
                                    dataCallback.onError(new ErrorResponse(androidx.camera.camera2.internal.l.v(w.w("error -> ", th.getMessage(), ", message -> ", th.getLocalizedMessage(), ", stacktrace -> "), kotlin.e.b(th), " "), Deobfuscator$devicefingerprint$Release.getString(-78230384924035L), (String) ref$ObjectRef.f87429a));
                                    if (payLoadCallback5 == null) {
                                        if (this.h()) {
                                            this.g().b(Deobfuscator$devicefingerprint$Release.getString(-78251859760515L), th);
                                        }
                                    } else if (this.h()) {
                                        this.g().b(Deobfuscator$devicefingerprint$Release.getString(-78316284269955L), th);
                                    }
                                }
                                return Unit.f87273a;
                            }
                            ref$ObjectRef2 = verify_key2.f91141d;
                            PayLoadCallback payLoadCallback7 = verify_key2.f91140c;
                            dataCallback = verify_key2.b;
                            b2Var2 = verify_key2.f91139a;
                            try {
                                l.b(obj);
                                ref$ObjectRefZ = ref$ObjectRef2;
                                this = b2Var2;
                                objD = obj;
                                payLoadCallback4 = payLoadCallback7;
                            } catch (Throwable th3) {
                                th = th3;
                                dataCallback3 = dataCallback;
                                payLoadCallback6 = payLoadCallback7;
                                th = th;
                                DataCallback dataCallback5 = dataCallback3;
                                payLoadCallback3 = payLoadCallback6;
                                dataCallback = dataCallback5;
                                b2Var = b2Var2;
                            }
                            th = th;
                            DataCallback dataCallback6 = dataCallback3;
                            payLoadCallback3 = payLoadCallback6;
                            dataCallback = dataCallback6;
                            b2Var = b2Var2;
                            ref$ObjectRef = ref$ObjectRef2;
                            this = b2Var;
                            payLoadCallback5 = payLoadCallback3;
                            ExceptionSafeExecutorKt.logError(th);
                            dataCallback.onError(new ErrorResponse(androidx.camera.camera2.internal.l.v(w.w("error -> ", th.getMessage(), ", message -> ", th.getLocalizedMessage(), ", stacktrace -> "), kotlin.e.b(th), " "), Deobfuscator$devicefingerprint$Release.getString(-78230384924035L), (String) ref$ObjectRef.f87429a));
                            if (payLoadCallback5 == null) {
                                if (this.h()) {
                                    this.g().b(Deobfuscator$devicefingerprint$Release.getString(-78251859760515L), th);
                                }
                            } else if (this.h()) {
                                this.g().b(Deobfuscator$devicefingerprint$Release.getString(-78316284269955L), th);
                            }
                            return Unit.f87273a;
                        }
                        ref$ObjectRefZ = w.z(obj);
                        synchronized (this.f12947m) {
                            try {
                                z.getClass();
                                a.c().f12926a++;
                                if (str != null) {
                                    a.c().f12927c = str;
                                } else if (a.c().f12926a > 1) {
                                    b bVarC = a.c();
                                    String string = UUID.randomUUID().toString();
                                    Deobfuscator$devicefingerprint$Release.getString(-77843837867395L);
                                    string.getClass();
                                    bVarC.f12927c = string;
                                }
                                String string2 = (String) a.c().f12927c;
                                if (string2.length() <= 0) {
                                    string2 = null;
                                }
                                if (string2 == null) {
                                    string2 = UUID.randomUUID().toString();
                                    Deobfuscator$devicefingerprint$Release.getString(-77946917082499L);
                                    string2.getClass();
                                }
                                ref$ObjectRefZ.f87429a = string2;
                                b bVarC2 = a.c();
                                String str2 = (String) ref$ObjectRefZ.f87429a;
                                str2.getClass();
                                bVarC2.f12931g = str2;
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                        boolean zH = h();
                        try {
                            if (hVar != null) {
                                if (zH) {
                                    o1VarG = g();
                                    j2 = -78049996297603L;
                                    o1VarG.a(Deobfuscator$devicefingerprint$Release.getString(j2), new JsonObject());
                                }
                                return coroutineSingletons;
                            }
                            if (zH) {
                                o1VarG = g();
                                j2 = -78161665447299L;
                                o1VarG.a(Deobfuscator$devicefingerprint$Release.getString(j2), new JsonObject());
                            }
                            return coroutineSingletons;
                            payLoadCallback = hVar;
                            if (this.f12938d) {
                                d2 d2Var = this.f12946l;
                                if (d2Var == null) {
                                    Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76761506108803L));
                                    throw null;
                                }
                                verify_key2.f91139a = this;
                                verify_key2.b = dataCallback;
                                verify_key2.f91140c = hVar;
                                verify_key2.f91141d = ref$ObjectRefZ;
                                verify_key2.f91144g = 1;
                                objD = d2Var.d(verify_key2);
                                payLoadCallback4 = hVar;
                            } else {
                                b2Var = this;
                                dataCallback2 = dataCallback;
                                ref$ObjectRef2 = ref$ObjectRefZ;
                                String str3 = (String) ref$ObjectRef2.f87429a;
                                verify_key2.f91139a = b2Var;
                                verify_key2.b = dataCallback2;
                                verify_key2.f91140c = payLoadCallback;
                                verify_key2.f91141d = ref$ObjectRef2;
                                verify_key2.f91144g = 2;
                                payLoadCallback2 = payLoadCallback;
                            }
                            return coroutineSingletons;
                        } catch (Throwable th5) {
                            th = th5;
                            ref$ObjectRef = ref$ObjectRefZ;
                            payLoadCallback5 = hVar;
                            ExceptionSafeExecutorKt.logError(th);
                            dataCallback.onError(new ErrorResponse(androidx.camera.camera2.internal.l.v(w.w("error -> ", th.getMessage(), ", message -> ", th.getLocalizedMessage(), ", stacktrace -> "), kotlin.e.b(th), " "), Deobfuscator$devicefingerprint$Release.getString(-78230384924035L), (String) ref$ObjectRef.f87429a));
                            if (payLoadCallback5 == null) {
                                if (this.h()) {
                                    this.g().b(Deobfuscator$devicefingerprint$Release.getString(-78251859760515L), th);
                                }
                            } else if (this.h()) {
                                this.g().b(Deobfuscator$devicefingerprint$Release.getString(-78316284269955L), th);
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        th = th;
                        payLoadCallback3 = payLoadCallback2;
                        dataCallback = dataCallback2;
                        ref$ObjectRef = ref$ObjectRef2;
                        this = b2Var;
                        payLoadCallback5 = payLoadCallback3;
                        ExceptionSafeExecutorKt.logError(th);
                        dataCallback.onError(new ErrorResponse(androidx.camera.camera2.internal.l.v(w.w("error -> ", th.getMessage(), ", message -> ", th.getLocalizedMessage(), ", stacktrace -> "), kotlin.e.b(th), " "), Deobfuscator$devicefingerprint$Release.getString(-78230384924035L), (String) ref$ObjectRef.f87429a));
                        if (payLoadCallback5 == null) {
                            if (this.h()) {
                                this.g().b(Deobfuscator$devicefingerprint$Release.getString(-78251859760515L), th);
                            }
                        } else if (this.h()) {
                            this.g().b(Deobfuscator$devicefingerprint$Release.getString(-78316284269955L), th);
                        }
                    }
                    verify_key2.f91139a = b2Var;
                    verify_key2.b = dataCallback2;
                    verify_key2.f91140c = payLoadCallback;
                    verify_key2.f91141d = ref$ObjectRef2;
                    verify_key2.f91144g = 2;
                    payLoadCallback2 = payLoadCallback;
                } catch (Throwable th7) {
                    th = th7;
                    payLoadCallback2 = payLoadCallback;
                }
                String str4 = (String) ref$ObjectRef2.f87429a;
            } catch (Throwable th8) {
                th = th8;
                payLoadCallback2 = payLoadCallback;
            }
            uVar = (u) objD;
            payLoadCallback = payLoadCallback4;
            b2Var = this;
            dataCallback2 = dataCallback;
            ref$ObjectRef2 = ref$ObjectRefZ;
        } catch (Throwable th9) {
            b2Var = this;
            ref$ObjectRef2 = ref$ObjectRefZ;
            th = th9;
            payLoadCallback3 = payLoadCallback4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(ContinuationImpl continuationImpl) {
        verify$check verify_check;
        BureauBackendConfig bureauBackendConfig;
        if (continuationImpl instanceof verify$check) {
            verify_check = (verify$check) continuationImpl;
            int i2 = verify_check.f91136d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                verify_check.f91136d = i2 - Integer.MIN_VALUE;
            } else {
                verify_check = new verify$check(this, continuationImpl);
            }
        } else {
            verify_check = new verify$check(this, continuationImpl);
        }
        Object obj = verify_check.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = verify_check.f91136d;
        if (i3 == 0) {
            l.b(obj);
            if (G == verify$LPT9$LPT9.b) {
                g1 g1Var = this.x;
                if (g1Var != null) {
                    verify_check.f91134a = this;
                    verify_check.f91136d = 1;
                    if (g1Var.M(verify_check) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            return Unit.f87273a;
        }
        if (i3 == 1) {
            this = (b2) verify_check.f91134a;
            l.b(obj);
        } else {
            if (i3 != 2) {
                e.f(Deobfuscator$devicefingerprint$Release.getString(-78707126293891L));
                return null;
            }
            bureauBackendConfig = (BureauBackendConfig) verify_check.f91134a;
            l.b(obj);
        }
        bureauBackendConfig.setBackendConfig((BackendConfig) obj);
        Deobfuscator$devicefingerprint$Release.getString(-78629816882563L);
        GsonInstrumentation.toJson(new Gson(), BureauBackendConfig.INSTANCE.getBackendConfig());
        G = verify$LPT9$LPT9.f91132c;
        return Unit.f87273a;
        BureauBackendConfig bureauBackendConfig2 = BureauBackendConfig.INSTANCE;
        BureauBackendConfigInternal bureauBackendConfigInternal = this.f12945k;
        if (bureauBackendConfigInternal == null) {
            Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76606887286147L));
            throw null;
        }
        verify_check.f91134a = bureauBackendConfig2;
        verify_check.f91136d = 2;
        Object backendConfigFromCache = bureauBackendConfigInternal.getBackendConfigFromCache(verify_check);
        if (backendConfigFromCache != coroutineSingletons) {
            obj = backendConfigFromCache;
            bureauBackendConfig = bureauBackendConfig2;
            bureauBackendConfig.setBackendConfig((BackendConfig) obj);
            Deobfuscator$devicefingerprint$Release.getString(-78629816882563L);
            GsonInstrumentation.toJson(new Gson(), BureauBackendConfig.INSTANCE.getBackendConfig());
            G = verify$LPT9$LPT9.f91132c;
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }

    public final o1 g() {
        o1 o1Var = this.f12944j;
        if (o1Var != null) {
            return o1Var;
        }
        Intrinsics.l(Deobfuscator$devicefingerprint$Release.getString(-76473743299971L));
        throw null;
    }

    public final boolean h() {
        try {
            BureauBackendConfig bureauBackendConfig = BureauBackendConfig.INSTANCE;
            if (!bureauBackendConfig.isSubmitKillSwitchEnabled()) {
                if (this.y == null) {
                    int eventSampleRate = bureauBackendConfig.getBackendConfig().getEventSampleRate();
                    IntRange intRange = new IntRange(1, 100, 1);
                    Random.Default r3 = Random.f87473a;
                    r3.getClass();
                    try {
                        this.y = Boolean.valueOf(in.swiggy.android.widget.rxcards.viewmodels.rig.h.C(r3, intRange) <= eventSampleRate);
                    } catch (IllegalArgumentException e2) {
                        throw new NoSuchElementException(e2.getMessage());
                    }
                }
                Boolean bool = this.y;
                if (bool != null) {
                    return bool.booleanValue();
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }
}
