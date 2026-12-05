package androidx.lifecycle.compose;

import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.y2;
import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/Lifecycle;", "Landroidx/compose/runtime/y2;", "Landroidx/lifecycle/Lifecycle$State;", "currentStateAsState", "(Landroidx/lifecycle/Lifecycle;Landroidx/compose/runtime/m;I)Landroidx/compose/runtime/y2;", "lifecycle-runtime-compose"}, k = 2, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LifecycleExtKt {
    @NotNull
    public static final y2 currentStateAsState(@NotNull Lifecycle lifecycle, m mVar, int i2) {
        return t.d(lifecycle.getCurrentStateFlow(), mVar, 0);
    }
}
