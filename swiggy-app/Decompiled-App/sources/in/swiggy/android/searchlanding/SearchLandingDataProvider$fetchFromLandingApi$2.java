package in.swiggy.android.searchlanding;

import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$fetchFromLandingApi$2", f = "SearchLandingDataProvider.kt", l = {258, 259, 264, 271}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$fetchFromLandingApi$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.tejas.f f63601a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f63602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f63603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SearchEntryPoint f63604e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f63605f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$fetchFromLandingApi$2(u uVar, SearchEntryPoint searchEntryPoint, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63603d = uVar;
        this.f63604e = searchEntryPoint;
        this.f63605f = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchLandingDataProvider$fetchFromLandingApi$2 searchLandingDataProvider$fetchFromLandingApi$2 = new SearchLandingDataProvider$fetchFromLandingApi$2(this.f63603d, this.f63604e, this.f63605f, dVar);
        searchLandingDataProvider$fetchFromLandingApi$2.f63602c = obj;
        return searchLandingDataProvider$fetchFromLandingApi$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$fetchFromLandingApi$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (r0.i(r13, r12.f63604e, r3, false, r12) == r6) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ad, code lost:
    
        if (r0.j(r12) == r6) goto L35;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.android.tejas.f fVar;
        q qVar;
        boolean z;
        u uVar = this.f63603d;
        ArrayList arrayList = uVar.z;
        d0 d0Var = (d0) this.f63602c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        SearchEntryPoint searchEntryPoint = this.f63604e;
        String str = this.f63605f;
        if (i2 == 0) {
            kotlin.l.b(obj);
            j0 j0VarE = kotlinx.coroutines.n.e(d0Var, null, null, new SearchLandingDataProvider$fetchFromLandingApi$2$responseAsync$1(uVar, searchEntryPoint, str, null), 3);
            this.f63602c = null;
            this.b = 1;
            obj = j0VarE.w(this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else if (i2 == 2) {
            fVar = this.f63601a;
            kotlin.l.b(obj);
            arrayList.clear();
            arrayList.addAll((List) obj);
            if (!(fVar instanceof in.swiggy.android.tejas.h)) {
                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
                if (str == null) {
                    z = true;
                } else {
                    z = false;
                }
                this.f63602c = null;
                this.f63601a = null;
                this.b = 3;
            } else if (fVar instanceof in.swiggy.android.tejas.g) {
                qVar = uVar.q;
                if (qVar != null) {
                    Intrinsics.l("eventLogger");
                    throw null;
                }
                in.swiggy.android.tejas.commons.error.s sVarA = ((in.swiggy.android.tejas.g) fVar).a();
                sVarA.getClass();
                qVar.b(false, sVarA, p0.c());
                this.f63602c = null;
                this.f63601a = null;
                this.b = 4;
            }
        } else {
            if (i2 != 3 && i2 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        fVar = (in.swiggy.android.tejas.f) obj;
        this.f63602c = null;
        this.f63601a = fVar;
        this.b = 2;
        obj = uVar.c(searchEntryPoint, this);
        if (obj != coroutineSingletons) {
            arrayList.clear();
            arrayList.addAll((List) obj);
            if (!(fVar instanceof in.swiggy.android.tejas.h)) {
                if (fVar instanceof in.swiggy.android.tejas.g) {
                    qVar = uVar.q;
                    if (qVar != null) {
                        Intrinsics.l("eventLogger");
                        throw null;
                    }
                    in.swiggy.android.tejas.commons.error.s sVarA2 = ((in.swiggy.android.tejas.g) fVar).a();
                    sVarA2.getClass();
                    qVar.b(false, sVarA2, p0.c());
                    this.f63602c = null;
                    this.f63601a = null;
                    this.b = 4;
                }
                return Unit.f87273a;
            }
            in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c();
            if (str == null) {
                z = true;
            } else {
                z = false;
            }
            this.f63602c = null;
            this.f63601a = null;
            this.b = 3;
        }
        return coroutineSingletons;
    }
}
