package in.swiggy.android.foodcart;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.gson.TypeAdapter;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationCollectionPayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationDishItem;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationRestaurantItem;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.menulet.CurationRestaurantPayload;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcart.ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$2", f = "ViewCartLynxActivity.kt", l = {235}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51119a;
    public final /* synthetic */ ViewCartLynxActivity b;

    /* JADX INFO: renamed from: in.swiggy.android.foodcart.ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$2$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcart.ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$2$2", f = "ViewCartLynxActivity.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewCartLynxActivity f51120a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ViewCartLynxActivity viewCartLynxActivity, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f51120a = viewCartLynxActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f51120a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:151:0x035e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
            HashMap map;
            ObservableBoolean observableBoolean;
            ObservableBoolean observableBoolean2;
            ObservableField observableField;
            ObservableField observableField2;
            ObservableField observableField3;
            ObservableField observableField4;
            String lowerCase;
            String strO;
            String str;
            HashMap map2;
            List dishes;
            CurationDishItem curationDishItem;
            CurationDishItem curationDishItem2;
            String str2;
            List dishes2;
            CurationRestaurantItem restaurant;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.foodcart.viewmodels.b bVar = this.f51120a.g1;
            if (bVar != null) {
                Lazy lazy = bVar.V;
                Lazy lazy2 = bVar.W;
                String strValueOf = String.valueOf(ViewCartLynxActivity.x1.b);
                String strValueOf2 = String.valueOf(ViewCartLynxActivity.y1.b);
                String strValueOf3 = String.valueOf(ViewCartLynxActivity.A1.b);
                ObservableBoolean observableBoolean3 = bVar.H;
                ObservableField observableField5 = bVar.L;
                ObservableField observableField6 = bVar.M;
                ObservableField observableField7 = bVar.K;
                ObservableField observableField8 = bVar.N;
                ObservableBoolean observableBoolean4 = bVar.T;
                ObservableBoolean observableBoolean5 = bVar.S;
                ObservableArrayList observableArrayList = bVar.J;
                HashMap map3 = bVar.U1;
                HashMap map4 = bVar.T1;
                HashMap map5 = bVar.X1;
                if (map5.containsKey(strValueOf)) {
                    boolean z = true;
                    if (strValueOf.equals(bVar.W1)) {
                        map = map3;
                        observableBoolean = observableBoolean3;
                    } else {
                        in.swiggy.android.tejas.im.utils.a aVar = bVar.p0;
                        if (aVar == null) {
                            Intrinsics.l("wireGsonProvider");
                            throw null;
                        }
                        TypeAdapter adapter = ((in.swiggy.android.tejas.utils.k) aVar).a().getAdapter(RestaurantInfo.class);
                        adapter.getClass();
                        in.swiggy.android.tejas.commons.transformers.c cVar = bVar.C0;
                        if (cVar == null) {
                            Intrinsics.l("restaurantTransformer");
                            throw null;
                        }
                        CurationRestaurantPayload curationRestaurantPayload = (CurationRestaurantPayload) map5.get(strValueOf);
                        Object objFromJson = adapter.fromJson(String.valueOf((curationRestaurantPayload == null || (restaurant = curationRestaurantPayload.getRestaurant()) == null) ? null : restaurant.getInfo()));
                        objFromJson.getClass();
                        Object objTransform = cVar.transform(objFromJson);
                        objTransform.getClass();
                        Restaurant restaurant2 = (Restaurant) objTransform;
                        observableArrayList.clear();
                        observableBoolean5.f(false);
                        observableBoolean4.f(false);
                        observableField8.f("");
                        observableField7.f("");
                        observableField6.f("");
                        observableField5.f("");
                        map4.clear();
                        CurationRestaurantPayload curationRestaurantPayload2 = (CurationRestaurantPayload) map5.get(strValueOf);
                        int size = ((curationRestaurantPayload2 == null || (dishes2 = curationRestaurantPayload2.getDishes()) == null) ? 0 : dishes2.size()) - 1;
                        observableField8.f(restaurant2.mId);
                        observableField7.f(restaurant2.mName);
                        RestaurantSla restaurantSla = restaurant2.sla;
                        if (restaurantSla == null || (str2 = restaurantSla.slaString) == null) {
                            lowerCase = null;
                        } else {
                            lowerCase = str2.toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        }
                        observableField6.f(lowerCase);
                        String str3 = restaurant2.averageRating;
                        if (str3 == null || str3.length() == 0 || Intrinsics.e(restaurant2.averageRating, "--")) {
                            strO = restaurant2.mTotalRatingsString;
                        } else {
                            String str4 = restaurant2.averageRating;
                            String str5 = restaurant2.mTotalRatingsString;
                            strO = androidx.camera.camera2.internal.l.o(str4, (str5 == null || StringsKt.T(str5)) ? "" : w.k(" ", bVar.f4().d(in.swiggy.android.menu.h.enclosing_brackets, restaurant2.mTotalRatingsString)));
                        }
                        observableField5.f(strO);
                        CurationRestaurantPayload curationRestaurantPayload3 = (CurationRestaurantPayload) map5.get(strValueOf);
                        List dishes3 = curationRestaurantPayload3 != null ? curationRestaurantPayload3.getDishes() : null;
                        in.swiggy.android.tejas.im.utils.a aVar2 = bVar.p0;
                        if (aVar2 == null) {
                            Intrinsics.l("wireGsonProvider");
                            throw null;
                        }
                        TypeAdapter adapter2 = ((in.swiggy.android.tejas.utils.k) aVar2).a().getAdapter(DishInfo.class);
                        adapter2.getClass();
                        String str6 = "menuItemTransformer";
                        if (size >= 0) {
                            int i2 = 0;
                            while (true) {
                                in.swiggy.android.tejas.commons.transformers.c cVar2 = bVar.A0;
                                if (cVar2 == null) {
                                    Intrinsics.l(str6);
                                    throw null;
                                }
                                List list = dishes3;
                                Object objFromJson2 = adapter2.fromJson(String.valueOf((dishes3 == null || (curationDishItem2 = (CurationDishItem) dishes3.get(i2)) == null) ? null : curationDishItem2.getInfo()));
                                objFromJson2.getClass();
                                MenuItem menuItem = (MenuItem) cVar2.transform(objFromJson2);
                                TypeAdapter typeAdapter = adapter2;
                                str = str6;
                                map2 = map3;
                                HashMap mapE = p0.e(new Pair("id", menuItem != null ? menuItem.mId : null), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuItem != null ? menuItem.mRestaurantId : null));
                                String str7 = menuItem != null ? menuItem.mImagePath : null;
                                if (str7 == null || StringsKt.T(str7) || observableBoolean5.b) {
                                    String str8 = menuItem != null ? menuItem.mImagePath : null;
                                    if (str8 != null && !StringsKt.T(str8) && !observableBoolean4.b) {
                                        ObservableField observableField9 = bVar.R;
                                        in.swiggy.android.commons.utils.contextservice.c cVarV3 = bVar.V3();
                                        observableField9.f(((in.swiggy.android.commons.utils.contextservice.b) cVarV3).y(((Number) lazy2.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), menuItem != null ? menuItem.mImagePath : null, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarV3).r(), mapE));
                                        observableBoolean4.f(true);
                                        break;
                                    }
                                } else {
                                    ObservableField observableField10 = bVar.Q;
                                    in.swiggy.android.commons.utils.contextservice.c cVarV4 = bVar.V3();
                                    observableField10.f(((in.swiggy.android.commons.utils.contextservice.b) cVarV4).y(((Number) lazy2.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), menuItem != null ? menuItem.mImagePath : null, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarV4).r(), mapE));
                                    observableBoolean5.f(z);
                                }
                                if (i2 == size) {
                                    break;
                                }
                                i2++;
                                adapter2 = typeAdapter;
                                dishes3 = list;
                                str6 = str;
                                map3 = map2;
                                z = true;
                            }
                        } else {
                            str = "menuItemTransformer";
                            map2 = map3;
                        }
                        in.swiggy.android.tejas.im.utils.a aVar3 = bVar.p0;
                        if (aVar3 == null) {
                            Intrinsics.l("wireGsonProvider");
                            throw null;
                        }
                        TypeAdapter adapter3 = ((in.swiggy.android.tejas.utils.k) aVar3).a().getAdapter(DishInfo.class);
                        adapter3.getClass();
                        if (size >= 0) {
                            int i3 = 0;
                            while (true) {
                                in.swiggy.android.tejas.commons.transformers.c cVar3 = bVar.A0;
                                if (cVar3 == null) {
                                    Intrinsics.l(str);
                                    throw null;
                                }
                                CurationRestaurantPayload curationRestaurantPayload4 = (CurationRestaurantPayload) map5.get(strValueOf);
                                Object objFromJson3 = adapter3.fromJson(String.valueOf((curationRestaurantPayload4 == null || (dishes = curationRestaurantPayload4.getDishes()) == null || (curationDishItem = (CurationDishItem) dishes.get(i3)) == null) ? null : curationDishItem.getInfo()));
                                objFromJson3.getClass();
                                MenuItem menuItem2 = (MenuItem) cVar3.transform(objFromJson3);
                                if (menuItem2 != null) {
                                    MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(new ListingMenuItem(menuItem2, restaurant2, null, null, null, 28, null), null, false, null, null, null, null, 98, null);
                                    menuItemV2Entity.setLastItem(i3 == size);
                                    in.swiggy.android.dish.dishviewmodels.d0 d0Var = (in.swiggy.android.dish.dishviewmodels.d0) bVar.g1.getF87262a();
                                    io.reactivex.disposables.a aVar4 = bVar.v;
                                    aVar4.getClass();
                                    c0 c0Var = new c0(menuItemV2Entity, d0Var, null, null, aVar4, false, null, 192);
                                    dagger.b bVar2 = bVar.y1;
                                    if (bVar2 == null) {
                                        Intrinsics.l("dishViewModelV4MembersInjector");
                                        throw null;
                                    }
                                    bVar2.injectMembers(c0Var);
                                    c0Var.t4();
                                    observableArrayList.add(c0Var);
                                    map4.put(menuItem2.mId, Integer.valueOf(i3 + 1));
                                    c0Var.p2.f(true);
                                    c0Var.q2.f(map4);
                                    c0Var.c2 = strValueOf3;
                                }
                                if (i3 == size) {
                                    break;
                                }
                                i3++;
                            }
                        }
                        map = map2;
                        if (!map.containsKey(strValueOf)) {
                            int i4 = bVar.V1 + 1;
                            bVar.V1 = i4;
                            map.put(strValueOf, Integer.valueOf(i4));
                        }
                        bVar.W1 = strValueOf;
                        observableBoolean = observableBoolean3;
                    }
                } else {
                    map = map3;
                    observableBoolean = observableBoolean3;
                }
                observableBoolean.f(true);
                boolean z2 = observableBoolean.b;
                map.getClass();
                k0 k0Var = bVar.P;
                if (k0Var != null && (observableField4 = k0Var.p2) != null) {
                    observableField4.f(strValueOf2);
                }
                k0 k0Var2 = bVar.P;
                if (k0Var2 != null && (observableField3 = k0Var2.q2) != null) {
                    observableField3.f(map);
                }
                k0 k0Var3 = bVar.P;
                if (k0Var3 != null && (observableField2 = k0Var3.r2) != null) {
                    observableField2.f(strValueOf);
                }
                k0 k0Var4 = bVar.P;
                if (k0Var4 != null && (observableField = k0Var4.s2) != null) {
                    observableField.f(strValueOf3);
                }
                k0 k0Var5 = bVar.P;
                if (k0Var5 != null && (observableBoolean2 = k0Var5.t2) != null) {
                    observableBoolean2.f(z2);
                }
                k0 k0Var6 = bVar.P;
                if (k0Var6 != null) {
                    k0Var6.W();
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$2(ViewCartLynxActivity viewCartLynxActivity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = viewCartLynxActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$2(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ViewCartLynxActivity$restaurantIdChangedCallback$1$onPropertyChanged$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CurationCollectionPayload curationCollectionPayload;
        CurationRestaurantPayload curationRestaurantPayload;
        CurationRestaurantItem restaurant;
        CurationRestaurantPayload curationRestaurantPayload2;
        CurationRestaurantItem restaurant2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51119a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            ViewCartLynxActivity viewCartLynxActivity = this.b;
            if (!viewCartLynxActivity.A0 && (curationCollectionPayload = (CurationCollectionPayload) ViewCartLynxActivity.C1.b) != null) {
                in.swiggy.android.foodcart.viewmodels.b bVar = viewCartLynxActivity.g1;
                if (bVar != null) {
                    List data = curationCollectionPayload.getData();
                    int i3 = 0;
                    int size = (data != null ? data.size() : 0) - 1;
                    in.swiggy.android.tejas.im.utils.a aVar = bVar.p0;
                    if (aVar == null) {
                        Intrinsics.l("wireGsonProvider");
                        throw null;
                    }
                    TypeAdapter adapter = ((in.swiggy.android.tejas.utils.k) aVar).a().getAdapter(RestaurantInfo.class);
                    adapter.getClass();
                    if (size >= 0) {
                        while (true) {
                            List data2 = curationCollectionPayload.getData();
                            String.valueOf((data2 == null || (curationRestaurantPayload2 = (CurationRestaurantPayload) data2.get(i3)) == null || (restaurant2 = curationRestaurantPayload2.getRestaurant()) == null) ? null : restaurant2.getInfo());
                            in.swiggy.android.tejas.commons.transformers.c cVar = bVar.C0;
                            if (cVar == null) {
                                Intrinsics.l("restaurantTransformer");
                                throw null;
                            }
                            List data3 = curationCollectionPayload.getData();
                            Object objFromJson = adapter.fromJson(String.valueOf((data3 == null || (curationRestaurantPayload = (CurationRestaurantPayload) data3.get(i3)) == null || (restaurant = curationRestaurantPayload.getRestaurant()) == null) ? null : restaurant.getInfo()));
                            objFromJson.getClass();
                            Restaurant restaurant3 = (Restaurant) cVar.transform(objFromJson);
                            HashMap map = bVar.X1;
                            String strValueOf = String.valueOf(restaurant3 != null ? restaurant3.mId : null);
                            List data4 = curationCollectionPayload.getData();
                            CurationRestaurantPayload curationRestaurantPayload3 = data4 != null ? (CurationRestaurantPayload) data4.get(i3) : null;
                            curationRestaurantPayload3.getClass();
                            map.put(strValueOf, curationRestaurantPayload3);
                            if (i3 == size) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
                viewCartLynxActivity.A0 = true;
            }
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(viewCartLynxActivity, null);
            this.f51119a = 1;
            if (n.D(dVar, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
