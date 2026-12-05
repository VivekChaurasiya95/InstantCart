package in.swiggy.android.widget.list.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.list.paging.WidgetLazyItemsKt$awaitLaidOutAnchor$2", f = "WidgetLazyItems.kt", l = {175}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class WidgetLazyItemsKt$awaitLaidOutAnchor$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74609a;
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f74610c;

    /* JADX INFO: renamed from: in.swiggy.android.widget.list.paging.WidgetLazyItemsKt$awaitLaidOutAnchor$2$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.list.paging.WidgetLazyItemsKt$awaitLaidOutAnchor$2$2", f = "WidgetLazyItems.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f74611a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
            anonymousClass2.f74611a = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f74611a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetLazyItemsKt$awaitLaidOutAnchor$2(androidx.compose.foundation.lazy.grid.y yVar, int i2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f74610c = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WidgetLazyItemsKt$awaitLaidOutAnchor$2(this.b, this.f74610c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WidgetLazyItemsKt$awaitLaidOutAnchor$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f74609a;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.pager.h0(this.b, this.f74610c, 20));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
        this.f74609a = 1;
        Object objL = kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this);
        return objL == coroutineSingletons ? coroutineSingletons : objL;
    }
}
