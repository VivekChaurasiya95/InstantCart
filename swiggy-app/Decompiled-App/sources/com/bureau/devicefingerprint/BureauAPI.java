package com.bureau.devicefingerprint;

import android.app.Activity;
import androidx.annotation.Keep;
import com.bureau.backendconfig.BureauBackendConfig;
import com.bureau.base.c;
import com.bureau.base.coroutines.a;
import com.bureau.base.models.BureauConfig;
import com.bureau.devicefingerprint.models.ErrorResponse;
import com.bureau.devicefingerprint.models.ErrorResponsePayloadCallback;
import com.bureau.devicefingerprint.models.GetPayloadError;
import com.bureau.devicefingerprint.models.PayLoadCallback;
import com.bureau.devicefingerprint.tools.DataCallback;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.google.android.gms.auth.api.signin.internal.h;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.b2;
import defpackage.e;
import defpackage.i1;
import defpackage.j1;
import defpackage.k1;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u009a\u0001\u0010\u0012\u001a\u00020\u000b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2 \b\u0002\u0010\u000f\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\n2 \b\u0002\u0010\u0010\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\n2\u001c\u0010\u0011\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\nH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\u000b2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010'J\u0013\u0010*\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106R\u0014\u00107\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0017\u0010=\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010A\u001a\u00020<8\u0006¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bB\u0010@R$\u0010D\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010J\u001a\u0004\u0018\u00010C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010ER\u0018\u0010N\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010ER\u0018\u0010O\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010E\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006P"}, d2 = {"Lcom/bureau/devicefingerprint/BureauAPI;", "Lcom/bureau/devicefingerprint/IBureauApi;", "<init>", "()V", "Lcom/bureau/devicefingerprint/tools/DataCallback;", "callback", "guardedCallback", "(Lcom/bureau/devicefingerprint/tools/DataCallback;)Lcom/bureau/devicefingerprint/tools/DataCallback;", "", "guardEventId", "Lkotlin/Function1;", "", "onDuplicate", "Lkotlin/coroutines/d;", "", "onInitFailure", "onKillSwitchEnabled", "action", "launchSubmit", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/bureau/base/models/BureauConfig;", PaymentConstants.Category.CONFIG, "Landroid/app/Activity;", "activity", "init", "(Lcom/bureau/base/models/BureauConfig;Landroid/app/Activity;)Lcom/bureau/devicefingerprint/BureauAPI;", "", "isInitialized", "()Z", "Lcom/bureau/base/h;", "module", "addModule", "(Lcom/bureau/base/h;)Lcom/bureau/devicefingerprint/BureauAPI;", "", "metaInfo", "setMetaInfo", "(Ljava/util/Map;)V", "flow", "setFlow", "(Ljava/lang/String;)V", AnalyticsAttribute.USER_ID_ATTRIBUTE, "setUserId", "getUserId", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "submit", "(Lcom/bureau/devicefingerprint/tools/DataCallback;)V", "asyncSubmit", "()Ljava/lang/String;", "eventId", "submitWithEventId", "(Ljava/lang/String;Lcom/bureau/devicefingerprint/tools/DataCallback;)V", "Lcom/bureau/devicefingerprint/models/PayLoadCallback;", "payLoadCallback", "getPayload", "(Lcom/bureau/devicefingerprint/models/PayLoadCallback;)V", "TAG", "Ljava/lang/String;", "Lcom/bureau/base/coroutines/a;", "coroutineContextProvider", "Lcom/bureau/base/coroutines/a;", "Lcom/bureau/base/c;", "coroutineContextProviderMain", "Lcom/bureau/base/c;", "getCoroutineContextProviderMain", "()Lcom/bureau/base/c;", "coroutineContextProviderIO", "getCoroutineContextProviderIO", "Lkotlinx/coroutines/g1;", "initJob", "Lkotlinx/coroutines/g1;", "getInitJob", "()Lkotlinx/coroutines/g1;", "setInitJob", "(Lkotlinx/coroutines/g1;)V", "addModuleJob", "getAddModuleJob", "setAddModuleJob", "setMetaInfoJob", "setFlowJob", "setUserIdJob", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0})
@Instrumented
public final class BureauAPI implements IBureauApi {
    private static volatile g1 addModuleJob;

    @NotNull
    private static final a coroutineContextProvider;

    @NotNull
    private static final c coroutineContextProviderIO;

    @NotNull
    private static final c coroutineContextProviderMain;
    private static volatile g1 initJob;
    private static volatile g1 setFlowJob;
    private static volatile g1 setMetaInfoJob;
    private static volatile g1 setUserIdJob;

    @NotNull
    private static final k1 submitGuard;

    @NotNull
    private static final String TAG = Deobfuscator$devicefingerprint$Release.getString(-68983320335747L);

    @NotNull
    public static final BureauAPI INSTANCE = new BureauAPI();

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI", f = "BureauAPI.kt", l = {145, 151}, m = "getUserId")
    public static final class COM6 extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BureauAPI f15685a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f15687d;

        public COM6(d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.f15687d |= Integer.MIN_VALUE;
            return BureauAPI.this.getUserId(this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$setFlow$1", f = "BureauAPI.kt", l = {121}, m = "invokeSuspend")
    @Instrumented
    public static final class COM7 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15688a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public COM7(String str, d dVar) {
            super(2, dVar);
            this.b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new COM7(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((COM7) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15688a;
            if (i2 == 0) {
                l.b(obj);
                g1 initJob = BureauAPI.INSTANCE.getInitJob();
                if (initJob != null) {
                    this.f15688a = 1;
                    if (initJob.M(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-67694830146947L));
                    return null;
                }
                l.b(obj);
            }
            if (!BureauAPI.INSTANCE.isInitialized()) {
                LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-67548801258883L), Deobfuscator$devicefingerprint$Release.getString(-67591750931843L));
                return Unit.f87273a;
            }
            b2.z.getClass();
            b2 b2Var = b2.A;
            if (b2Var != null) {
                String str = this.b;
                Deobfuscator$devicefingerprint$Release.getString(-77508830418307L);
                str.getClass();
                try {
                    if (b2Var.h()) {
                        b2Var.g().a(Deobfuscator$devicefingerprint$Release.getString(-77530305254787L), new JsonObject());
                    }
                    in.swiggy.dls.componentkit.restaurantlist.usecase.a.c().f12929e = str;
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                    if (b2Var.h()) {
                        b2Var.g().b(Deobfuscator$devicefingerprint$Release.getString(-77590434796931L), th);
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$submit$2", f = "BureauAPI.kt", l = {}, m = "invokeSuspend")
    public static final class COM9 extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DataCallback f15689a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public COM9(DataCallback dataCallback, d dVar) {
            super(1, dVar);
            this.f15689a = dataCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new COM9(this.f15689a, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((COM9) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f15689a.onError(new ErrorResponse(Deobfuscator$devicefingerprint$Release.getString(-64263151277443L), Deobfuscator$devicefingerprint$Release.getString(-64503669446019L), null));
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$submitWithEventId$2", f = "BureauAPI.kt", l = {}, m = "invokeSuspend")
    public static final class CON extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DataCallback f15690a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CON(DataCallback dataCallback, String str, d dVar) {
            super(1, dVar);
            this.f15690a = dataCallback;
            this.b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new CON(this.f15690a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((CON) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f15690a.onError(new ErrorResponse(Deobfuscator$devicefingerprint$Release.getString(-83349985940867L), Deobfuscator$devicefingerprint$Release.getString(-83453065155971L), this.b));
            return Unit.f87273a;
        }
    }

    public static final class LPT3 extends Lambda implements Function1<String, Unit> {
        public final /* synthetic */ DataCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT3(DataCallback dataCallback) {
            super(1);
            this.b = dataCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            this.b.onError(new ErrorResponse(Deobfuscator$devicefingerprint$Release.getString(-66947505837443L), Deobfuscator$devicefingerprint$Release.getString(-67063469954435L), null));
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$init$1", f = "BureauAPI.kt", l = {68}, m = "invokeSuspend")
    public static final class LPT5 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15691a;
        public final /* synthetic */ BureauConfig b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT5(BureauConfig bureauConfig, d dVar) {
            super(2, dVar);
            this.b = bureauConfig;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new LPT5(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((LPT5) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15691a;
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar = b2.z;
                this.f15691a = 1;
                if (aVar.d(this.b, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-8398511658371L));
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$launchSubmit$1", f = "BureauAPI.kt", l = {171, 174, 179, 183, 184, 185, 186, 187}, m = "invokeSuspend")
    @Instrumented
    public static final class LPT8 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15692a;
        public final /* synthetic */ Function1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function1 f15693c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function1 f15694d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT8(Function1 function1, Function1 function2, Function1 function3, d dVar) {
            super(2, dVar);
            this.b = function1;
            this.f15693c = function2;
            this.f15694d = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new LPT8(this.b, this.f15693c, this.f15694d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((LPT8) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0058  */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:28:0x0086  */
        /* JADX WARN: Code duplicated, block: B:30:0x008e  */
        /* JADX WARN: Code duplicated, block: B:32:0x0092  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:42:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:44:0x00be  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
        /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:54:0x00de  */
        /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
        
            if (r4.invoke(r3) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        
            if (r4.invoke(r3) == r0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x00f2, code lost:
        
            if (r3.f15694d.invoke(r3) == r0) goto L59;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            g1 g1Var;
            Function1 function1;
            Function1 function2;
            g1 addModuleJob;
            g1 g1Var2;
            g1 g1Var3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            switch (this.f15692a) {
                case 0:
                    l.b(obj);
                    g1 initJob = BureauAPI.INSTANCE.getInitJob();
                    if (initJob != null) {
                        this.f15692a = 1;
                        if (initJob.M(this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (!BureauAPI.INSTANCE.isInitialized()) {
                        LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-53972409636227L), Deobfuscator$devicefingerprint$Release.getString(-54015359309187L));
                        function2 = this.b;
                        if (function2 != null) {
                            this.f15692a = 2;
                            break;
                        }
                        BureauAPI.submitGuard.a();
                        return Unit.f87273a;
                    }
                    if (BureauBackendConfig.INSTANCE.isSubmitKillSwitchEnabled()) {
                        function1 = this.f15693c;
                        if (function1 != null) {
                            this.f15692a = 3;
                            break;
                        }
                        BureauAPI.submitGuard.a();
                        return Unit.f87273a;
                    }
                    g1Var = BureauAPI.setMetaInfoJob;
                    if (g1Var != null) {
                        addModuleJob = BureauAPI.INSTANCE.getAddModuleJob();
                        if (addModuleJob != null) {
                            g1Var2 = BureauAPI.setFlowJob;
                            if (g1Var2 != null) {
                                g1Var3 = BureauAPI.setUserIdJob;
                                if (g1Var3 != null) {
                                    this.f15692a = 8;
                                } else {
                                    this.f15692a = 7;
                                    if (g1Var3.M(this) != coroutineSingletons) {
                                        this.f15692a = 8;
                                    }
                                }
                            } else {
                                this.f15692a = 6;
                                if (g1Var2.M(this) != coroutineSingletons) {
                                    g1Var3 = BureauAPI.setUserIdJob;
                                    if (g1Var3 != null) {
                                        this.f15692a = 8;
                                    } else {
                                        this.f15692a = 7;
                                        if (g1Var3.M(this) != coroutineSingletons) {
                                            this.f15692a = 8;
                                        }
                                    }
                                }
                            }
                        } else {
                            this.f15692a = 5;
                            if (addModuleJob.M(this) != coroutineSingletons) {
                                g1Var2 = BureauAPI.setFlowJob;
                                if (g1Var2 != null) {
                                    g1Var3 = BureauAPI.setUserIdJob;
                                    if (g1Var3 != null) {
                                        this.f15692a = 8;
                                    } else {
                                        this.f15692a = 7;
                                        if (g1Var3.M(this) != coroutineSingletons) {
                                            this.f15692a = 8;
                                        }
                                    }
                                } else {
                                    this.f15692a = 6;
                                    if (g1Var2.M(this) != coroutineSingletons) {
                                        g1Var3 = BureauAPI.setUserIdJob;
                                        if (g1Var3 != null) {
                                            this.f15692a = 8;
                                        } else {
                                            this.f15692a = 7;
                                            if (g1Var3.M(this) != coroutineSingletons) {
                                                this.f15692a = 8;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        this.f15692a = 4;
                        if (g1Var.M(this) != coroutineSingletons) {
                            addModuleJob = BureauAPI.INSTANCE.getAddModuleJob();
                            if (addModuleJob != null) {
                                g1Var2 = BureauAPI.setFlowJob;
                                if (g1Var2 != null) {
                                    g1Var3 = BureauAPI.setUserIdJob;
                                    if (g1Var3 != null) {
                                        this.f15692a = 8;
                                    } else {
                                        this.f15692a = 7;
                                        if (g1Var3.M(this) != coroutineSingletons) {
                                            this.f15692a = 8;
                                        }
                                    }
                                } else {
                                    this.f15692a = 6;
                                    if (g1Var2.M(this) != coroutineSingletons) {
                                        g1Var3 = BureauAPI.setUserIdJob;
                                        if (g1Var3 != null) {
                                            this.f15692a = 8;
                                        } else {
                                            this.f15692a = 7;
                                            if (g1Var3.M(this) != coroutineSingletons) {
                                                this.f15692a = 8;
                                            }
                                        }
                                    }
                                }
                            } else {
                                this.f15692a = 5;
                                if (addModuleJob.M(this) != coroutineSingletons) {
                                    g1Var2 = BureauAPI.setFlowJob;
                                    if (g1Var2 != null) {
                                        g1Var3 = BureauAPI.setUserIdJob;
                                        if (g1Var3 != null) {
                                            this.f15692a = 8;
                                        } else {
                                            this.f15692a = 7;
                                            if (g1Var3.M(this) != coroutineSingletons) {
                                                this.f15692a = 8;
                                            }
                                        }
                                    } else {
                                        this.f15692a = 6;
                                        if (g1Var2.M(this) != coroutineSingletons) {
                                            g1Var3 = BureauAPI.setUserIdJob;
                                            if (g1Var3 != null) {
                                                this.f15692a = 8;
                                            } else {
                                                this.f15692a = 7;
                                                if (g1Var3.M(this) != coroutineSingletons) {
                                                    this.f15692a = 8;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                    return coroutineSingletons;
                case 1:
                    l.b(obj);
                    if (!BureauAPI.INSTANCE.isInitialized()) {
                        LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-53972409636227L), Deobfuscator$devicefingerprint$Release.getString(-54015359309187L));
                        function2 = this.b;
                        if (function2 != null) {
                            this.f15692a = 2;
                            break;
                        }
                        BureauAPI.submitGuard.a();
                        return Unit.f87273a;
                    }
                    if (BureauBackendConfig.INSTANCE.isSubmitKillSwitchEnabled()) {
                        function1 = this.f15693c;
                        if (function1 != null) {
                            this.f15692a = 3;
                            break;
                        }
                        BureauAPI.submitGuard.a();
                        return Unit.f87273a;
                    }
                    g1Var = BureauAPI.setMetaInfoJob;
                    if (g1Var != null) {
                        addModuleJob = BureauAPI.INSTANCE.getAddModuleJob();
                        if (addModuleJob != null) {
                            g1Var2 = BureauAPI.setFlowJob;
                            if (g1Var2 != null) {
                                g1Var3 = BureauAPI.setUserIdJob;
                                if (g1Var3 != null) {
                                    this.f15692a = 8;
                                } else {
                                    this.f15692a = 7;
                                    if (g1Var3.M(this) != coroutineSingletons) {
                                        this.f15692a = 8;
                                    }
                                }
                            } else {
                                this.f15692a = 6;
                                if (g1Var2.M(this) != coroutineSingletons) {
                                    g1Var3 = BureauAPI.setUserIdJob;
                                    if (g1Var3 != null) {
                                        this.f15692a = 8;
                                    } else {
                                        this.f15692a = 7;
                                        if (g1Var3.M(this) != coroutineSingletons) {
                                            this.f15692a = 8;
                                        }
                                    }
                                }
                            }
                        } else {
                            this.f15692a = 5;
                            if (addModuleJob.M(this) != coroutineSingletons) {
                                g1Var2 = BureauAPI.setFlowJob;
                                if (g1Var2 != null) {
                                    g1Var3 = BureauAPI.setUserIdJob;
                                    if (g1Var3 != null) {
                                        this.f15692a = 8;
                                    } else {
                                        this.f15692a = 7;
                                        if (g1Var3.M(this) != coroutineSingletons) {
                                            this.f15692a = 8;
                                        }
                                    }
                                } else {
                                    this.f15692a = 6;
                                    if (g1Var2.M(this) != coroutineSingletons) {
                                        g1Var3 = BureauAPI.setUserIdJob;
                                        if (g1Var3 != null) {
                                            this.f15692a = 8;
                                        } else {
                                            this.f15692a = 7;
                                            if (g1Var3.M(this) != coroutineSingletons) {
                                                this.f15692a = 8;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        this.f15692a = 4;
                        if (g1Var.M(this) != coroutineSingletons) {
                            addModuleJob = BureauAPI.INSTANCE.getAddModuleJob();
                            if (addModuleJob != null) {
                                g1Var2 = BureauAPI.setFlowJob;
                                if (g1Var2 != null) {
                                    g1Var3 = BureauAPI.setUserIdJob;
                                    if (g1Var3 != null) {
                                        this.f15692a = 8;
                                    } else {
                                        this.f15692a = 7;
                                        if (g1Var3.M(this) != coroutineSingletons) {
                                            this.f15692a = 8;
                                        }
                                    }
                                } else {
                                    this.f15692a = 6;
                                    if (g1Var2.M(this) != coroutineSingletons) {
                                        g1Var3 = BureauAPI.setUserIdJob;
                                        if (g1Var3 != null) {
                                            this.f15692a = 8;
                                        } else {
                                            this.f15692a = 7;
                                            if (g1Var3.M(this) != coroutineSingletons) {
                                                this.f15692a = 8;
                                            }
                                        }
                                    }
                                }
                            } else {
                                this.f15692a = 5;
                                if (addModuleJob.M(this) != coroutineSingletons) {
                                    g1Var2 = BureauAPI.setFlowJob;
                                    if (g1Var2 != null) {
                                        g1Var3 = BureauAPI.setUserIdJob;
                                        if (g1Var3 != null) {
                                            this.f15692a = 8;
                                        } else {
                                            this.f15692a = 7;
                                            if (g1Var3.M(this) != coroutineSingletons) {
                                                this.f15692a = 8;
                                            }
                                        }
                                    } else {
                                        this.f15692a = 6;
                                        if (g1Var2.M(this) != coroutineSingletons) {
                                            g1Var3 = BureauAPI.setUserIdJob;
                                            if (g1Var3 != null) {
                                                this.f15692a = 8;
                                            } else {
                                                this.f15692a = 7;
                                                if (g1Var3.M(this) != coroutineSingletons) {
                                                    this.f15692a = 8;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                    return coroutineSingletons;
                case 2:
                    l.b(obj);
                    BureauAPI.submitGuard.a();
                    return Unit.f87273a;
                case 3:
                    l.b(obj);
                    BureauAPI.submitGuard.a();
                    return Unit.f87273a;
                case 4:
                    l.b(obj);
                    addModuleJob = BureauAPI.INSTANCE.getAddModuleJob();
                    if (addModuleJob != null) {
                        this.f15692a = 5;
                        if (addModuleJob.M(this) != coroutineSingletons) {
                            g1Var2 = BureauAPI.setFlowJob;
                            if (g1Var2 != null) {
                                g1Var3 = BureauAPI.setUserIdJob;
                                if (g1Var3 != null) {
                                    this.f15692a = 8;
                                } else {
                                    this.f15692a = 7;
                                    if (g1Var3.M(this) != coroutineSingletons) {
                                        this.f15692a = 8;
                                    }
                                }
                            } else {
                                this.f15692a = 6;
                                if (g1Var2.M(this) != coroutineSingletons) {
                                    g1Var3 = BureauAPI.setUserIdJob;
                                    if (g1Var3 != null) {
                                        this.f15692a = 8;
                                    } else {
                                        this.f15692a = 7;
                                        if (g1Var3.M(this) != coroutineSingletons) {
                                            this.f15692a = 8;
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    } else {
                        g1Var2 = BureauAPI.setFlowJob;
                        if (g1Var2 != null) {
                            g1Var3 = BureauAPI.setUserIdJob;
                            if (g1Var3 != null) {
                                this.f15692a = 8;
                            } else {
                                this.f15692a = 7;
                                if (g1Var3.M(this) != coroutineSingletons) {
                                    this.f15692a = 8;
                                }
                            }
                        } else {
                            this.f15692a = 6;
                            if (g1Var2.M(this) != coroutineSingletons) {
                                g1Var3 = BureauAPI.setUserIdJob;
                                if (g1Var3 != null) {
                                    this.f15692a = 8;
                                } else {
                                    this.f15692a = 7;
                                    if (g1Var3.M(this) != coroutineSingletons) {
                                        this.f15692a = 8;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    return coroutineSingletons;
                case 5:
                    l.b(obj);
                    g1Var2 = BureauAPI.setFlowJob;
                    if (g1Var2 != null) {
                        this.f15692a = 6;
                        if (g1Var2.M(this) != coroutineSingletons) {
                            g1Var3 = BureauAPI.setUserIdJob;
                            if (g1Var3 != null) {
                                this.f15692a = 8;
                            } else {
                                this.f15692a = 7;
                                if (g1Var3.M(this) != coroutineSingletons) {
                                    this.f15692a = 8;
                                }
                            }
                        }
                        break;
                    } else {
                        g1Var3 = BureauAPI.setUserIdJob;
                        if (g1Var3 != null) {
                            this.f15692a = 8;
                        } else {
                            this.f15692a = 7;
                            if (g1Var3.M(this) != coroutineSingletons) {
                                this.f15692a = 8;
                            }
                        }
                        break;
                    }
                    return coroutineSingletons;
                case 6:
                    l.b(obj);
                    g1Var3 = BureauAPI.setUserIdJob;
                    if (g1Var3 != null) {
                        this.f15692a = 7;
                        if (g1Var3.M(this) != coroutineSingletons) {
                            this.f15692a = 8;
                        }
                        break;
                    } else {
                        this.f15692a = 8;
                        break;
                    }
                    return coroutineSingletons;
                case 7:
                    l.b(obj);
                    this.f15692a = 8;
                    break;
                case 8:
                    l.b(obj);
                    return Unit.f87273a;
                default:
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-54118438524291L));
                    return null;
            }
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$addModule$1", f = "BureauAPI.kt", l = {b.DEFAULT_CHILD_WIDGET_DIRECTION, 81}, m = "invokeSuspend")
    @Instrumented
    public static final class LPT9 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15695a;
        public final /* synthetic */ g1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT9(g1 g1Var, d dVar) {
            super(2, dVar);
            this.b = g1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new LPT9(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((LPT9) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b  */
        /* JADX WARN: Code duplicated, block: B:24:0x0063  */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
        
            if (r6.M(r5) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15695a;
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                } else {
                    if (i2 != 2) {
                        e.f(Deobfuscator$devicefingerprint$Release.getString(-83826727310723L));
                        return null;
                    }
                    l.b(obj);
                }
                if (!BureauAPI.INSTANCE.isInitialized()) {
                    LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-83680698422659L), Deobfuscator$devicefingerprint$Release.getString(-83723648095619L));
                    return Unit.f87273a;
                }
                b2.z.getClass();
                Deobfuscator$devicefingerprint$Release.getString(-66148641920387L);
                throw null;
            }
            l.b(obj);
            g1 initJob = BureauAPI.INSTANCE.getInitJob();
            if (initJob != null) {
                this.f15695a = 1;
                if (initJob.M(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            g1 g1Var = this.b;
            if (g1Var != null) {
                this.f15695a = 2;
            }
            if (!BureauAPI.INSTANCE.isInitialized()) {
                LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-83680698422659L), Deobfuscator$devicefingerprint$Release.getString(-83723648095619L));
                return Unit.f87273a;
            }
            b2.z.getClass();
            Deobfuscator$devicefingerprint$Release.getString(-66148641920387L);
            throw null;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$submitWithEventId$3", f = "BureauAPI.kt", l = {}, m = "invokeSuspend")
    public static final class NUL extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ DataCallback f15696a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUL(DataCallback dataCallback, String str, d dVar) {
            super(1, dVar);
            this.f15696a = dataCallback;
            this.b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new NUL(this.f15696a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((NUL) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f15696a.onError(new ErrorResponse(Deobfuscator$devicefingerprint$Release.getString(-64825791993219L), Deobfuscator$devicefingerprint$Release.getString(-65066310161795L), this.b));
            return Unit.f87273a;
        }
    }

    public static final class a0b1c2 extends Lambda implements Function1<String, Unit> {
        public final /* synthetic */ Ref$ObjectRef b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a0b1c2(Ref$ObjectRef ref$ObjectRef) {
            super(1);
            this.b = ref$ObjectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            String string = (String) obj;
            if (string == null) {
                string = Deobfuscator$devicefingerprint$Release.getString(-8780763747715L);
            }
            this.b.f87429a = string;
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$getPayload$4", f = "BureauAPI.kt", l = {340}, m = "invokeSuspend")
    public static final class check extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15697a;
        public final /* synthetic */ PayLoadCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public check(PayLoadCallback payLoadCallback, d dVar) {
            super(1, dVar);
            this.b = payLoadCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new check(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((check) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15697a;
            if (i2 == 0) {
                l.b(obj);
                h hVar = new h(this.b, 24);
                com.airbnb.lottie.network.d dVar = new com.airbnb.lottie.network.d(hVar, 20);
                b2.z.getClass();
                b2 b2Var = b2.A;
                if (b2Var != null) {
                    DataCallback dataCallbackGuardedCallback = BureauAPI.INSTANCE.guardedCallback(dVar);
                    this.f15697a = 1;
                    Object objD = b2Var.d(dataCallbackGuardedCallback, hVar, null, this);
                    if (objD != coroutineSingletons) {
                        objD = Unit.f87273a;
                    }
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-84032885740931L));
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: com.bureau.devicefingerprint.BureauAPI$continue, reason: invalid class name */
    public static final class Ccontinue extends Lambda implements Function1<String, Unit> {
        public final /* synthetic */ DataCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ccontinue(DataCallback dataCallback) {
            super(1);
            this.b = dataCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            this.b.onError(new ErrorResponse(Deobfuscator$devicefingerprint$Release.getString(-64125712323971L), Deobfuscator$devicefingerprint$Release.getString(-64241676440963L), null));
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: com.bureau.devicefingerprint.BureauAPI$extends, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$setUserId$1", f = "BureauAPI.kt", l = {134}, m = "invokeSuspend")
    @Instrumented
    public static final class Cextends extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15698a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cextends(String str, d dVar) {
            super(2, dVar);
            this.b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new Cextends(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((Cextends) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15698a;
            if (i2 == 0) {
                l.b(obj);
                g1 initJob = BureauAPI.INSTANCE.getInitJob();
                if (initJob != null) {
                    this.f15698a = 1;
                    if (initJob.M(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-81288401638787L));
                    return null;
                }
                l.b(obj);
            }
            if (!BureauAPI.INSTANCE.isInitialized()) {
                LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-81142372750723L), Deobfuscator$devicefingerprint$Release.getString(-81185322423683L));
                return Unit.f87273a;
            }
            b2.z.getClass();
            b2 b2Var = b2.A;
            if (b2Var != null) {
                String str = this.b;
                Deobfuscator$devicefingerprint$Release.getString(-77199592772995L);
                str.getClass();
                try {
                    if (b2Var.h()) {
                        b2Var.g().a(Deobfuscator$devicefingerprint$Release.getString(-77229657544067L), new JsonObject());
                    }
                    in.swiggy.dls.componentkit.restaurantlist.usecase.a.c().f12928d = str;
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                    if (b2Var.h()) {
                        b2Var.g().b(Deobfuscator$devicefingerprint$Release.getString(-77298377020803L), th);
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: com.bureau.devicefingerprint.BureauAPI$finally, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$getPayload$3", f = "BureauAPI.kt", l = {}, m = "invokeSuspend")
    public static final class Cfinally extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PayLoadCallback f15699a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cfinally(PayLoadCallback payLoadCallback, d dVar) {
            super(1, dVar);
            this.f15699a = payLoadCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new Cfinally(this.f15699a, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Cfinally) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f15699a.onError(new ErrorResponsePayloadCallback(GetPayloadError.GET_PAYLOAD_IN_PROGRESS, null));
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$asyncSubmit$2", f = "BureauAPI.kt", l = {230}, m = "invokeSuspend")
    public static final class key extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15700a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public key(String str, d dVar) {
            super(1, dVar);
            this.b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new key(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((key) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15700a;
            if (i2 == 0) {
                l.b(obj);
                b2.z.getClass();
                b2 b2Var = b2.A;
                if (b2Var != null) {
                    String str = this.b;
                    DataCallback dataCallbackGuardedCallback = BureauAPI.INSTANCE.guardedCallback(new com.moengage.core.internal.utils.a(20));
                    this.f15700a = 1;
                    Object objD = b2Var.d(dataCallbackGuardedCallback, null, str, this);
                    if (objD != coroutineSingletons) {
                        objD = Unit.f87273a;
                    }
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-75129418536323L));
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: com.bureau.devicefingerprint.BureauAPI$public, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$getPayload$2", f = "BureauAPI.kt", l = {}, m = "invokeSuspend")
    public static final class Cpublic extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PayLoadCallback f15701a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cpublic(PayLoadCallback payLoadCallback, d dVar) {
            super(1, dVar);
            this.f15701a = payLoadCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new Cpublic(this.f15701a, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Cpublic) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f15701a.onError(new ErrorResponsePayloadCallback(GetPayloadError.INIT_REQUIRED, null));
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$submitWithEventId$4", f = "BureauAPI.kt", l = {279}, m = "invokeSuspend")
    public static final class valid extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15702a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ DataCallback f15703c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public valid(DataCallback dataCallback, String str, d dVar) {
            super(1, dVar);
            this.b = str;
            this.f15703c = dataCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new valid(this.f15703c, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((valid) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15702a;
            if (i2 == 0) {
                l.b(obj);
                b2.z.getClass();
                b2 b2Var = b2.A;
                if (b2Var != null) {
                    String str = this.b;
                    DataCallback dataCallbackGuardedCallback = BureauAPI.INSTANCE.guardedCallback(this.f15703c);
                    this.f15702a = 1;
                    Object objD = b2Var.d(dataCallbackGuardedCallback, null, str, this);
                    if (objD != coroutineSingletons) {
                        objD = Unit.f87273a;
                    }
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-9197375575427L));
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$setMetaInfo$1", f = "BureauAPI.kt", l = {96}, m = "invokeSuspend")
    @Instrumented
    public static final class verify extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15704a;
        public final /* synthetic */ Map b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public verify(Map map, d dVar) {
            super(2, dVar);
            this.b = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new verify(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((verify) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15704a;
            if (i2 == 0) {
                l.b(obj);
                g1 initJob = BureauAPI.INSTANCE.getInitJob();
                if (initJob != null) {
                    this.f15704a = 1;
                    if (initJob.M(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-55479943157123L));
                    return null;
                }
                l.b(obj);
            }
            if (!BureauAPI.INSTANCE.isInitialized()) {
                LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-54801338324355L), Deobfuscator$devicefingerprint$Release.getString(-54844287997315L));
                return Unit.f87273a;
            }
            if (this.b.keySet().size() > 50) {
                LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-54947367212419L), Deobfuscator$devicefingerprint$Release.getString(-54990316885379L));
                return Unit.f87273a;
            }
            for (Map.Entry entry : this.b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str.length() > 500 || str2.length() > 500) {
                    LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-55196475315587L), Deobfuscator$devicefingerprint$Release.getString(-55239424988547L));
                    return Unit.f87273a;
                }
            }
            b2.z.getClass();
            b2 b2Var = b2.A;
            if (b2Var != null) {
                Map<String, String> map = this.b;
                Deobfuscator$devicefingerprint$Release.getString(-77650564339075L);
                map.getClass();
                try {
                    if (b2Var.h()) {
                        b2Var.g().a(Deobfuscator$devicefingerprint$Release.getString(-77689219044739L), new JsonObject());
                    }
                    b2Var.f12940f.setClientMetaInfo(map);
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                    if (b2Var.h()) {
                        b2Var.g().b(Deobfuscator$devicefingerprint$Release.getString(-77766528456067L), th);
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: com.bureau.devicefingerprint.BureauAPI$while, reason: invalid class name */
    public static final class Cwhile extends Lambda implements Function1<String, Unit> {
        public final /* synthetic */ PayLoadCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Cwhile(PayLoadCallback payLoadCallback) {
            super(1);
            this.b = payLoadCallback;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            this.b.onError(new ErrorResponsePayloadCallback(GetPayloadError.GET_PAYLOAD_IN_PROGRESS, null));
            return Unit.f87273a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.BureauAPI$submit$3", f = "BureauAPI.kt", l = {212}, m = "invokeSuspend")
    public static final class x9y8z7 extends SuspendLambda implements Function1<d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15705a;
        public final /* synthetic */ DataCallback b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x9y8z7(DataCallback dataCallback, d dVar) {
            super(1, dVar);
            this.b = dataCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(d dVar) {
            return new x9y8z7(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((x9y8z7) create((d) obj)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15705a;
            if (i2 == 0) {
                l.b(obj);
                b2.z.getClass();
                b2 b2Var = b2.A;
                if (b2Var != null) {
                    DataCallback dataCallbackGuardedCallback = BureauAPI.INSTANCE.guardedCallback(this.b);
                    this.f15705a = 1;
                    Object objD = b2Var.d(dataCallbackGuardedCallback, null, null, this);
                    if (objD != coroutineSingletons) {
                        objD = Unit.f87273a;
                    }
                    if (objD == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i2 != 1) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-71543120844163L));
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    static {
        a aVar = new a();
        coroutineContextProvider = aVar;
        coroutineContextProviderMain = new c(n.a((CoroutineContext) aVar.f15669a.getF87262a()));
        coroutineContextProviderIO = new c(n.a((CoroutineContext) aVar.b.getF87262a()));
        submitGuard = new k1();
    }

    private BureauAPI() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DataCallback guardedCallback(DataCallback callback) {
        return new f.b(callback);
    }

    private final void launchSubmit(String guardEventId, Function1<? super String, Unit> onDuplicate, Function1<? super d<? super Unit>, ? extends Object> onInitFailure, Function1<? super d<? super Unit>, ? extends Object> onKillSwitchEnabled, Function1<? super d<? super Unit>, ? extends Object> action) {
        in.swiggy.android.accounts.utils.b j1Var;
        k1 k1Var = submitGuard;
        synchronized (k1Var.f87258a) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z = k1Var.b && jCurrentTimeMillis - k1Var.f87259c >= 5000;
                if (!k1Var.b || z) {
                    k1Var.b = true;
                    k1Var.f87259c = jCurrentTimeMillis;
                    k1Var.f87260d = guardEventId;
                    j1Var = i1.f27511h;
                } else {
                    j1Var = new j1(k1Var.f87260d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!(j1Var instanceof j1)) {
            c.a(coroutineContextProviderIO, new LPT8(onInitFailure, onKillSwitchEnabled, action, null));
        } else if (onDuplicate != null) {
            onDuplicate.invoke(((j1) j1Var).f87221h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void launchSubmit$default(BureauAPI bureauAPI, String str, Function1 function1, Function1 function2, Function1 function3, Function1 function4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        if ((i2 & 4) != 0) {
            function2 = null;
        }
        if ((i2 & 8) != 0) {
            function3 = null;
        }
        bureauAPI.launchSubmit(str, function1, function2, function3, function4);
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    @NotNull
    public BureauAPI addModule(@NotNull com.bureau.base.h module) {
        Deobfuscator$devicefingerprint$Release.getString(-67931053348227L);
        module.getClass();
        addModuleJob = c.a(coroutineContextProviderIO, new LPT9(addModuleJob, null));
        return this;
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    @NotNull
    public String asyncSubmit() {
        if (BureauBackendConfig.INSTANCE.isSubmitKillSwitchEnabled()) {
            LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-68450744391043L), Deobfuscator$devicefingerprint$Release.getString(-68493694064003L));
            return Deobfuscator$devicefingerprint$Release.getString(-68734212232579L);
        }
        String string = UUID.randomUUID().toString();
        Deobfuscator$devicefingerprint$Release.getString(-68738507199875L);
        string.getClass();
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = string;
        launchSubmit$default(this, string, new a0b1c2(ref$ObjectRef), null, null, new key(string, null), 12, null);
        return (String) ref$ObjectRef.f87429a;
    }

    public final g1 getAddModuleJob() {
        return addModuleJob;
    }

    @NotNull
    public final c getCoroutineContextProviderIO() {
        return coroutineContextProviderIO;
    }

    @NotNull
    public final c getCoroutineContextProviderMain() {
        return coroutineContextProviderMain;
    }

    public final g1 getInitJob() {
        return initJob;
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    public void getPayload(@NotNull PayLoadCallback payLoadCallback) {
        Deobfuscator$devicefingerprint$Release.getString(-68914600859011L);
        payLoadCallback.getClass();
        launchSubmit$default(this, null, new Cwhile(payLoadCallback), new Cpublic(payLoadCallback, null), new Cfinally(payLoadCallback, null), new check(payLoadCallback, null), 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c A[Catch: all -> 0x00ad, TryCatch #0 {all -> 0x00ad, blocks: (B:33:0x0096, B:35:0x009c, B:38:0x00af), top: B:46:0x0096 }] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        if (r6.M(r0) == r1) goto L29;
     */
    @Override // com.bureau.devicefingerprint.IBureauApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getUserId(@NotNull d<? super String> dVar) {
        COM6 com6;
        b2 b2Var;
        String string;
        if (dVar instanceof COM6) {
            com6 = (COM6) dVar;
            int i2 = com6.f15687d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                com6.f15687d = i2 - Integer.MIN_VALUE;
            } else {
                com6 = new COM6(dVar);
            }
        } else {
            com6 = new COM6(dVar);
        }
        Object obj = com6.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = com6.f15687d;
        if (i3 != 0) {
            if (i3 == 1) {
                this = com6.f15685a;
                l.b(obj);
            } else {
                if (i3 != 2) {
                    e.f(Deobfuscator$devicefingerprint$Release.getString(-68205931255171L));
                    return null;
                }
                l.b(obj);
            }
            b2.z.getClass();
            b2Var = b2.A;
            if (b2Var != null) {
                string = Deobfuscator$devicefingerprint$Release.getString(-77367096497539L);
                try {
                    if (b2Var.h()) {
                        b2Var.g().a(Deobfuscator$devicefingerprint$Release.getString(-77371391464835L), new JsonObject());
                    }
                    string = (String) in.swiggy.dls.componentkit.restaurantlist.usecase.a.c().f12928d;
                } catch (Throwable th) {
                    ExceptionSafeExecutorKt.logError(th);
                    if (b2Var.h()) {
                        b2Var.g().b(Deobfuscator$devicefingerprint$Release.getString(-77440110941571L), th);
                    }
                }
                if (string != null) {
                    return string;
                }
            }
            return Deobfuscator$devicefingerprint$Release.getString(-68201636287875L);
        }
        l.b(obj);
        g1 g1Var = initJob;
        if (g1Var != null) {
            com6.f15685a = this;
            com6.f15687d = 1;
            if (g1Var.M(com6) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (!this.isInitialized()) {
            LogInstrumentation.e(Deobfuscator$devicefingerprint$Release.getString(-68051312432515L), Deobfuscator$devicefingerprint$Release.getString(-68094262105475L));
            return Deobfuscator$devicefingerprint$Release.getString(-68197341320579L);
        }
        g1 g1Var2 = setUserIdJob;
        if (g1Var2 != null) {
            com6.f15685a = null;
            com6.f15687d = 2;
        }
        b2.z.getClass();
        b2Var = b2.A;
        if (b2Var != null) {
            string = Deobfuscator$devicefingerprint$Release.getString(-77367096497539L);
            if (b2Var.h()) {
                b2Var.g().a(Deobfuscator$devicefingerprint$Release.getString(-77371391464835L), new JsonObject());
            }
            string = (String) in.swiggy.dls.componentkit.restaurantlist.usecase.a.c().f12928d;
            if (string != null) {
                return string;
            }
        }
        return Deobfuscator$devicefingerprint$Release.getString(-68201636287875L);
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    @NotNull
    public BureauAPI init(@NotNull BureauConfig config, Activity activity) {
        Deobfuscator$devicefingerprint$Release.getString(-67900988577155L);
        config.getClass();
        g1 g1Var = initJob;
        if (g1Var != null) {
            g1Var.e(null);
        }
        initJob = c.a(coroutineContextProviderIO, new LPT5(config, null));
        return this;
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    public boolean isInitialized() {
        b2.z.getClass();
        return b2.A != null;
    }

    public final void setAddModuleJob(g1 g1Var) {
        addModuleJob = g1Var;
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    public void setFlow(@NotNull String flow) {
        Deobfuscator$devicefingerprint$Release.getString(-67999772824963L);
        flow.getClass();
        g1 g1Var = setFlowJob;
        if (g1Var != null) {
            g1Var.e(null);
        }
        setFlowJob = c.a(coroutineContextProviderIO, new COM7(flow, null));
    }

    public final void setInitJob(g1 g1Var) {
        initJob = g1Var;
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    public void setMetaInfo(@NotNull Map<String, String> metaInfo) {
        Deobfuscator$devicefingerprint$Release.getString(-67961118119299L);
        metaInfo.getClass();
        g1 g1Var = setMetaInfoJob;
        if (g1Var != null) {
            g1Var.e(null);
        }
        setMetaInfoJob = c.a(coroutineContextProviderIO, new verify(metaInfo, null));
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    public void setUserId(@NotNull String userId) {
        Deobfuscator$devicefingerprint$Release.getString(-68021247661443L);
        userId.getClass();
        g1 g1Var = setUserIdJob;
        if (g1Var != null) {
            g1Var.e(null);
        }
        setUserIdJob = c.a(coroutineContextProviderIO, new Cextends(userId, null));
    }

    @Override // com.bureau.devicefingerprint.IBureauApi
    public void submit(@NotNull DataCallback callback) {
        Deobfuscator$devicefingerprint$Release.getString(-68412089685379L);
        callback.getClass();
        launchSubmit$default(this, null, new LPT3(callback), null, new COM9(callback, null), new x9y8z7(callback, null), 5, null);
    }

    public final void submitWithEventId(@NotNull String eventId, @NotNull DataCallback callback) {
        Deobfuscator$devicefingerprint$Release.getString(-68841586414979L);
        eventId.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-68875946153347L);
        callback.getClass();
        launchSubmit(eventId, new Ccontinue(callback), new CON(callback, eventId, null), new NUL(callback, eventId, null), new valid(callback, eventId, null));
    }
}
