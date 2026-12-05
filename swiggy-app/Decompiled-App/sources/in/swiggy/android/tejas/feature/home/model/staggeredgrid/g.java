package in.swiggy.android.tejas.feature.home.model.staggeredgrid;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private final long autoTransitionInSeconds;
    private final String autoTransitionToastMessage;
    private final long lottieDurationInSeconds;
    private final RemoteLottieEntity lottieItem;

    public g(RemoteLottieEntity remoteLottieEntity, long j2, long j3, String str) {
        this.lottieItem = remoteLottieEntity;
        this.autoTransitionInSeconds = j2;
        this.lottieDurationInSeconds = j3;
        this.autoTransitionToastMessage = str;
    }

    public final long a() {
        return this.autoTransitionInSeconds;
    }

    public final String b() {
        return this.autoTransitionToastMessage;
    }

    public final long c() {
        return this.lottieDurationInSeconds;
    }

    public final RemoteLottieEntity d() {
        return this.lottieItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.lottieItem, gVar.lottieItem) && this.autoTransitionInSeconds == gVar.autoTransitionInSeconds && this.lottieDurationInSeconds == gVar.lottieDurationInSeconds && Intrinsics.e(this.autoTransitionToastMessage, gVar.autoTransitionToastMessage);
    }

    public final int hashCode() {
        RemoteLottieEntity remoteLottieEntity = this.lottieItem;
        int iC = l.c(l.c((remoteLottieEntity == null ? 0 : remoteLottieEntity.hashCode()) * 31, 31, this.autoTransitionInSeconds), 31, this.lottieDurationInSeconds);
        String str = this.autoTransitionToastMessage;
        return iC + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        RemoteLottieEntity remoteLottieEntity = this.lottieItem;
        long j2 = this.autoTransitionInSeconds;
        long j3 = this.lottieDurationInSeconds;
        String str = this.autoTransitionToastMessage;
        StringBuilder sb = new StringBuilder("TransitionLottieDetails(lottieItem=");
        sb.append(remoteLottieEntity);
        sb.append(", autoTransitionInSeconds=");
        sb.append(j2);
        l.C(j3, ", lottieDurationInSeconds=", ", autoTransitionToastMessage=", sb);
        return l.v(sb, str, ")");
    }
}
