package in.swiggy.android.search.navigation.tabs.compose;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h f63430a;

    public m(kotlinx.coroutines.flow.h hVar) {
        this.f63430a = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1 simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1;
        if (dVar instanceof SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1) {
            simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1 = (SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
            int i2 = simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1.b = i2 - Integer.MIN_VALUE;
            } else {
                simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1 = new SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
            }
        } else {
            simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1 = new SimpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
        }
        Object obj2 = simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1.f63392a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1.b;
        if (i3 == 0) {
            kotlin.l.b(obj2);
            b bVar = (b) obj;
            if (!bVar.f63396a && !bVar.b.isEmpty()) {
                simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                if (this.f63430a.emit(obj, simpleSearchNavigationTabsKt$ObserveSettledSearchTabs$1$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj2);
        }
        return Unit.f87273a;
    }
}
