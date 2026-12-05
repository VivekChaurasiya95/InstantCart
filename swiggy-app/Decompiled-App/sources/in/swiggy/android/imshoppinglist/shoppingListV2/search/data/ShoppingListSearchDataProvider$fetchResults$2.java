package in.swiggy.android.imshoppinglist.shoppingListV2.search.data;

import android.net.Uri;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart.repository.h;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.koordinates.compass.core.dataModels.j;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.data.ShoppingListSearchDataProvider$fetchResults$2", f = "ShoppingListSearchDataProvider.kt", l = {168}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/tejas/f;", "Lin/swiggy/android/tejas/feature/listing/l;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/tejas/f;"}, k = 3, mv = {2, 2, 0})
final class ShoppingListSearchDataProvider$fetchResults$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super in.swiggy.android.tejas.f>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53204a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f53205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f53206d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f53207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f53208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f53209g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchDataProvider$fetchResults$2(String str, d dVar, String str2, Integer num, String str3, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f53205c = str;
        this.f53206d = dVar;
        this.f53207e = str2;
        this.f53208f = num;
        this.f53209g = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListSearchDataProvider$fetchResults$2 shoppingListSearchDataProvider$fetchResults$2 = new ShoppingListSearchDataProvider$fetchResults$2(this.f53205c, this.f53206d, this.f53207e, this.f53208f, this.f53209g, dVar);
        shoppingListSearchDataProvider$fetchResults$2.b = obj;
        return shoppingListSearchDataProvider$fetchResults$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListSearchDataProvider$fetchResults$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String name;
        Object objK;
        d dVar = this.f53206d;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53204a;
        try {
            if (i2 == 0) {
                l.b(obj);
                String str = this.f53205c;
                if (str != null && !StringsKt.T(str)) {
                    in.swiggy.koordinates.compass.core.b bVar = dVar.f53233a;
                    if (bVar == null) {
                        Intrinsics.l("locationContext");
                        throw null;
                    }
                    in.swiggy.koordinates.core.e eVar = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
                    String strF = dVar.a().f(StoreType.PRIMARY);
                    String strF2 = dVar.a().f(StoreType.SECONDARY);
                    String strC = dVar.a().c();
                    if (strF != null && !StringsKt.T(strF)) {
                        dagger.a aVar = dVar.f53236e;
                        if (aVar == null) {
                            Intrinsics.l("instamartSearchRepository");
                            throw null;
                        }
                        Object obj2 = aVar.get();
                        obj2.getClass();
                        h hVar = (h) obj2;
                        double d2 = eVar.f85061a;
                        double d3 = eVar.b;
                        String str2 = this.f53207e;
                        String strEncode = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        try {
                            strEncode = Uri.encode(str2);
                        } catch (Exception unused) {
                        }
                        n nVarC = hVar.c(d2, d3, this.f53209g, strF, strF2, strC, "store-menu-search-list-instamart", new in.swiggy.android.tejas.feature.search.request.srp.e(str, "PAGE_TYPE_INSTAMART_SHOPPING_LIST_SEARCH_PAGE", strEncode, this.f53208f));
                        this.b = d0Var;
                        this.f53204a = 1;
                        objK = i.k(nVarC, this);
                        if (objK == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new q("Empty Store ID", null, null, null, null, 30), null, null, 30);
                }
                return in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new q("", null, null, null, null, 30), null, null, 30);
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
