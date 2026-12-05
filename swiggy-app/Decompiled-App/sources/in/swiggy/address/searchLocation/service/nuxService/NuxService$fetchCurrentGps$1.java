package in.swiggy.address.searchLocation.service.nuxService;

import android.location.Location;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.compass.core.dataModels.i;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.compass.core.dataModels.o;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.core.e;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "in.swiggy.address.searchLocation.service.nuxService.NuxService$fetchCurrentGps$1", f = "NuxService.kt", l = {83, 101}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class NuxService$fetchCurrentGps$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28532a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f28533c;

    /* JADX INFO: renamed from: in.swiggy.address.searchLocation.service.nuxService.NuxService$fetchCurrentGps$1$1, reason: invalid class name */
    @c(c = "in.swiggy.address.searchLocation.service.nuxService.NuxService$fetchCurrentGps$1$1", f = "NuxService.kt", l = {111}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28534a;
        public final /* synthetic */ e b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f28535c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, a aVar, d dVar) {
            super(2, dVar);
            this.b = eVar;
            this.f28535c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.b, this.f28535c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x00e7  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            j jVar;
            a aVar = this.f28535c;
            dagger.a aVar2 = aVar.f28541g;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f28534a;
            if (i2 == 0) {
                l.b(obj);
                o oVar = o.f84871a;
                e eVar = this.b;
                j jVar2 = new j(eVar, oVar);
                if (((Boolean) aVar.n.getF87262a()).booleanValue() && ((f) ((in.swiggy.android.repositories.interfaces.a) aVar2.get())).T()) {
                    List listP = ((f) ((in.swiggy.android.repositories.interfaces.a) aVar2.get())).p();
                    if (listP == null || listP.isEmpty()) {
                        jVar = null;
                    } else {
                        Iterator it = ((f) ((in.swiggy.android.repositories.interfaces.a) aVar2.get())).p().iterator();
                        double dDistanceTo = 200.0d;
                        Address address = null;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Address address2 = (Address) it.next();
                            in.swiggy.android.mvvm.viewmodels.location.v3.a aVar3 = (in.swiggy.android.mvvm.viewmodels.location.v3.a) aVar.f28536a.get();
                            double latitude = address2.getLatitude();
                            Address address3 = address;
                            double longitude = address2.getLongitude();
                            double d2 = eVar.f85061a;
                            double d3 = dDistanceTo;
                            double d4 = eVar.b;
                            aVar3.getClass();
                            Location location = new Location("");
                            location.setLatitude(latitude);
                            location.setLongitude(longitude);
                            Location location2 = new Location("");
                            location2.setLatitude(d2);
                            location2.setLongitude(d4);
                            dDistanceTo = location.distanceTo(location2);
                            if (dDistanceTo < d3) {
                                address = address2;
                            } else {
                                address = address3;
                                dDistanceTo = d3;
                            }
                        }
                        Address address4 = address;
                        if (address4 != null) {
                            e eVar2 = new e(address4.getLatitude(), address4.getLongitude());
                            String id = address4.getId();
                            jVar = new j(eVar2, new in.swiggy.koordinates.compass.core.dataModels.l(id != null ? id : ""));
                        } else {
                            jVar = null;
                        }
                    }
                    if (jVar != null) {
                        jVar2 = jVar;
                    }
                }
                this.f28534a = 1;
                b bVar = aVar.f28537c;
                q qVar = jVar2.b;
                if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
                    ((in.swiggy.koordinates.compass.impl.c) bVar).g(jVar2.f84864a, ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a);
                } else {
                    ((in.swiggy.koordinates.compass.impl.c) bVar).e();
                }
                Object objEmit = aVar.f28544j.emit(in.swiggy.address.searchLocation.service.nuxService.state.a.f28548a, this);
                if (objEmit != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objEmit = Unit.f87273a;
                }
                if (objEmit == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NuxService$fetchCurrentGps$1(a aVar, z zVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f28533c = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new NuxService$fetchCurrentGps$1(this.b, this.f28533c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NuxService$fetchCurrentGps$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        if (kotlinx.coroutines.n.D(r10.f28533c, r1, r10) == r0) goto L32;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        i iVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28532a;
        a aVar = this.b;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    l.b(obj);
                } else {
                    if (i2 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
            l.b(obj);
            q0 q0Var = aVar.f28546l;
            Boolean bool = Boolean.TRUE;
            q0Var.getClass();
            q0Var.l(null, bool);
            b bVar = aVar.f28537c;
            in.swiggy.koordinates.compass.core.dataModels.b bVar2 = aVar.f28538d.f33069m;
            boolean zBooleanValue = ((Boolean) aVar.f28539e.b.getF87262a()).booleanValue();
            this.f28532a = 1;
            obj = ((in.swiggy.koordinates.compass.impl.c) bVar).b(bVar2, false, zBooleanValue, this);
            if (obj == coroutineSingletons) {
            }
            return coroutineSingletons;
            iVar = (i) obj;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
            iVar = null;
        }
        if (iVar == null) {
            return Unit.f87273a;
        }
        boolean z = iVar instanceof in.swiggy.koordinates.compass.core.dataModels.f;
        if (z) {
            e eVar = ((in.swiggy.koordinates.compass.core.dataModels.f) iVar).f84861a.f84847a;
            if (eVar.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return Unit.f87273a;
            }
        }
        if (z) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(((in.swiggy.koordinates.compass.core.dataModels.f) iVar).f84861a.f84847a, aVar, null);
            this.f28532a = 2;
        }
        return Unit.f87273a;
    }
}
