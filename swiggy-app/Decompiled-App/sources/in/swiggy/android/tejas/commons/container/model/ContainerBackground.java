package in.swiggy.android.tejas.commons.container.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/container/model/ContainerBackground;", "", "lottieUrl", "", "imageUrl", "frequencyCapping", "", "imageToolTip", "Lin/swiggy/android/tejas/commons/container/model/ImageToolTip;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILin/swiggy/android/tejas/commons/container/model/ImageToolTip;)V", "getLottieUrl", "()Ljava/lang/String;", "getImageUrl", "getFrequencyCapping", "()I", "getImageToolTip", "()Lin/swiggy/android/tejas/commons/container/model/ImageToolTip;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerBackground {
    private final int frequencyCapping;
    private final ImageToolTip imageToolTip;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final String lottieUrl;

    public ContainerBackground(@NotNull String str, @NotNull String str2, int i2, ImageToolTip imageToolTip) {
        str.getClass();
        str2.getClass();
        this.lottieUrl = str;
        this.imageUrl = str2;
        this.frequencyCapping = i2;
        this.imageToolTip = imageToolTip;
    }

    public static /* synthetic */ ContainerBackground copy$default(ContainerBackground containerBackground, String str, String str2, int i2, ImageToolTip imageToolTip, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = containerBackground.lottieUrl;
        }
        if ((i3 & 2) != 0) {
            str2 = containerBackground.imageUrl;
        }
        if ((i3 & 4) != 0) {
            i2 = containerBackground.frequencyCapping;
        }
        if ((i3 & 8) != 0) {
            imageToolTip = containerBackground.imageToolTip;
        }
        return containerBackground.copy(str, str2, i2, imageToolTip);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ImageToolTip getImageToolTip() {
        return this.imageToolTip;
    }

    @NotNull
    public final ContainerBackground copy(@NotNull String lottieUrl, @NotNull String imageUrl, int frequencyCapping, ImageToolTip imageToolTip) {
        lottieUrl.getClass();
        imageUrl.getClass();
        return new ContainerBackground(lottieUrl, imageUrl, frequencyCapping, imageToolTip);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerBackground)) {
            return false;
        }
        ContainerBackground containerBackground = (ContainerBackground) other;
        return Intrinsics.e(this.lottieUrl, containerBackground.lottieUrl) && Intrinsics.e(this.imageUrl, containerBackground.imageUrl) && this.frequencyCapping == containerBackground.frequencyCapping && Intrinsics.e(this.imageToolTip, containerBackground.imageToolTip);
    }

    public final int getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public final ImageToolTip getImageToolTip() {
        return this.imageToolTip;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    public int hashCode() {
        int iB = l.b(this.frequencyCapping, w.b(this.lottieUrl.hashCode() * 31, 31, this.imageUrl), 31);
        ImageToolTip imageToolTip = this.imageToolTip;
        return iB + (imageToolTip == null ? 0 : imageToolTip.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.lottieUrl;
        String str2 = this.imageUrl;
        int i2 = this.frequencyCapping;
        ImageToolTip imageToolTip = this.imageToolTip;
        StringBuilder sbW = w.w("ContainerBackground(lottieUrl=", str, ", imageUrl=", str2, ", frequencyCapping=");
        sbW.append(i2);
        sbW.append(", imageToolTip=");
        sbW.append(imageToolTip);
        sbW.append(")");
        return sbW.toString();
    }
}
