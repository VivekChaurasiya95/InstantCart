package com.fingerprintjs.android.fingerprint.tools.threading.safe;

import androidx.camera.camera2.internal.l;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.apache.commons.io.FilenameUtils;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lcom/fingerprintjs/android/fingerprint/tools/threading/safe/ExecutionTimeoutException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "fingerprint_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ExecutionTimeoutException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f16466a;

    public ExecutionTimeoutException(TimeoutException timeoutException, List list) {
        super(timeoutException);
        this.f16466a = list;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb = new StringBuilder("The execution took too long to complete. Original exception: ");
        sb.append(getCause());
        sb.append(", execution thread stacktrace: ");
        List list = this.f16466a;
        return l.t(sb, list != null ? CollectionsKt.b0(list, null, null, null, ExecutionTimeoutException$message$1.b, 31) : null, FilenameUtils.EXTENSION_SEPARATOR);
    }
}
