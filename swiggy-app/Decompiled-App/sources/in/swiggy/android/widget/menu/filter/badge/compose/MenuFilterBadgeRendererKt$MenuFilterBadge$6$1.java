package in.swiggy.android.widget.menu.filter.badge.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.filter.badge.compose.MenuFilterBadgeRendererKt$MenuFilterBadge$6$1", f = "MenuFilterBadgeRenderer.kt", l = {192, 195, 200, 208}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFilterBadgeRendererKt$MenuFilterBadge$6$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.menu.filter.badge.compose.kit.t f75172a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.menu.filter.badge.compose.kit.j f75173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f75174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.snapshots.s f75175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f75176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f75177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f75178h;

    /* JADX INFO: renamed from: in.swiggy.android.widget.menu.filter.badge.compose.MenuFilterBadgeRendererKt$MenuFilterBadge$6$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.filter.badge.compose.MenuFilterBadgeRendererKt$MenuFilterBadge$6$1$2", f = "MenuFilterBadgeRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "isScrolling"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f75179a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
            anonymousClass2.f75179a = ((Boolean) obj).booleanValue();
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
            boolean z = this.f75179a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Boolean.valueOf(!z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFilterBadgeRendererKt$MenuFilterBadge$6$1(in.swiggy.android.widget.menu.filter.badge.compose.kit.j jVar, androidx.compose.foundation.lazy.d0 d0Var, androidx.compose.runtime.snapshots.s sVar, h1 h1Var, h1 h1Var2, h1 h1Var3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f75173c = jVar;
        this.f75174d = d0Var;
        this.f75175e = sVar;
        this.f75176f = h1Var;
        this.f75177g = h1Var2;
        this.f75178h = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFilterBadgeRendererKt$MenuFilterBadge$6$1(this.f75173c, this.f75174d, this.f75175e, this.f75176f, this.f75177g, this.f75178h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFilterBadgeRendererKt$MenuFilterBadge$6$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d A[PHI: r1
  0x006d: PHI (r1v11 in.swiggy.android.widget.menu.filter.badge.compose.kit.t) = 
  (r1v10 in.swiggy.android.widget.menu.filter.badge.compose.kit.t)
  (r1v13 in.swiggy.android.widget.menu.filter.badge.compose.kit.t)
 binds: [B:26:0x006a, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.widget.menu.filter.badge.compose.kit.t tVar;
        in.swiggy.android.widget.menu.filter.badge.compose.kit.t tVar2;
        int i2;
        f0 f0VarY;
        AnonymousClass2 anonymousClass2;
        in.swiggy.android.widget.menu.filter.badge.compose.kit.t tVar3;
        in.swiggy.android.widget.menu.filter.badge.compose.kit.r rVar;
        in.swiggy.android.widget.menu.filter.badge.compose.kit.s sVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.b;
        androidx.compose.foundation.lazy.d0 d0Var = this.f75174d;
        androidx.compose.runtime.snapshots.s sVar2 = this.f75175e;
        h1 h1Var = this.f75176f;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                in.swiggy.android.widget.menu.filter.badge.compose.kit.t tVar4 = this.f75173c.f75263g;
                if (tVar4 instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.r) {
                    this.f75172a = tVar4;
                    this.b = 1;
                    if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                        tVar2 = tVar4;
                        h1Var.setValue(Boolean.TRUE);
                        i2 = ((in.swiggy.android.widget.menu.filter.badge.compose.kit.r) tVar2).b;
                        this.f75172a = tVar2;
                        this.b = 2;
                        androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.d0.y;
                        if (d0Var.f(i2, 0, this) != coroutineSingletons) {
                            h1Var.setValue(Boolean.FALSE);
                            f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(d0Var, 20));
                            anonymousClass2 = new AnonymousClass2(2, null);
                            this.f75172a = tVar2;
                            this.b = 3;
                            if (kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this) != coroutineSingletons) {
                                tVar3 = tVar2;
                                rVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.r) tVar3;
                                if (sVar2.get(rVar.f75280a) != null) {
                                    ((Function2) this.f75177g.getValue()).invoke(rVar.f75280a, rVar.f75281c);
                                }
                            }
                        }
                    }
                } else if (tVar4 instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.s) {
                    if (!((in.swiggy.android.widget.menu.filter.badge.compose.kit.s) tVar4).f75284d) {
                        this.f75172a = tVar4;
                        this.b = 4;
                        if (kotlinx.coroutines.n.l(250L, this) != coroutineSingletons) {
                            tVar = tVar4;
                            sVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.s) tVar;
                            if (sVar2.get(sVar.f75282a) != null) {
                                ((Function1) this.f75178h.getValue()).invoke(sVar.f75282a);
                            }
                        }
                    }
                } else if (tVar4 != null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                tVar2 = this.f75172a;
                kotlin.l.b(obj);
                h1Var.setValue(Boolean.TRUE);
                i2 = ((in.swiggy.android.widget.menu.filter.badge.compose.kit.r) tVar2).b;
                this.f75172a = tVar2;
                this.b = 2;
                androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.d0.y;
                if (d0Var.f(i2, 0, this) != coroutineSingletons) {
                    h1Var.setValue(Boolean.FALSE);
                    f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(d0Var, 20));
                    anonymousClass2 = new AnonymousClass2(2, null);
                    this.f75172a = tVar2;
                    this.b = 3;
                    if (kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this) != coroutineSingletons) {
                        tVar3 = tVar2;
                    }
                }
                return coroutineSingletons;
            }
            if (i3 == 2) {
                tVar2 = this.f75172a;
                kotlin.l.b(obj);
                h1Var.setValue(Boolean.FALSE);
                f0VarY = androidx.compose.runtime.t.y(new androidx.compose.foundation.lazy.e(d0Var, 20));
                anonymousClass2 = new AnonymousClass2(2, null);
                this.f75172a = tVar2;
                this.b = 3;
                if (kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this) != coroutineSingletons) {
                    tVar3 = tVar2;
                }
                return coroutineSingletons;
            }
            if (i3 == 3) {
                tVar3 = this.f75172a;
                kotlin.l.b(obj);
            } else {
                if (i3 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                tVar = this.f75172a;
                kotlin.l.b(obj);
                sVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.s) tVar;
                if (sVar2.get(sVar.f75282a) != null) {
                    ((Function1) this.f75178h.getValue()).invoke(sVar.f75282a);
                }
            }
            rVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.r) tVar3;
            if (sVar2.get(rVar.f75280a) != null) {
                ((Function2) this.f75177g.getValue()).invoke(rVar.f75280a, rVar.f75281c);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            h1Var.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
