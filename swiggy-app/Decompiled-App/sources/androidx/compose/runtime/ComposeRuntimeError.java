package androidx.compose.runtime;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/ComposeRuntimeError;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ComposeRuntimeError extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6221a;

    public ComposeRuntimeError(String str) {
        this.f6221a = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f6221a;
    }
}
