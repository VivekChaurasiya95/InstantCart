package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressStrokeConfig;", "", "strokeDefaultColor", "", "strokeProgressColor", "strokeWidth", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getStrokeDefaultColor", "()Ljava/lang/String;", "getStrokeProgressColor", "getStrokeWidth", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillFloatingProgressStrokeConfig {
    private final String strokeDefaultColor;
    private final String strokeProgressColor;
    private final int strokeWidth;

    public GenerateBillFloatingProgressStrokeConfig(String str, String str2, int i2) {
        this.strokeDefaultColor = str;
        this.strokeProgressColor = str2;
        this.strokeWidth = i2;
    }

    public static /* synthetic */ GenerateBillFloatingProgressStrokeConfig copy$default(GenerateBillFloatingProgressStrokeConfig generateBillFloatingProgressStrokeConfig, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = generateBillFloatingProgressStrokeConfig.strokeDefaultColor;
        }
        if ((i3 & 2) != 0) {
            str2 = generateBillFloatingProgressStrokeConfig.strokeProgressColor;
        }
        if ((i3 & 4) != 0) {
            i2 = generateBillFloatingProgressStrokeConfig.strokeWidth;
        }
        return generateBillFloatingProgressStrokeConfig.copy(str, str2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStrokeDefaultColor() {
        return this.strokeDefaultColor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStrokeProgressColor() {
        return this.strokeProgressColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStrokeWidth() {
        return this.strokeWidth;
    }

    @NotNull
    public final GenerateBillFloatingProgressStrokeConfig copy(String strokeDefaultColor, String strokeProgressColor, int strokeWidth) {
        return new GenerateBillFloatingProgressStrokeConfig(strokeDefaultColor, strokeProgressColor, strokeWidth);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillFloatingProgressStrokeConfig)) {
            return false;
        }
        GenerateBillFloatingProgressStrokeConfig generateBillFloatingProgressStrokeConfig = (GenerateBillFloatingProgressStrokeConfig) other;
        return Intrinsics.e(this.strokeDefaultColor, generateBillFloatingProgressStrokeConfig.strokeDefaultColor) && Intrinsics.e(this.strokeProgressColor, generateBillFloatingProgressStrokeConfig.strokeProgressColor) && this.strokeWidth == generateBillFloatingProgressStrokeConfig.strokeWidth;
    }

    public final String getStrokeDefaultColor() {
        return this.strokeDefaultColor;
    }

    public final String getStrokeProgressColor() {
        return this.strokeProgressColor;
    }

    public final int getStrokeWidth() {
        return this.strokeWidth;
    }

    public int hashCode() {
        String str = this.strokeDefaultColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.strokeProgressColor;
        return Integer.hashCode(this.strokeWidth) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.strokeDefaultColor;
        String str2 = this.strokeProgressColor;
        return l.r(w.w("GenerateBillFloatingProgressStrokeConfig(strokeDefaultColor=", str, ", strokeProgressColor=", str2, ", strokeWidth="), this.strokeWidth, ")");
    }
}
