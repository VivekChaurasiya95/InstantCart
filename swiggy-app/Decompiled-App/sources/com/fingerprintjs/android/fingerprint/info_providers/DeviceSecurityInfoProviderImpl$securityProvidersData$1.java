package com.fingerprintjs.android.fingerprint.info_providers;

import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Lkotlin/Pair;", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DeviceSecurityInfoProviderImpl$securityProvidersData$1 extends Lambda implements Function0<List<? extends Pair<? extends String, ? extends String>>> {
    public static final DeviceSecurityInfoProviderImpl$securityProvidersData$1 b = new DeviceSecurityInfoProviderImpl$securityProvidersData$1(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Provider[] providers = Security.getProviders();
        providers.getClass();
        ArrayList arrayList = new ArrayList(providers.length);
        for (Provider provider : providers) {
            provider.getClass();
            String name = provider.getName();
            name.getClass();
            String info = provider.getInfo();
            if (info == null) {
                info = "";
            }
            arrayList.add(new Pair(name, info));
        }
        return arrayList;
    }
}
