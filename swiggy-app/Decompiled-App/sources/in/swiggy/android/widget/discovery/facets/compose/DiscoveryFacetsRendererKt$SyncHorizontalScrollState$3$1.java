package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.runtime.h1;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.p0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$SyncHorizontalScrollState$3$1", f = "DiscoveryFacetsRenderer.kt", l = {1135, 1143}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFacetsRendererKt$SyncHorizontalScrollState$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70503a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f70504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f70505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f70506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DiscoveryFacetsRowType f70507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f70508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f70509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.facets.compose.kit.i f70510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h1 f70511j;

    /* JADX INFO: renamed from: in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$SyncHorizontalScrollState$3$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$SyncHorizontalScrollState$3$1$2", f = "DiscoveryFacetsRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "isScrollInProgress"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f70512a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
            anonymousClass2.f70512a = ((Boolean) obj).booleanValue();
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
            boolean z = this.f70512a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(!z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryFacetsRendererKt$SyncHorizontalScrollState$3$1(int i2, boolean z, s sVar, p0 p0Var, DiscoveryFacetsRowType discoveryFacetsRowType, androidx.compose.foundation.lazy.d0 d0Var, List list, in.swiggy.android.widget.discovery.facets.compose.kit.i iVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = i2;
        this.f70504c = z;
        this.f70505d = sVar;
        this.f70506e = p0Var;
        this.f70507f = discoveryFacetsRowType;
        this.f70508g = d0Var;
        this.f70509h = list;
        this.f70510i = iVar;
        this.f70511j = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryFacetsRendererKt$SyncHorizontalScrollState$3$1(this.b, this.f70504c, this.f70505d, this.f70506e, this.f70507f, this.f70508g, this.f70509h, this.f70510i, this.f70511j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFacetsRendererKt$SyncHorizontalScrollState$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
    
        if (r10.k(r12, r1, r11) == r2) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.widget.discovery.facets.compose.kit.i iVar = this.f70510i;
        int i2 = iVar.f70680a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f70503a;
        List list = this.f70509h;
        s sVar = this.f70505d;
        androidx.compose.foundation.lazy.d0 d0Var = this.f70508g;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    kotlin.l.b(obj);
                } else {
                    if (i3 != 2) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj);
                }
                sVar.b = false;
                return Unit.f87273a;
            }
            kotlin.l.b(obj);
            if (this.b <= 0 || this.f70504c) {
                return Unit.f87273a;
            }
            p0 p0Var = sVar.f70725c;
            p0 p0Var2 = this.f70506e;
            if (p0Var != p0Var2) {
                sVar.f70725c = p0Var2;
                ((Function2) this.f70511j.getValue()).invoke(this.f70507f, q.k(d0Var, list));
                return Unit.f87273a;
            }
            f0 f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(d0Var, 18));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
            this.f70503a = 1;
            if (kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
            int iS = q.s(iVar, list);
            if (d0Var.f3759e.a() != iS || d0Var.f3759e.b() != i2) {
                sVar.b = true;
                this.f70503a = 2;
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            sVar.b = false;
            throw th;
        }
    }
}
