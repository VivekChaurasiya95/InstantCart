package in.swiggy.android.searchresults;

import in.swiggy.android.instamart_base.store.StoreType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.searchresults.SearchResultVMProvider$makeIMAnimationsTextAPICall$1", f = "SearchResultVMProvider.kt", l = {3806}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchResultVMProvider$makeIMAnimationsTextAPICall$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63912a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63913c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultVMProvider$makeIMAnimationsTextAPICall$1(o0 o0Var, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = o0Var;
        this.f63913c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchResultVMProvider$makeIMAnimationsTextAPICall$1(this.b, this.f63913c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchResultVMProvider$makeIMAnimationsTextAPICall$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List animationTexts;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63912a;
        o0 o0Var = this.b;
        Object obj2 = null;
        if (i2 == 0) {
            kotlin.l.b(obj);
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) o0Var.L4()).f85010f.getValue()).f84864a;
            Object obj3 = o0Var.K4().get();
            obj3.getClass();
            in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) obj3;
            dagger.a aVar = o0Var.e2;
            if (aVar == null) {
                Intrinsics.l("instamartSearchRepository");
                throw null;
            }
            kotlinx.coroutines.flow.n nVarB = ((in.swiggy.android.instamart.repository.h) aVar.get()).b(this.f63913c, kVar.f(StoreType.PRIMARY), eVar.f85061a, eVar.b, kVar.c());
            this.f63912a = 1;
            obj = kotlinx.coroutines.flow.i.k(nVarB, this);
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
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        if ((fVar instanceof in.swiggy.android.tejas.h) && (animationTexts = ((in.swiggy.android.tejas.im.aisearch.b) ((in.swiggy.android.tejas.h) fVar).c()).getAnimationTexts()) != null && !animationTexts.isEmpty()) {
            List list = animationTexts;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String text = ((in.swiggy.android.tejas.im.aisearch.a) it.next()).getText();
                if (text == null) {
                    text = "";
                }
                arrayList.add(text);
            }
            o0Var.a4.put(this.f63913c, arrayList);
            for (Object obj4 : o0Var.f63529j) {
                if (((in.swiggy.android.mvvm.base.a) obj4) instanceof in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.a) {
                    obj2 = obj4;
                    break;
                }
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj2;
            if (aVar2 != null) {
                ((in.swiggy.android.instamart_widgets.searchresults.shimmer.a) ((in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.a) aVar2)).a(arrayList);
            }
        }
        return Unit.f87273a;
    }
}
