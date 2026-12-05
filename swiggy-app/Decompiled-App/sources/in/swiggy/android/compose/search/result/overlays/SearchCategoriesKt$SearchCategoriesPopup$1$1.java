package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.animation.core.w1;
import androidx.compose.runtime.h1;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g1;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchCategoriesKt$SearchCategoriesPopup$1$1", f = "SearchCategories.kt", l = {194}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchCategoriesKt$SearchCategoriesPopup$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f36945a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f36946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f36947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f36948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f36949f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f36950g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f36951h;

    /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.overlays.SearchCategoriesKt$SearchCategoriesPopup$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchCategoriesKt$SearchCategoriesPopup$1$1$1", f = "SearchCategories.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/coroutines/g1;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/coroutines/g1;"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super g1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f36952a;
        public final /* synthetic */ androidx.compose.animation.core.b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f36953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.animation.core.b f36954d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f36955e;

        /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.overlays.SearchCategoriesKt$SearchCategoriesPopup$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchCategoriesKt$SearchCategoriesPopup$1$1$1$1", f = "SearchCategories.kt", l = {196}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class C00661 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f36956a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f36957c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00661(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar, boolean z) {
                super(2, dVar);
                this.b = bVar;
                this.f36957c = z;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new C00661(this.b, dVar, this.f36957c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00661) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f36956a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    boolean z = this.f36957c;
                    Float f2 = new Float(z ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1 w1VarI = androidx.compose.animation.core.c.i(z ? MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE : 100, 0, l.f37072a, 2);
                    this.f36956a = 1;
                    if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: in.swiggy.android.compose.search.result.overlays.SearchCategoriesKt$SearchCategoriesPopup$1$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.result.overlays.SearchCategoriesKt$SearchCategoriesPopup$1$1$1$2", f = "SearchCategories.kt", l = {MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f36958a;
            public final /* synthetic */ androidx.compose.animation.core.b b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f36959c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ int f36960d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(androidx.compose.animation.core.b bVar, boolean z, int i2, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = bVar;
                this.f36959c = z;
                this.f36960d = i2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                return new AnonymousClass2(this.b, this.f36959c, this.f36960d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f36958a;
                if (i2 == 0) {
                    kotlin.l.b(obj);
                    boolean z = this.f36959c;
                    Float f2 = new Float(z ? 1.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1 w1VarI = androidx.compose.animation.core.c.i(this.f36960d, 0, z ? l.b : l.f37073c, 2);
                    this.f36958a = 1;
                    if (androidx.compose.animation.core.b.c(this.b, f2, w1VarI, null, null, this, 12) == coroutineSingletons) {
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
        public AnonymousClass1(androidx.compose.animation.core.b bVar, boolean z, androidx.compose.animation.core.b bVar2, int i2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = bVar;
            this.f36953c = z;
            this.f36954d = bVar2;
            this.f36955e = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, this.f36953c, this.f36954d, this.f36955e, dVar);
            anonymousClass1.f36952a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f36952a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            androidx.compose.animation.core.b bVar = this.b;
            boolean z = this.f36953c;
            kotlinx.coroutines.n.w(d0Var, null, null, new C00661(bVar, null, z), 3);
            return kotlinx.coroutines.n.w(d0Var, null, null, new AnonymousClass2(this.f36954d, z, this.f36955e, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCategoriesKt$SearchCategoriesPopup$1$1(m mVar, boolean z, androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, int i2, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36946c = mVar;
        this.f36947d = z;
        this.f36948e = bVar;
        this.f36949f = bVar2;
        this.f36950g = i2;
        this.f36951h = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchCategoriesKt$SearchCategoriesPopup$1$1(this.f36946c, this.f36947d, this.f36948e, this.f36949f, this.f36950g, this.f36951h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchCategoriesKt$SearchCategoriesPopup$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m mVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            m mVar2 = this.f36946c;
            if (mVar2 == null) {
                return Unit.f87273a;
            }
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f36948e, this.f36947d, this.f36949f, this.f36950g, null);
            this.f36945a = mVar2;
            this.b = 1;
            if (kotlinx.coroutines.n.k(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            mVar = mVar2;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mVar = this.f36945a;
            kotlin.l.b(obj);
        }
        if (!this.f36947d) {
            i iVar = l.f37072a;
            ((Function1) this.f36951h.getValue()).invoke(mVar);
        }
        return Unit.f87273a;
    }
}
