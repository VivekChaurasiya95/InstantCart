package in.swiggy.android.smart_filters.repository;

import in.swiggy.android.tejas.commons.error.r;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.core.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.smart_filters.repository.SmartFiltersRepository$getSmartFilters$2", f = "SmartFiltersRepository.kt", l = {47, 54}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/facets/model/b;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class SmartFiltersRepository$getSmartFilters$2 extends SuspendLambda implements Function2<d0, d<? super f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64495a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f64496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f64497d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartFiltersRepository$getSmartFilters$2(a aVar, String str, Object obj, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f64496c = str;
        this.f64497d = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new SmartFiltersRepository$getSmartFilters$2(this.b, this.f64496c, this.f64497d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SmartFiltersRepository$getSmartFilters$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r15 == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Response response;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64495a;
        a aVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) aVar.b).f85010f.getValue()).f84864a;
                boolean zG = ((in.swiggy.android.dependencyconfig.d) aVar.f64500d).g();
                in.swiggy.android.smart_filters.api.a aVar2 = aVar.f64498a;
                if (zG) {
                    String str = this.f64496c;
                    double d2 = eVar.f85061a;
                    double d3 = eVar.b;
                    Object obj2 = this.f64497d;
                    this.f64495a = 1;
                    obj = aVar2.a(str, d2, d3, obj2, this);
                    if (obj == coroutineSingletons) {
                    }
                    response = (Response) obj;
                } else {
                    String str2 = this.f64496c;
                    double d4 = eVar.f85061a;
                    double d5 = eVar.b;
                    Object obj3 = this.f64497d;
                    this.f64495a = 2;
                    obj = aVar2.b(str2, d4, d5, obj3, this);
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                l.b(obj);
                response = (Response) obj;
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
                response = (Response) obj;
            }
            return a.a(aVar, response);
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = aVar.f64501e.getString(in.swiggy.android.smart_filters.e.unknown_error);
            }
            return new g(new r(message, e2), null, null, 30);
        }
    }
}
