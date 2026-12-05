package in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import defpackage.e;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.compass.core.dataModels.f;
import in.swiggy.koordinates.compass.core.dataModels.i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.LocationPermissionHandlerImpl$requestCurrentLocation$2", f = "LocationPermissionHandlerImpl.kt", l = {110, 117, 119, ModuleDescriptor.MODULE_VERSION}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationPermissionHandlerImpl$requestCurrentLocation$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60824a;
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationPermissionHandlerImpl$requestCurrentLocation$2(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LocationPermissionHandlerImpl$requestCurrentLocation$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationPermissionHandlerImpl$requestCurrentLocation$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        if (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a.a(r7, null, r18) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007c, code lost:
    
        if (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a.a(r7, null, r18) == r1) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60824a;
        a aVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                b bVar = aVar.f60834d;
                in.swiggy.koordinates.compass.core.dataModels.b bVar2 = aVar.b.f33069m;
                in.swiggy.koordinates.compass.core.dataModels.b bVar3 = new in.swiggy.koordinates.compass.core.dataModels.b(30000L, bVar2.b, bVar2.f84856c, bVar2.f84857d);
                boolean zBooleanValue = ((Boolean) aVar.f60833c.b.getF87262a()).booleanValue();
                this.f60824a = 1;
                objB = ((in.swiggy.koordinates.compass.impl.c) bVar).b(bVar3, false, zBooleanValue, this);
                if (objB == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                l.b(obj);
                objB = obj;
            } else {
                if (i2 != 2 && i2 != 3 && i2 != 4) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
            i iVar = (i) objB;
            if (iVar instanceof f) {
                in.swiggy.koordinates.compass.core.dataModels.a aVar2 = ((f) iVar).f84861a;
                this.f60824a = 2;
                if (a.a(aVar, aVar2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return Unit.f87273a;
            }
            this.f60824a = 3;
        } catch (Exception unused) {
            this.f60824a = 4;
        }
    }
}
