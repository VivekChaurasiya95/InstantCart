package com.fingerprintjs.android.fingerprint.info_providers;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Integer;"}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CpuInfoProviderImpl$coresCount$1 extends Lambda implements Function0<Integer> {
    public static final CpuInfoProviderImpl$coresCount$1 b = new CpuInfoProviderImpl$coresCount$1(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Runtime runtime = Runtime.getRuntime();
        runtime.getClass();
        return Integer.valueOf(runtime.availableProcessors());
    }
}
