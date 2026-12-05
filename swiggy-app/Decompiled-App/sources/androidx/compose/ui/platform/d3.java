package androidx.compose.ui.platform;

import android.os.Looper;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d3 implements androidx.compose.runtime.p, LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f8024a;
    public final androidx.compose.runtime.s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lifecycle f8026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function2 f8027e = d1.f8018a;

    public d3(u uVar, androidx.compose.runtime.s sVar) {
        this.f8024a = uVar;
        this.b = sVar;
    }

    @Override // androidx.compose.runtime.p
    public final void b(final Function2 function2) {
        this.f8024a.setOnReadyForComposition(new Function1<g1, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                final g1 g1Var = (g1) obj;
                final d3 d3Var = this.b;
                if (!d3Var.f8025c) {
                    LifecycleOwner lifecycleOwner = g1Var.f8042c;
                    View view = g1Var.f8041a;
                    Lifecycle lifecycle = lifecycleOwner.getLifecycle();
                    final Function2 function3 = function2;
                    d3Var.f8027e = function3;
                    if (d3Var.f8026d == null) {
                        if (Intrinsics.e(Looper.myLooper(), view.getHandler().getLooper())) {
                            d3Var.f8026d = lifecycle;
                            lifecycle.addObserver(d3Var);
                        } else {
                            view.post(new androidx.activity.d(1, d3Var, lifecycle));
                        }
                    } else if (lifecycle.getState().isAtLeast(Lifecycle.State.CREATED)) {
                        d3Var.b.b(new androidx.compose.runtime.internal.f(new Function2<androidx.compose.runtime.m, Integer, Unit>() { // from class: androidx.compose.ui.platform.WrappedComposition$setContent$1.2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                             */
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                                int iIntValue = ((Number) obj3).intValue();
                                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    d3 d3Var2 = d3Var;
                                    u uVar = d3Var2.f8024a;
                                    boolean zI = i0Var.i(d3Var2);
                                    Object objU = i0Var.U();
                                    androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                                    if (zI || objU == w0Var) {
                                        objU = new WrappedComposition$setContent$1$2$1$1(d3Var2, null);
                                        i0Var.t0(objU);
                                    }
                                    androidx.compose.runtime.j.g(i0Var, uVar, (Function2) objU);
                                    boolean zI2 = i0Var.i(d3Var2);
                                    Object objU2 = i0Var.U();
                                    if (zI2 || objU2 == w0Var) {
                                        objU2 = new WrappedComposition$setContent$1$2$2$1(d3Var2, null);
                                        i0Var.t0(objU2);
                                    }
                                    androidx.compose.runtime.j.g(i0Var, uVar, (Function2) objU2);
                                    g1Var.a(uVar, function3, i0Var, 0);
                                } else {
                                    i0Var.c0();
                                }
                                return Unit.f87273a;
                            }
                        }, true, -1723985096));
                    }
                }
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.runtime.p
    public final void dispose() {
        if (!this.f8025c) {
            this.f8025c = true;
            this.f8024a.getView().setTag(androidx.compose.ui.s.wrapped_composition_tag, null);
            Lifecycle lifecycle = this.f8026d;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
            this.f8026d = null;
        }
        this.b.dispose();
    }

    @Override // androidx.compose.runtime.p
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            dispose();
        } else {
            if (event != Lifecycle.Event.ON_CREATE || this.f8025c) {
                return;
            }
            b(this.f8027e);
        }
    }
}
