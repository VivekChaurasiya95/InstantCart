package in.swiggy.android.rating.compose.common;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.runtime.h1;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.g0;
import androidx.compose.ui.input.pointer.j;
import androidx.compose.ui.input.pointer.q;
import androidx.compose.ui.input.pointer.y;
import defpackage.e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rating.compose.common.StarRatingBarKt$StarRatingBar$1$1$1", f = "StarRatingBar.kt", l = {SkeinParameters.PARAM_TYPE_OUTPUT, 77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 2, 0})
final class StarRatingBarKt$StarRatingBar$1$1$1 extends RestrictedSuspendLambda implements Function2<g0, d<? super Unit>, Object> {
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f62351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f62352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f62353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h1 f62354h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StarRatingBarKt$StarRatingBar$1$1$1(h1 h1Var, h1 h1Var2, h1 h1Var3, d dVar) {
        super(2, dVar);
        this.f62352f = h1Var;
        this.f62353g = h1Var2;
        this.f62354h = h1Var3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        StarRatingBarKt$StarRatingBar$1$1$1 starRatingBarKt$StarRatingBar$1$1$1 = new StarRatingBarKt$StarRatingBar$1$1$1(this.f62352f, this.f62353g, this.f62354h, dVar);
        starRatingBarKt$StarRatingBar$1$1$1.f62351e = obj;
        return starRatingBarKt$StarRatingBar$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StarRatingBarKt$StarRatingBar$1$1$1) create((g0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r3 == r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        if (r12 == r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0074, code lost:
    
        return r2;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0072 -> B:21:0x0075). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objA;
        long j2;
        int i2;
        Object objA2;
        Object next;
        g0 g0Var = (g0) this.f62351e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f62350d;
        int i4 = 2;
        boolean z = false;
        int i5 = 1;
        h1 h1Var = this.f62352f;
        if (i3 != 0) {
            if (i3 == 1) {
                l.b(obj);
                objA = obj;
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = this.f62349c;
                j2 = this.b;
                try {
                    l.b(obj);
                    objA2 = obj;
                } catch (Throwable th) {
                    if (i2 == 0) {
                        h1Var.setValue(null);
                    }
                    throw th;
                }
            }
            Iterator it = ((j) objA2).f7545a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!in.swiggy.android.listingkit.e.x(((q) next).f7554a, j2));
            q qVar = (q) next;
            if (qVar != null) {
                int iA = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.A(Float.intBitsToFloat((int) (qVar.f7555c >> 32)), (int) (g0Var.f7534f.x >> 32));
                if (y.c(qVar)) {
                    qVar.a();
                    if (iA != ((Number) this.f62353g.getValue()).intValue()) {
                        h1Var.setValue(new Integer(iA));
                        ((Function1) this.f62354h.getValue()).invoke(new Integer(iA));
                    } else {
                        h1Var.setValue(null);
                    }
                } else if (qVar.f7556d) {
                    qVar.a();
                    if (!androidx.compose.ui.geometry.b.b(y.l(qVar, z), 0L)) {
                        h1Var.setValue(new Integer(iA));
                    }
                } else {
                    i5 = i2;
                }
                if (i5 == 0) {
                    h1Var.setValue(null);
                }
                return Unit.f87273a;
            }
            i4 = 2;
            z = false;
            PointerEventPass pointerEventPass = PointerEventPass.Initial;
            this.f62351e = g0Var;
            this.b = j2;
            this.f62349c = i2;
            this.f62350d = i4;
            objA2 = g0Var.a(pointerEventPass, this);
        } else {
            l.b(obj);
            PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
            this.f62351e = g0Var;
            this.f62350d = 1;
            objA = k1.a(g0Var, false, pointerEventPass2, this);
        }
        q qVar2 = (q) objA;
        qVar2.a();
        j2 = qVar2.f7554a;
        h1Var.setValue(new Integer(in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.A(Float.intBitsToFloat((int) (qVar2.f7555c >> 32)), (int) (g0Var.f7534f.x >> 32))));
        i2 = 0;
        PointerEventPass pointerEventPass3 = PointerEventPass.Initial;
        this.f62351e = g0Var;
        this.b = j2;
        this.f62349c = i2;
        this.f62350d = i4;
        objA2 = g0Var.a(pointerEventPass3, this);
    }
}
