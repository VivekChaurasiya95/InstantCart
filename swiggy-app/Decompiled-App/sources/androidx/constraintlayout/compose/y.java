package androidx.constraintlayout.compose;

import androidx.compose.ui.semantics.a0;
import androidx.compose.ui.semantics.b0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ kotlin.reflect.k[] f8962a;
    public static final a0 b;

    static {
        kotlin.jvm.internal.r rVar = kotlin.jvm.internal.q.f87457a;
        rVar.getClass();
        kotlin.jvm.internal.p pVar = new kotlin.jvm.internal.p(y.class, "compose_release");
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CallableReference.NO_RECEIVER, pVar.d(), "designInfoProvider", "getDesignInfoProvider(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/constraintlayout/compose/DesignInfoProvider;", !(pVar instanceof kotlin.reflect.c) ? 1 : 0);
        rVar.getClass();
        f8962a = new kotlin.reflect.k[]{mutablePropertyReference1Impl};
        b = new a0("DesignInfoProvider");
    }

    public static final void a(b0 b0Var, w wVar) {
        b0Var.getClass();
        kotlin.reflect.k kVar = f8962a[0];
        a0 a0Var = b;
        a0Var.getClass();
        b0Var.a(a0Var, wVar);
    }
}
