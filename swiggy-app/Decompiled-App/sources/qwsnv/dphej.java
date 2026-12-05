package qwsnv;

import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import krrvc.rcibs;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class dphej implements Callback {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public final /* synthetic */ qwsnv f90888irjuc;

    @c(c = "com.phonepe.intent.sdk.network.OkHttpAPIManager$asyncRequest$1$onResponse$1$2", f = "OkHttpAPIManager.kt", l = {85}, m = "invokeSuspend")
    public static final class cqqlq extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: chmha, reason: collision with root package name */
        public final /* synthetic */ Response f90889chmha;

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public final /* synthetic */ qwsnv f90890cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public int f90891irjuc;

        /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
        public final /* synthetic */ Response f90892jmjou;

        @c(c = "com.phonepe.intent.sdk.network.OkHttpAPIManager$asyncRequest$1$onResponse$1$2$1", f = "OkHttpAPIManager.kt", l = {}, m = "invokeSuspend")
        public static final class irjuc extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
            public final /* synthetic */ Response f90893irjuc;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public irjuc(Response response, d<? super irjuc> dVar) {
                super(2, dVar);
                this.f90893irjuc = response;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new irjuc(this.f90893irjuc, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((irjuc) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                this.f90893irjuc.close();
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public cqqlq(qwsnv qwsnvVar, Response response, Response response2, d<? super cqqlq> dVar) {
            super(2, dVar);
            this.f90890cqqlq = qwsnvVar;
            this.f90889chmha = response;
            this.f90892jmjou = response2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new cqqlq(this.f90890cqqlq, this.f90889chmha, this.f90892jmjou, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((cqqlq) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f90891irjuc;
            if (i2 == 0) {
                l.b(obj);
                this.f90890cqqlq.irjuc(this.f90889chmha.getMessage(), this.f90889chmha.getCode());
                e eVar = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                irjuc irjucVar = new irjuc(this.f90892jmjou, null);
                this.f90891irjuc = 1;
                if (n.D(dVar, irjucVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    @c(c = "com.phonepe.intent.sdk.network.OkHttpAPIManager$asyncRequest$1$onResponse$1$1", f = "OkHttpAPIManager.kt", l = {77}, m = "invokeSuspend")
    public static final class irjuc extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: chmha, reason: collision with root package name */
        public final /* synthetic */ String f90894chmha;

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public final /* synthetic */ qwsnv f90895cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public int f90896irjuc;

        /* JADX INFO: renamed from: jmjou, reason: collision with root package name */
        public final /* synthetic */ Response f90897jmjou;

        /* JADX INFO: renamed from: qwsnv.dphej$irjuc$irjuc, reason: collision with other inner class name */
        @c(c = "com.phonepe.intent.sdk.network.OkHttpAPIManager$asyncRequest$1$onResponse$1$1$1", f = "OkHttpAPIManager.kt", l = {}, m = "invokeSuspend")
        public static final class C0147irjuc extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
            public final /* synthetic */ Response f90898irjuc;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0147irjuc(Response response, d<? super C0147irjuc> dVar) {
                super(2, dVar);
                this.f90898irjuc = response;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new C0147irjuc(this.f90898irjuc, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C0147irjuc) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                this.f90898irjuc.close();
                return Unit.f87273a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public irjuc(qwsnv qwsnvVar, String str, Response response, d<? super irjuc> dVar) {
            super(2, dVar);
            this.f90895cqqlq = qwsnvVar;
            this.f90894chmha = str;
            this.f90897jmjou = response;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new irjuc(this.f90895cqqlq, this.f90894chmha, this.f90897jmjou, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((irjuc) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f90896irjuc;
            if (i2 == 0) {
                l.b(obj);
                this.f90895cqqlq.cqqlq(this.f90894chmha);
                e eVar = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
                C0147irjuc c0147irjuc = new C0147irjuc(this.f90897jmjou, null);
                this.f90896irjuc = 1;
                if (n.D(dVar, c0147irjuc, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    public dphej(qwsnv qwsnvVar) {
        this.f90888irjuc = qwsnvVar;
    }

    @Override // okhttp3.Callback
    public final void onFailure(@NotNull Call call, @NotNull IOException iOException) {
        call.getClass();
        iOException.getClass();
        rcibs.irjuc("OkHttpAPIManager", Intrinsics.i(iOException.getLocalizedMessage(), "onFailure "));
    }

    @Override // okhttp3.Callback
    public final void onResponse(@NotNull Call call, @NotNull Response response) {
        call.getClass();
        response.getClass();
        qwsnv qwsnvVar = this.f90888irjuc;
        if (!response.getIsSuccessful()) {
            n.w(n.c(), null, null, new cqqlq(qwsnvVar, response, response, null), 3);
        } else {
            ResponseBody body = response.getBody();
            n.w(n.c(), null, null, new irjuc(qwsnvVar, body == null ? null : body.string(), response, null), 3);
        }
    }
}
