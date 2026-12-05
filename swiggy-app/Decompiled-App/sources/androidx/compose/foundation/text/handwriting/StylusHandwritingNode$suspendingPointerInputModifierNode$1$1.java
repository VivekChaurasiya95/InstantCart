package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.gestures.k1;
import androidx.compose.ui.focus.z;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.g0;
import androidx.compose.ui.input.pointer.j;
import androidx.compose.ui.input.pointer.q;
import androidx.compose.ui.node.k;
import androidx.compose.ui.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", f = "StylusHandwriting.kt", l = {116, 144, 182}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/g0;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/g0;)V"}, k = 3, mv = {2, 1, 0})
final class StylusHandwritingNode$suspendingPointerInputModifierNode$1$1 extends RestrictedSuspendLambda implements Function2<g0, kotlin.coroutines.d<? super Unit>, Object> {
    public q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PointerEventPass f4736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f4739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StylusHandwritingNode$suspendingPointerInputModifierNode$1$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f4739f = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        StylusHandwritingNode$suspendingPointerInputModifierNode$1$1 stylusHandwritingNode$suspendingPointerInputModifierNode$1$1 = new StylusHandwritingNode$suspendingPointerInputModifierNode$1$1(this.f4739f, dVar);
        stylusHandwritingNode$suspendingPointerInputModifierNode$1$1.f4738e = obj;
        return stylusHandwritingNode$suspendingPointerInputModifierNode$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StylusHandwritingNode$suspendingPointerInputModifierNode$1$1) create((g0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x022e, code lost:
    
        if (r4 == r1) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r9 == r1) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0230, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c4, code lost:
    
        if (r11 == r1) goto L140;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:139:0x022e -> B:141:0x0231). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00c4 -> B:40:0x00c8). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        g0 g0Var;
        Object objA;
        q qVar;
        boolean z;
        g0 g0Var2;
        PointerEventPass pointerEventPass;
        Object objA2;
        Object obj2;
        q qVar2;
        g0 g0Var3;
        Object obj3;
        Object objA3;
        Object obj4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f4737d;
        d dVar = this.f4739f;
        int i3 = 2;
        if (i2 != 0) {
            if (i2 == 1) {
                g0Var = (g0) this.f4738e;
                l.b(obj);
                objA = obj;
            } else if (i2 == 2) {
                pointerEventPass = this.f4736c;
                qVar = this.b;
                g0Var2 = (g0) this.f4738e;
                l.b(obj);
                objA2 = obj;
                j jVar = (j) objA2;
                List list = jVar.f7545a;
                int size = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i4);
                    q qVar3 = (q) obj2;
                    if (!qVar3.l() && in.swiggy.android.listingkit.e.x(qVar3.f7554a, qVar.f7554a) && qVar3.f7556d) {
                        break;
                    }
                    i4++;
                }
                q qVar4 = (q) obj2;
                if (qVar4 != null && qVar4.b - qVar.b < g0Var2.g().b()) {
                    i3 = 2;
                    if (jVar.f7546c != 2) {
                        if (androidx.compose.ui.geometry.b.c(androidx.compose.ui.geometry.b.f(qVar4.f7555c, qVar.f7555c)) <= g0Var2.g().c()) {
                            this.f4738e = g0Var2;
                            this.b = qVar;
                            this.f4736c = pointerEventPass;
                            this.f4737d = i3;
                            objA2 = g0Var2.a(pointerEventPass, this);
                        }
                        PointerEventPass pointerEventPass2 = PointerEventPass.Initial;
                        this.f4738e = g0Var3;
                        this.b = qVar2;
                        obj3 = null;
                        this.f4736c = null;
                        this.f4737d = 3;
                        objA3 = g0Var3.a(pointerEventPass2, this);
                    } else {
                        qVar4 = null;
                    }
                } else {
                    qVar4 = null;
                }
                if (qVar4 == null) {
                    return Unit.f87273a;
                }
                if (!dVar.r) {
                    p pVarC = dVar.f7911a;
                    androidx.compose.runtime.collection.c cVar = null;
                    while (true) {
                        if (pVarC == null) {
                            if (!dVar.f7911a.n) {
                                androidx.compose.ui.internal.a.c("visitChildren called on an unattached node");
                            }
                            androidx.compose.runtime.collection.c cVar2 = new androidx.compose.runtime.collection.c(new p[16]);
                            p pVar = dVar.f7911a;
                            p pVar2 = pVar.f7915f;
                            if (pVar2 == null) {
                                k.a(cVar2, pVar);
                            } else {
                                cVar2.b(pVar2);
                            }
                            loop4: while (true) {
                                int i5 = cVar2.f6311c;
                                if (i5 == 0) {
                                    break;
                                }
                                p pVarC2 = (p) cVar2.k(i5 - 1);
                                if ((pVarC2.f7913d & 1024) == 0) {
                                    k.a(cVar2, pVarC2);
                                } else {
                                    while (true) {
                                        if (pVarC2 == null) {
                                            continue;
                                        } else if ((pVarC2.f7912c & 1024) != 0) {
                                            androidx.compose.runtime.collection.c cVar3 = null;
                                            while (true) {
                                                if (pVarC2 == null) {
                                                    continue;
                                                } else {
                                                    if (pVarC2 instanceof z) {
                                                        ((z) pVarC2).h1(7);
                                                        break;
                                                    }
                                                    if ((pVarC2.f7912c & 1024) == 0 || !(pVarC2 instanceof androidx.compose.ui.node.j)) {
                                                        pVarC2 = k.c(cVar3);
                                                    } else {
                                                        int i6 = 0;
                                                        for (p pVar3 = ((androidx.compose.ui.node.j) pVarC2).p; pVar3 != null; pVar3 = pVar3.f7915f) {
                                                            if ((pVar3.f7912c & 1024) != 0) {
                                                                i6++;
                                                                if (i6 == 1) {
                                                                    pVarC2 = pVar3;
                                                                } else {
                                                                    if (cVar3 == null) {
                                                                        cVar3 = new androidx.compose.runtime.collection.c(new p[16]);
                                                                    }
                                                                    if (pVarC2 != null) {
                                                                        cVar3.b(pVarC2);
                                                                        pVarC2 = null;
                                                                    }
                                                                    cVar3.b(pVar3);
                                                                }
                                                            }
                                                        }
                                                        if (i6 != 1) {
                                                            pVarC2 = k.c(cVar3);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            pVarC2 = pVarC2.f7915f;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (pVarC instanceof z) {
                                ((z) pVarC).h1(7);
                                break;
                            }
                            if ((pVarC.f7912c & 1024) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                                int i7 = 0;
                                for (p pVar4 = ((androidx.compose.ui.node.j) pVarC).p; pVar4 != null; pVar4 = pVar4.f7915f) {
                                    if ((pVar4.f7912c & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            pVarC = pVar4;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new androidx.compose.runtime.collection.c(new p[16]);
                                            }
                                            if (pVarC != null) {
                                                cVar.b(pVarC);
                                                pVarC = null;
                                            }
                                            cVar.b(pVar4);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            pVarC = k.c(cVar);
                        }
                    }
                }
                dVar.q.invoke();
                qVar4.a();
                qVar2 = qVar;
                g0Var3 = g0Var2;
                PointerEventPass pointerEventPass3 = PointerEventPass.Initial;
                this.f4738e = g0Var3;
                this.b = qVar2;
                obj3 = null;
                this.f4736c = null;
                this.f4737d = 3;
                objA3 = g0Var3.a(pointerEventPass3, this);
            } else {
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qVar2 = this.b;
                g0Var3 = (g0) this.f4738e;
                l.b(obj);
                obj3 = null;
                objA3 = obj;
            }
            List list2 = ((j) objA3).f7545a;
            int size2 = list2.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size2) {
                    obj4 = obj3;
                    break;
                }
                obj4 = list2.get(i8);
                q qVar5 = (q) obj4;
                if (!qVar5.l() && in.swiggy.android.listingkit.e.x(qVar5.f7554a, qVar2.f7554a) && qVar5.f7556d) {
                    break;
                }
                i8++;
            }
            q qVar6 = (q) obj4;
            if (qVar6 == null) {
                return Unit.f87273a;
            }
            qVar6.a();
            PointerEventPass pointerEventPass4 = PointerEventPass.Initial;
            this.f4738e = g0Var3;
            this.b = qVar2;
            obj3 = null;
            this.f4736c = null;
            this.f4737d = 3;
            objA3 = g0Var3.a(pointerEventPass4, this);
        } else {
            l.b(obj);
            g0Var = (g0) this.f4738e;
            PointerEventPass pointerEventPass5 = PointerEventPass.Initial;
            this.f4738e = g0Var;
            this.f4737d = 1;
            objA = k1.a(g0Var, true, pointerEventPass5, this);
        }
        qVar = (q) objA;
        int i9 = qVar.f7561i;
        long j2 = qVar.f7555c;
        if (i9 != 3 && i9 != 4) {
            return Unit.f87273a;
        }
        int i10 = (int) (j2 >> 32);
        if (Float.intBitsToFloat(i10) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat(i10) >= ((int) (g0Var.f7534f.x >> 32))) {
            z = false;
        } else {
            int i11 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i11) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat(i11) >= ((int) (4294967295L & g0Var.f7534f.x))) {
                z = false;
            } else {
                z = true;
            }
        }
        PointerEventPass pointerEventPass6 = (dVar.r || z) ? PointerEventPass.Initial : PointerEventPass.Main;
        g0Var2 = g0Var;
        pointerEventPass = pointerEventPass6;
        this.f4738e = g0Var2;
        this.b = qVar;
        this.f4736c = pointerEventPass;
        this.f4737d = i3;
        objA2 = g0Var2.a(pointerEventPass, this);
    }
}
