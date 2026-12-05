package in.swiggy.android.atlas;

import androidx.compose.runtime.h1;
import com.google.android.exoplayer2.text.cea.i;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.atlas.BasicMapKt$BasicMap$8$1", f = "BasicMap.kt", l = {163, 173}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BasicMapKt$BasicMap$8$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f30435a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LatLng f30436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f30437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f30438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f30439f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f30440g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.google.maps.android.compose.c f30441h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicMapKt$BasicMap$8$1(LatLng latLng, float f2, Function1 function1, h1 h1Var, boolean z, com.google.maps.android.compose.c cVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f30436c = latLng;
        this.f30437d = f2;
        this.f30438e = function1;
        this.f30439f = h1Var;
        this.f30440g = z;
        this.f30441h = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BasicMapKt$BasicMap$8$1(this.f30436c, this.f30437d, this.f30438e, this.f30439f, this.f30440g, this.f30441h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BasicMapKt$BasicMap$8$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        com.google.android.exoplayer2.text.pgs.c cVarV;
        h1 h1Var;
        h1 h1Var2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                if (((Boolean) this.f30439f.getValue()).booleanValue()) {
                    this.b = 1;
                    if (n.l(200L, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                return Unit.f87273a;
            }
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                h1Var2 = this.f30435a;
                l.b(obj);
            }
            h1Var = h1Var2;
            h1Var.setValue(Boolean.FALSE);
            return Unit.f87273a;
            cVarV = in.swiggy.android.utils.toolargetool.d.v(new CameraPosition(this.f30436c, this.f30437d, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        } catch (Exception e2) {
            this.f30438e.invoke(e2);
            cVarV = null;
        }
        if (cVarV != null) {
            boolean z = this.f30440g;
            com.google.maps.android.compose.c cVar = this.f30441h;
            h1Var = this.f30439f;
            if (z || ((Boolean) h1Var.getValue()).booleanValue()) {
                int i3 = ((Boolean) h1Var.getValue()).booleanValue() ? 500 : 50;
                this.f30435a = h1Var;
                this.b = 2;
                if (cVar.b(cVarV, i3, this) != coroutineSingletons) {
                    h1Var2 = h1Var;
                    h1Var = h1Var2;
                }
                return coroutineSingletons;
            }
            synchronized (cVar.f23400d) {
                try {
                    com.google.android.gms.maps.g gVar = cVar.f23401e;
                    cVar.f23403g = null;
                    if (gVar == null) {
                        i iVar = new i(cVarV, 12);
                        com.google.maps.android.compose.b bVar = cVar.f23402f;
                        if (bVar != null) {
                            bVar.f();
                        }
                        cVar.f23402f = iVar;
                    } else {
                        gVar.i(cVarV);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            h1Var.setValue(Boolean.FALSE);
        }
        return Unit.f87273a;
    }
}
