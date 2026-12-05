package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class g3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f8053a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    public static final d3 a(a aVar, g1 g1Var, androidx.compose.runtime.internal.f fVar) {
        u uVar;
        d3 d3Var;
        if (n1.f8100a.compareAndSet(false, true)) {
            final kotlinx.coroutines.channels.b bVarA = kotlinx.coroutines.channels.l.a(1, 6, null);
            kotlinx.coroutines.n.w(kotlinx.coroutines.n.a((CoroutineContext) m0.f8084k.getF87262a()), null, null, new GlobalSnapshotManager$ensureStarted$1(bVarA, null), 3);
            Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    if (n1.b.compareAndSet(false, true)) {
                        bVarA.g(Unit.f87273a);
                    }
                    return Unit.f87273a;
                }
            };
            synchronized (androidx.compose.runtime.snapshots.m.f6749c) {
                androidx.compose.runtime.snapshots.m.f6755i = CollectionsKt.k0(function1, androidx.compose.runtime.snapshots.m.f6755i);
            }
            androidx.compose.runtime.snapshots.m.a();
        }
        if (aVar.getChildCount() > 0) {
            View childAt = aVar.getChildAt(0);
            uVar = childAt instanceof u ? (u) childAt : null;
            if (uVar != null) {
                uVar.setComposeViewContext(g1Var);
            }
            if (uVar == null) {
                uVar = new u(aVar.getContext(), g1Var);
                aVar.addView(uVar.getView(), f8053a);
            }
            uVar.setComposeViewContext(g1Var);
            if (aVar.getComposeViewContext$ui() != null) {
                g1Var.c();
                uVar.setComposeViewContextIncrementedDuringInit$ui(true);
            }
            Function1 function2 = t1.f8133a;
            Object tag = uVar.getTag(androidx.compose.ui.s.wrapped_composition_tag);
            d3Var = tag instanceof d3 ? (d3) tag : null;
            if (d3Var == null) {
                d3Var = new d3(uVar, new androidx.compose.runtime.s(g1Var.b, new androidx.compose.ui.node.c2(uVar.getRoot())));
                uVar.setTag(androidx.compose.ui.s.wrapped_composition_tag, d3Var);
            }
            d3Var.b(fVar);
            uVar.setFrameEndScheduler$ui(new f3(g1Var.b));
            return d3Var;
        }
        aVar.removeAllViews();
        uVar = null;
        if (uVar == null) {
            uVar = new u(aVar.getContext(), g1Var);
            aVar.addView(uVar.getView(), f8053a);
        }
        uVar.setComposeViewContext(g1Var);
        if (aVar.getComposeViewContext$ui() != null) {
            g1Var.c();
            uVar.setComposeViewContextIncrementedDuringInit$ui(true);
        }
        Function1 function3 = t1.f8133a;
        Object tag2 = uVar.getTag(androidx.compose.ui.s.wrapped_composition_tag);
        if (tag2 instanceof d3) {
        }
        if (d3Var == null) {
            d3Var = new d3(uVar, new androidx.compose.runtime.s(g1Var.b, new androidx.compose.ui.node.c2(uVar.getRoot())));
            uVar.setTag(androidx.compose.ui.s.wrapped_composition_tag, d3Var);
        }
        d3Var.b(fVar);
        uVar.setFrameEndScheduler$ui(new f3(g1Var.b));
        return d3Var;
    }
}
