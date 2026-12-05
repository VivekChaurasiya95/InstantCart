package in.swiggy.android.mvvm.viewmodels;

import android.content.SharedPreferences;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.DeepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1", f = "DeepLinkActivityViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DeepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f57983a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f57984c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1(kotlin.coroutines.d dVar, o oVar, String str) {
        super(2, dVar);
        this.b = oVar;
        this.f57984c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DeepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1 deepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1 = new DeepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1(dVar, this.b, this.f57984c);
        deepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1.f57983a = obj;
        return deepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeepLinkActivityViewModel$removeBadFoodOrderDataFromLocal$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        o oVar = this.b;
        Set<String> stringSet = oVar.V3().getStringSet("bad_food_order_data_list", EmptySet.f87282a);
        if (stringSet != null) {
            LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(stringSet);
            String str = this.f57984c;
            linkedHashSetH0.remove(str);
            SharedPreferences.Editor editorEdit = oVar.V3().edit();
            editorEdit.getClass();
            editorEdit.putStringSet("bad_food_order_data_list", linkedHashSetH0);
            editorEdit.remove(str);
            editorEdit.apply();
        }
        return Unit.f87273a;
    }
}
