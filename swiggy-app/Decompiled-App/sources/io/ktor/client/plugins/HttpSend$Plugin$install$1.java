package io.ktor.client.plugins;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpSend$Plugin$install$1", f = "HttpSend.kt", l = {PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "", "Lio/ktor/client/request/c;", FirebaseAnalytics.Param.CONTENT, "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Ljava/lang/Object;)V"}, k = 3, mv = {2, 3, 0})
final class HttpSend$Plugin$install$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85952a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.util.pipeline.d f85953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f85954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f85955e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.a f85956f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpSend$Plugin$install$1(d0 d0Var, io.ktor.client.a aVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85955e = d0Var;
        this.f85956f = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpSend$Plugin$install$1 httpSend$Plugin$install$1 = new HttpSend$Plugin$install$1(this.f85955e, this.f85956f, (kotlin.coroutines.d) obj3);
        httpSend$Plugin$install$1.f85953c = (io.ktor.util.pipeline.d) obj;
        httpSend$Plugin$install$1.f85954d = obj2;
        return httpSend$Plugin$install$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ab, code lost:
    
        if (r0.d((io.ktor.client.call.a) r11, r10) == r2) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        io.ktor.util.pipeline.d dVar = this.f85953c;
        Object obj2 = this.f85954d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                iIntValue = this.f85952a;
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (!(obj2 instanceof io.ktor.http.content.c)) {
            androidx.work.impl.model.p.g(kotlin.text.r.d("\n|Fail to prepare request body for sending. \n|The body type is: " + kotlin.jvm.internal.q.a(obj2.getClass()) + ", with Content-Type: " + in.swiggy.android.listingkit.e.t((io.ktor.client.request.c) dVar.f86292a) + ".\n|\n|If you expect serialized body, please check that you have installed the corresponding plugin(like `ContentNegotiation`) and set `Content-Type` header."));
            return null;
        }
        Object obj3 = dVar.f86292a;
        io.ktor.client.request.c cVar = (io.ktor.client.request.c) obj3;
        cVar.getClass();
        cVar.f86050d = obj2;
        cVar.a(null);
        io.ktor.client.request.c cVar2 = (io.ktor.client.request.c) obj3;
        Integer num = (Integer) cVar2.f86052f.d(x.f86043a);
        d0 d0Var = this.f85955e;
        if (num != null) {
            int iIntValue2 = num.intValue();
            d0Var.getClass();
            if (iIntValue2 >= 20) {
                iIntValue = num.intValue() < Integer.MAX_VALUE ? num.intValue() + 1 : num.intValue();
            } else {
                d0Var.getClass();
                iIntValue = 20;
            }
        } else {
            d0Var.getClass();
            iIntValue = 20;
        }
        i0 b0Var = new b0(iIntValue, this.f85956f);
        Iterator it = CollectionsKt.n0(d0Var.f86003a).iterator();
        while (it.hasNext()) {
            b0Var = new c0((kotlin.jvm.functions.c) it.next(), b0Var);
        }
        this.f85953c = dVar;
        this.f85954d = null;
        this.f85952a = iIntValue;
        this.b = 1;
        obj = b0Var.a(cVar2, this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        this.f85953c = null;
        this.f85954d = null;
        this.f85952a = iIntValue;
        this.b = 2;
    }
}
