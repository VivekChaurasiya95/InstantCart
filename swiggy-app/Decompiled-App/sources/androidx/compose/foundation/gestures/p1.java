package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerEventPass;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class p1 extends s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.channels.b f3409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public u1 f3410g;

    public p1(j1 j1Var, Function2 function2, androidx.compose.ui.unit.d dVar) {
        super(j1Var, function2, dVar);
        this.f3409f = kotlinx.coroutines.channels.l.a(Integer.MAX_VALUE, 6, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00d7, code lost:
    
        if (r0.invoke(r3, r4) == r5) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(p1 p1Var, j1 j1Var, o1 o1Var, ContinuationImpl continuationImpl) {
        TrackpadScrollingLogic$dispatchTrackpadScroll$1 trackpadScrollingLogic$dispatchTrackpadScroll$1;
        p1Var.getClass();
        in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar = p1Var.f3430e;
        if (continuationImpl instanceof TrackpadScrollingLogic$dispatchTrackpadScroll$1) {
            trackpadScrollingLogic$dispatchTrackpadScroll$1 = (TrackpadScrollingLogic$dispatchTrackpadScroll$1) continuationImpl;
            int i2 = trackpadScrollingLogic$dispatchTrackpadScroll$1.f3323c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackpadScrollingLogic$dispatchTrackpadScroll$1.f3323c = i2 - Integer.MIN_VALUE;
            } else {
                trackpadScrollingLogic$dispatchTrackpadScroll$1 = new TrackpadScrollingLogic$dispatchTrackpadScroll$1(p1Var, continuationImpl);
            }
        } else {
            trackpadScrollingLogic$dispatchTrackpadScroll$1 = new TrackpadScrollingLogic$dispatchTrackpadScroll$1(p1Var, continuationImpl);
        }
        Object obj = trackpadScrollingLogic$dispatchTrackpadScroll$1.f3322a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackpadScrollingLogic$dispatchTrackpadScroll$1.f3323c;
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
            return Unit.f87273a;
        }
        Ref$ObjectRef ref$ObjectRefZ = defpackage.w.z(obj);
        ref$ObjectRefZ.f87429a = o1Var;
        long j2 = o1Var.b;
        long j3 = o1Var.f3405a;
        ((androidx.compose.ui.input.pointer.util.d) jVar.b).a(j2, Float.intBitsToFloat((int) (j3 >> 32)));
        ((androidx.compose.ui.input.pointer.util.d) jVar.f69783c).a(j2, Float.intBitsToFloat((int) (j3 & 4294967295L)));
        o1 o1VarH = h(p1Var.f3409f);
        if (o1VarH != null) {
            long j4 = o1VarH.b;
            long j5 = o1VarH.f3405a;
            ((androidx.compose.ui.input.pointer.util.d) jVar.b).a(j4, Float.intBitsToFloat((int) (j5 >> 32)));
            ((androidx.compose.ui.input.pointer.util.d) jVar.f69783c).a(j4, Float.intBitsToFloat((int) (j5 & 4294967295L)));
            ref$ObjectRefZ.f87429a = ((o1) ref$ObjectRefZ.f87429a).a(o1VarH);
        }
        Function2 trackpadScrollingLogic$dispatchTrackpadScroll$3 = new TrackpadScrollingLogic$dispatchTrackpadScroll$3(p1Var, j1Var, ref$ObjectRefZ, null);
        trackpadScrollingLogic$dispatchTrackpadScroll$1.f3323c = 1;
        if (p1Var.c(trackpadScrollingLogic$dispatchTrackpadScroll$3, trackpadScrollingLogic$dispatchTrackpadScroll$1) != obj2) {
        }
        return obj2;
        Function2 function2 = p1Var.b;
        androidx.compose.ui.unit.q qVar = new androidx.compose.ui.unit.q(com.facebook.appevents.codeless.i.k(((androidx.compose.ui.input.pointer.util.d) jVar.b).b(Float.MAX_VALUE), ((androidx.compose.ui.input.pointer.util.d) jVar.f69783c).b(Float.MAX_VALUE)));
        trackpadScrollingLogic$dispatchTrackpadScroll$1.f3323c = 2;
    }

    public static o1 h(kotlinx.coroutines.channels.b bVar) {
        o1 o1Var = null;
        kotlin.sequences.m mVarA = kotlin.sequences.o.a(new NonTouchScrollingLogicKt$untilNull$1(new p0(bVar, 1), null));
        while (mVarA.hasNext()) {
            o1 o1VarA = (o1) mVarA.next();
            if (o1Var != null) {
                o1VarA = o1Var.a(o1VarA);
            }
            o1Var = o1VarA;
        }
        return o1Var;
    }

    public final boolean e(androidx.compose.ui.input.pointer.j jVar) {
        boolean z;
        boolean z2;
        boolean z3;
        kotlinx.coroutines.channels.b bVar;
        j1 j1Var;
        androidx.compose.ui.input.pointer.q qVar = (androidx.compose.ui.input.pointer.q) CollectionsKt.firstOrNull(jVar.f7545a);
        if (qVar != null) {
            List listC = qVar.c();
            int size = listC.size();
            int i2 = 0;
            z3 = false;
            while (true) {
                bVar = this.f3409f;
                j1Var = this.f3427a;
                if (i2 >= size) {
                    break;
                }
                androidx.compose.ui.input.pointer.b bVar2 = (androidx.compose.ui.input.pointer.b) listC.get(i2);
                long j2 = bVar2.f7507d ^ (-9223372034707292160L);
                if (!(j1Var.i(j1Var.e(j2)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    z3 = !(bVar.g(new o1(j2, bVar2.f7505a, false)) instanceof kotlinx.coroutines.channels.g) || z3;
                }
                i2++;
            }
            z = true;
            z2 = false;
            long j3 = qVar.f7564l ^ (-9223372034707292160L);
            boolean z4 = jVar.f7549f == 12;
            if (!(j1Var.i(j1Var.e(j3)) == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) || z4) {
                if (!(bVar.g(new o1(j3, qVar.b, z4)) instanceof kotlinx.coroutines.channels.g) || z3) {
                    z3 = true;
                }
            }
            return (!z3 || this.f3429d) ? z : z2;
        }
        z = true;
        z2 = false;
        z3 = z2;
        if (z3) {
        }
    }

    public final void f(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        int i2 = jVar.f7549f;
        if (i2 == 10 || i2 == 11 || i2 == 12) {
            List list = jVar.f7545a;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (((androidx.compose.ui.input.pointer.q) list.get(i3)).l()) {
                    return;
                }
            }
            if (pointerEventPass == PointerEventPass.Initial && this.f3429d) {
                e(jVar);
                s0.a(jVar);
            }
            if (pointerEventPass == PointerEventPass.Main && !this.f3429d && e(jVar)) {
                s0.a(jVar);
            }
        }
    }

    public final void g(kotlinx.coroutines.d0 d0Var) {
        if (this.f3410g == null) {
            this.f3410g = kotlinx.coroutines.n.w(d0Var, null, null, new TrackpadScrollingLogic$startReceivingEvents$1(this, null), 3);
        }
    }
}
