package in.swiggy.android.widget.primary.filters.compose;

import androidx.compose.runtime.h1;
import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1", f = "PrimaryFiltersRenderer.kt", l = {707, 709, 710}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f76253a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f76254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.primary.filters.compose.kit.b f76255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f76256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f76257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f76258g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1(h1 h1Var, in.swiggy.android.widget.primary.filters.compose.kit.b bVar, boolean z, androidx.compose.animation.core.b bVar2, androidx.compose.animation.core.b bVar3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f76254c = h1Var;
        this.f76255d = bVar;
        this.f76256e = z;
        this.f76257f = bVar2;
        this.f76258g = bVar3;
    }

    public static final Object g(float f2, float f3, int i2, androidx.compose.animation.core.b bVar, androidx.compose.animation.core.b bVar2, kotlin.coroutines.d dVar) throws Throwable {
        Object objK = n.k(new PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1$animatePair$2(f3, f2, i2, bVar, bVar2, null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1(this.f76254c, this.f76255d, this.f76256e, this.f76257f, this.f76258g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (g(1.05f, -5.0f, com.newrelic.agent.android.analytics.AnalyticsEvent.EVENT_TYPE_LIMIT, r11.f76257f, r11.f76258g, r11) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
    
        if (g(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, com.google.mlkit.common.MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, r12.f76257f, r12.f76258g, r12) == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PrimaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1 primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1;
        boolean z;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    z = this.f76253a;
                    kotlin.l.b(obj);
                    primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1 = this;
                    primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1.f76253a = z;
                    primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1.b = 3;
                } else if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            kotlin.l.b(obj);
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        h1 h1Var = this.f76254c;
        boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
        boolean z2 = this.f76255d.f76361g;
        if (zBooleanValue == z2) {
            return Unit.f87273a;
        }
        h1Var.setValue(Boolean.valueOf(z2));
        if (z2 && this.f76256e) {
            this.f76253a = z2;
            this.b = 2;
            primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1 = this;
            if (g(1.1f, -10.0f, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, this.f76257f, this.f76258g, primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1) != coroutineSingletons) {
                z = z2;
                primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1.f76253a = z;
                primaryFiltersRendererKt$SquarePrimaryFilterFacet$1$1.b = 3;
            }
        } else {
            this.f76253a = z2;
            this.b = 1;
        }
        return coroutineSingletons;
    }
}
