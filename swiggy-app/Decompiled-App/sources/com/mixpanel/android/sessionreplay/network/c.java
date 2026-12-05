package com.mixpanel.android.sessionreplay.network;

import java.net.URL;
import java.net.URLEncoder;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static final URL a(c cVar, a aVar) {
        StringBuilder sb = new StringBuilder(aVar.f23715a);
        List list = aVar.f23717d;
        if (list != null && !list.isEmpty()) {
            sb.append("?");
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                Pair pair = (Pair) obj;
                String str = (String) pair.f87263a;
                String str2 = (String) pair.b;
                sb.append(URLEncoder.encode(str, "UTF-8"));
                sb.append("=");
                sb.append(URLEncoder.encode(str2, "UTF-8"));
                if (i2 < list.size() - 1) {
                    sb.append("&");
                }
                i2 = i3;
            }
        }
        return new URL(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object c(c cVar, a aVar, ContinuationImpl continuationImpl) throws Throwable {
        Network$performAPIRequest$1 network$performAPIRequest$1;
        if (continuationImpl instanceof Network$performAPIRequest$1) {
            network$performAPIRequest$1 = (Network$performAPIRequest$1) continuationImpl;
            int i2 = network$performAPIRequest$1.f23712c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                network$performAPIRequest$1.f23712c = i2 - Integer.MIN_VALUE;
            } else {
                network$performAPIRequest$1 = new Network$performAPIRequest$1(cVar, continuationImpl);
            }
        } else {
            network$performAPIRequest$1 = new Network$performAPIRequest$1(cVar, continuationImpl);
        }
        Object obj = network$performAPIRequest$1.f23711a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = network$performAPIRequest$1.f23712c;
        if (i3 != 0) {
            if (i3 == 1) {
                l.b(obj);
                return ((Result) obj).f87264a;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        Function1 aVar2 = new com.mixpanel.android.sessionreplay.models.a(2);
        network$performAPIRequest$1.f23712c = 1;
        Object objB = cVar.b(aVar, aVar2, network$performAPIRequest$1);
        return objB == obj2 ? obj2 : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object d(c cVar, a aVar, ContinuationImpl continuationImpl) throws Throwable {
        Network$performAPIRequestWithResponse$1 network$performAPIRequestWithResponse$1;
        if (continuationImpl instanceof Network$performAPIRequestWithResponse$1) {
            network$performAPIRequestWithResponse$1 = (Network$performAPIRequestWithResponse$1) continuationImpl;
            int i2 = network$performAPIRequestWithResponse$1.f23714c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                network$performAPIRequestWithResponse$1.f23714c = i2 - Integer.MIN_VALUE;
            } else {
                network$performAPIRequestWithResponse$1 = new Network$performAPIRequestWithResponse$1(cVar, continuationImpl);
            }
        } else {
            network$performAPIRequestWithResponse$1 = new Network$performAPIRequestWithResponse$1(cVar, continuationImpl);
        }
        Object obj = network$performAPIRequestWithResponse$1.f23713a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = network$performAPIRequestWithResponse$1.f23714c;
        int i4 = 1;
        if (i3 != 0) {
            if (i3 == 1) {
                l.b(obj);
                return ((Result) obj).f87264a;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        Function1 aVar2 = new com.mixpanel.android.sessionreplay.models.a(i4);
        network$performAPIRequestWithResponse$1.f23714c = 1;
        Object objB = cVar.b(aVar, aVar2, network$performAPIRequestWithResponse$1);
        return objB == obj2 ? obj2 : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(a aVar, Function1 function1, ContinuationImpl continuationImpl) throws Throwable {
        Network$executeAPIRequest$1 network$executeAPIRequest$1;
        if (continuationImpl instanceof Network$executeAPIRequest$1) {
            network$executeAPIRequest$1 = (Network$executeAPIRequest$1) continuationImpl;
            int i2 = network$executeAPIRequest$1.f23708c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                network$executeAPIRequest$1.f23708c = i2 - Integer.MIN_VALUE;
            } else {
                network$executeAPIRequest$1 = new Network$executeAPIRequest$1(this, continuationImpl);
            }
        } else {
            network$executeAPIRequest$1 = new Network$executeAPIRequest$1(this, continuationImpl);
        }
        Object objD = network$executeAPIRequest$1.f23707a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = network$executeAPIRequest$1.f23708c;
        if (i3 == 0) {
            l.b(objD);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            Network$executeAPIRequest$2 network$executeAPIRequest$2 = new Network$executeAPIRequest$2(this, aVar, function1, null);
            network$executeAPIRequest$1.f23708c = 1;
            objD = n.D(dVar, network$executeAPIRequest$2, network$executeAPIRequest$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objD);
        }
        return ((Result) objD).f87264a;
    }
}
