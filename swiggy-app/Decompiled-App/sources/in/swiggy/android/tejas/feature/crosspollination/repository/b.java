package in.swiggy.android.tejas.feature.crosspollination.repository;

import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements a {

    @NotNull
    private final in.swiggy.android.tejas.feature.crosspollination.a engagementUpdateApi;

    public b(in.swiggy.android.tejas.feature.crosspollination.a aVar) {
        this.engagementUpdateApi = aVar;
    }

    public final f0 b(String str, String str2, String str3, String str4) {
        str.getClass();
        str4.getClass();
        return new f0(new EngagementUpdateRepositoryImpl$updateEngagement$1(this, str, str2, str3, str4, null));
    }
}
