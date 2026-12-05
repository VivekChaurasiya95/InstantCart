package in.juspay.hyperutil.constants;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lin/juspay/hyperutil/constants/OTAConstants;", "", "()V", "ATTR_HASH_IN_DISK", "", "DECRYPTED_JSA_EXT", "OTA_BUILD_ID", "hyper-util_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OTAConstants {

    @NotNull
    public static final String ATTR_HASH_IN_DISK = "hashInDisk";

    @NotNull
    public static final String DECRYPTED_JSA_EXT = ".jsajs";

    @NotNull
    public static final OTAConstants INSTANCE = new OTAConstants();

    @NotNull
    public static final String OTA_BUILD_ID = "jp_hyper_ota_build_id";

    private OTAConstants() {
    }
}
