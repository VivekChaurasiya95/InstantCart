package in.swiggy.android.tejas.im.feature.model;

import in.swiggy.android.tejas.im.feature.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/MiniMxNRequestData;", "", "Lin/swiggy/android/tejas/im/feature/k;", "multivariate", "", "uniqueTag", "<init>", "(Lin/swiggy/android/tejas/im/feature/k;Ljava/lang/String;)V", "component1", "()Lin/swiggy/android/tejas/im/feature/k;", "component2", "()Ljava/lang/String;", "copy", "(Lin/swiggy/android/tejas/im/feature/k;Ljava/lang/String;)Lin/swiggy/android/tejas/im/feature/model/MiniMxNRequestData;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lin/swiggy/android/tejas/im/feature/k;", "getMultivariate", "Ljava/lang/String;", "getUniqueTag", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MiniMxNRequestData {
    private final k multivariate;

    @NotNull
    private final String uniqueTag;

    public /* synthetic */ MiniMxNRequestData(k kVar, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : kVar, (i2 & 2) != 0 ? "" : str);
    }

    public static /* synthetic */ MiniMxNRequestData copy$default(MiniMxNRequestData miniMxNRequestData, k kVar, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            kVar = miniMxNRequestData.multivariate;
        }
        if ((i2 & 2) != 0) {
            str = miniMxNRequestData.uniqueTag;
        }
        return miniMxNRequestData.copy(kVar, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final k getMultivariate() {
        return this.multivariate;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUniqueTag() {
        return this.uniqueTag;
    }

    @NotNull
    public final MiniMxNRequestData copy(k multivariate, @NotNull String uniqueTag) {
        uniqueTag.getClass();
        return new MiniMxNRequestData(multivariate, uniqueTag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MiniMxNRequestData)) {
            return false;
        }
        MiniMxNRequestData miniMxNRequestData = (MiniMxNRequestData) other;
        return Intrinsics.e(this.multivariate, miniMxNRequestData.multivariate) && Intrinsics.e(this.uniqueTag, miniMxNRequestData.uniqueTag);
    }

    public final k getMultivariate() {
        return this.multivariate;
    }

    @NotNull
    public final String getUniqueTag() {
        return this.uniqueTag;
    }

    public int hashCode() {
        k kVar = this.multivariate;
        return this.uniqueTag.hashCode() + ((kVar == null ? 0 : kVar.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "MiniMxNRequestData(multivariate=" + this.multivariate + ", uniqueTag=" + this.uniqueTag + ")";
    }

    public MiniMxNRequestData(k kVar, @NotNull String str) {
        str.getClass();
        this.multivariate = kVar;
        this.uniqueTag = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MiniMxNRequestData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
