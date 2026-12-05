package in.swiggy.android.widget.primary.filters.compose;

import androidx.compose.foundation.lazy.v;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.primary.filters.compose.PrimaryFiltersRendererKt$CenterSelectedFacet$1$1", f = "PrimaryFiltersRenderer.kt", l = {315, 319, 322}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class PrimaryFiltersRendererKt$CenterSelectedFacet$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76247a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f76248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f76249d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f76250e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f76251f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f76252g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryFiltersRendererKt$CenterSelectedFacet$1$1(List list, boolean z, androidx.compose.foundation.lazy.d0 d0Var, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f76249d = list;
        this.f76250e = z;
        this.f76251f = d0Var;
        this.f76252g = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PrimaryFiltersRendererKt$CenterSelectedFacet$1$1(this.f76249d, this.f76250e, this.f76251f, this.f76252g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PrimaryFiltersRendererKt$CenterSelectedFacet$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:? A[LOOP:0: B:42:0x00a7->B:58:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        if (in.swiggy.android.widget.primary.filters.compose.l.n(r4, r9, r11) == r0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ca, code lost:
    
        if (in.swiggy.android.widget.primary.filters.compose.l.n(r4, r6, r11) == r0) goto L53;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        Object next;
        int i3;
        int i4;
        v vVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = this.f76248c;
        androidx.compose.foundation.lazy.d0 d0Var = this.f76251f;
        Object obj2 = null;
        if (i5 != 0) {
            if (i5 == 1) {
                kotlin.l.b(obj);
                return Unit.f87273a;
            }
            if (i5 == 2) {
                i4 = this.b;
                i3 = this.f76247a;
                kotlin.l.b(obj);
                for (Object obj3 : d0Var.i().f4270k) {
                    if (((v) obj3).f4273a == i4) {
                        obj2 = obj3;
                        break;
                    }
                }
                vVar = (v) obj2;
                if (vVar == null) {
                    return Unit.f87273a;
                }
                this.f76247a = i3;
                this.b = i4;
                this.f76248c = 3;
            } else {
                if (i5 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        Iterator it = this.f76249d.iterator();
        int i6 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (Intrinsics.e(((in.swiggy.android.widget.primary.filters.compose.kit.b) it.next()).f76356a, this.f76252g)) {
                i2 = i6;
                break;
            }
            i6++;
        }
        if (i2 < 0) {
            return Unit.f87273a;
        }
        int i7 = (this.f76250e ? 1 : 0) + i2;
        Iterator it2 = d0Var.i().f4270k.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((v) next).f4273a != i7);
        v vVar2 = (v) next;
        if (vVar2 != null) {
            this.f76247a = i2;
            this.b = i7;
            this.f76248c = 1;
        } else {
            this.f76247a = i2;
            this.b = i7;
            this.f76248c = 2;
            if (d0Var.k(i7, 0, this) != coroutineSingletons) {
                i3 = i2;
                i4 = i7;
                while (r12.hasNext()) {
                    if (((v) obj3).f4273a == i4) {
                        obj2 = obj3;
                        break;
                    }
                }
                vVar = (v) obj2;
                if (vVar == null) {
                    return Unit.f87273a;
                }
                this.f76247a = i3;
                this.b = i4;
                this.f76248c = 3;
            }
        }
        return coroutineSingletons;
    }
}
