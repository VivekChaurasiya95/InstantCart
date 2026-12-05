package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/internal/k;", "Landroid/content/res/Resources;", "invoke", "(Landroidx/compose/runtime/internal/k;)Landroid/content/res/Resources;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
public final class AndroidCompositionLocals_androidKt$LocalResources$1 extends Lambda implements Function1<androidx.compose.runtime.internal.k, Resources> {
    public static final AndroidCompositionLocals_androidKt$LocalResources$1 b = new AndroidCompositionLocals_androidKt$LocalResources$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) obj;
        androidx.compose.runtime.x xVar = AndroidCompositionLocals_androidKt.f7932a;
        kVar.getClass();
        androidx.compose.runtime.t.u(kVar, xVar);
        return ((Context) androidx.compose.runtime.t.u(kVar, AndroidCompositionLocals_androidKt.b)).getResources();
    }
}
