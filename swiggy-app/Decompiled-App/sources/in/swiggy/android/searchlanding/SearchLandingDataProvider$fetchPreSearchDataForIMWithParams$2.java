package in.swiggy.android.searchlanding;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchlanding.SearchLandingDataProvider$fetchPreSearchDataForIMWithParams$2", f = "SearchLandingDataProvider.kt", l = {335, 336}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlin/Pair;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlin/Pair;"}, k = 3, mv = {2, 2, 0})
final class SearchLandingDataProvider$fetchPreSearchDataForIMWithParams$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Pair<? extends in.swiggy.android.tejas.f, ? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f63623a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f63624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f63625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.instamart.models.i f63626e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchLandingDataProvider$fetchPreSearchDataForIMWithParams$2(u uVar, in.swiggy.android.instamart.models.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f63625d = uVar;
        this.f63626e = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SearchLandingDataProvider$fetchPreSearchDataForIMWithParams$2 searchLandingDataProvider$fetchPreSearchDataForIMWithParams$2 = new SearchLandingDataProvider$fetchPreSearchDataForIMWithParams$2(this.f63625d, this.f63626e, dVar);
        searchLandingDataProvider$fetchPreSearchDataForIMWithParams$2.f63624c = obj;
        return searchLandingDataProvider$fetchPreSearchDataForIMWithParams$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchLandingDataProvider$fetchPreSearchDataForIMWithParams$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0060 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0016, B:25:0x005a, B:27:0x0060, B:29:0x0082, B:30:0x0087, B:13:0x0024, B:21:0x003c, B:16:0x002b, B:18:0x002f, B:31:0x0088, B:32:0x008d), top: B:45:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0082 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0016, B:25:0x005a, B:27:0x0060, B:29:0x0082, B:30:0x0087, B:13:0x0024, B:21:0x003c, B:16:0x002b, B:18:0x002f, B:31:0x0088, B:32:0x008d), top: B:45:0x000e }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String name;
        boolean z;
        Response response;
        dagger.a aVar;
        d0 d0Var = (d0) this.f63624c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        u uVar = this.f63625d;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.instamart.store.j jVar = uVar.t;
                if (jVar == null) {
                    Intrinsics.l("instamartSearchStoreManager");
                    throw null;
                }
                in.swiggy.android.instamart.models.i iVar = this.f63626e;
                this.f63624c = d0Var;
                this.b = 1;
                obj = jVar.d(iVar, this);
                if (obj == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z = this.f63623a;
                kotlin.l.b(obj);
            }
            response = (Response) obj;
            aVar = uVar.v;
            if (aVar != null) {
                Intrinsics.l("instamartRepository");
                throw null;
            }
            in.swiggy.android.instamart.repository.e eVar = (in.swiggy.android.instamart.repository.e) aVar.get();
            eVar.getClass();
            response.getClass();
            return new Pair(in.swiggy.android.tejas.r.INSTANCE.b(response, eVar.f54068c, eVar.b, eVar.f54069d), Boolean.valueOf(z));
            Pair pair = (Pair) obj;
            kotlinx.coroutines.flow.g gVar = (kotlinx.coroutines.flow.g) pair.f87263a;
            boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
            this.f63624c = d0Var;
            this.f63623a = zBooleanValue;
            this.b = 2;
            Object objK = kotlinx.coroutines.flow.i.k(gVar, this);
            if (objK != coroutineSingletons) {
                obj = objK;
                z = zBooleanValue;
                response = (Response) obj;
                aVar = uVar.v;
                if (aVar != null) {
                    Intrinsics.l("instamartRepository");
                    throw null;
                }
                in.swiggy.android.instamart.repository.e eVar2 = (in.swiggy.android.instamart.repository.e) aVar.get();
                eVar2.getClass();
                response.getClass();
                return new Pair(in.swiggy.android.tejas.r.INSTANCE.b(response, eVar2.f54068c, eVar2.b, eVar2.f54069d), Boolean.valueOf(z));
            }
            return coroutineSingletons;
        } catch (Exception e2) {
            if (d0Var.getClass().isAnonymousClass()) {
                name = d0Var.getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = d0Var.getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
            return new Pair(new in.swiggy.android.tejas.g(new in.swiggy.android.tejas.commons.error.q(in.swiggy.android.tejas.r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30), null, null, 30), Boolean.FALSE);
        }
    }
}
