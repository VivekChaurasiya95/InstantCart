package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.material.AnchoredDraggableKt$animateTo$2", f = "AnchoredDraggable.kt", l = {691}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n"}, d2 = {"T", "Landroidx/compose/material/n;", "Landroidx/compose/material/p1;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class AnchoredDraggableKt$animateTo$2 extends SuspendLambda implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5341a;
    public /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ p1 f5342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f5343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f5344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f5345f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchoredDraggableKt$animateTo$2(q qVar, float f2, kotlin.coroutines.d dVar) {
        super(4, dVar);
        this.f5344e = qVar;
        this.f5345f = f2;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2 = new AnchoredDraggableKt$animateTo$2(this.f5344e, this.f5345f, (kotlin.coroutines.d) obj4);
        anchoredDraggableKt$animateTo$2.b = (n) obj;
        anchoredDraggableKt$animateTo$2.f5342c = (p1) obj2;
        anchoredDraggableKt$animateTo$2.f5343d = obj3;
        return anchoredDraggableKt$animateTo$2.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5341a;
        int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            n nVar = this.b;
            float fD = this.f5342c.d(this.f5343d);
            if (!Float.isNaN(fD)) {
                Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                q qVar = this.f5344e;
                float fI = Float.isNaN(qVar.f5864j.i()) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : qVar.f5864j.i();
                ref$FloatRef.f87426a = fI;
                androidx.compose.animation.core.i iVar = qVar.f5857c;
                d dVar = new d(i3, nVar, ref$FloatRef);
                this.b = null;
                this.f5342c = null;
                this.f5341a = 1;
                if (androidx.compose.animation.core.r.b(fI, fD, this.f5345f, iVar, dVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
