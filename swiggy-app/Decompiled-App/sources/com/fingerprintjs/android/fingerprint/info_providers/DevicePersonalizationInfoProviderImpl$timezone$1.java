package com.fingerprintjs.android.fingerprint.info_providers;

import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DevicePersonalizationInfoProviderImpl$timezone$1 extends Lambda implements Function0<String> {
    public static final DevicePersonalizationInfoProviderImpl$timezone$1 b = new DevicePersonalizationInfoProviderImpl$timezone$1(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TimeZone timeZone = TimeZone.getDefault();
        timeZone.getClass();
        String displayName = timeZone.getDisplayName();
        displayName.getClass();
        return displayName;
    }
}
