package in.swiggy.android.mvvm.home.viewmodel;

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
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$performDefaulting$1", f = "HomeActivityViewModel.kt", l = {1623}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeActivityViewModel$performDefaulting$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f57778a;
    public final /* synthetic */ w b;

    /* JADX INFO: renamed from: in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$performDefaulting$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$performDefaulting$1$1", f = "HomeActivityViewModel.kt", l = {1628}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f57779a;
        public final /* synthetic */ w b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(w wVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = wVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:39:0x0118  */
        /* JADX WARN: Code duplicated, block: B:48:0x0167  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws LocationPermissionException {
            Object next;
            Object next2;
            in.swiggy.koordinates.core.e eVar;
            in.swiggy.koordinates.core.e eVar2;
            in.swiggy.koordinates.core.e eVar3;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f57779a;
            w wVar = this.b;
            if (i2 == 0) {
                kotlin.l.b(obj);
                String string = wVar.Z4().getString("last_delivered_address_id", null);
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).p();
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
                in.swiggy.android.compass.defaulting.d dVarN4 = wVar.n4();
                Object obj2 = wVar.X4().get();
                obj2.getClass();
                in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) obj2;
                List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).p();
                listP2.getClass();
                ArrayList arrayListN = in.swiggy.android.dish.dishviewmodels.s.n(listP2);
                in.swiggy.koordinates.core.a aVarM = address != null ? in.swiggy.android.dish.dishviewmodels.s.m(address) : null;
                this.f57779a = 1;
                obj = dVarN4.a(bVar, arrayListN, aVarM, false, null, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            in.swiggy.koordinates.addressDefaulting.models.i iVar = (in.swiggy.koordinates.addressDefaulting.models.i) obj;
            if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c) {
                String string2 = wVar.Z4().getString("last_selected_address_location", null);
                if (string2 != null) {
                    List listSplit$default = StringsKt__StringsKt.split$default(string2, new String[]{","}, false, 0, 6, null);
                    if (listSplit$default.size() == 2) {
                        try {
                            eVar = new in.swiggy.koordinates.core.e(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                        } catch (Exception unused) {
                            eVar = null;
                        }
                    } else {
                        eVar = null;
                    }
                } else {
                    eVar = null;
                }
                if (eVar != null) {
                    ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f(eVar);
                    wVar.n4().c(eVar, false);
                } else {
                    String string3 = wVar.Z4().getString("last_selected_custom_location", null);
                    if (string3 != null) {
                        List listSplit$default2 = StringsKt__StringsKt.split$default(string3, new String[]{","}, false, 0, 6, null);
                        if (listSplit$default2.size() == 2) {
                            try {
                                eVar2 = new in.swiggy.koordinates.core.e(Double.parseDouble((String) listSplit$default2.get(0)), Double.parseDouble((String) listSplit$default2.get(1)));
                            } catch (Exception unused2) {
                                eVar2 = null;
                            }
                        } else {
                            eVar2 = null;
                        }
                    } else {
                        eVar2 = null;
                    }
                    if (eVar2 != null) {
                        ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f(eVar2);
                        wVar.n4().c(eVar2, true);
                    } else {
                        String string4 = wVar.Z4().getString("last_known_gps_location", null);
                        if (string4 != null) {
                            List listSplit$default3 = StringsKt__StringsKt.split$default(string4, new String[]{","}, false, 0, 6, null);
                            if (listSplit$default3.size() == 2) {
                                try {
                                    eVar3 = new in.swiggy.koordinates.core.e(Double.parseDouble((String) listSplit$default3.get(0)), Double.parseDouble((String) listSplit$default3.get(1)));
                                } catch (Exception unused3) {
                                    eVar3 = null;
                                }
                            } else {
                                eVar3 = null;
                            }
                        } else {
                            eVar3 = null;
                        }
                        if (eVar3 != null) {
                            ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f(eVar3);
                            wVar.n4().c(eVar3, false);
                        } else {
                            in.swiggy.koordinates.core.e eVar4 = new in.swiggy.koordinates.core.e(12.928393d, 77.693136d);
                            ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f(eVar4);
                            wVar.n4().c(eVar4, false);
                        }
                    }
                }
            } else {
                Object obj3 = wVar.X4().get();
                obj3.getClass();
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.L(iVar, (in.swiggy.koordinates.compass.core.b) obj3);
            }
            in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVarW4 = wVar.W4();
            in.swiggy.koordinates.compass.analytics.l lVarG = in.swiggy.android.widget.instamart.grid.di.a.g(wVar.n4());
            lVarG.f84842i = ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f85008d;
            lVarG.f84841h = ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f85008d;
            ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVarW4).f64820a = lVarG;
            ((in.swiggy.android.swiggylocation.utils.eventmanager.c) wVar.W4()).f64821c = in.swiggy.android.widget.instamart.grid.di.a.e(wVar.n4());
            Object obj4 = wVar.X4().get();
            obj4.getClass();
            String strO = com.bumptech.glide.e.o((in.swiggy.koordinates.compass.core.b) obj4);
            if (strO != null) {
                List listP3 = ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).p();
                listP3.getClass();
                Iterator it2 = CollectionsKt.E0(listP3).iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!Intrinsics.e(((Address) next2).getId(), strO));
                Address address2 = (Address) next2;
                if (address2 != null) {
                    in.swiggy.koordinates.core.e eVar5 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f85010f.getValue()).f84864a;
                    in.swiggy.android.repositories.saveablecontexts.g gVar = wVar.d5;
                    if (gVar == null) {
                        Intrinsics.l("userLocationManager");
                        throw null;
                    }
                    in.swiggy.android.apputils.n.g(eVar5, address2, gVar, wVar.W4());
                    in.swiggy.koordinates.addressDefaulting.models.i iVar2 = wVar.n4().f33063g;
                    List listP4 = ((in.swiggy.android.repositories.saveablecontexts.f) wVar.b5()).p();
                    listP4.getClass();
                    in.swiggy.android.apputils.n.a(iVar2, listP4, wVar.W4());
                }
            }
            Object obj5 = wVar.a5().get();
            obj5.getClass();
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) obj5;
            in.swiggy.android.compass.defaulting.e eVar6 = wVar.n4().f33064h;
            in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVarW5 = wVar.W4();
            dagger.a aVar2 = wVar.e5;
            if (aVar2 != null) {
                in.swiggy.android.apputils.n.d(aVar, eVar6, aVarW5, aVar2.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d);
                return Unit.f87273a;
            }
            Intrinsics.l("addressDefaulting");
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$performDefaulting$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeActivityViewModel$performDefaulting$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$performDefaulting$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f57778a;
        w wVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(wVar, null);
            this.f57778a = 1;
            if (kotlinx.coroutines.n.D(dVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        if (Intrinsics.e(wVar.v2, Boolean.TRUE)) {
            wVar.w5((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) wVar.X4().get())).f85010f.getValue());
        }
        return Unit.f87273a;
    }
}
