package in.swiggy.android.tejas.im.userPrefrence;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    @NotNull
    private final IUserPreferenceApi api;

    public k(IUserPreferenceApi iUserPreferenceApi) {
        this.api = iUserPreferenceApi;
    }

    public final Object a(l lVar, ContinuationImpl continuationImpl) {
        return this.api.updateUserPreferences(lVar, continuationImpl);
    }
}
