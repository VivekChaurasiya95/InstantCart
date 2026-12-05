package in.swiggy.android.mvvm.home.viewmodel;

import android.content.SharedPreferences;
import com.google.gson.JsonSyntaxException;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.overlay.data.OverlayType;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1", f = "HomeActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class HomeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57725a;
    public final /* synthetic */ w b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1(w wVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = wVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        HomeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1 homeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1 = new HomeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1(this.b, dVar);
        homeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1.f57725a = obj;
        return homeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0148  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.mvvm.viewmodels.c cVarR4 = this.b.r4();
        in.swiggy.android.notificationkit.models.a aVar = cVarR4.f58083k;
        int i2 = 0;
        if (aVar == null) {
            SharedPreferences sharedPreferences = cVarR4.f58078f;
            if (sharedPreferences == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            Set<String> stringSet = sharedPreferences.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
            if (stringSet != null) {
                in.swiggy.android.notificationkit.models.a aVar2 = null;
                for (String str : CollectionsKt.H0(stringSet)) {
                    try {
                        in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                        SharedPreferences sharedPreferences2 = cVarR4.f58078f;
                        if (sharedPreferences2 == null) {
                            Intrinsics.l("sharedPreferences");
                            throw null;
                        }
                        Object objA = dVarA.a(sharedPreferences2.getString(str, ""), in.swiggy.android.notificationkit.models.a.class);
                        objA.getClass();
                        in.swiggy.android.notificationkit.models.a aVar3 = (in.swiggy.android.notificationkit.models.a) objA;
                        if (aVar2 == null || aVar2.f60375i > aVar3.f60375i) {
                            aVar2 = aVar3;
                        }
                    } catch (JsonSyntaxException e2) {
                        if (in.swiggy.android.mvvm.viewmodels.c.class.isAnonymousClass()) {
                            name = in.swiggy.android.mvvm.viewmodels.c.class.getName();
                            if (name.length() > 23) {
                                name = name.substring(name.length() - 23, name.length());
                            }
                        } else {
                            name = in.swiggy.android.mvvm.viewmodels.c.class.getSimpleName();
                            if (name.length() > 23) {
                                name = name.substring(0, 23);
                            }
                        }
                        in.swiggy.android.commons.utils.w.l(name, e2);
                    }
                }
                aVar = aVar2;
            } else {
                aVar = null;
            }
            cVarR4.f58083k = aVar;
        }
        if (aVar != null) {
            String str2 = aVar.f60374h;
            if (str2 == null) {
                cVarR4.a();
            } else {
                dagger.a aVar4 = cVarR4.f58081i;
                if (aVar4 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                if (!Intrinsics.e(str2, ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar4.get())).t())) {
                    cVarR4.a();
                } else if (((in.swiggy.android.overlay.handler.b) cVarR4.b().get()).e()) {
                    Object obj2 = cVarR4.b().get();
                    obj2.getClass();
                    in.swiggy.android.overlay.handler.b bVar = (in.swiggy.android.overlay.handler.b) obj2;
                    in.swiggy.android.overlay.handler.b bVar2 = (in.swiggy.android.overlay.handler.b) cVarR4.b().get();
                    OverlayType overlayType = OverlayType.BAD_FOOD_OVERLAY;
                    int iC = bVar2.c(overlayType);
                    ((in.swiggy.android.overlay.handler.b) cVarR4.b().get()).getClass();
                    ((in.swiggy.android.overlay.handler.b) cVarR4.b().get()).getClass();
                    List listJ = kotlin.collections.a0.j(0, 1);
                    String str3 = aVar.f60370d;
                    bVar.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, listJ, overlayType, (Function0) new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(3, cVarR4, aVar), (Function0) new in.swiggy.android.mvvm.viewmodels.b(cVarR4, i2), true, str3 == null ? "" : str3, 128)), false);
                } else {
                    cVarR4.d(aVar);
                }
            }
        }
        return Unit.f87273a;
    }
}
