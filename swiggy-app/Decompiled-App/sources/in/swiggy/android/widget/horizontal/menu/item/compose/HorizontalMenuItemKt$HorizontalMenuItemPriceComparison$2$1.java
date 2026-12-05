package in.swiggy.android.widget.horizontal.menu.item.compose;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.y2;
import in.swiggy.android.tejas.r;
import in.swiggy.android.widget.horizontal.menu.item.compose.kit.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.horizontal.menu.item.compose.HorizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1", f = "HorizontalMenuItem.kt", l = {850, 863, 871, 880, 881, 891}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HorizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f73101a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f73102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f73103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f73104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f73105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y2 f73106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g1 f73107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g1 f73108i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1(androidx.compose.animation.core.b bVar, boolean z, m mVar, float f2, y2 y2Var, g1 g1Var, g1 g1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f73102c = bVar;
        this.f73103d = z;
        this.f73104e = mVar;
        this.f73105f = f2;
        this.f73106g = y2Var;
        this.f73107h = g1Var;
        this.f73108i = g1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HorizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1(this.f73102c, this.f73103d, this.f73104e, this.f73105f, this.f73106g, this.f73107h, this.f73108i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HorizontalMenuItemKt$HorizontalMenuItemPriceComparison$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:54:0x0140 A[PHI: r0 r10 r13 r14 r15 r18 r20
  0x0140: PHI (r0v20 in.swiggy.android.widget.horizontal.menu.item.compose.g) = 
  (r0v14 in.swiggy.android.widget.horizontal.menu.item.compose.g)
  (r0v24 in.swiggy.android.widget.horizontal.menu.item.compose.g)
 binds: [B:8:0x0045, B:52:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r10v5 int) = (r10v2 int), (r10v6 int) binds: [B:8:0x0045, B:52:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r13v5 int) = (r13v2 int), (r13v6 int) binds: [B:8:0x0045, B:52:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r14v5 androidx.compose.animation.core.b) = (r14v2 androidx.compose.animation.core.b), (r14v6 androidx.compose.animation.core.b) binds: [B:8:0x0045, B:52:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r15v5 in.swiggy.android.widget.horizontal.menu.item.compose.kit.m) = 
  (r15v2 in.swiggy.android.widget.horizontal.menu.item.compose.kit.m)
  (r15v6 in.swiggy.android.widget.horizontal.menu.item.compose.kit.m)
 binds: [B:8:0x0045, B:52:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r18v4 androidx.compose.runtime.g1) = (r18v1 androidx.compose.runtime.g1), (r18v5 androidx.compose.runtime.g1) binds: [B:8:0x0045, B:52:0x013d] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r20v4 androidx.compose.runtime.g1) = (r20v1 androidx.compose.runtime.g1), (r20v5 androidx.compose.runtime.g1) binds: [B:8:0x0045, B:52:0x013d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x0165  */
    /* JADX WARN: Code duplicated, block: B:60:0x0174  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0180, code lost:
    
        if (kotlinx.coroutines.n.l(3500, r21) == r7) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x0180 -> B:63:0x0183). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.animation.core.b bVar;
        g gVar;
        g1 g1Var;
        int i2;
        g1 g1Var2;
        m mVar;
        int i3;
        androidx.compose.animation.core.b bVar2;
        g gVar2;
        Object obj2;
        Float f2;
        w1 w1VarI;
        g gVar3;
        Float f3;
        int size;
        g gVar4;
        Float f4;
        w1 w1VarI2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.b;
        float f5 = this.f73105f;
        g1 g1Var3 = this.f73108i;
        boolean z = this.f73103d;
        y2 y2Var = this.f73106g;
        int i5 = 1;
        androidx.compose.animation.core.b bVar3 = this.f73102c;
        g1 g1Var4 = this.f73107h;
        m mVar2 = this.f73104e;
        int i6 = 0;
        int i7 = 2;
        switch (i4) {
            case 0:
                l.b(obj);
                Float f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.b = 1;
                if (bVar3.f(f6, this) != coroutineSingletons) {
                    if (((Boolean) y2Var.getValue()).booleanValue() || !z || !mVar2.b || mVar2.f73205a.size() < 2) {
                        return Unit.f87273a;
                    }
                    ((s2) g1Var4).j(0);
                    this.b = 2;
                    bVar = bVar3;
                    if (n.l(400L, this) != coroutineSingletons) {
                        if (((Boolean) y2Var.getValue()).booleanValue() && z) {
                            int i8 = ((s2) g1Var3).i();
                            size = mVar2.f73205a.size();
                            int i9 = ((s2) g1Var4).i();
                            int i10 = mVar2.f73206c;
                            if (size >= i7 || (i10 > 0 && i9 >= i10)) {
                                gVar4 = null;
                            } else {
                                int i11 = (i8 + i5) % size;
                                int i12 = i9 + (i11 == i5 ? i5 : i6);
                                gVar4 = new g(i11, i12, (i10 <= 0 || i12 < i10) ? i6 : i5);
                            }
                            if (gVar4 != null) {
                                g1 g1Var5 = g1Var4;
                                f4 = new Float(-f5);
                                w1VarI2 = androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, i6, a0.f2462a, i7);
                                this.f73101a = gVar4;
                                this.b = 3;
                                mVar = mVar2;
                                g1Var = g1Var5;
                                g1Var2 = g1Var3;
                                i3 = i7;
                                i2 = i6;
                                if (androidx.compose.animation.core.b.c(this.f73102c, f4, w1VarI2, null, null, this, 12) != coroutineSingletons) {
                                    gVar = gVar4;
                                    ((s2) g1Var2).j(gVar.f73172a);
                                    f3 = new Float(f5);
                                    this.f73101a = gVar;
                                    this.b = 4;
                                    bVar2 = bVar;
                                    if (bVar2.f(f3, this) != coroutineSingletons) {
                                        f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        w1VarI = androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, i2, a0.f2462a, i3);
                                        this.f73101a = gVar;
                                        this.b = 5;
                                        gVar3 = gVar;
                                        if (androidx.compose.animation.core.b.c(this.f73102c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                                            gVar2 = gVar3;
                                            ((s2) g1Var).j(gVar2.b);
                                            if (!gVar2.f73173c) {
                                                obj2 = null;
                                                this.f73101a = null;
                                                this.b = 6;
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        return Unit.f87273a;
                    }
                }
                return coroutineSingletons;
            case 1:
                l.b(obj);
                if (((Boolean) y2Var.getValue()).booleanValue()) {
                }
                return Unit.f87273a;
            case 2:
                l.b(obj);
                bVar = bVar3;
                if (((Boolean) y2Var.getValue()).booleanValue()) {
                    int i13 = ((s2) g1Var3).i();
                    size = mVar2.f73205a.size();
                    int i14 = ((s2) g1Var4).i();
                    int i15 = mVar2.f73206c;
                    if (size >= i7) {
                        gVar4 = null;
                    } else {
                        gVar4 = null;
                    }
                    if (gVar4 != null) {
                        g1 g1Var6 = g1Var4;
                        f4 = new Float(-f5);
                        w1VarI2 = androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, i6, a0.f2462a, i7);
                        this.f73101a = gVar4;
                        this.b = 3;
                        mVar = mVar2;
                        g1Var = g1Var6;
                        g1Var2 = g1Var3;
                        i3 = i7;
                        i2 = i6;
                        if (androidx.compose.animation.core.b.c(this.f73102c, f4, w1VarI2, null, null, this, 12) != coroutineSingletons) {
                            gVar = gVar4;
                            ((s2) g1Var2).j(gVar.f73172a);
                            f3 = new Float(f5);
                            this.f73101a = gVar;
                            this.b = 4;
                            bVar2 = bVar;
                            if (bVar2.f(f3, this) != coroutineSingletons) {
                                f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                w1VarI = androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, i2, a0.f2462a, i3);
                                this.f73101a = gVar;
                                this.b = 5;
                                gVar3 = gVar;
                                if (androidx.compose.animation.core.b.c(this.f73102c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                                    gVar2 = gVar3;
                                    ((s2) g1Var).j(gVar2.b);
                                    if (!gVar2.f73173c) {
                                        obj2 = null;
                                        this.f73101a = null;
                                        this.b = 6;
                                    }
                                }
                            }
                            break;
                        }
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            case 3:
                gVar = this.f73101a;
                l.b(obj);
                g1Var = g1Var4;
                i2 = 0;
                g1Var2 = g1Var3;
                bVar = bVar3;
                mVar = mVar2;
                i3 = 2;
                ((s2) g1Var2).j(gVar.f73172a);
                f3 = new Float(f5);
                this.f73101a = gVar;
                this.b = 4;
                bVar2 = bVar;
                if (bVar2.f(f3, this) != coroutineSingletons) {
                    f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1VarI = androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, i2, a0.f2462a, i3);
                    this.f73101a = gVar;
                    this.b = 5;
                    gVar3 = gVar;
                    if (androidx.compose.animation.core.b.c(this.f73102c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                        gVar2 = gVar3;
                        ((s2) g1Var).j(gVar2.b);
                        if (!gVar2.f73173c) {
                            obj2 = null;
                            this.f73101a = null;
                            this.b = 6;
                            break;
                        }
                        return Unit.f87273a;
                    }
                }
                return coroutineSingletons;
            case 4:
                gVar = this.f73101a;
                l.b(obj);
                g1Var = g1Var4;
                i2 = 0;
                g1Var2 = g1Var3;
                bVar2 = bVar3;
                mVar = mVar2;
                i3 = 2;
                f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1VarI = androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, i2, a0.f2462a, i3);
                this.f73101a = gVar;
                this.b = 5;
                gVar3 = gVar;
                if (androidx.compose.animation.core.b.c(this.f73102c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                    gVar2 = gVar3;
                    ((s2) g1Var).j(gVar2.b);
                    if (!gVar2.f73173c) {
                        obj2 = null;
                        this.f73101a = null;
                        this.b = 6;
                        break;
                    }
                    return Unit.f87273a;
                }
                return coroutineSingletons;
            case 5:
                gVar2 = this.f73101a;
                l.b(obj);
                g1Var = g1Var4;
                i2 = 0;
                g1Var2 = g1Var3;
                bVar2 = bVar3;
                mVar = mVar2;
                i3 = 2;
                ((s2) g1Var).j(gVar2.b);
                if (!gVar2.f73173c) {
                    obj2 = null;
                    this.f73101a = null;
                    this.b = 6;
                    break;
                }
                return Unit.f87273a;
            case 6:
                l.b(obj);
                g1Var = g1Var4;
                obj2 = null;
                i2 = 0;
                g1Var2 = g1Var3;
                bVar2 = bVar3;
                mVar = mVar2;
                i3 = 2;
                i7 = i3;
                i6 = i2;
                bVar = bVar2;
                mVar2 = mVar;
                g1Var4 = g1Var;
                g1Var3 = g1Var2;
                i5 = 1;
                if (((Boolean) y2Var.getValue()).booleanValue()) {
                    int i16 = ((s2) g1Var3).i();
                    size = mVar2.f73205a.size();
                    int i17 = ((s2) g1Var4).i();
                    int i18 = mVar2.f73206c;
                    if (size >= i7) {
                        gVar4 = null;
                    } else {
                        gVar4 = null;
                    }
                    if (gVar4 != null) {
                        g1 g1Var7 = g1Var4;
                        f4 = new Float(-f5);
                        w1VarI2 = androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, i6, a0.f2462a, i7);
                        this.f73101a = gVar4;
                        this.b = 3;
                        mVar = mVar2;
                        g1Var = g1Var7;
                        g1Var2 = g1Var3;
                        i3 = i7;
                        i2 = i6;
                        if (androidx.compose.animation.core.b.c(this.f73102c, f4, w1VarI2, null, null, this, 12) != coroutineSingletons) {
                            gVar = gVar4;
                            ((s2) g1Var2).j(gVar.f73172a);
                            f3 = new Float(f5);
                            this.f73101a = gVar;
                            this.b = 4;
                            bVar2 = bVar;
                            if (bVar2.f(f3, this) != coroutineSingletons) {
                                f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                w1VarI = androidx.compose.animation.core.c.i(r.ERROR_CODE_BAD_REQUEST, i2, a0.f2462a, i3);
                                this.f73101a = gVar;
                                this.b = 5;
                                gVar3 = gVar;
                                if (androidx.compose.animation.core.b.c(this.f73102c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                                    gVar2 = gVar3;
                                    ((s2) g1Var).j(gVar2.b);
                                    if (!gVar2.f73173c) {
                                        obj2 = null;
                                        this.f73101a = null;
                                        this.b = 6;
                                    }
                                }
                            }
                            break;
                        }
                        return coroutineSingletons;
                    }
                }
                return Unit.f87273a;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
