package com.fingerprintjs.android.fingerprint.info_providers;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/g;", "invoke", "()Lcom/fingerprintjs/android/fingerprint/info_providers/g;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class CpuInfoProviderImpl$cpuInfoV2$1 extends Lambda implements Function0<g> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return com.fingerprintjs.android.fingerprint.tools.parsers.a.a(kotlin.io.k.a(new File("/proc/cpuinfo")));
    }
}
