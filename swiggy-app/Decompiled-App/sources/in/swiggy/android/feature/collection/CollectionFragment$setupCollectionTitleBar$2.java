package in.swiggy.android.feature.collection;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import in.swiggy.android.dls.titleBar.DlsTitleBar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionFragment$setupCollectionTitleBar$2", f = "CollectionFragment.kt", l = {456}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CollectionFragment$setupCollectionTitleBar$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f47978a;
    public final /* synthetic */ CollectionFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DlsTitleBar f47979c;

    /* JADX INFO: renamed from: in.swiggy.android.feature.collection.CollectionFragment$setupCollectionTitleBar$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionFragment$setupCollectionTitleBar$2$1", f = "CollectionFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f47980a;
        public final /* synthetic */ CollectionFragment b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ DlsTitleBar f47981c;

        /* JADX INFO: renamed from: in.swiggy.android.feature.collection.CollectionFragment$setupCollectionTitleBar$2$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.collection.CollectionFragment$setupCollectionTitleBar$2$1$1", f = "CollectionFragment.kt", l = {459}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00711 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f47982a;
            public final /* synthetic */ CollectionFragment b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ DlsTitleBar f47983c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ float f47984d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00711(CollectionFragment collectionFragment, DlsTitleBar dlsTitleBar, float f2, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = collectionFragment;
                this.f47983c = dlsTitleBar;
                this.f47984d = f2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00711(this.b, this.f47983c, this.f47984d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00711) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f47982a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    CollectionFragment collectionFragment = this.b;
                    kotlinx.coroutines.flow.g gVarH = ((k0) collectionFragment.u1()).x6().h();
                    in.swiggy.address.formV2.f fVar = new in.swiggy.address.formV2.f(this.f47983c, this.f47984d, collectionFragment);
                    this.f47982a = 1;
                    if (gVarH.collect(fVar, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CollectionFragment collectionFragment, DlsTitleBar dlsTitleBar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = collectionFragment;
            this.f47981c = dlsTitleBar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f47981c, dVar);
            anonymousClass1.f47980a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f47980a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            CollectionFragment collectionFragment = this.b;
            kotlinx.coroutines.n.w(d0Var, null, null, new C00711(collectionFragment, this.f47981c, collectionFragment.getResources().getDisplayMetrics().density, null), 3);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionFragment$setupCollectionTitleBar$2(CollectionFragment collectionFragment, DlsTitleBar dlsTitleBar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = collectionFragment;
        this.f47979c = dlsTitleBar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CollectionFragment$setupCollectionTitleBar$2(this.b, this.f47979c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CollectionFragment$setupCollectionTitleBar$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f47978a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            CollectionFragment collectionFragment = this.b;
            Lifecycle lifecycle = collectionFragment.getViewLifecycleOwner().getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(collectionFragment, this.f47979c, null);
            this.f47978a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == coroutineSingletons) {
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
