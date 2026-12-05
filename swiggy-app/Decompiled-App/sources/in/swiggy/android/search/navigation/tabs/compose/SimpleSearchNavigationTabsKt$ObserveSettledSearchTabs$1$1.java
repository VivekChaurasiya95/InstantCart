package in.swiggy.android.search.navigation.tabs.compose;

import androidx.compose.foundation.l2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y2;
import defpackage.w;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.search.navigation.tabs.compose.SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1", f = "SimpleSearchNavigationTabs.kt", l = {289}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63385a;
    public final /* synthetic */ l2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f63386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f63387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f63388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f63389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f63390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f63391h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1(l2 l2Var, p pVar, Map map, y2 y2Var, int i2, int i3, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = l2Var;
        this.f63386c = pVar;
        this.f63387d = map;
        this.f63388e = y2Var;
        this.f63389f = i2;
        this.f63390g = i3;
        this.f63391h = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1(this.b, this.f63386c, this.f63387d, this.f63388e, this.f63389f, this.f63390g, this.f63391h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63385a;
        if (i2 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = w.z(obj);
            ref$ObjectRefZ.f87429a = EmptySet.f87282a;
            final l2 l2Var = this.b;
            final p pVar = this.f63386c;
            final Map map = this.f63387d;
            final y2 y2Var = this.f63388e;
            final int i3 = this.f63389f;
            final int i4 = this.f63390g;
            f0 f0VarY = t.y(new Function0() { // from class: in.swiggy.android.search.navigation.tabs.compose.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    kotlinx.collections.immutable.b bVarJ0;
                    l2 l2Var2 = l2Var;
                    boolean zA = l2Var2.f3534g.a();
                    kotlinx.collections.immutable.b bVar = pVar.f63432a;
                    int iG = l2Var2.g();
                    int iIntValue = ((Number) y2Var.getValue()).intValue();
                    bVar.getClass();
                    Map map2 = map;
                    map2.getClass();
                    if (iIntValue <= 0 || map2.size() != bVar.size()) {
                        bVarJ0 = kotlinx.collections.immutable.implementations.immutableList.g.b;
                    } else {
                        int i5 = iIntValue + iG;
                        ArrayList arrayList = new ArrayList();
                        int i6 = i3;
                        int i7 = 0;
                        for (Object obj2 : bVar) {
                            int i8 = i7 + 1;
                            String str = null;
                            if (i7 < 0) {
                                a0.p();
                                throw null;
                            }
                            c cVar = (c) obj2;
                            Integer num = (Integer) map2.get(Integer.valueOf(i7));
                            if (num != null) {
                                int iIntValue2 = num.intValue() + i6;
                                str = iIntValue2 - i4 > iG && i6 < i5 ? cVar.f63397a : null;
                                i6 = iIntValue2;
                            }
                            if (str != null) {
                                arrayList.add(str);
                            }
                            i7 = i8;
                        }
                        bVarJ0 = org.slf4j.helpers.g.j0(arrayList);
                    }
                    return new b(bVarJ0, zA);
                }
            });
            com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(22, ref$ObjectRefZ, this.f63391h);
            this.f63385a = 1;
            Object objCollect = f0VarY.collect(new m(aVar), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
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
