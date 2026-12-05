package in.swiggy.android.tejas.feature.userConsent.repository;

import in.swiggy.android.commons.utils.f;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.userConsent.api.IUserConsentResultApi;
import in.swiggy.android.tejas.feature.userConsent.api.b;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final IUserConsentResultApi api;

    @NotNull
    private final c getUserConsentDetailsTransformer;

    @NotNull
    private final c updateUserConsentDetailsTransformer;

    public a(b bVar, in.swiggy.android.tejas.feature.userConsent.transformer.b bVar2, in.swiggy.android.tejas.feature.userConsent.transformer.c cVar) {
        this.api = bVar;
        this.getUserConsentDetailsTransformer = bVar2;
        this.updateUserConsentDetailsTransformer = cVar;
    }

    public final g d() {
        return i.n(new n(new f0(new UserConsentRepository$getUserConsentDetails$1(this, null)), new UserConsentRepository$getUserConsentDetails$2(3, null), 1), f.b().R0());
    }

    public final g e(boolean z) {
        return i.n(new n(new f0(new UserConsentRepository$updateUserConsentDetails$1(this, z, null)), new UserConsentRepository$updateUserConsentDetails$2(3, null), 1), f.b().R0());
    }
}
