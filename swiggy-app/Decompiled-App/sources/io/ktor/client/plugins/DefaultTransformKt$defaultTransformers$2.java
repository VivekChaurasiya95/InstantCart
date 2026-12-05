package io.ktor.client.plugins;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", f = "DefaultTransform.kt", l = {75, 79, 79, 84, 84, 88, 95, 121, 126, 142}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lio/ktor/util/pipeline/d;", "Lio/ktor/client/statement/c;", "Lio/ktor/client/call/a;", "<destruct>", "", "<anonymous>", "(Lio/ktor/util/pipeline/d;Lio/ktor/client/statement/c;)V"}, k = 3, mv = {2, 3, 0})
final class DefaultTransformKt$defaultTransformers$2 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public io.ktor.util.reflect.a f85896a;
    public io.ktor.util.pipeline.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.ktor.util.reflect.a f85897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f85898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ io.ktor.util.pipeline.d f85899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ io.ktor.client.statement.c f85900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ io.ktor.client.a f85901g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultTransformKt$defaultTransformers$2(io.ktor.client.a aVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f85901g = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DefaultTransformKt$defaultTransformers$2 defaultTransformKt$defaultTransformers$2 = new DefaultTransformKt$defaultTransformers$2(this.f85901g, (kotlin.coroutines.d) obj3);
        defaultTransformKt$defaultTransformers$2.f85899e = (io.ktor.util.pipeline.d) obj;
        defaultTransformKt$defaultTransformers$2.f85900f = (io.ktor.client.statement.c) obj2;
        return defaultTransformKt$defaultTransformers$2.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0374  */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x032b, code lost:
    
        if (r0 == r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x036c, code lost:
    
        if (r0 == r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d5, code lost:
    
        if (r0 == r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x012b, code lost:
    
        if (r0 == r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x019e, code lost:
    
        if (r0 == r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01fb, code lost:
    
        if (r0 == r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x022c, code lost:
    
        if (r0 == r3) goto L121;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x0374, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        io.ktor.util.reflect.a aVar;
        Object objK;
        io.ktor.util.pipeline.d dVar;
        io.ktor.util.reflect.a aVar2;
        boolean zQ;
        Object objD;
        Object objD2;
        Object objD3;
        Object objM;
        Object objK2;
        io.ktor.util.pipeline.d dVar2;
        io.ktor.util.reflect.a aVar3;
        Object objD4;
        Object objD5;
        Object objD6;
        Object objD7;
        io.ktor.util.pipeline.d dVar3 = this.f85899e;
        io.ktor.client.statement.c cVar = this.f85900f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        io.ktor.client.statement.c cVar2 = null;
        switch (this.f85898d) {
            case 0:
                kotlin.l.b(obj);
                aVar = cVar.f86097a;
                Object obj2 = cVar.b;
                if (!(obj2 instanceof io.ktor.utils.io.m)) {
                    return Unit.f87273a;
                }
                Object obj3 = dVar3.f86292a;
                io.ktor.client.call.e eVarD = ((io.ktor.client.call.a) obj3).d();
                kotlin.jvm.internal.f fVar = aVar.f86303a;
                boolean z = true;
                if (fVar.equals(kotlin.jvm.internal.q.a(Unit.class))) {
                    io.ktor.utils.io.n.a((io.ktor.utils.io.m) obj2);
                    io.ktor.client.statement.c cVar3 = new io.ktor.client.statement.c(aVar, Unit.f87273a);
                    this.f85899e = dVar3;
                    this.f85900f = null;
                    this.f85896a = aVar;
                    this.f85898d = 1;
                    objD4 = dVar3.d(cVar3, this);
                    break;
                } else {
                    if (fVar.equals(kotlin.jvm.internal.q.a(Integer.TYPE))) {
                        this.f85899e = dVar3;
                        this.f85900f = null;
                        this.f85896a = aVar;
                        this.b = dVar3;
                        this.f85897c = aVar;
                        this.f85898d = 2;
                        objK2 = io.ktor.utils.io.j.k((io.ktor.utils.io.m) obj2, this);
                        if (objK2 != coroutineSingletons) {
                            dVar2 = dVar3;
                            aVar3 = aVar;
                            kotlinx.io.k kVar = (kotlinx.io.k) objK2;
                            kVar.getClass();
                            io.ktor.client.statement.c cVar4 = new io.ktor.client.statement.c(aVar3, new Integer(Integer.parseInt(androidx.transition.o.F(kVar))));
                            this.f85899e = dVar3;
                            this.f85900f = null;
                            this.f85896a = aVar;
                            this.b = null;
                            this.f85897c = null;
                            this.f85898d = 3;
                            objD5 = dVar2.d(cVar4, this);
                        }
                    } else if (fVar.equals(kotlin.jvm.internal.q.a(kotlinx.io.k.class)) || fVar.equals(kotlin.jvm.internal.q.a(kotlinx.io.k.class))) {
                        this.f85899e = dVar3;
                        this.f85900f = null;
                        this.f85896a = aVar;
                        this.b = dVar3;
                        this.f85897c = aVar;
                        this.f85898d = 4;
                        objK = io.ktor.utils.io.j.k((io.ktor.utils.io.m) obj2, this);
                        if (objK != coroutineSingletons) {
                            dVar = dVar3;
                            aVar2 = aVar;
                            io.ktor.client.statement.c cVar5 = new io.ktor.client.statement.c(aVar2, objK);
                            this.f85899e = dVar3;
                            this.f85900f = null;
                            this.f85896a = aVar;
                            this.b = null;
                            this.f85897c = null;
                            this.f85898d = 5;
                            objD6 = dVar.d(cVar5, this);
                        }
                    } else if (fVar.equals(kotlin.jvm.internal.q.a(byte[].class))) {
                        this.f85899e = dVar3;
                        this.f85900f = null;
                        this.f85896a = aVar;
                        this.f85898d = 6;
                        objM = io.ktor.utils.io.j.m((io.ktor.utils.io.m) obj2, this);
                        if (objM != coroutineSingletons) {
                            byte[] bArr = (byte[]) objM;
                            in.swiggy.android.feature.fingerprint.e.D(in.swiggy.android.listingkit.e.s(((io.ktor.client.call.a) dVar3.f86292a).d()), bArr.length, ((io.ktor.client.call.a) dVar3.f86292a).c().getMethod());
                            io.ktor.client.statement.c cVar6 = new io.ktor.client.statement.c(aVar, bArr);
                            this.f85899e = dVar3;
                            this.f85900f = null;
                            this.f85896a = aVar;
                            this.b = null;
                            this.f85898d = 7;
                            objD7 = dVar3.d(cVar6, this);
                        }
                    } else if (!fVar.equals(kotlin.jvm.internal.q.a(io.ktor.utils.io.m.class))) {
                        if (!fVar.equals(kotlin.jvm.internal.q.a(io.ktor.http.u.class))) {
                            if (fVar.equals(kotlin.jvm.internal.q.a(io.ktor.http.cio.a.class))) {
                                io.ktor.client.call.a aVar4 = (io.ktor.client.call.a) obj3;
                                String str = aVar4.d().getHeaders().get(Constants.Network.CONTENT_TYPE_HEADER);
                                if (str == null) {
                                    defpackage.e.f("No content type provided for multipart");
                                    return null;
                                }
                                io.ktor.http.e eVar = io.ktor.http.e.f86190e;
                                io.ktor.http.e eVarL = in.swiggy.android.feature.home.bookinghud.f.L(str);
                                io.ktor.http.e eVar2 = io.ktor.http.c.f86126a;
                                eVarL.getClass();
                                eVar2.getClass();
                                String str2 = eVar2.f86192c;
                                String str3 = eVar2.f86193d;
                                if ((Intrinsics.e(str2, ComposeSessionReplayConstants.Masking.MASK_CHARACTER) || kotlin.text.x.q(str2, eVarL.f86192c, true)) && (Intrinsics.e(str3, ComposeSessionReplayConstants.Masking.MASK_CHARACTER) || kotlin.text.x.q(str3, eVarL.f86193d, true))) {
                                    for (io.ktor.http.j jVar : eVar2.b) {
                                        String str4 = jVar.f86198a;
                                        String str5 = jVar.b;
                                        if (!Intrinsics.e(str4, ComposeSessionReplayConstants.Masking.MASK_CHARACTER)) {
                                            String strA = eVarL.a(str4);
                                            zQ = Intrinsics.e(str5, ComposeSessionReplayConstants.Masking.MASK_CHARACTER) ? strA != null : kotlin.text.x.q(strA, str5, true);
                                        } else if (!Intrinsics.e(str5, ComposeSessionReplayConstants.Masking.MASK_CHARACTER)) {
                                            List list = eVarL.b;
                                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                                Iterator it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (kotlin.text.x.q(((io.ktor.http.j) it.next()).b, str5, true)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (!zQ) {
                                            z = false;
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    kotlinx.io.a.g(eVarL, "Expected multipart/form-data, got ");
                                    return null;
                                }
                                String str6 = aVar4.d().getHeaders().get(Constants.Network.CONTENT_LENGTH_HEADER);
                                io.ktor.client.statement.c cVar7 = new io.ktor.client.statement.c(aVar, new io.ktor.http.cio.a(dVar3.getCoroutineContext(), (io.ktor.utils.io.m) obj2, str, str6 != null ? new Long(Long.parseLong(str6)) : null));
                                this.f85899e = dVar3;
                                this.f85900f = null;
                                this.f85896a = aVar;
                                this.b = null;
                                this.f85897c = null;
                                this.f85898d = 10;
                                objD = dVar3.d(cVar7, this);
                                break;
                            }
                            if (cVar2 != null) {
                                f.f86008a.e("Transformed with default transformers response body for " + ((io.ktor.client.call.a) dVar3.f86292a).c().getUrl() + " to " + aVar.f86303a);
                            }
                            return Unit.f87273a;
                        }
                        io.ktor.utils.io.n.a((io.ktor.utils.io.m) obj2);
                        io.ktor.client.statement.c cVar8 = new io.ktor.client.statement.c(aVar, eVarD.d());
                        this.f85899e = dVar3;
                        this.f85900f = null;
                        this.f85896a = aVar;
                        this.f85898d = 9;
                        objD2 = dVar3.d(cVar8, this);
                    } else {
                        h1 h1Var = new h1(kotlinx.coroutines.n.r(eVarD.getCoroutineContext()));
                        in.swiggy.android.mndutils.m mVarB = io.ktor.utils.io.r.b(dVar3, this.f85901g.f85792c, new DefaultTransformKt$defaultTransformers$2$result$channel$1(obj2, eVarD, null), 2);
                        ((u1) mVarB.f57184c).E(new in.swiggy.dls.componentkit.orderitemcard.ui.c(h1Var, 14));
                        io.ktor.utils.io.j.a((io.ktor.utils.io.m) obj2, mVarB);
                        io.ktor.client.statement.c cVar9 = new io.ktor.client.statement.c(aVar, (io.ktor.utils.io.h) mVarB.b);
                        this.f85899e = dVar3;
                        this.f85900f = null;
                        this.f85896a = aVar;
                        this.b = null;
                        this.f85897c = null;
                        this.f85898d = 8;
                        objD3 = dVar3.d(cVar9, this);
                    }
                    break;
                }
                return coroutineSingletons;
            case 1:
                io.ktor.util.reflect.a aVar5 = this.f85896a;
                kotlin.l.b(obj);
                aVar = aVar5;
                objD4 = obj;
                cVar2 = (io.ktor.client.statement.c) objD4;
                if (cVar2 != null) {
                    f.f86008a.e("Transformed with default transformers response body for " + ((io.ktor.client.call.a) dVar3.f86292a).c().getUrl() + " to " + aVar.f86303a);
                }
                return Unit.f87273a;
            case 2:
                io.ktor.util.reflect.a aVar6 = this.f85897c;
                io.ktor.util.pipeline.d dVar4 = this.b;
                io.ktor.util.reflect.a aVar7 = this.f85896a;
                kotlin.l.b(obj);
                dVar2 = dVar4;
                aVar = aVar7;
                aVar3 = aVar6;
                objK2 = obj;
                kotlinx.io.k kVar2 = (kotlinx.io.k) objK2;
                kVar2.getClass();
                io.ktor.client.statement.c cVar10 = new io.ktor.client.statement.c(aVar3, new Integer(Integer.parseInt(androidx.transition.o.F(kVar2))));
                this.f85899e = dVar3;
                this.f85900f = null;
                this.f85896a = aVar;
                this.b = null;
                this.f85897c = null;
                this.f85898d = 3;
                objD5 = dVar2.d(cVar10, this);
                break;
            case 3:
                io.ktor.util.reflect.a aVar8 = this.f85896a;
                kotlin.l.b(obj);
                aVar = aVar8;
                objD5 = obj;
                cVar2 = (io.ktor.client.statement.c) objD5;
                if (cVar2 != null) {
                    f.f86008a.e("Transformed with default transformers response body for " + ((io.ktor.client.call.a) dVar3.f86292a).c().getUrl() + " to " + aVar.f86303a);
                }
                return Unit.f87273a;
            case 4:
                io.ktor.util.reflect.a aVar9 = this.f85897c;
                io.ktor.util.pipeline.d dVar5 = this.b;
                io.ktor.util.reflect.a aVar10 = this.f85896a;
                kotlin.l.b(obj);
                dVar = dVar5;
                aVar = aVar10;
                aVar2 = aVar9;
                objK = obj;
                io.ktor.client.statement.c cVar11 = new io.ktor.client.statement.c(aVar2, objK);
                this.f85899e = dVar3;
                this.f85900f = null;
                this.f85896a = aVar;
                this.b = null;
                this.f85897c = null;
                this.f85898d = 5;
                objD6 = dVar.d(cVar11, this);
                break;
            case 5:
                io.ktor.util.reflect.a aVar11 = this.f85896a;
                kotlin.l.b(obj);
                aVar = aVar11;
                objD6 = obj;
                cVar2 = (io.ktor.client.statement.c) objD6;
                if (cVar2 != null) {
                    f.f86008a.e("Transformed with default transformers response body for " + ((io.ktor.client.call.a) dVar3.f86292a).c().getUrl() + " to " + aVar.f86303a);
                }
                return Unit.f87273a;
            case 6:
                io.ktor.util.reflect.a aVar12 = this.f85896a;
                kotlin.l.b(obj);
                aVar = aVar12;
                objM = obj;
                byte[] bArr2 = (byte[]) objM;
                in.swiggy.android.feature.fingerprint.e.D(in.swiggy.android.listingkit.e.s(((io.ktor.client.call.a) dVar3.f86292a).d()), bArr2.length, ((io.ktor.client.call.a) dVar3.f86292a).c().getMethod());
                io.ktor.client.statement.c cVar12 = new io.ktor.client.statement.c(aVar, bArr2);
                this.f85899e = dVar3;
                this.f85900f = null;
                this.f85896a = aVar;
                this.b = null;
                this.f85898d = 7;
                objD7 = dVar3.d(cVar12, this);
                break;
            case 7:
                io.ktor.util.reflect.a aVar13 = this.f85896a;
                kotlin.l.b(obj);
                aVar = aVar13;
                objD7 = obj;
                cVar2 = (io.ktor.client.statement.c) objD7;
                if (cVar2 != null) {
                    f.f86008a.e("Transformed with default transformers response body for " + ((io.ktor.client.call.a) dVar3.f86292a).c().getUrl() + " to " + aVar.f86303a);
                }
                return Unit.f87273a;
            case 8:
                io.ktor.util.reflect.a aVar14 = this.f85896a;
                kotlin.l.b(obj);
                aVar = aVar14;
                objD3 = obj;
                cVar2 = (io.ktor.client.statement.c) objD3;
                if (cVar2 != null) {
                    f.f86008a.e("Transformed with default transformers response body for " + ((io.ktor.client.call.a) dVar3.f86292a).c().getUrl() + " to " + aVar.f86303a);
                }
                return Unit.f87273a;
            case 9:
                io.ktor.util.reflect.a aVar15 = this.f85896a;
                kotlin.l.b(obj);
                aVar = aVar15;
                objD2 = obj;
                cVar2 = (io.ktor.client.statement.c) objD2;
                if (cVar2 != null) {
                    f.f86008a.e("Transformed with default transformers response body for " + ((io.ktor.client.call.a) dVar3.f86292a).c().getUrl() + " to " + aVar.f86303a);
                }
                return Unit.f87273a;
            case 10:
                io.ktor.util.reflect.a aVar16 = this.f85896a;
                kotlin.l.b(obj);
                aVar = aVar16;
                objD = obj;
                cVar2 = (io.ktor.client.statement.c) objD;
                if (cVar2 != null) {
                    f.f86008a.e("Transformed with default transformers response body for " + ((io.ktor.client.call.a) dVar3.f86292a).c().getUrl() + " to " + aVar.f86303a);
                }
                return Unit.f87273a;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
