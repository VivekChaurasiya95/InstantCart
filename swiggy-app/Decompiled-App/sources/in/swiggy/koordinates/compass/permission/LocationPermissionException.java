package in.swiggy.koordinates.compass.permission;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/koordinates/compass/permission/LocationPermissionException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "compass"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LocationPermissionException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85013a = "Location Permissions Not Granted.";

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f85013a;
    }
}
