package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.animation.core.w1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.discovery.facets.compose.DiscoveryFacetsRendererKt$DiscoveryVisualInlineChip$1$1", f = "DiscoveryFacetsRenderer.kt", l = {672, 673, 674, 675, 676, 677}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DiscoveryFacetsRendererKt$DiscoveryVisualInlineChip$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f70501a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f70502c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryFacetsRendererKt$DiscoveryVisualInlineChip$1$1(androidx.compose.animation.core.b bVar, kotlin.coroutines.d dVar, boolean z) {
        super(2, dVar);
        this.b = z;
        this.f70502c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DiscoveryFacetsRendererKt$DiscoveryVisualInlineChip$1$1(this.f70502c, dVar, this.b);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryFacetsRendererKt$DiscoveryVisualInlineChip$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b8, code lost:
    
        if (androidx.compose.animation.core.b.c(r14.f70502c, r1, r2, null, null, r14, 12) == r7) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Float f2;
        w1 w1VarI;
        Float f3;
        w1 w1VarI2;
        Float f4;
        w1 w1VarI3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (this.f70501a) {
            case 0:
                kotlin.l.b(obj);
                if (this.b) {
                    Float f5 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f70501a = 1;
                    if (this.f70502c.f(f5, this) != coroutineSingletons) {
                        f2 = new Float(1.0f);
                        w1VarI = androidx.compose.animation.core.c.i(500, 0, null, 6);
                        this.f70501a = 2;
                        if (androidx.compose.animation.core.b.c(this.f70502c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                            f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            w1VarI2 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                            this.f70501a = 3;
                            if (androidx.compose.animation.core.b.c(this.f70502c, f3, w1VarI2, null, null, this, 12) != coroutineSingletons) {
                                this.f70501a = 4;
                                if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
                                    f4 = new Float(1.0f);
                                    w1VarI3 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                                    this.f70501a = 5;
                                    if (androidx.compose.animation.core.b.c(this.f70502c, f4, w1VarI3, null, null, this, 12) != coroutineSingletons) {
                                        Float f6 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                        w1 w1VarI4 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                                        this.f70501a = 6;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    return coroutineSingletons;
                }
                return Unit.f87273a;
            case 1:
                kotlin.l.b(obj);
                f2 = new Float(1.0f);
                w1VarI = androidx.compose.animation.core.c.i(500, 0, null, 6);
                this.f70501a = 2;
                if (androidx.compose.animation.core.b.c(this.f70502c, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                    f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1VarI2 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                    this.f70501a = 3;
                    if (androidx.compose.animation.core.b.c(this.f70502c, f3, w1VarI2, null, null, this, 12) != coroutineSingletons) {
                        this.f70501a = 4;
                        if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
                            f4 = new Float(1.0f);
                            w1VarI3 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                            this.f70501a = 5;
                            if (androidx.compose.animation.core.b.c(this.f70502c, f4, w1VarI3, null, null, this, 12) != coroutineSingletons) {
                                Float f7 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                w1 w1VarI5 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                                this.f70501a = 6;
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 2:
                kotlin.l.b(obj);
                f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1VarI2 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                this.f70501a = 3;
                if (androidx.compose.animation.core.b.c(this.f70502c, f3, w1VarI2, null, null, this, 12) != coroutineSingletons) {
                    this.f70501a = 4;
                    if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
                        f4 = new Float(1.0f);
                        w1VarI3 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                        this.f70501a = 5;
                        if (androidx.compose.animation.core.b.c(this.f70502c, f4, w1VarI3, null, null, this, 12) != coroutineSingletons) {
                            Float f8 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            w1 w1VarI6 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                            this.f70501a = 6;
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 3:
                kotlin.l.b(obj);
                this.f70501a = 4;
                if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
                    f4 = new Float(1.0f);
                    w1VarI3 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                    this.f70501a = 5;
                    if (androidx.compose.animation.core.b.c(this.f70502c, f4, w1VarI3, null, null, this, 12) != coroutineSingletons) {
                        Float f9 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        w1 w1VarI7 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                        this.f70501a = 6;
                    }
                    break;
                }
                return coroutineSingletons;
            case 4:
                kotlin.l.b(obj);
                f4 = new Float(1.0f);
                w1VarI3 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                this.f70501a = 5;
                if (androidx.compose.animation.core.b.c(this.f70502c, f4, w1VarI3, null, null, this, 12) != coroutineSingletons) {
                    Float f10 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    w1 w1VarI8 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                    this.f70501a = 6;
                    break;
                }
                return coroutineSingletons;
            case 5:
                kotlin.l.b(obj);
                Float f11 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1 w1VarI9 = androidx.compose.animation.core.c.i(500, 0, null, 6);
                this.f70501a = 6;
                break;
            case 6:
                kotlin.l.b(obj);
                return Unit.f87273a;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
