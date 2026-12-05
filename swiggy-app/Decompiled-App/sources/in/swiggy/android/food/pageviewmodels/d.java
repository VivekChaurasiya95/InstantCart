package in.swiggy.android.food.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.discovery.pageviewmodels.i0;
import in.swiggy.android.discovery.pageviewmodels.k0;
import in.swiggy.android.mndutils.navigation.b1;
import in.swiggy.android.mndutils.navigation.g0;
import in.swiggy.android.mndutils.navigation.g1;
import in.swiggy.android.mndutils.navigation.r0;
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.feature.discovery.pageskeleton.model.UxVersion;
import in.swiggy.android.tejas.feature.home.model.primaryfilter.ViewType;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50928a;
    public final /* synthetic */ y b;

    public /* synthetic */ d(y yVar, int i2) {
        this.f50928a = i2;
        this.b = yVar;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0255  */
    /* JADX WARN: Code duplicated, block: B:123:0x0289  */
    /* JADX WARN: Code duplicated, block: B:130:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:223:0x04c2  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        ViewType viewType;
        in.swiggy.koordinates.core.e eVar;
        Boolean boolValueOf;
        int i3 = this.f50928a;
        boolean zN = true;
        int iN = 0;
        Unit unit = null;
        y yVar = this.b;
        switch (i3) {
            case 0:
                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar = (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) obj;
                hVar.getClass();
                yVar.X6(hVar.b());
                return Unit.f87273a;
            case 1:
                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar2 = (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) obj;
                hVar2.getClass();
                String strC = hVar2.c();
                yVar.w4().f43199d.clear();
                yVar.w4().f43202g.clear();
                yVar.x0(strC, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.dishkit.model.a aVar = (in.swiggy.android.dishkit.model.a) obj;
                aVar.getClass();
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new g1(aVar)));
                return Unit.f87273a;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                ObservableArrayList observableArrayList = yVar.t3;
                if (observableArrayList.isEmpty() || iIntValue >= observableArrayList.size()) {
                    zN = false;
                } else if (yVar.q4().e().w.b) {
                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) observableArrayList.get(iIntValue);
                    if (!(aVar2 instanceof in.swiggy.android.widget.primaryfilters.b)) {
                        if (aVar2 instanceof in.swiggy.android.discovery.viewmodels.e) {
                            Collection collectionValues = ((in.swiggy.android.discovery.viewmodels.e) aVar2).c0.values();
                            collectionValues.getClass();
                            Iterator it = collectionValues.iterator();
                            int size = 0;
                            while (it.hasNext()) {
                                size += ((List) it.next()).size();
                            }
                            yVar.l5 = size >= 1;
                            in.swiggy.android.food.utils.m mVarO5 = yVar.o5();
                            boolean z = size >= 1 || !yVar.W5();
                            if (!mVarO5.n && !z) {
                                zN = false;
                            }
                        } else {
                            zN = false;
                        }
                    }
                } else {
                    zN = CollectionsKt.N(i0.t, observableArrayList.get(iIntValue).getClass());
                }
                return Boolean.valueOf(zN);
            case 4:
                int iIntValue2 = ((Integer) obj).intValue();
                ObservableArrayList observableArrayList2 = yVar.t3;
                if (observableArrayList2.isEmpty() || iIntValue2 >= observableArrayList2.size() || iIntValue2 <= -1) {
                    return null;
                }
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) observableArrayList2.get(iIntValue2);
                return new k0((in.swiggy.android.mvvm.recyclerview.adapter.a) ((in.swiggy.android.listingkit.widgets.c) yVar.v5().get()).f55492d.get(aVar3.getClass()), aVar3);
            case 5:
                int iIntValue3 = ((Integer) obj).intValue();
                in.swiggy.android.mvvm.services.k kVar = yVar.f50966e;
                in.swiggy.android.food.behaviour.b bVar = yVar.o;
                Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) yVar.t4()).u().z();
                Lazy lazy = yVar.i5;
                Integer numValueOf = (!((Boolean) lazy.getF87262a()).booleanValue() && yVar.f50974m.c()) ? numZ : Integer.valueOf(bVar.f50779h);
                if (((Boolean) lazy.getF87262a()).booleanValue()) {
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_24dp;
                } else if (yVar.p.d() || (viewType = yVar.t5) == ViewType.VIEW_TYPE_TABBED_UI || viewType == ViewType.VIEW_TYPE_SQUARE_WITH_TICK || viewType == ViewType.VIEW_TYPE_SQUARE_WITH_CHECKED) {
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_20dp;
                } else {
                    i2 = ((Boolean) yVar.j5.getF87262a()).booleanValue() ? in.swiggy.android.commonsui.ui.g.dimen_28dp : in.swiggy.android.mxn.i.dimen_32dp;
                }
                int iN2 = kVar.n(i2);
                zN = iIntValue3 <= 0;
                int iB = yVar.o5().b();
                in.swiggy.android.food.utils.m mVarO6 = yVar.o5();
                boolean zIsEmpty = yVar.n5().o.isEmpty();
                if (((Boolean) mVarO6.f51108e.invoke()).booleanValue() && !mVarO6.f51115l.b && zIsEmpty) {
                    iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_4dp);
                }
                int iIntValue4 = numZ.intValue();
                numValueOf.getClass();
                int iIntValue5 = (numValueOf.intValue() + iIntValue4 + iN2 + iB + iN) * (-1);
                int iIntValue6 = (numZ.intValue() + iB) * (-1);
                if (!zN && !((Boolean) lazy.getF87262a()).booleanValue()) {
                    iIntValue5 = iIntValue6;
                }
                return Integer.valueOf(iIntValue5);
            case 6:
                ((in.swiggy.matchhours.utils.g) obj).getClass();
                return Boolean.valueOf(in.swiggy.matchhours.utils.g.a(yVar.f50971j));
            case 7:
                Integer num = (Integer) obj;
                int iIntValue7 = num.intValue();
                yVar.r4.f(false);
                yVar.u = num;
                yVar.Y6(iIntValue7);
                yVar.f50974m.i(iIntValue7, 0, new d(yVar, 20));
                yVar.o.a(iIntValue7, 0, new d(yVar, 21));
                yVar.S4().k(iIntValue7);
                return Unit.f87273a;
            case 8:
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new g0(((Boolean) obj).booleanValue())));
                return Unit.f87273a;
            case 9:
                in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) obj;
                eVar2.getClass();
                MutableLiveData mutableLiveData = yVar.W;
                if (yVar.X3 != null) {
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
                    if (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.e() || yVar.y6) {
                        in.swiggy.android.discovery.pageskeleton.datamanager.b bVarY4 = yVar.Y4();
                        in.swiggy.koordinates.core.e eVar3 = yVar.X3;
                        in.swiggy.android.discovery.datamanager.c cVar = (in.swiggy.android.discovery.datamanager.c) bVarY4;
                        if (eVar3 != null) {
                            boolValueOf = Boolean.valueOf(cVar.f41794k.c(eVar2, eVar3) < ((double) ((Number) cVar.H.getF87262a()).intValue()));
                        } else {
                            boolValueOf = null;
                        }
                        if (boolValueOf != null ? boolValueOf.booleanValue() : false) {
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.h(false);
                            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) yVar.J.b;
                            if (iVar != null) {
                                iVar.l(false);
                                unit = Unit.f87273a;
                            }
                        } else {
                            yVar.X3 = eVar2;
                            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.h(false);
                            yVar.V3.f(true);
                            yVar.w4().f43204i.b = null;
                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(eVar2));
                            yVar.J5.f(true);
                            unit = Unit.f87273a;
                        }
                    } else {
                        yVar.X3 = eVar2;
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.h(false);
                        yVar.V3.f(true);
                        yVar.w4().f43204i.b = null;
                        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(eVar2));
                        yVar.J5.f(true);
                        unit = Unit.f87273a;
                    }
                    if (unit == null) {
                        in.swiggy.android.discovery.pageskeleton.datamanager.b bVarY5 = yVar.Y4();
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
                        in.swiggy.android.discovery.datamanager.c cVar2 = (in.swiggy.android.discovery.datamanager.c) bVarY5;
                        if (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.e() || ((eVar = cVar2.x) != null && cVar2.f41794k.c(eVar2, eVar) <= ((Number) cVar2.H.getF87262a()).intValue())) {
                            zN = false;
                        }
                        if (zN) {
                            yVar.X3 = eVar2;
                            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(eVar2));
                        } else {
                            yVar.k6(eVar2);
                        }
                        in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.h(false);
                    }
                } else {
                    in.swiggy.android.discovery.pageskeleton.datamanager.b bVarY6 = yVar.Y4();
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
                    in.swiggy.android.discovery.datamanager.c cVar3 = (in.swiggy.android.discovery.datamanager.c) bVarY6;
                    if (in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.e()) {
                        zN = false;
                    } else {
                        zN = false;
                    }
                    if (zN) {
                        yVar.X3 = eVar2;
                        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(eVar2));
                    } else {
                        yVar.k6(eVar2);
                    }
                    in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.h(false);
                }
                yVar.M4 = false;
                return Unit.f87273a;
            case 10:
                in.swiggy.android.discovery.pageskeleton.datamanager.e eVar4 = (in.swiggy.android.discovery.pageskeleton.datamanager.e) obj;
                if (eVar4 instanceof in.swiggy.android.discovery.pageskeleton.datamanager.c) {
                    yVar.Y4();
                    UxVersion uxVersion = UxVersion.UX_VERSION_INVALID;
                    in.swiggy.koordinates.core.e eVar5 = yVar.X3;
                    if (eVar5 != null) {
                        dagger.a aVar4 = yVar.U2;
                        if (aVar4 == null) {
                            Intrinsics.l("dynamicBottomBarHelper");
                            throw null;
                        }
                        yVar.o6 = !((in.swiggy.android.apputils.bottombar.d) aVar4.get()).e();
                        if (!yVar.y6) {
                            yVar.k6(eVar5);
                        }
                        if (in.swiggy.android.moviebeam.context.b.f57476e) {
                            in.swiggy.android.moviebeam.context.b.f57476e = false;
                        } else if (in.swiggy.android.moviebeam.context.b.f57473a == MovieBeamLoginContextManager$State.ADDRESS_SAVED) {
                            in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
                        }
                        if (yVar.S5) {
                            yVar.S5 = false;
                            yVar.W6();
                        }
                    }
                }
                yVar.F5(eVar4);
                return Unit.f87273a;
            case 11:
                Function0 function0 = (Function0) obj;
                function0.getClass();
                z.a(yVar, function0);
                return Unit.f87273a;
            case 12:
                yVar.o5().c(((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case 13:
                ((Boolean) obj).getClass();
                in.swiggy.android.discovery.overlay.a aVarX4 = yVar.X4();
                boolean z2 = yVar.V4.b;
                aVarX4.a(false);
                return Unit.f87273a;
            case 14:
                int iIntValue8 = ((Integer) obj).intValue();
                yVar.W4();
                if (iIntValue8 == 1) {
                    in.swiggy.android.overlay.handler.b bVarW4 = yVar.W4();
                    yVar.W4();
                    bVarW4.a(new in.swiggy.android.overlay.data.e(1), true);
                }
                return Unit.f87273a;
            case 15:
                yVar.Z4().f42293g = ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 16:
                yVar.B4().c();
                return Unit.f87273a;
            case 17:
                Boolean bool = (Boolean) obj;
                MediatorLiveData mediatorLiveData = yVar.S;
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.m.f57325a));
                bool.getClass();
                if (!bool.booleanValue()) {
                    yVar.w4().f43204i.b = null;
                    yVar.S4().d(true);
                }
                if (bool.booleanValue()) {
                    if (in.swiggy.android.moviebeam.context.b.f57473a == MovieBeamLoginContextManager$State.LOGIN_PENDING) {
                        String str = in.swiggy.android.moviebeam.context.b.f57474c;
                        in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.ADDRESS_FORM_ACTIVE);
                        if (str != null && str.length() != 0) {
                            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new r0(str, null, null)));
                        }
                    }
                } else if (in.swiggy.android.moviebeam.context.b.f57473a == MovieBeamLoginContextManager$State.LOGIN_PENDING) {
                    in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
                }
                return Unit.f87273a;
            case 18:
                yVar.o5().c(((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                String str2 = (String) obj;
                if (str2 != null) {
                    yVar.S.setValue(new in.swiggy.android.commons.utils.l(new r0(str2, null, null)));
                }
                return Unit.f87273a;
            case 20:
                yVar.o5().c(((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case 21:
                yVar.o5().c(((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case 22:
                Integer num2 = (Integer) obj;
                num2.getClass();
                in.swiggy.android.dls.span.d dVar = yVar.F4;
                return Boolean.valueOf(dVar != null && ((Boolean) dVar.invoke(num2)).booleanValue());
            case 23:
                String str3 = (String) obj;
                ICartServiceProvider iCartServiceProvider = yVar.j2;
                if (iCartServiceProvider == null) {
                    Intrinsics.l("cartServiceProvider");
                    throw null;
                }
                if (str3 == null) {
                    str3 = "";
                }
                return CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str3);
            case 24:
                String str4 = (String) obj;
                str4.getClass();
                yVar.w4().f43199d.clear();
                yVar.w4().f43202g.clear();
                yVar.x0(str4, RequestMode.REQUEST_MODE_VEG_MODE_UPDATE.INSTANCE);
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.n.f57335a));
                return Unit.f87273a;
            case 25:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                dagger.a aVar5 = yVar.G4;
                if (aVar5 != null) {
                    if (aVar5 == null) {
                        Intrinsics.l("smartFilterUseCase");
                        throw null;
                    }
                    ((in.swiggy.android.smart_filters.j) aVar5.get()).k(zBooleanValue);
                }
                return Unit.f87273a;
            case 26:
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new b1((in.swiggy.koordinates.addressDefaulting.models.i) obj)));
                return Unit.f87273a;
            default:
                yVar.S.setValue(new in.swiggy.android.commons.utils.l(new b1((in.swiggy.koordinates.addressDefaulting.models.i) obj)));
                return Unit.f87273a;
        }
    }
}
