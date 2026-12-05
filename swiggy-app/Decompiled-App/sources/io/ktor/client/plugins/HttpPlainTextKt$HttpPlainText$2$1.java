package io.ktor.client.plugins;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.payu.threedsbase.constants.APIConstants;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$2$1", f = "HttpPlainText.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/client/request/c;", "request", "", FirebaseAnalytics.Param.CONTENT, "Lio/ktor/http/content/c;", "<anonymous>", "(Lio/ktor/client/request/c;Ljava/lang/Object;)Lio/ktor/http/content/c;"}, k = 3, mv = {2, 3, 0})
final class HttpPlainTextKt$HttpPlainText$2$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.request.c f85928a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f85929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Charset f85930d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpPlainTextKt$HttpPlainText$2$1(String str, Charset charset, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85929c = str;
        this.f85930d = charset;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HttpPlainTextKt$HttpPlainText$2$1 httpPlainTextKt$HttpPlainText$2$1 = new HttpPlainTextKt$HttpPlainText$2$1(this.f85929c, this.f85930d, (kotlin.coroutines.d) obj3);
        httpPlainTextKt$HttpPlainText$2$1.f85928a = (io.ktor.client.request.c) obj;
        httpPlainTextKt$HttpPlainText$2$1.b = obj2;
        return httpPlainTextKt$HttpPlainText$2$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Charset charsetA;
        io.ktor.client.request.c cVar = this.f85928a;
        Object obj2 = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        org.slf4j.b bVar = q.f86033a;
        String str = this.f85929c;
        if (str != null && cVar.f86049c.z(APIConstants.ACCEPT_CHARSET) == null) {
            org.slf4j.b bVar2 = q.f86033a;
            StringBuilder sbV = defpackage.w.v("Adding Accept-Charset=", str, " to ");
            sbV.append(cVar.f86048a);
            bVar2.e(sbV.toString());
            io.ktor.http.n nVar = cVar.f86049c;
            nVar.getClass();
            nVar.I(str);
            List listY = nVar.y(APIConstants.ACCEPT_CHARSET);
            listY.clear();
            listY.add(str);
        }
        if (!(obj2 instanceof String)) {
            return null;
        }
        io.ktor.http.e eVarT = in.swiggy.android.listingkit.e.t(cVar);
        if (eVarT != null && !Intrinsics.e(eVarT.f86192c, io.ktor.http.d.f86189a.f86192c)) {
            return null;
        }
        String str2 = (String) obj2;
        io.ktor.http.e eVar = eVarT == null ? io.ktor.http.d.f86189a : eVarT;
        if (eVarT == null || (charsetA = io.ktor.http.f.a(eVarT)) == null) {
            charsetA = this.f85930d;
        }
        q.f86033a.e("Sending request body to " + cVar.f86048a + " as text/plain with charset " + charsetA);
        int i2 = io.ktor.http.f.f86194a;
        eVar.getClass();
        charsetA.getClass();
        String strName = charsetA.name();
        strName.getClass();
        List list = eVar.b;
        int size = list.size();
        if (size == 0) {
            eVar = new io.ktor.http.e(eVar.f86192c, eVar.f86193d, eVar.f86191a, CollectionsKt.k0(new io.ktor.http.j("charset", strName), list));
        } else if (size != 1) {
            List<io.ktor.http.j> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                eVar = new io.ktor.http.e(eVar.f86192c, eVar.f86193d, eVar.f86191a, CollectionsKt.k0(new io.ktor.http.j("charset", strName), list));
            } else {
                for (io.ktor.http.j jVar : list2) {
                    if (!kotlin.text.x.q(jVar.f86198a, "charset", true) || !kotlin.text.x.q(jVar.b, strName, true)) {
                    }
                }
                eVar = new io.ktor.http.e(eVar.f86192c, eVar.f86193d, eVar.f86191a, CollectionsKt.k0(new io.ktor.http.j("charset", strName), list));
            }
        } else {
            io.ktor.http.j jVar2 = (io.ktor.http.j) list.get(0);
            if (!kotlin.text.x.q(jVar2.f86198a, "charset", true) || !kotlin.text.x.q(jVar2.b, strName, true)) {
                eVar = new io.ktor.http.e(eVar.f86192c, eVar.f86193d, eVar.f86191a, CollectionsKt.k0(new io.ktor.http.j("charset", strName), list));
            }
        }
        return new io.ktor.http.content.d(str2, eVar);
    }
}
