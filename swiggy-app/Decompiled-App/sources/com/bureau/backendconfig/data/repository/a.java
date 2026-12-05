package com.bureau.backendconfig.data.repository;

import com.bureau.backendconfig.models.BackendConfig;
import com.bureau.backendconfig.models.BackendConfigDto;
import com.bureau.backendconfig.models.BackendConfigKt;
import com.google.gson.Gson;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import defpackage.e;
import java.io.Serializable;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bureau.backendconfig.data.remote.a f15646a;
    public final com.bureau.backendconfig.data.local.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Gson f15647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bureau.backendconfig.b f15648d;

    /* JADX INFO: renamed from: com.bureau.backendconfig.data.repository.a$a, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.backendconfig.data.repository.BackendConfigRepository", f = "BackendConfigRepository.kt", l = {51, 62, 65}, m = "fetchAndStoreBackendConfig-IoAF18A")
    public final class C0029a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f15649a;
        public BackendConfigDto b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f15650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f15651d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f15653f;

        public C0029a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f15651d = obj;
            this.f15653f |= Integer.MIN_VALUE;
            Object objA = a.this.a(this);
            return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : new Result(objA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.backendconfig.data.repository.BackendConfigRepository", f = "BackendConfigRepository.kt", l = {24}, m = "getBackendConfigFromCache")
    public final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f15654a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15656d;

        public b(d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.f15656d |= Integer.MIN_VALUE;
            return a.this.b(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.backendconfig.data.repository.BackendConfigRepository", f = "BackendConfigRepository.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888, 37, 42, 46}, m = "updatedBackendConfigIfRequired-IoAF18A")
    public final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f15657a;
        public BackendConfig b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f15658c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f15660e;

        public c(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f15658c = obj;
            this.f15660e |= Integer.MIN_VALUE;
            Object objC = a.this.c(this);
            return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : new Result(objC);
        }
    }

    public a(com.bureau.backendconfig.data.remote.a aVar, com.bureau.backendconfig.data.local.a aVar2, Gson gson, com.bureau.backendconfig.b bVar) {
        aVar.getClass();
        aVar2.getClass();
        gson.getClass();
        bVar.getClass();
        this.f15646a = aVar;
        this.b = aVar2;
        this.f15647c = gson;
        this.f15648d = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00ac A[Catch: all -> 0x00ce, TryCatch #0 {all -> 0x00ce, blocks: (B:13:0x002a, B:50:0x00c9, B:18:0x003b, B:43:0x0096, B:45:0x00ac, B:47:0x00b5, B:46:0x00b1, B:21:0x0041, B:27:0x005c, B:29:0x0061, B:32:0x0068, B:34:0x006e, B:36:0x0074, B:39:0x0081, B:24:0x0048), top: B:55:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b1 A[Catch: all -> 0x00ce, TryCatch #0 {all -> 0x00ce, blocks: (B:13:0x002a, B:50:0x00c9, B:18:0x003b, B:43:0x0096, B:45:0x00ac, B:47:0x00b5, B:46:0x00b1, B:21:0x0041, B:27:0x005c, B:29:0x0061, B:32:0x0068, B:34:0x006e, B:36:0x0074, B:39:0x0081, B:24:0x0048), top: B:55:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c6, code lost:
    
        if (r11.b(r10, r0) == r1) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        C0029a c0029a;
        BackendConfigDto backendConfigDto;
        Integer configExpirySeconds;
        a aVar;
        Integer num;
        BackendConfig domain;
        Gson gson;
        String json;
        if (continuationImpl instanceof C0029a) {
            c0029a = (C0029a) continuationImpl;
            int i2 = c0029a.f15653f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0029a.f15653f = i2 - Integer.MIN_VALUE;
            } else {
                c0029a = new C0029a(continuationImpl);
            }
        } else {
            c0029a = new C0029a(continuationImpl);
        }
        Object objA = c0029a.f15651d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c0029a.f15653f;
        try {
            if (i3 == 0) {
                l.b(objA);
                k kVar = Result.b;
                com.bureau.backendconfig.data.remote.a aVar2 = this.f15646a;
                c0029a.f15649a = this;
                c0029a.f15653f = 1;
                objA = aVar2.a("android", "5.3.1", c0029a);
                if (objA == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                this = c0029a.f15649a;
                l.b(objA);
            } else if (i3 == 2) {
                num = c0029a.f15650c;
                backendConfigDto = c0029a.b;
                aVar = c0029a.f15649a;
                l.b(objA);
                domain = BackendConfigKt.toDomain(backendConfigDto, BackendConfigKt.SOURCE_REMOTE, ((Number) objA).longValue() + ((long) num.intValue()));
                gson = aVar.f15647c;
                if (gson == null) {
                    json = gson.toJson(domain);
                } else {
                    json = GsonInstrumentation.toJson(gson, domain);
                }
                com.bureau.backendconfig.data.local.a aVar3 = aVar.b;
                json.getClass();
                c0029a.f15649a = null;
                c0029a.b = null;
                c0029a.f15650c = null;
                c0029a.f15653f = 3;
            } else {
                if (i3 != 3) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            Unit unit = Unit.f87273a;
            k kVar2 = Result.b;
            return unit;
            backendConfigDto = (BackendConfigDto) objA;
            if (backendConfigDto != null && com.bureau.backendconfig.models.a.isValid(backendConfigDto) && (configExpirySeconds = backendConfigDto.getConfigExpirySeconds()) != null && configExpirySeconds.intValue() > 0) {
                int iIntValue = configExpirySeconds.intValue();
                this.getClass();
                if (iIntValue <= 172800) {
                    com.bureau.backendconfig.b bVar = this.f15648d;
                    c0029a.f15649a = this;
                    c0029a.b = backendConfigDto;
                    c0029a.f15650c = configExpirySeconds;
                    c0029a.f15653f = 2;
                    Serializable serializableA = bVar.a(c0029a);
                    if (serializableA != coroutineSingletons) {
                        aVar = this;
                        num = configExpirySeconds;
                        objA = serializableA;
                        domain = BackendConfigKt.toDomain(backendConfigDto, BackendConfigKt.SOURCE_REMOTE, ((Number) objA).longValue() + ((long) num.intValue()));
                        gson = aVar.f15647c;
                        if (gson == null) {
                            json = gson.toJson(domain);
                        } else {
                            json = GsonInstrumentation.toJson(gson, domain);
                        }
                        com.bureau.backendconfig.data.local.a aVar4 = aVar.b;
                        json.getClass();
                        c0029a.f15649a = null;
                        c0029a.b = null;
                        c0029a.f15650c = null;
                        c0029a.f15653f = 3;
                    }
                    return coroutineSingletons;
                }
            }
            Unit unit2 = Unit.f87273a;
            k kVar3 = Result.b;
            return unit2;
        } catch (Throwable th) {
            k kVar4 = Result.b;
            return new Result.Failure(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(d dVar) {
        b bVar;
        Object failure;
        BackendConfig defaultBackendConfig;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i2 = bVar.f15656d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.f15656d = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objK = bVar.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = bVar.f15656d;
        try {
            if (i3 == 0) {
                l.b(objK);
                k kVar = Result.b;
                com.bureau.backendconfig.data.local.a aVar = this.b;
                bVar.f15654a = this;
                bVar.f15656d = 1;
                objK = i.k(com.bureau.base.extensions.c.a(aVar.b, aVar.a()), bVar);
                if (objK == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = bVar.f15654a;
                l.b(objK);
            }
            String str = (String) objK;
            if (!StringsKt.T(str)) {
                Gson gson = this.f15647c;
                failure = (BackendConfig) (gson == null ? gson.fromJson(str, BackendConfig.class) : GsonInstrumentation.fromJson(gson, str, BackendConfig.class));
                if (failure == null) {
                }
                k kVar2 = Result.b;
                defaultBackendConfig = BackendConfigKt.getDefaultBackendConfig();
                if (failure instanceof Result.Failure) {
                    return defaultBackendConfig;
                }
                return failure;
            }
            failure = BackendConfigKt.getDefaultBackendConfig();
            k kVar3 = Result.b;
        } catch (Throwable th) {
            k kVar4 = Result.b;
            failure = new Result.Failure(th);
        }
        defaultBackendConfig = BackendConfigKt.getDefaultBackendConfig();
        if (failure instanceof Result.Failure) {
            return defaultBackendConfig;
        }
        return failure;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c3 A[Catch: all -> 0x00d5, TryCatch #0 {all -> 0x00d5, blocks: (B:19:0x003b, B:42:0x009f, B:44:0x00b1, B:49:0x00d0, B:46:0x00c3, B:14:0x002d, B:20:0x003f, B:23:0x0048, B:29:0x0068, B:31:0x0070, B:34:0x007b, B:36:0x0081, B:38:0x008a, B:37:0x0086, B:26:0x004f), top: B:54:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cd, code lost:
    
        if (r2.a(r0) == r1) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ContinuationImpl continuationImpl) {
        c cVar;
        a aVar;
        BackendConfig backendConfig;
        if (continuationImpl instanceof c) {
            cVar = (c) continuationImpl;
            int i2 = cVar.f15660e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.f15660e = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuationImpl);
            }
        } else {
            cVar = new c(continuationImpl);
        }
        Object objK = cVar.f15658c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cVar.f15660e;
        try {
            if (i3 == 0) {
                l.b(objK);
                k kVar = Result.b;
                com.bureau.backendconfig.data.local.a aVar2 = this.b;
                cVar.f15657a = this;
                cVar.f15660e = 1;
                objK = i.k(com.bureau.base.extensions.c.a(aVar2.b, aVar2.a()), cVar);
                if (objK == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        backendConfig = cVar.b;
                        aVar = cVar.f15657a;
                        l.b(objK);
                        long jLongValue = ((Number) objK).longValue();
                        if (Intrinsics.e(backendConfig.getSource(), BackendConfigKt.SOURCE_REMOTE) || Math.abs(backendConfig.getEpochExpiryTimeSeconds() - jLongValue) > backendConfig.getConfigExpirySeconds()) {
                            cVar.f15657a = null;
                            cVar.b = null;
                            cVar.f15660e = 4;
                        }
                    } else if (i3 != 4) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                l.b(objK);
                ((Result) objK).getClass();
            } else {
                this = cVar.f15657a;
                l.b(objK);
            }
            Unit unit = Unit.f87273a;
            k kVar2 = Result.b;
            return unit;
            String str = (String) objK;
            if (StringsKt.T(str)) {
                cVar.f15657a = null;
                cVar.f15660e = 2;
                if (this.a(cVar) == coroutineSingletons) {
                }
                Unit unit2 = Unit.f87273a;
                k kVar3 = Result.b;
                return unit2;
            }
            Gson gson = this.f15647c;
            BackendConfig backendConfig2 = (BackendConfig) (gson == null ? gson.fromJson(str, BackendConfig.class) : GsonInstrumentation.fromJson(gson, str, BackendConfig.class));
            com.bureau.backendconfig.b bVar = this.f15648d;
            cVar.f15657a = this;
            cVar.b = backendConfig2;
            cVar.f15660e = 3;
            Serializable serializableA = bVar.a(cVar);
            if (serializableA != coroutineSingletons) {
                aVar = this;
                backendConfig = backendConfig2;
                objK = serializableA;
                long jLongValue2 = ((Number) objK).longValue();
                if (Intrinsics.e(backendConfig.getSource(), BackendConfigKt.SOURCE_REMOTE)) {
                    cVar.f15657a = null;
                    cVar.b = null;
                    cVar.f15660e = 4;
                } else {
                    cVar.f15657a = null;
                    cVar.b = null;
                    cVar.f15660e = 4;
                }
                Unit unit3 = Unit.f87273a;
                k kVar4 = Result.b;
                return unit3;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            k kVar5 = Result.b;
            return new Result.Failure(th);
        }
    }
}
