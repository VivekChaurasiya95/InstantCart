package androidx.compose.ui.platform;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes.dex */
public final class n2 implements o2, androidx.compose.ui.text.font.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n2 f8101a = new n2();
    public static final x2 b = new x2();

    @Override // androidx.compose.ui.platform.o2
    public Function0 a(final a aVar) {
        if (!aVar.isAttachedToWindow()) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            final m2 m2Var = new m2(0, aVar, ref$ObjectRef);
            aVar.addOnAttachStateChangeListener(m2Var);
            ref$ObjectRef.f87429a = new Function0<Unit>() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    aVar.removeOnAttachStateChangeListener(m2Var);
                    return Unit.f87273a;
                }
            };
            return new Function0<Unit>() { // from class: androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ((Function0) ref$ObjectRef.f87429a).invoke();
                    return Unit.f87273a;
                }
            };
        }
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(aVar);
        if (lifecycleOwner != null) {
            return q2.a(aVar, lifecycleOwner.getLifecycle());
        }
        androidx.compose.ui.internal.a.d("View tree for " + aVar + " has no ViewTreeLifecycleOwner");
        androidx.work.impl.model.p.e();
        return null;
    }
}
