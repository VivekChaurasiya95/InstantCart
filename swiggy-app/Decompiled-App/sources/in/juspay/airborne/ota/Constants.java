package in.juspay.airborne.ota;

import kotlin.Metadata;
import kotlin.collections.EmptyList;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lin/juspay/airborne/ota/Constants;", "", "()V", "APP_DIR", "", "CONFIG_FILE_NAME", "DEFAULT_CONFIG", "Lin/juspay/airborne/ota/ReleaseConfig$Config;", "getDEFAULT_CONFIG", "()Lin/juspay/airborne/ota/ReleaseConfig$Config;", "DEFAULT_PKG", "Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;", "getDEFAULT_PKG", "()Lin/juspay/airborne/ota/ReleaseConfig$PackageManifest;", "DEFAULT_RESOURCES", "Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "getDEFAULT_RESOURCES", "()Lin/juspay/airborne/ota/ReleaseConfig$ResourceManifest;", "DEFAULT_VERSION", "PACKAGE_DIR_NAME", "PACKAGE_MANIFEST_FILE_NAME", "RC_VERSION_FILE_NAME", "RESOURCES_DIR_NAME", "RESOURCES_FILE_NAME", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Constants {

    @NotNull
    public static final String APP_DIR = "app";

    @NotNull
    public static final String CONFIG_FILE_NAME = "config.json";

    @NotNull
    private static final ReleaseConfig.PackageManifest DEFAULT_PKG;

    @NotNull
    private static final ReleaseConfig.ResourceManifest DEFAULT_RESOURCES;

    @NotNull
    public static final String DEFAULT_VERSION = "1";

    @NotNull
    public static final String PACKAGE_DIR_NAME = "package";

    @NotNull
    public static final String PACKAGE_MANIFEST_FILE_NAME = "pkg.json";

    @NotNull
    public static final String RC_VERSION_FILE_NAME = "rc_version.txt";

    @NotNull
    public static final String RESOURCES_DIR_NAME = "resources";

    @NotNull
    public static final String RESOURCES_FILE_NAME = "resources.json";

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    private static final ReleaseConfig.Config DEFAULT_CONFIG = new ReleaseConfig.Config("v000000", 3000, 7000, new JSONObject());

    static {
        JSONObject jSONObject = new JSONObject();
        EmptyList emptyList = EmptyList.f87280a;
        DEFAULT_PKG = new ReleaseConfig.PackageManifest("", "v000000", jSONObject, null, emptyList, emptyList);
        DEFAULT_RESOURCES = new ReleaseConfig.ResourceManifest(emptyList);
    }

    private Constants() {
    }

    @NotNull
    public final ReleaseConfig.Config getDEFAULT_CONFIG() {
        return DEFAULT_CONFIG;
    }

    @NotNull
    public final ReleaseConfig.PackageManifest getDEFAULT_PKG() {
        return DEFAULT_PKG;
    }

    @NotNull
    public final ReleaseConfig.ResourceManifest getDEFAULT_RESOURCES() {
        return DEFAULT_RESOURCES;
    }
}
