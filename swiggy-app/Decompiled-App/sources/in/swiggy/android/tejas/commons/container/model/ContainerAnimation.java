package in.swiggy.android.tejas.commons.container.model;

import androidx.appcompat.widget.a1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016JF\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\nHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "", "type", "Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "interpolator", "Lin/swiggy/android/tejas/commons/container/model/AnimationInterpolator;", "duration", "", "startDelay", "frequencyCapping", "", "<init>", "(Lin/swiggy/android/tejas/commons/container/model/AnimationType;Lin/swiggy/android/tejas/commons/container/model/AnimationInterpolator;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "getType", "()Lin/swiggy/android/tejas/commons/container/model/AnimationType;", "getInterpolator", "()Lin/swiggy/android/tejas/commons/container/model/AnimationInterpolator;", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStartDelay", "getFrequencyCapping", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lin/swiggy/android/tejas/commons/container/model/AnimationType;Lin/swiggy/android/tejas/commons/container/model/AnimationInterpolator;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)Lin/swiggy/android/tejas/commons/container/model/ContainerAnimation;", "equals", "", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerAnimation {
    private final Long duration;
    private final Integer frequencyCapping;

    @NotNull
    private final AnimationInterpolator interpolator;
    private final Long startDelay;

    @NotNull
    private final AnimationType type;

    public ContainerAnimation(@NotNull AnimationType animationType, @NotNull AnimationInterpolator animationInterpolator, Long l2, Long l3, Integer num) {
        animationType.getClass();
        animationInterpolator.getClass();
        this.type = animationType;
        this.interpolator = animationInterpolator;
        this.duration = l2;
        this.startDelay = l3;
        this.frequencyCapping = num;
    }

    public static /* synthetic */ ContainerAnimation copy$default(ContainerAnimation containerAnimation, AnimationType animationType, AnimationInterpolator animationInterpolator, Long l2, Long l3, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            animationType = containerAnimation.type;
        }
        if ((i2 & 2) != 0) {
            animationInterpolator = containerAnimation.interpolator;
        }
        if ((i2 & 4) != 0) {
            l2 = containerAnimation.duration;
        }
        if ((i2 & 8) != 0) {
            l3 = containerAnimation.startDelay;
        }
        if ((i2 & 16) != 0) {
            num = containerAnimation.frequencyCapping;
        }
        Integer num2 = num;
        Long l4 = l2;
        return containerAnimation.copy(animationType, animationInterpolator, l4, l3, num2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AnimationType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AnimationInterpolator getInterpolator() {
        return this.interpolator;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getStartDelay() {
        return this.startDelay;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getFrequencyCapping() {
        return this.frequencyCapping;
    }

    @NotNull
    public final ContainerAnimation copy(@NotNull AnimationType type, @NotNull AnimationInterpolator interpolator, Long duration, Long startDelay, Integer frequencyCapping) {
        type.getClass();
        interpolator.getClass();
        return new ContainerAnimation(type, interpolator, duration, startDelay, frequencyCapping);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerAnimation)) {
            return false;
        }
        ContainerAnimation containerAnimation = (ContainerAnimation) other;
        return this.type == containerAnimation.type && this.interpolator == containerAnimation.interpolator && Intrinsics.e(this.duration, containerAnimation.duration) && Intrinsics.e(this.startDelay, containerAnimation.startDelay) && Intrinsics.e(this.frequencyCapping, containerAnimation.frequencyCapping);
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Integer getFrequencyCapping() {
        return this.frequencyCapping;
    }

    @NotNull
    public final AnimationInterpolator getInterpolator() {
        return this.interpolator;
    }

    public final Long getStartDelay() {
        return this.startDelay;
    }

    @NotNull
    public final AnimationType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = (this.interpolator.hashCode() + (this.type.hashCode() * 31)) * 31;
        Long l2 = this.duration;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.startDelay;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Integer num = this.frequencyCapping;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        AnimationType animationType = this.type;
        AnimationInterpolator animationInterpolator = this.interpolator;
        Long l2 = this.duration;
        Long l3 = this.startDelay;
        Integer num = this.frequencyCapping;
        StringBuilder sb = new StringBuilder("ContainerAnimation(type=");
        sb.append(animationType);
        sb.append(", interpolator=");
        sb.append(animationInterpolator);
        sb.append(", duration=");
        sb.append(l2);
        sb.append(", startDelay=");
        sb.append(l3);
        sb.append(", frequencyCapping=");
        return a1.l(sb, num, ")");
    }
}
