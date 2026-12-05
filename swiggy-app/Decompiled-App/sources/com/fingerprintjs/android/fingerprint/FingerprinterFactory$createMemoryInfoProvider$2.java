package com.fingerprintjs.android.fingerprint;

import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/StatFs;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FingerprinterFactory$createMemoryInfoProvider$2 extends Lambda implements Function0<StatFs> {
    public static final FingerprinterFactory$createMemoryInfoProvider$2 b = new FingerprinterFactory$createMemoryInfoProvider$2(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        File rootDirectory = Environment.getRootDirectory();
        rootDirectory.getClass();
        String absolutePath = rootDirectory.getAbsolutePath();
        absolutePath.getClass();
        return new StatFs(absolutePath);
    }
}
