package in.juspay.airborne.ota;

import com.amazon.identity.auth.device.authorization.RegionUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lin/juspay/airborne/ota/UpdateResult;", "", "Error", RegionUtil.REGION_STRING_NA, "Ok", "PackageUpdateTimeout", "ReleaseConfigFetchTimeout", "Lin/juspay/airborne/ota/UpdateResult$Error;", "Lin/juspay/airborne/ota/UpdateResult$NA;", "Lin/juspay/airborne/ota/UpdateResult$Ok;", "Lin/juspay/airborne/ota/UpdateResult$PackageUpdateTimeout;", "Lin/juspay/airborne/ota/UpdateResult$ReleaseConfigFetchTimeout;", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface UpdateResult {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lin/juspay/airborne/ota/UpdateResult$Error;", "Lin/juspay/airborne/ota/UpdateResult;", "RCFetchError", "Unknown", "Lin/juspay/airborne/ota/UpdateResult$Error$RCFetchError;", "Lin/juspay/airborne/ota/UpdateResult$Error$Unknown;", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public interface Error extends UpdateResult {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/airborne/ota/UpdateResult$Error$RCFetchError;", "Lin/juspay/airborne/ota/UpdateResult$Error;", "()V", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class RCFetchError implements Error {

            @NotNull
            public static final RCFetchError INSTANCE = new RCFetchError();

            private RCFetchError() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/airborne/ota/UpdateResult$Error$Unknown;", "Lin/juspay/airborne/ota/UpdateResult$Error;", "()V", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Unknown implements Error {

            @NotNull
            public static final Unknown INSTANCE = new Unknown();

            private Unknown() {
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/airborne/ota/UpdateResult$NA;", "Lin/juspay/airborne/ota/UpdateResult;", "()V", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class NA implements UpdateResult {

        @NotNull
        public static final NA INSTANCE = new NA();

        private NA() {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/juspay/airborne/ota/UpdateResult$Ok;", "Lin/juspay/airborne/ota/UpdateResult;", "releaseConfig", "Lin/juspay/airborne/ota/ReleaseConfig;", "(Lin/juspay/airborne/ota/ReleaseConfig;)V", "getReleaseConfig", "()Lin/juspay/airborne/ota/ReleaseConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Ok implements UpdateResult {

        @NotNull
        private final ReleaseConfig releaseConfig;

        public Ok(@NotNull ReleaseConfig releaseConfig) {
            releaseConfig.getClass();
            this.releaseConfig = releaseConfig;
        }

        public static /* synthetic */ Ok copy$default(Ok ok, ReleaseConfig releaseConfig, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                releaseConfig = ok.releaseConfig;
            }
            return ok.copy(releaseConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReleaseConfig getReleaseConfig() {
            return this.releaseConfig;
        }

        @NotNull
        public final Ok copy(@NotNull ReleaseConfig releaseConfig) {
            releaseConfig.getClass();
            return new Ok(releaseConfig);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Ok) && Intrinsics.e(this.releaseConfig, ((Ok) other).releaseConfig);
        }

        @NotNull
        public final ReleaseConfig getReleaseConfig() {
            return this.releaseConfig;
        }

        public int hashCode() {
            return this.releaseConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "Ok(releaseConfig=" + this.releaseConfig + ')';
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/juspay/airborne/ota/UpdateResult$PackageUpdateTimeout;", "Lin/juspay/airborne/ota/UpdateResult;", "releaseConfig", "Lin/juspay/airborne/ota/ReleaseConfig;", "(Lin/juspay/airborne/ota/ReleaseConfig;)V", "getReleaseConfig", "()Lin/juspay/airborne/ota/ReleaseConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PackageUpdateTimeout implements UpdateResult {
        private final ReleaseConfig releaseConfig;

        public PackageUpdateTimeout(ReleaseConfig releaseConfig) {
            this.releaseConfig = releaseConfig;
        }

        public static /* synthetic */ PackageUpdateTimeout copy$default(PackageUpdateTimeout packageUpdateTimeout, ReleaseConfig releaseConfig, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                releaseConfig = packageUpdateTimeout.releaseConfig;
            }
            return packageUpdateTimeout.copy(releaseConfig);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReleaseConfig getReleaseConfig() {
            return this.releaseConfig;
        }

        @NotNull
        public final PackageUpdateTimeout copy(ReleaseConfig releaseConfig) {
            return new PackageUpdateTimeout(releaseConfig);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageUpdateTimeout) && Intrinsics.e(this.releaseConfig, ((PackageUpdateTimeout) other).releaseConfig);
        }

        public final ReleaseConfig getReleaseConfig() {
            return this.releaseConfig;
        }

        public int hashCode() {
            ReleaseConfig releaseConfig = this.releaseConfig;
            if (releaseConfig == null) {
                return 0;
            }
            return releaseConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageUpdateTimeout(releaseConfig=" + this.releaseConfig + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lin/juspay/airborne/ota/UpdateResult$ReleaseConfigFetchTimeout;", "Lin/juspay/airborne/ota/UpdateResult;", "()V", "airborne_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ReleaseConfigFetchTimeout implements UpdateResult {

        @NotNull
        public static final ReleaseConfigFetchTimeout INSTANCE = new ReleaseConfigFetchTimeout();

        private ReleaseConfigFetchTimeout() {
        }
    }
}
