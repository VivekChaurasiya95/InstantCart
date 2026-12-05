package in.swiggy.address.v5.ui.map;

import com.google.android.gms.maps.model.LatLng;
import in.swiggy.koordinates.compass.permission.LocationPermissionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.AddressMapManager$handleLocateMeClick$1", f = "AddressMapManager.kt", l = {263, 264}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressMapManager$handleLocateMeClick$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29088a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f29089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f29090d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressMapManager$handleLocateMeClick$1(b bVar, Function1 function1, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f29089c = function1;
        this.f29090d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressMapManager$handleLocateMeClick$1(this.b, this.f29089c, this.f29090d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressMapManager$handleLocateMeClick$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r2 == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws LocationPermissionException {
        Object objB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29088a;
        b bVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f29088a = 1;
            if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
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
            kotlin.l.b(obj);
            objB = obj;
        }
        in.swiggy.koordinates.compass.core.dataModels.i iVar = (in.swiggy.koordinates.compass.core.dataModels.i) objB;
        boolean z = iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f;
        Function0 function0 = this.f29090d;
        if (z) {
            in.swiggy.koordinates.compass.core.dataModels.a aVar = ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).f84861a;
            in.swiggy.koordinates.core.e eVar = aVar.f84847a;
            double d2 = aVar.b;
            bVar.q = new LatLng(eVar.f85061a, eVar.b);
            bVar.w = in.swiggy.address.v5.ui.m.a(bVar.w, null, null, null, new in.swiggy.address.v5.ui.map.data.a(true, eVar, d2, null), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, false, null, 4079);
            bVar.t = d2;
            b.n(bVar, eVar, true, this.f29089c, false, null, function0, 120);
        } else {
            this.f29089c.invoke(bVar.w);
            function0.invoke();
        }
        return Unit.f87273a;
        in.swiggy.koordinates.compass.core.b bVar2 = bVar.f29143d;
        in.swiggy.address.v5.data.c cVar = bVar.n;
        in.swiggy.koordinates.compass.core.dataModels.b bVar3 = new in.swiggy.koordinates.compass.core.dataModels.b(cVar.f28974d, cVar.f28975e, 2147483647L, cVar.f28976f);
        this.f29088a = 2;
        objB = ((in.swiggy.koordinates.compass.impl.c) bVar2).b(bVar3, true, false, this);
    }
}
