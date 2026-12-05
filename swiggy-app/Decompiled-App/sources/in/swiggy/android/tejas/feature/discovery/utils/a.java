package in.swiggy.android.tejas.feature.discovery.utils;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.api.c;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.l;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a INSTANCE = new a();

    private a() {
    }

    public static f b(Response response, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4) {
        String name;
        response.getClass();
        cVar.getClass();
        try {
            return r.INSTANCE.b(response, cVar, cVar2, cVar3);
        } catch (Exception e2) {
            if (a.class.isAnonymousClass()) {
                name = a.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = a.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            s sVar = (s) cVar4.transform(e2);
            if (sVar != null) {
                return new g(sVar, null, null, 30);
            }
            String message = e2.getMessage();
            if (message == null) {
                message = e.MESSAGE_HTTP_EXCEPTION + e2;
            }
            return new g(new q(message, null, null, null, null, 30), null, null, 30);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(Function1 function1, c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.commons.transformers.c cVar4, ContinuationImpl continuationImpl) {
        DiscoveryResponseUtils$getFlowResponse$1 discoveryResponseUtils$getFlowResponse$1;
        in.swiggy.android.tejas.commons.transformers.c cVar5;
        c cVar6;
        in.swiggy.android.tejas.commons.transformers.c cVar7;
        in.swiggy.android.tejas.commons.transformers.c cVar8;
        r rVar;
        String name;
        if (continuationImpl instanceof DiscoveryResponseUtils$getFlowResponse$1) {
            discoveryResponseUtils$getFlowResponse$1 = (DiscoveryResponseUtils$getFlowResponse$1) continuationImpl;
            int i2 = discoveryResponseUtils$getFlowResponse$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                discoveryResponseUtils$getFlowResponse$1.label = i2 - Integer.MIN_VALUE;
            } else {
                discoveryResponseUtils$getFlowResponse$1 = new DiscoveryResponseUtils$getFlowResponse$1(this, continuationImpl);
            }
        } else {
            discoveryResponseUtils$getFlowResponse$1 = new DiscoveryResponseUtils$getFlowResponse$1(this, continuationImpl);
        }
        Object obj = discoveryResponseUtils$getFlowResponse$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = discoveryResponseUtils$getFlowResponse$1.label;
        if (i3 == 0) {
            l.b(obj);
            try {
                r rVar2 = r.INSTANCE;
                discoveryResponseUtils$getFlowResponse$1.L$0 = null;
                discoveryResponseUtils$getFlowResponse$1.L$1 = cVar;
                discoveryResponseUtils$getFlowResponse$1.L$2 = cVar2;
                discoveryResponseUtils$getFlowResponse$1.L$3 = cVar3;
                discoveryResponseUtils$getFlowResponse$1.L$4 = cVar4;
                discoveryResponseUtils$getFlowResponse$1.L$5 = rVar2;
                discoveryResponseUtils$getFlowResponse$1.label = 1;
                Object objInvoke = function1.invoke(discoveryResponseUtils$getFlowResponse$1);
                if (objInvoke == obj2) {
                    return obj2;
                }
                cVar6 = cVar;
                cVar7 = cVar2;
                cVar8 = cVar3;
                cVar5 = cVar4;
                rVar = rVar2;
                obj = objInvoke;
                return rVar.b((Response) obj, cVar6, cVar7, cVar8);
            } catch (Exception e2) {
                e = e2;
                cVar5 = cVar4;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rVar = (r) discoveryResponseUtils$getFlowResponse$1.L$5;
            in.swiggy.android.tejas.commons.transformers.c cVar9 = (in.swiggy.android.tejas.commons.transformers.c) discoveryResponseUtils$getFlowResponse$1.L$4;
            cVar8 = (in.swiggy.android.tejas.commons.transformers.c) discoveryResponseUtils$getFlowResponse$1.L$3;
            cVar7 = (in.swiggy.android.tejas.commons.transformers.c) discoveryResponseUtils$getFlowResponse$1.L$2;
            c cVar10 = (c) discoveryResponseUtils$getFlowResponse$1.L$1;
            try {
                l.b(obj);
                cVar5 = cVar9;
                cVar6 = cVar10;
                try {
                    return rVar.b((Response) obj, cVar6, cVar7, cVar8);
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
                cVar5 = cVar9;
            }
        }
        if (a.class.isAnonymousClass()) {
            name = a.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = a.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        w.l(name, e);
        s sVar = (s) cVar5.transform(e);
        if (sVar != null) {
            return new g(sVar, null, null, 30);
        }
        String message = e.getMessage();
        if (message == null) {
            message = e.MESSAGE_HTTP_EXCEPTION + e;
        }
        return new g(new q(message, null, null, null, null, 30), null, null, 30);
    }
}
