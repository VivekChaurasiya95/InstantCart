package com.mixpanel.android.sessionreplay;

import android.app.Application;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.SessionReplayManager$initialize$2", f = "MPSessionReplay.kt", l = {ModuleDescriptor.MODULE_VERSION, 128, 131, 133, 144}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
final class SessionReplayManager$initialize$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23610a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.mixpanel.android.sessionreplay.services.b f23611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Application f23612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f23613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.mixpanel.android.sessionreplay.models.d f23614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.accounts.components.ui.header.e f23615g;

    /* JADX INFO: renamed from: com.mixpanel.android.sessionreplay.SessionReplayManager$initialize$2$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.SessionReplayManager$initialize$2$2", f = "MPSessionReplay.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f23617a;
        public final /* synthetic */ Application b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f23618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.mixpanel.android.sessionreplay.models.d f23619d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.accounts.components.ui.header.e f23620e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Application application, String str, com.mixpanel.android.sessionreplay.models.d dVar, in.swiggy.android.accounts.components.ui.header.e eVar, kotlin.coroutines.d dVar2) {
            super(2, dVar2);
            this.f23617a = z;
            this.b = application;
            this.f23618c = str;
            this.f23619d = dVar;
            this.f23620e = eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f23617a, this.b, this.f23618c, this.f23619d, this.f23620e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            if (this.f23617a) {
                i iVar = i.f23641a;
                i.b = new h(this.b, this.f23618c, this.f23619d);
                in.swiggy.android.accounts.components.ui.header.e eVar = this.f23620e;
                k kVar = Result.b;
                eVar.invoke(new Result(i.b));
            } else {
                ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
                com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Session Replay is disabled via remote settings");
                in.swiggy.android.accounts.components.ui.header.e eVar2 = this.f23620e;
                k kVar2 = Result.b;
                eVar2.invoke(new Result(new Result.Failure(new MPSessionReplayError.Disabled())));
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: com.mixpanel.android.sessionreplay.SessionReplayManager$initialize$2$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.SessionReplayManager$initialize$2$3", f = "MPSessionReplay.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 0, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.accounts.components.ui.header.e f23621a;
        public final /* synthetic */ Exception b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(in.swiggy.android.accounts.components.ui.header.e eVar, Exception exc, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f23621a = eVar;
            this.b = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass3(this.f23621a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            k kVar = Result.b;
            this.f23621a.invoke(new Result(new Result.Failure(new MPSessionReplayError.InitializationError(this.b))));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionReplayManager$initialize$2(h hVar, com.mixpanel.android.sessionreplay.services.b bVar, Application application, String str, com.mixpanel.android.sessionreplay.models.d dVar, in.swiggy.android.accounts.components.ui.header.e eVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = hVar;
        this.f23611c = bVar;
        this.f23612d = application;
        this.f23613e = str;
        this.f23614f = dVar;
        this.f23615g = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SessionReplayManager$initialize$2(this.b, this.f23611c, this.f23612d, this.f23613e, this.f23614f, this.f23615g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SessionReplayManager$initialize$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0074  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[Catch: Exception -> 0x0028, PHI: r13
  0x0075: PHI (r13v11 java.lang.Object) = (r13v10 java.lang.Object), (r13v0 java.lang.Object) binds: [B:32:0x0072, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x0028, blocks: (B:12:0x0023, B:15:0x002c, B:34:0x0075, B:16:0x0030, B:31:0x0068, B:17:0x0034, B:25:0x0051, B:28:0x0063, B:20:0x003b, B:22:0x003f), top: B:42:0x000c }] */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        if (kotlinx.coroutines.n.D(r13, r2, r12) == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b4, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r2, r12) == r1) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f23610a;
        in.swiggy.android.accounts.components.ui.header.e eVar = this.f23615g;
        try {
            if (i2 == 0) {
                l.b(obj);
                h hVar = this.b;
                if (hVar != null) {
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar = m.f88127a;
                    SessionReplayManager$initialize$2$1$1 sessionReplayManager$initialize$2$1$1 = new SessionReplayManager$initialize$2$1$1(hVar, null);
                    this.f23610a = 1;
                    if (n.D(dVar, sessionReplayManager$initialize$2$1$1, this) == coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 == 2) {
                    l.b(obj);
                    com.mixpanel.android.sessionreplay.services.b bVar = this.f23611c;
                    this.f23610a = 3;
                    obj = bVar.d("2f9f8a1bdce68a32ac1c1aeb5944a78b", this);
                    if (obj == coroutineSingletons) {
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                        kotlinx.coroutines.android.d dVar2 = m.f88127a;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(zBooleanValue, this.f23612d, this.f23613e, this.f23614f, eVar, null);
                        this.f23610a = 4;
                    }
                    return coroutineSingletons;
                }
                if (i2 == 3) {
                    l.b(obj);
                    boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                    kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar3 = m.f88127a;
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(zBooleanValue2, this.f23612d, this.f23613e, this.f23614f, eVar, null);
                    this.f23610a = 4;
                } else {
                    if (i2 != 4 && i2 != 5) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
            }
            return Unit.f87273a;
            this.f23610a = 2;
            kotlinx.coroutines.scheduling.e eVar5 = o0.f88175a;
            Object objD = n.D(m.f88127a, new ForegroundAwaiter$waitForForeground$2(2, null), this);
            if (objD != coroutineSingletons) {
                objD = Unit.f87273a;
            }
            if (objD != coroutineSingletons) {
                com.mixpanel.android.sessionreplay.services.b bVar2 = this.f23611c;
                this.f23610a = 3;
                obj = bVar2.d("2f9f8a1bdce68a32ac1c1aeb5944a78b", this);
                if (obj == coroutineSingletons) {
                    boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                    kotlinx.coroutines.scheduling.e eVar6 = o0.f88175a;
                    kotlinx.coroutines.android.d dVar4 = m.f88127a;
                    AnonymousClass2 anonymousClass4 = new AnonymousClass2(zBooleanValue3, this.f23612d, this.f23613e, this.f23614f, eVar, null);
                    this.f23610a = 4;
                }
            }
        } catch (Exception e2) {
            ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
            com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.ERROR, w.k("Failed to initialize Session Replay: ", e2.getMessage()));
            kotlinx.coroutines.scheduling.e eVar7 = o0.f88175a;
            kotlinx.coroutines.android.d dVar5 = m.f88127a;
            AnonymousClass3 anonymousClass5 = new AnonymousClass3(eVar, e2, null);
            this.f23610a = 5;
        }
        return coroutineSingletons;
    }
}
