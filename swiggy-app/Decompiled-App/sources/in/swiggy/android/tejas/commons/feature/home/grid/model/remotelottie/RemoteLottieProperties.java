package in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieProperties;", "", "repeatCount", "", "repeatMode", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieRepeatMode;", "<init>", "(ILin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieRepeatMode;)V", "getRepeatCount", "()I", "getRepeatMode", "()Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieRepeatMode;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RemoteLottieProperties {
    private final int repeatCount;

    @NotNull
    private final RemoteLottieRepeatMode repeatMode;

    public RemoteLottieProperties(int i2, @NotNull RemoteLottieRepeatMode remoteLottieRepeatMode) {
        remoteLottieRepeatMode.getClass();
        this.repeatCount = i2;
        this.repeatMode = remoteLottieRepeatMode;
    }

    public static /* synthetic */ RemoteLottieProperties copy$default(RemoteLottieProperties remoteLottieProperties, int i2, RemoteLottieRepeatMode remoteLottieRepeatMode, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = remoteLottieProperties.repeatCount;
        }
        if ((i3 & 2) != 0) {
            remoteLottieRepeatMode = remoteLottieProperties.repeatMode;
        }
        return remoteLottieProperties.copy(i2, remoteLottieRepeatMode);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRepeatCount() {
        return this.repeatCount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RemoteLottieRepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    @NotNull
    public final RemoteLottieProperties copy(int repeatCount, @NotNull RemoteLottieRepeatMode repeatMode) {
        repeatMode.getClass();
        return new RemoteLottieProperties(repeatCount, repeatMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteLottieProperties)) {
            return false;
        }
        RemoteLottieProperties remoteLottieProperties = (RemoteLottieProperties) other;
        return this.repeatCount == remoteLottieProperties.repeatCount && this.repeatMode == remoteLottieProperties.repeatMode;
    }

    public final int getRepeatCount() {
        return this.repeatCount;
    }

    @NotNull
    public final RemoteLottieRepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public int hashCode() {
        return this.repeatMode.hashCode() + (Integer.hashCode(this.repeatCount) * 31);
    }

    @NotNull
    public String toString() {
        return "RemoteLottieProperties(repeatCount=" + this.repeatCount + ", repeatMode=" + this.repeatMode + ")";
    }
}
