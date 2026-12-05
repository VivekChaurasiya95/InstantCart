package in.swiggy.android.compose.screen.host;

import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1", f = "MenuComposeScreen.kt", l = {1060}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Lkotlinx/collections/immutable/b;", "Lin/swiggy/android/widget/compose/kit/h0;", "<anonymous>", "(Lkotlinx/coroutines/d0;)Lkotlinx/collections/immutable/b;"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super kotlinx.collections.immutable.b>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34312a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.p0 f34313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f34314d;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1$2", f = "MenuComposeScreen.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/collections/immutable/b;", "Lin/swiggy/android/widget/compose/kit/h0;", "slots", "", "<anonymous>", "(Lkotlinx/collections/immutable/b;)Z"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.collections.immutable.b, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f34315a;
        public final /* synthetic */ kotlinx.coroutines.flow.p0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f34316c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(kotlinx.coroutines.flow.p0 p0Var, String str, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = p0Var;
            this.f34316c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.b, this.f34316c, dVar);
            anonymousClass2.f34315a = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.collections.immutable.b) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0048  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int iNextIndex;
            boolean z;
            kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) this.f34315a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            ListIterator listIterator = bVar.listIterator(bVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (kc.p((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) listIterator.previous()).f69889a.getValue(), this.f34316c)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            if (iNextIndex >= 0) {
                in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) CollectionsKt.W(iNextIndex + 1, bVar);
                z = (h0Var != null ? h0Var.f69889a : null) == this.b;
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1(androidx.compose.runtime.h1 h1Var, kotlinx.coroutines.flow.p0 p0Var, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h1Var;
        this.f34313c = p0Var;
        this.f34314d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1(this.b, this.f34313c, this.f34314d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34312a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new j2(2, this.b));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.f34313c, this.f34314d, null);
        this.f34312a = 1;
        Object objL = kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this);
        return objL == coroutineSingletons ? coroutineSingletons : objL;
    }
}
