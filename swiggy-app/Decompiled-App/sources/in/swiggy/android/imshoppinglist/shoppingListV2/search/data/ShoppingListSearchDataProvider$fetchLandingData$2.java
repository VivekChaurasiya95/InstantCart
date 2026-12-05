package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.data.ShoppingListSearchDataProvider$fetchLandingData$2", f = "ShoppingListSearchDataProvider.kt", l = {76}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class ShoppingListSearchDataProvider$fetchLandingData$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53202a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f53203c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchDataProvider$fetchLandingData$2(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f53203c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListSearchDataProvider$fetchLandingData$2 shoppingListSearchDataProvider$fetchLandingData$2 = new ShoppingListSearchDataProvider$fetchLandingData$2(this.f53203c, dVar);
        shoppingListSearchDataProvider$fetchLandingData$2.b = obj;
        return shoppingListSearchDataProvider$fetchLandingData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListSearchDataProvider$fetchLandingData$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0123  */
    /* JADX WARN: Code duplicated, block: B:41:0x0132  */
    /* JADX WARN: Code duplicated, block: B:42:0x0138  */
    /* JADX WARN: Code duplicated, block: B:45:0x0147  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        Object objK;
        d dVar = this.f53203c;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53202a;
        Pair pair = null;
        try {
            try {
                if (i2 == 0) {
                    l.b(obj);
                    String strF = dVar.a().f(StoreType.PRIMARY);
                    in.swiggy.koordinates.compass.core.b bVar = dVar.f53233a;
                    if (bVar == null) {
                        Intrinsics.l("locationContext");
                        throw null;
                    }
                    in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
                    String strF2 = dVar.a().f(StoreType.SECONDARY);
                    String strC = dVar.a().c();
                    if (strC == null) {
                        strC = "";
                    }
                    dagger.a aVar = dVar.f53235d;
                    if (aVar == null) {
                        Intrinsics.l("instamartRepository");
                        throw null;
                    }
                    Object obj2 = aVar.get();
                    obj2.getClass();
                    in.swiggy.android.instamart.repository.e eVar2 = (in.swiggy.android.instamart.repository.e) obj2;
                    double d2 = eVar.f85061a;
                    double d3 = eVar.b;
                    String str = dVar.f53237f;
                    if (str == null) {
                        Intrinsics.l("screenName");
                        throw null;
                    }
                    Map mapC = p0.c();
                    pair = new Pair("sec_pod_id", String.valueOf(strF2));
                    n nVarD = in.swiggy.android.instamart.repository.e.d(eVar2, "shopping_list_presearch", d2, d3, new in.swiggy.android.tejas.feature.restaurant.model.d(null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, p0.g(pair, new Pair("metainfo", strC)), null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -262145, 15), strF, null, str, null, mapC, 544);
                    this.b = d0Var;
                    this.f53202a = 1;
                    objK = i.k(nVarD, this);
                    if (objK == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                    objK = obj;
                }
                return (in.swiggy.android.tejas.f) objK;
            } catch (Exception e2) {
                e = e2;
                if (d0Var.getClass().isAnonymousClass()) {
                    name = d0Var.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = d0Var.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, e);
                return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new q(String.valueOf(e.getMessage()), null, null, null, null, 30), num, num, 30);
            }
        } catch (Exception e3) {
            e = e3;
            Integer num = pair;
            if (d0Var.getClass().isAnonymousClass()) {
                name = d0Var.getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            } else {
                name = d0Var.getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            }
            w.l(name, e);
            return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new q(String.valueOf(e.getMessage()), null, null, null, null, 30), num, num, 30);
        }
    }
}
