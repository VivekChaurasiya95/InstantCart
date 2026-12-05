package in.swiggy.android.widget.primary.filters.compose;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1", f = "PrimaryFiltersRenderer.kt", l = {383, 385, 395}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76268a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.primary.filters.compose.kit.j f76269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ListBuilder f76270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f76271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f76272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f76273g;

    /* JADX INFO: renamed from: in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1$2", f = "PrimaryFiltersRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "isScrollInProgress"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f76274a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
            anonymousClass2.f76274a = ((Boolean) obj).booleanValue();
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
            boolean z = this.f76274a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(!z);
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1$4", f = "PrimaryFiltersRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "totalItemsCount", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass4 extends SuspendLambda implements Function2<Integer, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f76275a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(2, dVar);
            anonymousClass4.f76275a = ((Number) obj).intValue();
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create(Integer.valueOf(((Number) obj).intValue()), (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i2 = this.f76275a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(i2 > 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1(int i2, in.swiggy.android.widget.primary.filters.compose.kit.j jVar, ListBuilder listBuilder, androidx.compose.foundation.lazy.d0 d0Var, b bVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f76269c = jVar;
        this.f76270d = listBuilder;
        this.f76271e = d0Var;
        this.f76272f = bVar;
        this.f76273g = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1(this.b, this.f76269c, this.f76270d, this.f76271e, this.f76272f, this.f76273g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrimaryFiltersRendererKt$SyncHorizontalScrollState$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a3, code lost:
    
        if (r11.k(r13, r0, r12) == r2) goto L43;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int iQ;
        int i2;
        in.swiggy.android.widget.primary.filters.compose.kit.j jVar = this.f76269c;
        boolean z = jVar.f76385d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f76268a;
        ListBuilder listBuilder = this.f76270d;
        b bVar = this.f76272f;
        androidx.compose.foundation.lazy.d0 d0Var = this.f76271e;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                if (this.b <= 0) {
                    return Unit.f87273a;
                }
                f0 f0VarY = t.y(new androidx.compose.foundation.lazy.e(d0Var, 24));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
                this.f76268a = 1;
                if (kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i3 == 2) {
                    kotlin.l.b(obj);
                    if (z) {
                        List list = l.f76400a;
                        if (listBuilder.isEmpty()) {
                            iQ = l.q(jVar, listBuilder);
                        } else {
                            iQ = listBuilder.size() - 1;
                        }
                    } else {
                        iQ = l.q(jVar, listBuilder);
                    }
                    if (z || (i2 = jVar.f76383a) < 0) {
                        i2 = 0;
                    }
                    if (!z || d0Var.f3759e.a() != iQ || d0Var.f3759e.b() != i2) {
                        bVar.b = true;
                        this.f76268a = 3;
                    }
                    if (bVar.f76283a) {
                        boolean zD = d0Var.d();
                        List list2 = l.f76400a;
                        if (!z && !zD) {
                            ((Function1) this.f76273g.getValue()).invoke(l.o(d0Var, listBuilder));
                        }
                    }
                    return Unit.f87273a;
                }
                if (i3 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            bVar.b = false;
            if (bVar.f76283a) {
                boolean zD2 = d0Var.d();
                List list3 = l.f76400a;
                if (!z) {
                    ((Function1) this.f76273g.getValue()).invoke(l.o(d0Var, listBuilder));
                }
            }
            return Unit.f87273a;
            f0 f0VarY2 = t.y(new androidx.compose.foundation.lazy.e(d0Var, 25));
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(2, null);
            this.f76268a = 2;
            if (kotlinx.coroutines.flow.i.l(f0VarY2, anonymousClass4, this) != coroutineSingletons) {
                if (z) {
                    List list4 = l.f76400a;
                    if (listBuilder.isEmpty()) {
                        iQ = listBuilder.size() - 1;
                    } else {
                        iQ = l.q(jVar, listBuilder);
                    }
                } else {
                    iQ = l.q(jVar, listBuilder);
                }
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
                if (!z) {
                }
                bVar.b = true;
                this.f76268a = 3;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            bVar.b = false;
            throw th;
        }
    }
}
