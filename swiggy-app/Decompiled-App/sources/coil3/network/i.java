package coil3.network;

import android.content.Context;
import coil3.o;
import coil3.t;
import kotlin.InitializedLazyImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements coil3.fetch.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f13724a;
    public final Lazy b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f13725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f13726d;

    public i(androidx.navigationevent.compose.c cVar) {
        androidx.navigationevent.compose.c cVar2 = new androidx.navigationevent.compose.c(5);
        NetworkFetcher$Factory$2 networkFetcher$Factory$2 = NetworkFetcher$Factory$2.b;
        androidx.navigationevent.compose.c cVar3 = new androidx.navigationevent.compose.c(6);
        this.f13724a = LazyKt.lazy(cVar);
        this.b = LazyKt.lazy(cVar2);
        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b();
        bVar.f23455a = networkFetcher$Factory$2;
        bVar.b = coil3.network.internal.b.f13730a;
        this.f13725c = bVar;
        this.f13726d = LazyKt.lazy(cVar3);
    }

    @Override // coil3.fetch.h
    public final coil3.fetch.i a(Object obj, coil3.request.l lVar, o oVar) {
        t tVar = (t) obj;
        if (!Intrinsics.e(tVar.f13871c, "http") && !Intrinsics.e(tVar.f13871c, "https")) {
            return null;
        }
        String str = tVar.f13870a;
        Lazy lazy = this.f13724a;
        Lazy lazy2 = LazyKt.lazy(new androidx.activity.e(oVar, 28));
        Lazy lazy3 = this.b;
        com.google.net.cronet.okhttptransport.b bVar = this.f13725c;
        Context context = lVar.f13830a;
        Object obj2 = bVar.b;
        coil3.network.internal.b bVar2 = coil3.network.internal.b.f13730a;
        if (obj2 == bVar2) {
            synchronized (bVar) {
                obj2 = bVar.b;
                if (obj2 == bVar2) {
                    Function1 function1 = (Function1) bVar.f23455a;
                    function1.getClass();
                    Object objInvoke = function1.invoke(context);
                    bVar.b = objInvoke;
                    bVar.f23455a = null;
                    obj2 = objInvoke;
                }
            }
        }
        return new j(str, lVar, lazy, lazy2, lazy3, new InitializedLazyImpl(obj2), this.f13726d);
    }
}
