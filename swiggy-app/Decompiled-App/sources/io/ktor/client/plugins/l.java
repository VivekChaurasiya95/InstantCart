package io.ktor.client.plugins;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final org.slf4j.b f86027a = org.slf4j.d.c("io.ktor.client.plugins.HttpCallValidator");
    public static final io.ktor.client.plugins.api.c b = new io.ktor.client.plugins.api.c("HttpResponseValidator", HttpCallValidatorKt$HttpCallValidator$1.b, new a(3));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final io.ktor.util.a f86028c;

    static {
        kotlin.jvm.internal.a0 a0VarC;
        kotlin.jvm.internal.f fVarA = kotlin.jvm.internal.q.a(Boolean.class);
        try {
            a0VarC = kotlin.jvm.internal.q.c(Boolean.TYPE);
        } catch (Throwable unused) {
            a0VarC = null;
        }
        f86028c = new io.ktor.util.a("ExpectSuccessAttributeKey", new io.ktor.util.reflect.a(fVarA, a0VarC));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Unit a(List list, Throwable th, io.ktor.client.request.b bVar, ContinuationImpl continuationImpl) {
        HttpCallValidatorKt$HttpCallValidator$2$processException$1 httpCallValidatorKt$HttpCallValidator$2$processException$1;
        Iterator it;
        if (continuationImpl instanceof HttpCallValidatorKt$HttpCallValidator$2$processException$1) {
            httpCallValidatorKt$HttpCallValidator$2$processException$1 = (HttpCallValidatorKt$HttpCallValidator$2$processException$1) continuationImpl;
            int i2 = httpCallValidatorKt$HttpCallValidator$2$processException$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCallValidatorKt$HttpCallValidator$2$processException$1.b = i2 - Integer.MIN_VALUE;
            } else {
                httpCallValidatorKt$HttpCallValidator$2$processException$1 = new HttpCallValidatorKt$HttpCallValidator$2$processException$1(continuationImpl);
            }
        } else {
            httpCallValidatorKt$HttpCallValidator$2$processException$1 = new HttpCallValidatorKt$HttpCallValidator$2$processException$1(continuationImpl);
        }
        Object obj = httpCallValidatorKt$HttpCallValidator$2$processException$1.f85923a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = httpCallValidatorKt$HttpCallValidator$2$processException$1.b;
        if (i3 == 0) {
            kotlin.l.b(obj);
            f86027a.e("Processing exception " + th + " for request " + bVar.getUrl());
            it = list.iterator();
        } else {
            if (i3 != 1 && i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            it = null;
        }
        if (!it.hasNext()) {
            return Unit.f87273a;
        }
        if (it.next() == null) {
            androidx.work.impl.model.p.j();
            return null;
        }
        defpackage.e.c();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(List list, io.ktor.client.call.e eVar, ContinuationImpl continuationImpl) {
        HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1 httpCallValidatorKt$HttpCallValidator$2$validateResponse$1;
        Iterator it;
        int i2;
        io.ktor.client.call.e eVar2;
        if (continuationImpl instanceof HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1) {
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = (HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1) continuationImpl;
            int i3 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85927e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85927e = i3 - Integer.MIN_VALUE;
            } else {
                httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = new HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1(continuationImpl);
            }
        } else {
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1 = new HttpCallValidatorKt$HttpCallValidator$2$validateResponse$1(continuationImpl);
        }
        Object obj = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85926d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85927e;
        if (i4 == 0) {
            kotlin.l.b(obj);
            f86027a.e("Validating response for request " + eVar.J2().c().getUrl());
            it = list.iterator();
            i2 = 0;
            eVar2 = eVar;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85925c;
            it = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.b;
            io.ktor.client.call.e eVar3 = httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85924a;
            kotlin.l.b(obj);
            eVar2 = eVar3;
        }
        while (it.hasNext()) {
            Function2 function2 = (Function2) it.next();
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85924a = eVar2;
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.b = it;
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85925c = i2;
            httpCallValidatorKt$HttpCallValidator$2$validateResponse$1.f85927e = 1;
            if (function2.invoke(eVar2, httpCallValidatorKt$HttpCallValidator$2$validateResponse$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }
}
