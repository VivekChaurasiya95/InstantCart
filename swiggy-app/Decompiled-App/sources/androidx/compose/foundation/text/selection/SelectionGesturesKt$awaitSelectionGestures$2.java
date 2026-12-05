package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.q1;
import androidx.compose.ui.platform.r2;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.SelectionGesturesKt$awaitSelectionGestures$2", f = "SelectionGestures.kt", l = {111, 119, ModuleDescriptor.MODULE_VERSION, 124}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 1, 0})
final class SelectionGesturesKt$awaitSelectionGestures$2 extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.g0, kotlin.coroutines.d<? super Unit>, Object> {
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.j f5071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.manager.q f5072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q1 f5073f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectionGesturesKt$awaitSelectionGestures$2(androidx.compose.foundation.lazy.staggeredgrid.j jVar, com.bumptech.glide.manager.q qVar, q1 q1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f5071d = jVar;
        this.f5072e = qVar;
        this.f5073f = q1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SelectionGesturesKt$awaitSelectionGestures$2 selectionGesturesKt$awaitSelectionGestures$2 = new SelectionGesturesKt$awaitSelectionGestures$2(this.f5071d, this.f5072e, this.f5073f, dVar);
        selectionGesturesKt$awaitSelectionGestures$2.f5070c = obj;
        return selectionGesturesKt$awaitSelectionGestures$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SelectionGesturesKt$awaitSelectionGestures$2) create((androidx.compose.ui.input.pointer.g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0087  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bd, code lost:
    
        if (androidx.compose.foundation.text.selection.y.f(r2, r18.f5072e, r9, r8, r18) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d1, code lost:
    
        if (androidx.compose.foundation.text.selection.y.g(r2, r4, r8, r18) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dd, code lost:
    
        if (androidx.compose.foundation.text.selection.y.d(r2, r4, r8, r3, r18) == r1) goto L45;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.ui.input.pointer.g0 g0Var;
        Object objC;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            g0Var = (androidx.compose.ui.input.pointer.g0) this.f5070c;
            this.f5070c = g0Var;
            this.b = 1;
            objC = y.c(g0Var, this);
            if (objC != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            g0Var = (androidx.compose.ui.input.pointer.g0) this.f5070c;
            kotlin.l.b(obj);
            objC = obj;
        } else {
            if (i2 != 2 && i2 != 3 && i2 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        androidx.compose.ui.input.pointer.j jVar = (androidx.compose.ui.input.pointer.j) objC;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar2 = this.f5071d;
        r2 r2Var = (r2) jVar2.b;
        androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) jVar2.f4174c;
        androidx.compose.ui.input.pointer.q qVar2 = (androidx.compose.ui.input.pointer.q) jVar.f7545a.get(0);
        if (qVar == null || qVar2.b - qVar.b >= r2Var.a()) {
            jVar2.f4173a = 1;
        } else {
            if (androidx.compose.ui.geometry.b.c(androidx.compose.ui.geometry.b.f(qVar.e(), qVar2.e())) < androidx.compose.foundation.gestures.w.j(r2Var, qVar.j())) {
                jVar2.f4173a++;
            } else {
                jVar2.f4173a = 1;
            }
        }
        jVar2.f4174c = qVar2;
        boolean zB = z.b(jVar);
        if (zB && (jVar.f7547d & 33) != 0) {
            List list = jVar.f7545a;
            int size = list.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    this.f5070c = null;
                    this.b = 2;
                } else {
                    if (((androidx.compose.ui.input.pointer.q) list.get(i3)).l()) {
                        break;
                    }
                    i3++;
                }
            }
        }
        if (!zB) {
            int i4 = jVar2.f4173a;
            q1 q1Var = this.f5073f;
            if (i4 == 1) {
                this.f5070c = null;
                this.b = 3;
            } else {
                this.f5070c = null;
                this.b = 4;
            }
        }
        return Unit.f87273a;
    }
}
