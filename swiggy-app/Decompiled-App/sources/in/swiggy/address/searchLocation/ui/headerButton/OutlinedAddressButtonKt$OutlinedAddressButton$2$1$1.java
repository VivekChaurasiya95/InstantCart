package in.swiggy.address.searchLocation.ui.headerButton;

import android.view.View;
import androidx.compose.animation.core.x0;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.searchLocation.ui.headerButton.OutlinedAddressButtonKt$OutlinedAddressButton$2$1$1", f = "OutlinedAddressButton.kt", l = {92, 94, 95}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OutlinedAddressButtonKt$OutlinedAddressButton$2$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28782a;
    public final /* synthetic */ androidx.compose.animation.core.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f28783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f28784d;

    /* JADX INFO: renamed from: in.swiggy.address.searchLocation.ui.headerButton.OutlinedAddressButtonKt$OutlinedAddressButton$2$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.searchLocation.ui.headerButton.OutlinedAddressButtonKt$OutlinedAddressButton$2$1$1$1", f = "OutlinedAddressButton.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f28785a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0 function0, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f28785a = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f28785a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            this.f28785a.invoke();
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutlinedAddressButtonKt$OutlinedAddressButton$2$1$1(androidx.compose.animation.core.b bVar, View view, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f28783c = view;
        this.f28784d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OutlinedAddressButtonKt$OutlinedAddressButton$2$1$1(this.b, this.f28783c, this.f28784d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OutlinedAddressButtonKt$OutlinedAddressButton$2$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0077, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r1, r13) == r7) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f28782a;
        if (i2 == 0) {
            l.b(obj);
            Float f2 = new Float(0.95f);
            x0 x0VarH = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
            this.f28782a = 1;
            if (androidx.compose.animation.core.b.c(this.b, f2, x0VarH, null, null, this, 12) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            l.b(obj);
        } else if (i2 == 2) {
            l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f28784d, null);
            this.f28782a = 3;
        } else {
            if (i2 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
        in.swiggy.android.widget.grid.meals.view.di.a.C(this.f28783c, Haptic.Weak);
        Float f3 = new Float(1.0f);
        x0 x0VarH2 = androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7);
        this.f28782a = 2;
        if (androidx.compose.animation.core.b.c(this.b, f3, x0VarH2, null, null, this, 12) != coroutineSingletons) {
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar2 = m.f88127a;
            AnonymousClass1 anonymousClass2 = new AnonymousClass1(this.f28784d, null);
            this.f28782a = 3;
        }
        return coroutineSingletons;
    }
}
