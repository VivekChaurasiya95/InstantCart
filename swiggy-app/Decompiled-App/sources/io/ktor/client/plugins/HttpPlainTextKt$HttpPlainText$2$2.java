package io.ktor.client.plugins;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$2$2", f = "HttpPlainText.kt", l = {151}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lio/ktor/client/plugins/api/h;", "Lio/ktor/client/call/e;", "response", "Lio/ktor/utils/io/m;", FirebaseAnalytics.Param.CONTENT, "Lio/ktor/util/reflect/a;", "requestedType", "", "<anonymous>", "(Lio/ktor/client/plugins/api/h;Lio/ktor/client/call/e;Lio/ktor/utils/io/m;Lio/ktor/util/reflect/a;)Ljava/lang/Object;"}, k = 3, mv = {2, 3, 0})
final class HttpPlainTextKt$HttpPlainText$2$2 extends SuspendLambda implements kotlin.jvm.functions.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85931a;
    public /* synthetic */ io.ktor.client.call.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ io.ktor.utils.io.m f85932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ io.ktor.util.reflect.a f85933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Charset f85934e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpPlainTextKt$HttpPlainText$2$2(Charset charset, kotlin.coroutines.d dVar) {
        super(5, dVar);
        this.f85934e = charset;
    }

    @Override // kotlin.jvm.functions.e
    public final Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        HttpPlainTextKt$HttpPlainText$2$2 httpPlainTextKt$HttpPlainText$2$2 = new HttpPlainTextKt$HttpPlainText$2$2(this.f85934e, (kotlin.coroutines.d) obj5);
        httpPlainTextKt$HttpPlainText$2$2.b = (io.ktor.client.call.e) obj2;
        httpPlainTextKt$HttpPlainText$2$2.f85932c = (io.ktor.utils.io.m) obj3;
        httpPlainTextKt$HttpPlainText$2$2.f85933d = (io.ktor.util.reflect.a) obj4;
        return httpPlainTextKt$HttpPlainText$2$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        io.ktor.client.call.e eVar = this.b;
        io.ktor.utils.io.m mVar = this.f85932c;
        io.ktor.util.reflect.a aVar = this.f85933d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f85931a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (!aVar.f86303a.equals(kotlin.jvm.internal.q.a(String.class))) {
                return null;
            }
            this.b = eVar;
            this.f85932c = null;
            this.f85933d = null;
            this.f85931a = 1;
            obj = io.ktor.utils.io.j.k(mVar, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        kotlinx.io.k kVar = (kotlinx.io.k) obj;
        io.ktor.client.call.a aVarJ2 = eVar.J2();
        org.slf4j.b bVar = q.f86033a;
        Charset charsetQ = in.swiggy.android.listingkit.e.q(aVarJ2.d());
        if (charsetQ == null) {
            charsetQ = this.f85934e;
        }
        q.f86033a.e("Reading response body for " + aVarJ2.c().getUrl() + " as String with charset " + charsetQ);
        if ((2 & 1) != 0) {
            charsetQ = Charsets.UTF_8;
        }
        kVar.getClass();
        charsetQ.getClass();
        return charsetQ.equals(Charsets.UTF_8) ? androidx.transition.o.F(kVar) : in.swiggy.android.nux.loginlimit.h.s(charsetQ.newDecoder(), kVar);
    }
}
