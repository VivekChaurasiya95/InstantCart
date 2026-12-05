package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.menucommons.datamodel.c1;
import in.swiggy.android.menucommons.datamodel.d1;
import in.swiggy.android.menucommons.datamodel.f0;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56917a;
    public final /* synthetic */ s b;

    public /* synthetic */ f(s sVar, int i2) {
        this.f56917a = i2;
        this.b = sVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        Integer num;
        in.swiggy.android.dish.crosssell.d dVar;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        String str2;
        int i2 = this.f56917a;
        String str3 = "";
        in.swiggy.android.dish.crosssell.d dVar2 = null;
        s sVar = this.b;
        switch (i2) {
            case 0:
                String str4 = (String) obj;
                str4.getClass();
                s sVar2 = this.b;
                sVar2.b4().d(sVar2.b4().f(9999, "menu", "click-menu-search", sVar2.l4, str4));
                sVar2.b4().d(sVar2.b4().q("menu", "click-voice-search-mic", "menu_toolbar", "", ""));
                in.swiggy.android.menu.impl.a aVarY4 = sVar2.Y4();
                String str5 = sVar2.x2;
                in.swiggy.android.mvvm.services.k kVarF4 = sVar2.f4();
                in.swiggy.android.analytics.interfaces.a aVarB4 = sVar2.b4();
                MenuFragmentViewModel$openVoiceSearchHalfCard$1 menuFragmentViewModel$openVoiceSearchHalfCard$1 = new MenuFragmentViewModel$openVoiceSearchHalfCard$1(2, sVar2, s.class, "handleVoiceSearchQuery", "handleVoiceSearchQuery(Ljava/lang/String;Ljava/lang/String;)V", 0);
                str5.getClass();
                aVarY4.f56022a.setValue(new in.swiggy.android.commons.utils.l(new f0(str5, kVarF4, aVarB4, menuFragmentViewModel$openVoiceSearchHalfCard$1)));
                return Unit.f87273a;
            case 1:
                String str6 = (String) obj;
                str6.getClass();
                boolean zBooleanValue = ((Boolean) sVar.t2.getF87262a()).booleanValue();
                v vVar = sVar.H4;
                if (zBooleanValue) {
                    sVar.Q.y(sVar, vVar);
                }
                sVar.A3 = (Integer) sVar.F.q.getValue();
                sVar.Y4().i();
                sVar.i4.f(false);
                if (sVar.V2) {
                    sVar.T2.f(false);
                    sVar.U2.f("");
                }
                vVar.I.f(false);
                sVar.h4.f(true);
                List<in.swiggy.android.mvvm.base.a> listE0 = CollectionsKt.E0(sVar.k4);
                ObservableInt observableInt4 = vVar.L;
                listE0.getClass();
                if (((Boolean) vVar.N.getF87262a()).booleanValue() && vVar.s == null) {
                    in.swiggy.android.menupage.provider.e eVarV3 = vVar.V3();
                    in.swiggy.android.dish.crosssell.d dVar3 = eVarV3.A0;
                    if (dVar3 != null) {
                        in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = dVar3.f43356d;
                        io.reactivex.internal.disposables.a aVar2 = dVar3.f43359g;
                        AnalyticsData analyticsData = dVar3.f43357e;
                        in.swiggy.android.dish.crosssell.d dVar4 = new in.swiggy.android.dish.crosssell.d(aVar, analyticsData != null ? AnalyticsData.copy$default(analyticsData, "menu-search", null, null, null, null, null, null, null, 254, null) : null, null, aVar2, null, 0, false, 0, null, null, null, false, false, null, 32756);
                        dagger.b bVar = eVarV3.M;
                        if (bVar == null) {
                            Intrinsics.l("menuCrossSellViewModelInjector");
                            throw null;
                        }
                        bVar.injectMembers(dVar4);
                        ICartService iCartService = eVarV3.G;
                        if (iCartService == null) {
                            Intrinsics.l("cartService");
                            throw null;
                        }
                        dVar4.D = iCartService;
                        dVar2 = dVar4;
                    }
                    vVar.s = dVar2;
                }
                observableInt4.f(0);
                observableInt4.b();
                if (((Boolean) vVar.M.getF87262a()).booleanValue()) {
                    vVar.K.clear();
                    ArrayList arrayList3 = new ArrayList();
                    for (in.swiggy.android.mvvm.base.a aVar3 : listE0) {
                        aVar3.getClass();
                        if (aVar3 instanceof in.swiggy.android.menu.category.h) {
                            in.swiggy.android.menu.category.h hVar = (in.swiggy.android.menu.category.h) aVar3;
                            if (!hVar.H.b && (arrayList2 = hVar.f55691f) != null) {
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    vVar.S3((in.swiggy.android.mvvm.base.a) it.next(), arrayList3);
                                }
                            }
                        } else if (aVar3 instanceof in.swiggy.android.menu.category.m) {
                            in.swiggy.android.menu.category.m mVar = (in.swiggy.android.menu.category.m) aVar3;
                            if (!mVar.r.b && (arrayList = mVar.f55714f) != null) {
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    vVar.S3((in.swiggy.android.mvvm.base.a) it2.next(), arrayList3);
                                }
                            }
                        }
                        vVar.S3(aVar3, arrayList3);
                    }
                    vVar.d4();
                    try {
                        String strC = kotlin.jvm.internal.m.t().c(arrayList3);
                        strC.getClass();
                        str = strC;
                    } catch (Exception unused) {
                        str = "";
                    }
                    vVar.X3().a(vVar.X3().q("menu-pre-search", "impression-pre-search-widget", str, "", ""));
                }
                sVar.b4().d(sVar.b4().f(9999, "menu", "click-menu-search", sVar.l4, str6));
                return Unit.f87273a;
            case 2:
                in.swiggy.android.tejas.oldapi.network.requests.o oVar = (in.swiggy.android.tejas.oldapi.network.requests.o) obj;
                oVar.getClass();
                in.swiggy.android.widget.restaurant.commons.services.i iVar = sVar.W1;
                if (iVar == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                iVar.f77248h.invoke(oVar);
                in.swiggy.android.widget.restaurant.commons.services.i iVar2 = sVar.W1;
                if (iVar2 == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                io.reactivex.subjects.c cVar = iVar2.f77246f;
                in.swiggy.android.tejas.f.a aVar4 = in.swiggy.android.tejas.f.Companion;
                String str7 = oVar.entityId;
                str7.getClass();
                cVar.onNext(in.swiggy.android.tejas.f.a.b(aVar4, new in.swiggy.android.apputils.models.d(str7, 4, oVar.markFavourite, false), null, 6));
                return Unit.f87273a;
            case 3:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                sVar.c5().d2.invoke(listingCardEntity);
                return Unit.f87273a;
            case 4:
                ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj;
                listingCardEntity2.getClass();
                if (sVar.h4.b) {
                    v vVar2 = sVar.H4;
                    ObservableArrayList observableArrayList = vVar2.z;
                    if (((Boolean) vVar2.N.getF87262a()).booleanValue() && (num = (Integer) vVar2.W.get(Integer.valueOf(listingCardEntity2.hashCode()))) != null && num.intValue() >= 0 && num.intValue() < observableArrayList.size() && (listingCardEntity2 instanceof MenuItemV2Entity) && (dVar = vVar2.s) != null) {
                        String str8 = ((MenuItemV2Entity) listingCardEntity2).getData().getMenuItem().mId;
                        str8.getClass();
                        in.swiggy.android.menupage.widgetviewmodel.k kVar = vVar2.V3().C0;
                        if (dVar.T3(str8, 7, kVar != null ? kVar.d4() : null)) {
                            int iIntValue = num.intValue();
                            in.swiggy.android.dish.crosssell.d dVar5 = vVar2.s;
                            if (dVar5 != null) {
                                int iIndexOf = observableArrayList.indexOf(dVar5);
                                T t = observableArrayList.get(iIntValue);
                                c0 c0Var = t instanceof c0 ? (c0) t : null;
                                if (iIndexOf == iIntValue + 1) {
                                    if (((c0Var == null || (observableInt3 = c0Var.x) == null) ? 0 : observableInt3.b) <= 0) {
                                        observableArrayList.remove(dVar5);
                                        if (c0Var != null) {
                                            c0Var.z4();
                                        }
                                        if (c0Var != null) {
                                            c0Var.l2 = false;
                                        }
                                    }
                                } else if (iIndexOf == -1) {
                                    if (((c0Var == null || (observableInt2 = c0Var.x) == null) ? 0 : observableInt2.b) > 0) {
                                        vVar2.R3(iIntValue, c0Var);
                                    } else if (c0Var != null) {
                                        c0Var.l2 = false;
                                    }
                                } else if (((c0Var == null || (observableInt = c0Var.x) == null) ? 0 : observableInt.b) > 0) {
                                    observableArrayList.remove(vVar2.s);
                                    c0 c0Var2 = vVar2.t;
                                    if (c0Var2 != null) {
                                        c0Var2.z4();
                                    }
                                    vVar2.e4(CollectionsKt.E0(observableArrayList));
                                    vVar2.R3(observableArrayList.indexOf(c0Var), c0Var);
                                } else {
                                    if (c0Var != null) {
                                        c0Var.z4();
                                    }
                                    if (c0Var != null) {
                                        c0Var.l2 = false;
                                    }
                                }
                                vVar2.e4(CollectionsKt.E0(observableArrayList));
                            }
                        }
                    }
                } else {
                    sVar.c5().Q0(listingCardEntity2);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.matchhours_kit.state.f fVar = (in.swiggy.matchhours_kit.state.f) obj;
                fVar.getClass();
                Restaurant restaurantA = sVar.Z4().a();
                if (restaurantA == null) {
                    restaurantA = new Restaurant();
                }
                sVar.A5(restaurantA, fVar);
                return Unit.f87273a;
            case 6:
                String str9 = (String) obj;
                str9.getClass();
                sVar.Y4().c(str9);
                return Unit.f87273a;
            case 7:
                ((in.swiggy.matchhours.utils.g) obj).getClass();
                IFeatureFlags iFeatureFlagsJ4 = sVar.J4();
                if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                    String value = iFeatureFlagsJ4.getValue("android_ipl_2025_config");
                    try {
                        kotlinx.serialization.json.a aVar5 = kotlinx.serialization.json.b.f88604d;
                        if (value != null) {
                            str3 = value;
                        }
                        aVar5.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar5.b(str3, in.swiggy.matchhours.utils.f.Companion.serializer());
                    } catch (Exception unused2) {
                        in.swiggy.android.discovery.viewmodels.l.b = null;
                    }
                    break;
                }
                in.swiggy.matchhours.utils.f fVar2 = in.swiggy.android.discovery.viewmodels.l.b;
                return Boolean.valueOf(fVar2 != null ? fVar2.b : false);
            case 8:
                sVar.w4(sVar.l4, sVar.f5().getSubSource(), true, true);
                return Unit.f87273a;
            case 9:
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar6 = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar6.getClass();
                aVar6.n0(sVar.O);
                return Unit.f87273a;
            default:
                String source = sVar.f5().getSource();
                if (source != null) {
                    sVar.Y4().f56022a.setValue(new in.swiggy.android.commons.utils.l(new d1(source)));
                }
                RestaurantEntity restaurantEntity = sVar.Z4().f56064a;
                if (restaurantEntity != null && (str2 = restaurantEntity.getData().pocketHeroCartType) != null) {
                    sVar.Y4().f56022a.setValue(new in.swiggy.android.commons.utils.l(new c1(str2)));
                }
                sVar.r4();
                return Unit.f87273a;
        }
    }
}
