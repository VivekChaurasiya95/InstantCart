package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.UpdateShoppingListModel;
import in.swiggy.android.tejas.im.userPrefrence.Action;
import in.swiggy.android.tejas.im.userPrefrence.ListType;
import in.swiggy.android.tejas.im.userPrefrence.UpdateShoppingListItem;
import in.swiggy.android.tejas.im.userPrefrence.UserListEntity;
import in.swiggy.android.tejas.im.userPrefrence.UserWishlistEntity;
import in.swiggy.android.tejas.im.userPrefrence.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.popup.SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1", f = "SaveShoppingListViewModel.kt", l = {171, 174}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53153a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f53154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53155d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1(kotlin.coroutines.d dVar, j jVar) {
        super(2, dVar);
        this.f53154c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1 saveShoppingListViewModel$onSubmit$$inlined$ioScope$1 = new SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1(dVar, this.f53154c);
        saveShoppingListViewModel$onSubmit$$inlined$ioScope$1.b = obj;
        return saveShoppingListViewModel$onSubmit$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SaveShoppingListViewModel$onSubmit$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x010b, code lost:
    
        if (kotlinx.coroutines.n.D(r4, r8, r21) == r1) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List list;
        int i2;
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f53153a;
        j jVar = this.f53154c;
        if (i3 != 0) {
            if (i3 == 1) {
                int i4 = this.f53155d;
                kotlin.l.b(obj);
                i2 = i4;
                objA = obj;
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.android.d dVar = m.f88127a;
                SaveShoppingListViewModel$onSubmit$2$1 saveShoppingListViewModel$onSubmit$2$1 = new SaveShoppingListViewModel$onSubmit$2$1(jVar, (in.swiggy.android.tejas.im.userPrefrence.h) objA, null);
                this.b = null;
                this.f53155d = i2;
                this.f53153a = 2;
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        UpdateShoppingListModel updateShoppingListModel = (UpdateShoppingListModel) jVar.f53175l.getF87262a();
        if (updateShoppingListModel != null && (list = updateShoppingListModel.b) != null) {
            dagger.a aVar = jVar.f53172i;
            if (aVar == null) {
                Intrinsics.l("locationContext");
                throw null;
            }
            in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
            in.swiggy.android.tejas.im.userPrefrence.c cVar = new in.swiggy.android.tejas.im.userPrefrence.c(eVar2.f85061a, eVar2.b);
            in.swiggy.android.tejas.im.userPrefrence.j jVar2 = in.swiggy.android.tejas.im.userPrefrence.j.INSTANCE;
            String strValueOf = String.valueOf(jVar.s.b);
            double latitude = cVar.getLatitude();
            double longitude = cVar.getLongitude();
            jVar2.getClass();
            List<UpdateShoppingListItem> list2 = list;
            ArrayList arrayList = new ArrayList(b0.q(list2, 10));
            for (UpdateShoppingListItem updateShoppingListItem : list2) {
                arrayList.add(new n(updateShoppingListItem.getProductId(), updateShoppingListItem.getSpinId(), updateShoppingListItem.getImageId(), String.valueOf(updateShoppingListItem.getCartQuantity()), updateShoppingListItem.getQuantityDescription(), updateShoppingListItem.getDisplayName()));
            }
            in.swiggy.android.tejas.im.userPrefrence.l lVar = new in.swiggy.android.tejas.im.userPrefrence.l(z.c(new UserWishlistEntity("ENTITY_TYPE_USER_LIST", new UserListEntity(StringsKt.u0(strValueOf).toString(), arrayList, Action.ACTION_CREATE, ListType.USER_LIST_TYPE_SHOPPING_LIST))), new in.swiggy.android.tejas.im.userPrefrence.d(new in.swiggy.android.tejas.im.userPrefrence.c(latitude, longitude)));
            dagger.a aVar2 = jVar.f53171h;
            if (aVar2 == null) {
                Intrinsics.l("useCase");
                throw null;
            }
            in.swiggy.android.instamart.usecase.d dVar2 = (in.swiggy.android.instamart.usecase.d) aVar2.get();
            this.b = null;
            i2 = 0;
            this.f53155d = 0;
            this.f53153a = 1;
            objA = dVar2.a(lVar, this);
            if (objA != coroutineSingletons) {
                kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
                kotlinx.coroutines.android.d dVar3 = m.f88127a;
                SaveShoppingListViewModel$onSubmit$2$1 saveShoppingListViewModel$onSubmit$2$2 = new SaveShoppingListViewModel$onSubmit$2$1(jVar, (in.swiggy.android.tejas.im.userPrefrence.h) objA, null);
                this.b = null;
                this.f53155d = i2;
                this.f53153a = 2;
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }
}
