package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart.repository.h;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.data.ShoppingListSearchDataProvider$fetchAutoSuggest$2", f = "ShoppingListSearchDataProvider.kt", l = {118}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class ShoppingListSearchDataProvider$fetchAutoSuggest$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53199a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f53200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f53201d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchDataProvider$fetchAutoSuggest$2(String str, d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f53200c = str;
        this.f53201d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListSearchDataProvider$fetchAutoSuggest$2 shoppingListSearchDataProvider$fetchAutoSuggest$2 = new ShoppingListSearchDataProvider$fetchAutoSuggest$2(this.f53200c, this.f53201d, dVar);
        shoppingListSearchDataProvider$fetchAutoSuggest$2.b = obj;
        return shoppingListSearchDataProvider$fetchAutoSuggest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListSearchDataProvider$fetchAutoSuggest$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        Object objK;
        d dVar = this.f53201d;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53199a;
        try {
            if (i2 == 0) {
                l.b(obj);
                if (StringsKt.T(this.f53200c)) {
                    return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new q("", null, null, null, null, 30), null, null, 30);
                }
                in.swiggy.koordinates.compass.core.b bVar = dVar.f53233a;
                if (bVar == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
                String strF = dVar.a().f(StoreType.PRIMARY);
                String strF2 = dVar.a().f(StoreType.SECONDARY);
                String strC = dVar.a().c();
                String str = strC == null ? "" : strC;
                String string = UUID.randomUUID().toString();
                string.getClass();
                if (strF != null && !StringsKt.T(strF)) {
                    dagger.a aVar = dVar.f53236e;
                    if (aVar == null) {
                        Intrinsics.l("instamartSearchRepository");
                        throw null;
                    }
                    h hVar = (h) aVar.get();
                    double d2 = eVar.f85061a;
                    double d3 = eVar.b;
                    String str2 = strF2 == null ? "" : strF2;
                    dagger.a aVar2 = dVar.f53234c;
                    if (aVar2 == null) {
                        Intrinsics.l("searchParameterProvider");
                        throw null;
                    }
                    n nVarA = hVar.a(d2, d3, strF, str2, str, ((in.swiggy.android.tejas.feature.search.d) aVar2.get()).a().a(), this.f53200c, string, "store-menu-search-suggestion-list-instamart", "AUTO_SUGGEST_PAGE_CONTEXT_SHOPPING_LIST");
                    this.b = d0Var;
                    this.f53199a = 1;
                    objK = i.k(nVarA, this);
                    if (objK == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new q("Empty Store ID", null, null, null, null, 30), null, null, 30);
            }
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            objK = obj;
            return (in.swiggy.android.tejas.f) objK;
        } catch (Exception e2) {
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
            w.l(name, e2);
            return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new q(String.valueOf(e2.getMessage()), null, null, null, null, 30), null, null, 30);
        }
    }
}
