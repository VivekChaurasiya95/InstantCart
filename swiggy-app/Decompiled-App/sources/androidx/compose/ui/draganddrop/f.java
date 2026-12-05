package androidx.compose.ui.draganddrop;

import androidx.compose.ui.node.TraversableNode$Companion$TraverseDescendantsAction;
import androidx.compose.ui.node.b2;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.v;
import androidx.compose.ui.p;
import in.swiggy.android.menu.header.s;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p implements b2, v {
    public f o;
    public f p;
    public long q;

    @Override // androidx.compose.ui.p
    public final void T0() {
        this.p = null;
        this.o = null;
    }

    @Override // androidx.compose.ui.node.v, androidx.compose.ui.node.x0
    public final void a(long j2) {
        this.q = j2;
    }

    public final boolean a1(f.b bVar) {
        f fVar = this.o;
        if (fVar != null) {
            return fVar.a1(bVar);
        }
        f fVar2 = this.p;
        if (fVar2 != null) {
            return fVar2.a1(bVar);
        }
        return false;
    }

    public final void b1(f.b bVar) {
        f fVar = this.p;
        if (fVar != null) {
            fVar.b1(bVar);
            return;
        }
        f fVar2 = this.o;
        if (fVar2 != null) {
            fVar2.b1(bVar);
        }
    }

    public final void c1(f.b bVar) {
        f fVar = this.p;
        if (fVar != null) {
            fVar.c1(bVar);
        }
        f fVar2 = this.o;
        if (fVar2 != null) {
            fVar2.c1(bVar);
        }
        this.o = null;
    }

    public final void d1(final f.b bVar) {
        b2 b2Var;
        f fVar;
        f fVar2 = this.o;
        if (fVar2 == null || !com.facebook.appevents.ml.g.j(fVar2, s.s(bVar))) {
            if (this.f7911a.n) {
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                k.o(this, new Function1<f, TraversableNode$Companion$TraverseDescendantsAction>() { // from class: androidx.compose.ui.draganddrop.DragAndDropNode$onMoved$$inlined$firstDescendantOrNull$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        b2 b2Var2 = (b2) obj;
                        f fVar3 = (f) b2Var2;
                        if (!((b) k.k(this).getDragAndDropManager()).b.contains(fVar3) || !com.facebook.appevents.ml.g.j(fVar3, s.s(bVar))) {
                            return TraversableNode$Companion$TraverseDescendantsAction.ContinueTraversal;
                        }
                        ref$ObjectRef.f87429a = b2Var2;
                        return TraversableNode$Companion$TraverseDescendantsAction.CancelTraversal;
                    }
                });
                b2Var = (b2) ref$ObjectRef.f87429a;
            } else {
                b2Var = null;
            }
            fVar = (f) b2Var;
        } else {
            fVar = fVar2;
        }
        if (fVar != null && fVar2 == null) {
            com.facebook.appevents.ml.g.k(fVar, bVar);
            f fVar3 = this.p;
            if (fVar3 != null) {
                fVar3.c1(bVar);
            }
        } else if (fVar == null && fVar2 != null) {
            f fVar4 = this.p;
            if (fVar4 != null) {
                com.facebook.appevents.ml.g.k(fVar4, bVar);
            }
            fVar2.c1(bVar);
        } else if (!Intrinsics.e(fVar, fVar2)) {
            if (fVar != null) {
                com.facebook.appevents.ml.g.k(fVar, bVar);
            }
            if (fVar2 != null) {
                fVar2.c1(bVar);
            }
        } else if (fVar != null) {
            fVar.d1(bVar);
        } else {
            f fVar5 = this.p;
            if (fVar5 != null) {
                fVar5.d1(bVar);
            }
        }
        this.o = fVar;
    }

    public final void e1(f.b bVar) {
        f fVar = this.p;
        if (fVar != null) {
            fVar.e1(bVar);
            return;
        }
        f fVar2 = this.o;
        if (fVar2 != null) {
            fVar2.e1(bVar);
        }
    }

    @Override // androidx.compose.ui.node.b2
    public final Object m() {
        return e.f6919a;
    }
}
