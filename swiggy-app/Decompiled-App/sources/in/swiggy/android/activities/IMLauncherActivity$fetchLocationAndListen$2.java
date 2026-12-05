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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.IMLauncherActivity$fetchLocationAndListen$2", f = "IMLauncherActivity.kt", l = {227}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class IMLauncherActivity$fetchLocationAndListen$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f29792a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IMLauncherActivity f29793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f29794d;

    /* JADX INFO: renamed from: in.swiggy.android.activities.IMLauncherActivity$fetchLocationAndListen$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.activities.IMLauncherActivity$fetchLocationAndListen$2$1", f = "IMLauncherActivity.kt", l = {232}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ref$ObjectRef f29795a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ IMLauncherActivity f29796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref$ObjectRef f29797d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IMLauncherActivity iMLauncherActivity, Ref$ObjectRef ref$ObjectRef, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f29796c = iMLauncherActivity;
            this.f29797d = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f29796c, this.f29797d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws LocationPermissionException {
            Object next;
            Ref$ObjectRef ref$ObjectRef;
            Object objA;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.b;
            if (i2 == 0) {
                kotlin.l.b(obj);
                IMLauncherActivity iMLauncherActivity = this.f29796c;
                dagger.a aVar = iMLauncherActivity.x;
                if (aVar == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                String string = ((SharedPreferences) aVar.get()).getString("last_delivered_address_id", null);
                in.swiggy.android.repositories.interfaces.a aVar2 = iMLauncherActivity.I;
                if (aVar2 == null) {
                    Intrinsics.l("mUser");
                    throw null;
                }
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).p();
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
                in.swiggy.android.compass.defaulting.d dVarU0 = iMLauncherActivity.U0();
                in.swiggy.koordinates.compass.core.b bVarY0 = iMLauncherActivity.Y0();
                in.swiggy.android.repositories.interfaces.a aVar3 = iMLauncherActivity.I;
                if (aVar3 == null) {
                    Intrinsics.l("mUser");
                    throw null;
                }
                List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).p();
                listP2.getClass();
                ArrayList arrayListN = in.swiggy.android.dish.dishviewmodels.s.n(listP2);
                in.swiggy.koordinates.core.a aVarM = address != null ? in.swiggy.android.dish.dishviewmodels.s.m(address) : null;
                ref$ObjectRef = this.f29797d;
                this.f29795a = ref$ObjectRef;
                this.b = 1;
                objA = dVarU0.a(bVarY0, arrayListN, aVarM, true, null, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Ref$ObjectRef ref$ObjectRef2 = this.f29795a;
                kotlin.l.b(obj);
                ref$ObjectRef = ref$ObjectRef2;
                objA = obj;
            }
            ref$ObjectRef.f87429a = objA;
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMLauncherActivity$fetchLocationAndListen$2(IMLauncherActivity iMLauncherActivity, g0 g0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f29793c = iMLauncherActivity;
        this.f29794d = g0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new IMLauncherActivity$fetchLocationAndListen$2(this.f29793c, this.f29794d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((IMLauncherActivity$fetchLocationAndListen$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        IMLauncherActivity iMLauncherActivity = this.f29793c;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(iMLauncherActivity, ref$ObjectRefZ, null);
            this.f29792a = ref$ObjectRefZ;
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
            ref$ObjectRef = this.f29792a;
            kotlin.l.b(obj);
        }
        in.swiggy.android.widget.rxcards.viewmodels.rig.o.L((in.swiggy.koordinates.addressDefaulting.models.i) ref$ObjectRef.f87429a, iMLauncherActivity.Y0());
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar = (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) iMLauncherActivity.a1().get();
        in.swiggy.koordinates.compass.analytics.l lVarG = in.swiggy.android.widget.instamart.grid.di.a.g(iMLauncherActivity.U0());
        lVarG.f84842i = ((in.swiggy.koordinates.compass.impl.c) iMLauncherActivity.Y0()).f85008d;
        lVarG.f84841h = ((in.swiggy.koordinates.compass.impl.c) iMLauncherActivity.Y0()).f85008d;
        ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar).f64820a = lVarG;
        ((in.swiggy.android.swiggylocation.utils.eventmanager.c) ((in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) iMLauncherActivity.a1().get())).f64821c = in.swiggy.android.widget.instamart.grid.di.a.e(iMLauncherActivity.U0());
        String strO = com.bumptech.glide.e.o(iMLauncherActivity.Y0());
        if (strO != null) {
            in.swiggy.android.repositories.interfaces.a aVar2 = iMLauncherActivity.I;
            if (aVar2 == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).p();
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
                in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) iMLauncherActivity.Y0()).f85010f.getValue()).f84864a;
                dagger.a aVar3 = iMLauncherActivity.E;
                if (aVar3 == null) {
                    Intrinsics.l("userLocationManager");
                    throw null;
                }
                Object obj2 = aVar3.get();
                obj2.getClass();
                Object obj3 = iMLauncherActivity.a1().get();
                obj3.getClass();
                in.swiggy.android.apputils.n.g(eVar2, address, (in.swiggy.android.repositories.saveablecontexts.g) obj2, (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) obj3);
                in.swiggy.koordinates.addressDefaulting.models.i iVar = iMLauncherActivity.U0().f33063g;
                in.swiggy.android.repositories.interfaces.a aVar4 = iMLauncherActivity.I;
                if (aVar4 == null) {
                    Intrinsics.l("mUser");
                    throw null;
                }
                List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar4).p();
                listP2.getClass();
                Object obj4 = iMLauncherActivity.a1().get();
                obj4.getClass();
                in.swiggy.android.apputils.n.a(iVar, listP2, (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) obj4);
            }
        }
        dagger.a aVar5 = iMLauncherActivity.C;
        if (aVar5 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        Object obj5 = aVar5.get();
        obj5.getClass();
        in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) obj5;
        in.swiggy.android.compass.defaulting.e eVar3 = iMLauncherActivity.U0().f33064h;
        Object obj6 = iMLauncherActivity.a1().get();
        obj6.getClass();
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar7 = (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) obj6;
        dagger.a aVar8 = iMLauncherActivity.G;
        if (aVar8 == null) {
            Intrinsics.l("addressDefaulting");
            throw null;
        }
        in.swiggy.android.apputils.n.d(aVar6, eVar3, aVar7, aVar8.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d);
        this.f29794d.invoke();
        return Unit.f87273a;
    }
}
