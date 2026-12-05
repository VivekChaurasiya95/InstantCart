package in.swiggy.android.commonapp.search.compose.result;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.search.c f31596a;
    public final io.reactivex.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.landing.a f31597c;

    public n0(in.swiggy.android.tejas.feature.search.c cVar, in.swiggy.android.tejas.feature.landing.a aVar) {
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.f31596a = cVar;
        this.b = sVar;
        this.f31597c = aVar;
    }

    public static in.swiggy.android.compose.search.result.w b(in.swiggy.android.tejas.f fVar) {
        in.swiggy.android.compose.search.result.t tVar;
        in.swiggy.android.compose.search.result.t rVar;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            return new in.swiggy.android.compose.search.result.v(new r0((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()));
        }
        if (!(fVar instanceof in.swiggy.android.tejas.g)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        in.swiggy.android.tejas.commons.error.s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
        if (sVarA instanceof in.swiggy.android.tejas.commons.error.g) {
            tVar = in.swiggy.android.compose.search.result.q.f37164a;
        } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.o) {
            tVar = in.swiggy.android.compose.search.result.p.f37163a;
        } else {
            if (sVarA instanceof in.swiggy.android.tejas.commons.error.b) {
                in.swiggy.android.tejas.commons.error.b bVar = (in.swiggy.android.tejas.commons.error.b) sVarA;
                rVar = new in.swiggy.android.compose.search.result.n(bVar.b(), bVar.a());
            } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.j) {
                tVar = in.swiggy.android.compose.search.result.o.f36940a;
            } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.c) {
                rVar = new in.swiggy.android.compose.search.result.r(((in.swiggy.android.tejas.commons.error.c) sVarA).b());
            } else {
                tVar = in.swiggy.android.compose.search.result.s.f37166a;
            }
            tVar = rVar;
        }
        return new in.swiggy.android.compose.search.result.u(tVar);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v5, types: [in.swiggy.android.compose.search.result.b0, in.swiggy.android.tejas.feature.common.a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final Object a(in.swiggy.android.compose.search.result.b0 b0Var, ContinuationImpl continuationImpl) {
        TejasSearchResultGatewayImpl$getResults$1 tejasSearchResultGatewayImpl$getResults$1;
        TejasSearchResultGatewayImpl$getResults$1 tejasSearchResultGatewayImpl$getResults$2;
        CoroutineSingletons coroutineSingletons;
        ?? r3;
        Object obj;
        Object objC;
        Object objR;
        in.swiggy.android.tejas.f fVar;
        in.swiggy.android.compose.search.result.b0 b0Var2 = b0Var;
        if (continuationImpl instanceof TejasSearchResultGatewayImpl$getResults$1) {
            tejasSearchResultGatewayImpl$getResults$1 = (TejasSearchResultGatewayImpl$getResults$1) continuationImpl;
            int i2 = tejasSearchResultGatewayImpl$getResults$1.f31424d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tejasSearchResultGatewayImpl$getResults$1.f31424d = i2 - Integer.MIN_VALUE;
            } else {
                tejasSearchResultGatewayImpl$getResults$1 = new TejasSearchResultGatewayImpl$getResults$1(this, continuationImpl);
            }
        } else {
            tejasSearchResultGatewayImpl$getResults$1 = new TejasSearchResultGatewayImpl$getResults$1(this, continuationImpl);
        }
        Object obj2 = tejasSearchResultGatewayImpl$getResults$1.b;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = tejasSearchResultGatewayImpl$getResults$1.f31424d;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    b0Var2 = tejasSearchResultGatewayImpl$getResults$1.f31422a;
                    kotlin.l.b(obj2);
                    objC = obj2;
                    coroutineSingletons = coroutineSingletons2;
                    tejasSearchResultGatewayImpl$getResults$2 = tejasSearchResultGatewayImpl$getResults$1;
                    obj = null;
                } else {
                    if (i3 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj2);
                    tejasSearchResultGatewayImpl$getResults$2 = tejasSearchResultGatewayImpl$getResults$1;
                }
                fVar = (in.swiggy.android.tejas.f) obj2;
                kotlinx.coroutines.n.n(tejasSearchResultGatewayImpl$getResults$2.getContext());
                fVar.getClass();
                return b(fVar);
            }
            kotlin.l.b(obj2);
            kotlinx.coroutines.n.n(tejasSearchResultGatewayImpl$getResults$1.getContext());
            String str = b0Var2.B;
            if (str != null) {
                coroutineSingletons = coroutineSingletons2;
                in.swiggy.android.tejas.feature.landing.a aVar = this.f31597c;
                if (aVar == null) {
                    throw new IllegalArgumentException("LandingManager is required for collection requests");
                }
                in.swiggy.android.compose.search.contract.n nVar = b0Var2.f36560c;
                double d2 = nVar.f36073a;
                double d3 = nVar.b;
                tejasSearchResultGatewayImpl$getResults$1.f31422a = b0Var2;
                tejasSearchResultGatewayImpl$getResults$1.f31424d = 1;
                TejasSearchResultGatewayImpl$getResults$1 tejasSearchResultGatewayImpl$getResults$3 = tejasSearchResultGatewayImpl$getResults$1;
                obj = null;
                objC = aVar.c(str, d2, d3, (1024 & 16) != 0 ? null : null, (1024 & 32) != 0 ? null : null, (1024 & 64) != 0 ? null : null, (1024 & 128) != 0 ? null : null, (1024 & 256) != 0 ? kotlin.collections.p0.c() : null, null, (1024 & 1024) != 0 ? null : null, tejasSearchResultGatewayImpl$getResults$3);
                tejasSearchResultGatewayImpl$getResults$2 = tejasSearchResultGatewayImpl$getResults$3;
                if (objC == coroutineSingletons) {
                }
            } else {
                tejasSearchResultGatewayImpl$getResults$2 = tejasSearchResultGatewayImpl$getResults$1;
                coroutineSingletons = coroutineSingletons2;
                r3 = 0;
                in.swiggy.android.tejas.feature.search.c cVar = this.f31596a;
                in.swiggy.android.tejas.feature.search.request.srp.g gVarG0 = coil3.network.g.g0(b0Var2);
                int i4 = in.swiggy.android.tejas.feature.search.c.f66149a;
                io.reactivex.internal.operators.single.d dVarE = cVar.m(gVarG0, r3).e(this.b);
                tejasSearchResultGatewayImpl$getResults$2.f31422a = r3;
                tejasSearchResultGatewayImpl$getResults$2.f31424d = 2;
                objR = coil3.network.g.r(dVarE, tejasSearchResultGatewayImpl$getResults$2);
                if (objR != coroutineSingletons) {
                    obj2 = objR;
                    fVar = (in.swiggy.android.tejas.f) obj2;
                    kotlinx.coroutines.n.n(tejasSearchResultGatewayImpl$getResults$2.getContext());
                    fVar.getClass();
                    return b(fVar);
                }
            }
            return coroutineSingletons;
            fVar = (in.swiggy.android.tejas.f) objC;
            if (fVar == null) {
                r3 = obj;
                in.swiggy.android.tejas.feature.search.c cVar2 = this.f31596a;
                in.swiggy.android.tejas.feature.search.request.srp.g gVarG1 = coil3.network.g.g0(b0Var2);
                int i5 = in.swiggy.android.tejas.feature.search.c.f66149a;
                io.reactivex.internal.operators.single.d dVarE2 = cVar2.m(gVarG1, r3).e(this.b);
                tejasSearchResultGatewayImpl$getResults$2.f31422a = r3;
                tejasSearchResultGatewayImpl$getResults$2.f31424d = 2;
                objR = coil3.network.g.r(dVarE2, tejasSearchResultGatewayImpl$getResults$2);
                if (objR != coroutineSingletons) {
                    obj2 = objR;
                    fVar = (in.swiggy.android.tejas.f) obj2;
                }
                return coroutineSingletons;
            }
            kotlinx.coroutines.n.n(tejasSearchResultGatewayImpl$getResults$2.getContext());
            fVar.getClass();
            return b(fVar);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            return new in.swiggy.android.compose.search.result.u(in.swiggy.android.compose.search.result.q.f37164a);
        }
    }
}
