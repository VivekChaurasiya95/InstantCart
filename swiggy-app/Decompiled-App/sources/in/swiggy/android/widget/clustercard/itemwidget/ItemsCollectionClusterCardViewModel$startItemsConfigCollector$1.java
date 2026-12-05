package in.swiggy.android.widget.clustercard.itemwidget;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1", f = "ItemsCollectionClusterCardViewModel.kt", l = {386}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f69344a;
    public final /* synthetic */ z b;

    /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.itemwidget.ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$1", f = "ItemsCollectionClusterCardViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f69345a;
        public /* synthetic */ int b;

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (kotlin.coroutines.d) obj3);
            anonymousClass1.f69345a = iIntValue;
            anonymousClass1.b = iIntValue2;
            return anonymousClass1.invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i2 = this.f69345a;
            int i3 = this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return new Pair(new Integer(i2), new Integer(i3));
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.widget.clustercard.itemwidget.ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$3, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.clustercard.itemwidget.ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1$3", f = "ItemsCollectionClusterCardViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "<destruct>", "Lkotlin/Pair;", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass3 extends SuspendLambda implements Function2<Pair<? extends Integer, ? extends Integer>, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f69346a;
        public final /* synthetic */ z b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(z zVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.b, dVar);
            anonymousClass3.f69346a = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((Pair) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.f69346a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            int iIntValue = ((Number) pair.f87263a).intValue();
            int iIntValue2 = ((Number) pair.b).intValue();
            z zVar = this.b;
            ItemsCollectionCardEntity itemsCollectionCardEntity = zVar.f69442c;
            zVar.A0 = iIntValue;
            zVar.C0 = iIntValue2;
            int i2 = y.f69439a[zVar.o.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (zVar.V.b) {
                    zVar.q1();
                } else {
                    in.swiggy.android.tejas.im.itemscard.data.b bVar = (in.swiggy.android.tejas.im.itemscard.data.b) CollectionsKt.p0(itemsCollectionCardEntity.getData().i());
                    List listD = bVar != null ? bVar.d() : null;
                    if (listD == null) {
                        listD = EmptyList.f87280a;
                    }
                    zVar.m1(iIntValue, iIntValue2, listD);
                }
            } else {
                zVar.m1(iIntValue, iIntValue2, itemsCollectionCardEntity.getData().g());
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1(z zVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = zVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ItemsCollectionClusterCardViewModel$startItemsConfigCollector$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f69344a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            z zVar = this.b;
            kotlinx.coroutines.flow.g gVarI = kotlinx.coroutines.flow.i.i(new androidx.work.impl.model.t(new kotlinx.coroutines.flow.z((kotlinx.coroutines.flow.g) zVar.Z, (kotlinx.coroutines.flow.g) zVar.Y, (kotlin.jvm.functions.c) new AnonymousClass1(3, null)), 9));
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(zVar, null);
            this.f69344a = 1;
            if (kotlinx.coroutines.flow.i.h(gVarI, anonymousClass3, this) == coroutineSingletons) {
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
