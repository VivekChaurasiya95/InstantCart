package in.swiggy.android.tejas.feature.appBlocking;

import com.swiggy.tns.duplix.v1.WhitelistClonedUserRequest;
import in.swiggy.android.tejas.coroutineUtils.e;
import kotlinx.coroutines.flow.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends e {

    @NotNull
    private final c repository;

    public d(c cVar) {
        super(0);
        this.repository = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        WhitelistClonedUserRequest whitelistClonedUserRequest = (WhitelistClonedUserRequest) obj;
        whitelistClonedUserRequest.getClass();
        return this.repository.a(whitelistClonedUserRequest);
    }
}
