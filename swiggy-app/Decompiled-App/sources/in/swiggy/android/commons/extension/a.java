package in.swiggy.android.commons.extension;

import androidx.compose.material.b2;
import androidx.lifecycle.LifecycleCoroutineScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f31881a;
    public final /* synthetic */ LifecycleCoroutineScope b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f31882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f31883d;

    public /* synthetic */ a(Ref$ObjectRef ref$ObjectRef, LifecycleCoroutineScope lifecycleCoroutineScope, long j2, b2 b2Var) {
        this.f31881a = ref$ObjectRef;
        this.b = lifecycleCoroutineScope;
        this.f31882c = j2;
        this.f31883d = b2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Ref$ObjectRef ref$ObjectRef = this.f31881a;
        g1 g1Var = (g1) ref$ObjectRef.f87429a;
        if (g1Var != null) {
            g1Var.e(null);
        }
        ref$ObjectRef.f87429a = n.w(this.b, null, null, new KotlinExtensionsKt$debounce$1$1(this.f31882c, this.f31883d, obj, null), 3);
        return Unit.f87273a;
    }
}
