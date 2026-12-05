package in.swiggy.android.imCart.customisation.viewModel;

import androidx.databinding.ObservableArrayList;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.z;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.customisation.viewModel.BaseIMVariantSelectionVM$listenForCartChanges$1", f = "BaseIMVariantSelectionVM.kt", l = {AnalyticsEvent.EVENT_TYPE_LIMIT}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BaseIMVariantSelectionVM$listenForCartChanges$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52172a;
    public final /* synthetic */ z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f52173c;

    /* JADX INFO: renamed from: in.swiggy.android.imCart.customisation.viewModel.BaseIMVariantSelectionVM$listenForCartChanges$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.customisation.viewModel.BaseIMVariantSelectionVM$listenForCartChanges$1$1", f = "BaseIMVariantSelectionVM.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Pair;", "Lin/swiggy/android/imCart/operations/i;", "", "<destruct>", "", "<anonymous>", "(Lkotlin/Pair;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<Pair<? extends in.swiggy.android.imCart.operations.i, ? extends Boolean>, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f52174a;
        public final /* synthetic */ b b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(b bVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f52174a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((Pair) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            b bVar = this.b;
            ObservableArrayList observableArrayList = bVar.f52187l;
            Pair pair = (Pair) this.f52174a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            in.swiggy.android.imCart.operations.i iVar = (in.swiggy.android.imCart.operations.i) pair.f87263a;
            boolean zBooleanValue = ((Boolean) pair.b).booleanValue();
            if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                bVar.W3(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                Iterator<T> it = observableArrayList.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).n1(iVar);
                }
            } else {
                Object obj2 = null;
                if (iVar instanceof in.swiggy.android.imCart.operations.e) {
                    in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
                    String str = eVar.f52417a;
                    InstamartProduct instamartProduct = bVar.E;
                    if (Intrinsics.e(str, instamartProduct != null ? instamartProduct.getProductId() : null)) {
                        for (Object obj3 : observableArrayList) {
                            if (Intrinsics.e(((e) obj3).b.getItemId(), eVar.b)) {
                                obj2 = obj3;
                                break;
                            }
                        }
                        e eVar2 = (e) obj2;
                        if (eVar2 != null) {
                            eVar2.n1(iVar);
                        }
                        bVar.W3(bVar.U3(zBooleanValue));
                    }
                } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                    in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
                    in.swiggy.android.imCart.data.l lVar = fVar.b;
                    String str2 = fVar.f52421a;
                    InstamartProduct instamartProduct2 = bVar.E;
                    if (Intrinsics.e(str2, instamartProduct2 != null ? instamartProduct2.getProductId() : null)) {
                        for (Object obj4 : observableArrayList) {
                            e eVar3 = (e) obj4;
                            if (Intrinsics.e(eVar3.b.getItemId(), lVar.f52274c.getItemId()) || Intrinsics.e(eVar3.b.getSpinId(), lVar.f52274c.getSpinId())) {
                                obj2 = obj4;
                                break;
                            }
                        }
                        e eVar4 = (e) obj2;
                        if (eVar4 != null) {
                            eVar4.n1(iVar);
                        }
                        bVar.W3(bVar.U3(zBooleanValue));
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseIMVariantSelectionVM$listenForCartChanges$1(z zVar, b bVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = zVar;
        this.f52173c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BaseIMVariantSelectionVM$listenForCartChanges$1(this.b, this.f52173c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BaseIMVariantSelectionVM$listenForCartChanges$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f52172a;
        if (i2 == 0) {
            l.b(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f52173c, null);
            this.f52172a = 1;
            if (kotlinx.coroutines.flow.i.h(this.b, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
