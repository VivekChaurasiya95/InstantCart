package in.swiggy.android.tejas.feature.appBlocking;

import com.swiggy.tns.duplix.v1.WhitelistClonedUserRequest;
import in.swiggy.android.tejas.feature.appBlocking.api.IClonedAppWhiteListApi;
import in.swiggy.android.tejas.feature.appBlocking.api.IClonedAppWhitelistJsonApi;
import in.swiggy.android.tejas.r;
import kotlinx.coroutines.flow.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final IClonedAppWhitelistJsonApi api;

    public c(in.swiggy.android.commons.utils.a aVar, IClonedAppWhiteListApi iClonedAppWhiteListApi, IClonedAppWhitelistJsonApi iClonedAppWhitelistJsonApi) {
        aVar.getClass();
        this.api = iClonedAppWhitelistJsonApi;
    }

    public final n a(WhitelistClonedUserRequest whitelistClonedUserRequest) {
        whitelistClonedUserRequest.getClass();
        return r.d(r.INSTANCE, this.api.requestForWhiteList(whitelistClonedUserRequest), null, null, null, null, null, 126);
    }
}
