package in.swiggy.android.activities;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.permission.LocationPermissionException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.DeepLinkActivity$fetchLocationAndListen$2", f = "DeepLinkActivity.kt", l = {713}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DeepLinkActivity$fetchLocationAndListen$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f29752a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DeepLinkActivity f29753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.v5.ui.map.j f29754d;

    /* JADX INFO: renamed from: in.swiggy.android.activities.DeepLinkActivity$fetchLocationAndListen$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.DeepLinkActivity$fetchLocationAndListen$2$1", f = "DeepLinkActivity.kt", l = {718}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ref$ObjectRef f29755a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ DeepLinkActivity f29756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f29757d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DeepLinkActivity deepLinkActivity, Ref$ObjectRef ref$ObjectRef, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f29756c = deepLinkActivity;
            this.f29757d = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f29756c, this.f29757d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws LocationPermissionException {
            Object next;
            Ref$ObjectRef ref$ObjectRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.b;
            if (i2 == 0) {
                kotlin.l.b(obj);
                DeepLinkActivity deepLinkActivity = this.f29756c;
                String string = ((SharedPreferences) deepLinkActivity.d1().get()).getString("last_delivered_address_id", null);
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) deepLinkActivity.c1()).p();
                listP.getClass();
                Iterator it = listP.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((Address) next).getId(), string));
                Address address = (Address) next;
                Object obj2 = deepLinkActivity.U0().get();
                obj2.getClass();
                in.swiggy.android.compass.defaulting.d dVar = (in.swiggy.android.compass.defaulting.d) obj2;
                in.swiggy.koordinates.compass.core.b bVarW0 = deepLinkActivity.W0();
                List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) deepLinkActivity.c1()).p();
                listP2.getClass();
                ArrayList arrayListN = in.swiggy.android.dish.dishviewmodels.s.n(listP2);
                in.swiggy.koordinates.core.a aVarM = address != null ? in.swiggy.android.dish.dishviewmodels.s.m(address) : null;
                Ref$ObjectRef ref$ObjectRef2 = this.f29757d;
                this.f29755a = ref$ObjectRef2;
                this.b = 1;
                Object objA = dVar.a(bVarW0, arrayListN, aVarM, true, null, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = objA;
                ref$ObjectRef = ref$ObjectRef2;
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ref$ObjectRef = this.f29755a;
                kotlin.l.b(obj);
            }
            ref$ObjectRef.f87429a = obj;
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepLinkActivity$fetchLocationAndListen$2(DeepLinkActivity deepLinkActivity, in.swiggy.address.v5.ui.map.j jVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29753c = deepLinkActivity;
        this.f29754d = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DeepLinkActivity$fetchLocationAndListen$2(this.f29753c, this.f29754d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepLinkActivity$fetchLocationAndListen$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        DeepLinkActivity deepLinkActivity = this.f29753c;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            kotlinx.coroutines.scheduling.d dVar = deepLinkActivity.K;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(deepLinkActivity, ref$ObjectRefZ, null);
            this.f29752a = ref$ObjectRefZ;
            this.b = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef = ref$ObjectRefZ;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = this.f29752a;
            kotlin.l.b(obj);
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.o.L((in.swiggy.koordinates.addressDefaulting.models.i) ref$ObjectRef.f87429a, deepLinkActivity.W0());
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVarY0 = deepLinkActivity.Y0();
        Object obj2 = deepLinkActivity.U0().get();
        obj2.getClass();
        in.swiggy.koordinates.compass.analytics.l lVarG = in.swiggy.android.widget.instamart.grid.di.a.g((in.swiggy.android.compass.defaulting.d) obj2);
        lVarG.f84842i = ((in.swiggy.koordinates.compass.impl.c) deepLinkActivity.W0()).f85008d;
        lVarG.f84841h = ((in.swiggy.koordinates.compass.impl.c) deepLinkActivity.W0()).f85008d;
        ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVarY0).f64820a = lVarG;
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVarY1 = deepLinkActivity.Y0();
        Object obj3 = deepLinkActivity.U0().get();
        obj3.getClass();
        ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVarY1).f64821c = in.swiggy.android.widget.instamart.grid.di.a.e((in.swiggy.android.compass.defaulting.d) obj3);
        String strO = com.bumptech.glide.e.o(deepLinkActivity.W0());
        if (strO != null) {
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) deepLinkActivity.c1()).p();
            listP.getClass();
            Iterator it = CollectionsKt.E0(listP).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Address) next).getId(), strO));
            Address address = (Address) next;
            if (address != null) {
                in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) deepLinkActivity.W0()).f85010f.getValue()).f84864a;
                in.swiggy.android.repositories.saveablecontexts.g gVar = deepLinkActivity.D;
                if (gVar == null) {
                    Intrinsics.l("userLocationManager");
                    throw null;
                }
                in.swiggy.android.apputils.n.g(eVar, address, gVar, deepLinkActivity.Y0());
                in.swiggy.koordinates.addressDefaulting.models.i iVar = ((in.swiggy.android.compass.defaulting.d) deepLinkActivity.U0().get()).f33063g;
                List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) deepLinkActivity.c1()).p();
                listP2.getClass();
                in.swiggy.android.apputils.n.a(iVar, listP2, deepLinkActivity.Y0());
            }
        }
        in.swiggy.android.analytics.interfaces.a aVarA1 = deepLinkActivity.a1();
        in.swiggy.android.compass.defaulting.e eVar2 = ((in.swiggy.android.compass.defaulting.d) deepLinkActivity.U0().get()).f33064h;
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVarY2 = deepLinkActivity.Y0();
        dagger.a aVar = deepLinkActivity.N;
        if (aVar == null) {
            Intrinsics.l("addressDefaulting");
            throw null;
        }
        in.swiggy.android.apputils.n.d(aVarA1, eVar2, aVarY2, aVar.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d);
        this.f29754d.invoke();
        return Unit.f87273a;
    }
}
