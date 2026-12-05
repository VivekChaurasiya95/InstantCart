package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.node.a2;
import androidx.compose.ui.node.b2;
import androidx.compose.ui.node.t1;
import androidx.compose.ui.node.z1;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends androidx.compose.ui.p implements b2, t1, androidx.compose.ui.node.h {
    public androidx.compose.ui.node.n o;
    public a p;
    public boolean q;

    public d(a aVar, androidx.compose.ui.node.n nVar) {
        this.o = nVar;
        this.p = aVar;
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        e1();
    }

    @Override // androidx.compose.ui.node.t1
    public final long Z() {
        androidx.compose.ui.node.n nVar = this.o;
        if (nVar != null) {
            return nVar.a(androidx.compose.ui.node.k.j(this).z);
        }
        int i2 = a2.b;
        return z1.b();
    }

    public final void a1() {
        a aVar;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        androidx.compose.ui.node.k.m(this, new Function1<d, Boolean>(ref$ObjectRef) { // from class: androidx.compose.ui.input.pointer.HoverIconModifierNode$findOverridingAncestorNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((d) obj).getClass();
                return Boolean.TRUE;
            }
        });
        d dVar = (d) ref$ObjectRef.f87429a;
        if (dVar == null || (aVar = dVar.p) == null) {
            aVar = this.p;
        }
        b1(aVar);
    }

    public abstract void b1(n nVar);

    public final void c1() {
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.f87424a = true;
        androidx.compose.ui.node.k.o(this, new Function1<d, TraversableNode$Companion$TraverseDescendantsAction>() { // from class: androidx.compose.ui.input.pointer.HoverIconModifierNode$displayIconIfDescendantsDoNotHavePriority$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                if (!((d) obj).q) {
                    return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                }
                ref$BooleanRef.f87424a = false;
                return TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal;
            }
        });
        if (ref$BooleanRef.f87424a) {
            a1();
        }
    }

    public abstract boolean d1(int i2);

    public final void e1() {
        if (this.q) {
            this.q = false;
            if (this.n) {
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                androidx.compose.ui.node.k.m(this, new Function1<d, Boolean>() { // from class: androidx.compose.ui.input.pointer.HoverIconModifierNode$displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        d dVar = (d) obj;
                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                        Object obj2 = ref$ObjectRef2.f87429a;
                        if (obj2 == null && dVar.q) {
                            ref$ObjectRef2.f87429a = dVar;
                        } else if (obj2 != null) {
                            dVar.getClass();
                        }
                        return Boolean.TRUE;
                    }
                });
                d dVar = (d) ref$ObjectRef.f87429a;
                if (dVar != null) {
                    dVar.a1();
                } else {
                    b1(null);
                }
            }
        }
    }

    @Override // androidx.compose.ui.node.t1
    public final void k0() {
        e1();
    }

    @Override // androidx.compose.ui.node.t1
    public final void x(j jVar, PointerEventPass pointerEventPass, long j2) {
        if (pointerEventPass == PointerEventPass.Main) {
            List list = jVar.f7545a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (d1(((q) list.get(i2)).j())) {
                    int i3 = jVar.f7549f;
                    if (i3 == 4) {
                        this.q = true;
                        c1();
                        return;
                    } else {
                        if (i3 == 5) {
                            e1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
