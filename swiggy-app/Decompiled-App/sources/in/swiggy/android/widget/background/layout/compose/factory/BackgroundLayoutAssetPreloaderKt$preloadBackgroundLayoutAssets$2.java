package in.swiggy.android.widget.background.layout.compose.factory;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.background.layout.compose.factory.BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2", f = "BackgroundLayoutAssetPreloader.kt", l = {214}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lin/swiggy/android/widget/background/layout/compose/factory/h;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lin/swiggy/android/widget/background/layout/compose/factory/h;"}, k = 3, mv = {2, 2, 0})
final class BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super h>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68965a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f68966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function2 f68967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f68968e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2(a aVar, Function2 function2, Function2 function3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f68966c = aVar;
        this.f68967d = function2;
        this.f68968e = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2 backgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2 = new BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2(this.f68966c, this.f68967d, this.f68968e, dVar);
        backgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2.b = obj;
        return backgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        a aVar = this.f68966c;
        LinkedHashSet linkedHashSet = aVar.b;
        LinkedHashSet linkedHashSet2 = aVar.f68982a;
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f68965a;
        if (i2 == 0) {
            l.b(obj);
            if (linkedHashSet2.isEmpty() && linkedHashSet.isEmpty()) {
                return new h(true, EmptyList.f87280a);
            }
            ListBuilder listBuilderB = z.b();
            Iterator it = linkedHashSet2.iterator();
            while (it.hasNext()) {
                listBuilderB.add(n.e(d0Var, null, null, new BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2$results$1$1$1((String) it.next(), this.f68967d, null), 3));
            }
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                listBuilderB.add(n.e(d0Var, null, null, new BackgroundLayoutAssetPreloaderKt$preloadBackgroundLayoutAssets$2$results$1$2$1((String) it2.next(), this.f68968e, null), 3));
            }
            ListBuilder listBuilderA = z.a(listBuilderB);
            this.b = null;
            this.f68965a = 1;
            obj = kotlinx.coroutines.f.b(listBuilderA, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) obj) {
            if (!((Boolean) ((Pair) obj2).b).booleanValue()) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add((String) ((Pair) it3.next()).f87263a);
        }
        return new h(arrayList2.isEmpty(), arrayList2);
    }
}
