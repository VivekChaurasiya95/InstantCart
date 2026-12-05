package androidx.compose.ui.platform;

import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/v1;", "Landroidx/lifecycle/LifecycleOwner;", "getLocalLifecycleOwner", "()Landroidx/compose/runtime/v1;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui"}, k = 2, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.x f7932a = new androidx.compose.runtime.x(AndroidCompositionLocals_androidKt$LocalConfiguration$1.b);
    public static final androidx.compose.runtime.z2 b = new androidx.compose.runtime.z2(AndroidCompositionLocals_androidKt$LocalContext$1.b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.x f7933c = new androidx.compose.runtime.x(AndroidCompositionLocals_androidKt$LocalResources$1.b);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f7934d = new androidx.compose.runtime.z2(AndroidCompositionLocals_androidKt$LocalImageVectorCache$1.b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f7935e = new androidx.compose.runtime.z2(AndroidCompositionLocals_androidKt$LocalResourceIdCache$1.b);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f7936f = new androidx.compose.runtime.z2(AndroidCompositionLocals_androidKt$LocalView$1.b);

    public static final void a(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final androidx.compose.runtime.z2 b() {
        return b;
    }

    @NotNull
    public static final androidx.compose.runtime.v1 getLocalLifecycleOwner() {
        return LocalLifecycleOwnerKt.getLocalLifecycleOwner();
    }
}
