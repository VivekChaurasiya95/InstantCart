package io.ktor.client.plugins;

import io.ktor.utils.io.charsets.MalformedInputException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", f = "DefaultResponseValidation.kt", l = {42, SkeinParameters.PARAM_TYPE_MESSAGE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lio/ktor/client/call/e;", "response", "", "<anonymous>", "(Lio/ktor/client/call/e;)V"}, k = 3, mv = {2, 3, 0})
final class DefaultResponseValidationKt$addDefaultResponseValidation$1$1 extends SuspendLambda implements Function2<io.ktor.client.call.e, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.ktor.client.call.e f85890a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f85891c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85892d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f85893e;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DefaultResponseValidationKt$addDefaultResponseValidation$1$1 defaultResponseValidationKt$addDefaultResponseValidation$1$1 = new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(2, dVar);
        defaultResponseValidationKt$addDefaultResponseValidation$1$1.f85893e = obj;
        return defaultResponseValidationKt$addDefaultResponseValidation$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultResponseValidationKt$addDefaultResponseValidation$1$1) create((io.ktor.client.call.e) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i2;
        boolean z;
        io.ktor.client.call.e eVarD;
        io.ktor.client.call.e eVar;
        int i3;
        String str;
        Throwable responseException;
        io.ktor.client.call.e eVar2 = (io.ktor.client.call.e) this.f85893e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f85892d;
        try {
            if (i4 == 0) {
                kotlin.l.b(obj);
                boolean zBooleanValue = ((Boolean) eVar2.J2().getAttributes().b(l.f86028c)).booleanValue();
                if (!zBooleanValue) {
                    c.b.e("Skipping default response validation for " + eVar2.J2().c().getUrl());
                    return Unit.f87273a;
                }
                i2 = eVar2.d().f86229a;
                io.ktor.client.call.a aVarJ2 = eVar2.J2();
                if (i2 >= 300) {
                    io.ktor.util.e attributes = aVarJ2.getAttributes();
                    io.ktor.util.a aVar = c.f85998a;
                    attributes.getClass();
                    aVar.getClass();
                    if (!attributes.c().containsKey(aVar)) {
                        this.f85893e = eVar2;
                        this.b = zBooleanValue;
                        this.f85891c = i2;
                        this.f85892d = 1;
                        Object objA = io.ktor.client.call.b.a(aVarJ2, this);
                        if (objA != coroutineSingletons) {
                            z = zBooleanValue;
                            obj = objA;
                        }
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = this.f85891c;
                eVar = this.f85890a;
                try {
                    kotlin.l.b(obj);
                    str = (String) obj;
                } catch (MalformedInputException unused) {
                    str = "<body failed decoding>";
                }
                if (300 > i3 && i3 < 400) {
                    responseException = new RedirectResponseException(eVar, str);
                } else if (400 > i3 && i3 < 500) {
                    responseException = new ClientRequestException(eVar, str);
                } else if (500 <= i3 || i3 >= 600) {
                    responseException = new ResponseException(eVar, str);
                } else {
                    responseException = new ServerResponseException(eVar, str);
                }
                c.b.e("Default response validation for " + eVar2.J2().c().getUrl() + " failed with " + responseException);
                throw responseException;
            }
            i2 = this.f85891c;
            z = this.b;
            kotlin.l.b(obj);
            this.f85893e = eVar2;
            this.f85890a = eVarD;
            this.b = z;
            this.f85891c = i2;
            this.f85892d = 2;
            Object objB = io.ktor.client.statement.d.b(eVarD, Charsets.UTF_8, this);
            if (objB != coroutineSingletons) {
                obj = objB;
                eVar = eVarD;
                i3 = i2;
                str = (String) obj;
                if (300 > i3) {
                    if (400 > i3) {
                        if (500 <= i3) {
                            responseException = new ResponseException(eVar, str);
                        } else {
                            responseException = new ResponseException(eVar, str);
                        }
                    } else if (500 <= i3) {
                        responseException = new ResponseException(eVar, str);
                    } else {
                        responseException = new ResponseException(eVar, str);
                    }
                } else if (400 > i3) {
                    if (500 <= i3) {
                        responseException = new ResponseException(eVar, str);
                    } else {
                        responseException = new ResponseException(eVar, str);
                    }
                } else if (500 <= i3) {
                    responseException = new ResponseException(eVar, str);
                } else {
                    responseException = new ResponseException(eVar, str);
                }
                c.b.e("Default response validation for " + eVar2.J2().c().getUrl() + " failed with " + responseException);
                throw responseException;
            }
            return coroutineSingletons;
        } catch (MalformedInputException unused2) {
            eVar = eVarD;
            i3 = i2;
            str = "<body failed decoding>";
        }
        io.ktor.client.call.a aVar2 = (io.ktor.client.call.a) obj;
        aVar2.getAttributes().e(c.f85998a, Unit.f87273a);
        eVarD = aVar2.d();
    }
}
