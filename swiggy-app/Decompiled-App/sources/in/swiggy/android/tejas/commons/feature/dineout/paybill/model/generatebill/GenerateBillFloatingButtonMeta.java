package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J0\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonMeta;", "", "icon", "", "dismissDelay", "", ComposeSessionReplayConstants.CSS.STYLE, "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonStyle;", "<init>", "(Ljava/lang/String;Ljava/lang/Float;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonStyle;)V", "getIcon", "()Ljava/lang/String;", "getDismissDelay", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonStyle;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Float;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonStyle;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonMeta;", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillFloatingButtonMeta {
    private final Float dismissDelay;
    private final String icon;

    @NotNull
    private final GenerateBillFloatingButtonStyle style;

    public GenerateBillFloatingButtonMeta(String str, Float f2, @NotNull GenerateBillFloatingButtonStyle generateBillFloatingButtonStyle) {
        generateBillFloatingButtonStyle.getClass();
        this.icon = str;
        this.dismissDelay = f2;
        this.style = generateBillFloatingButtonStyle;
    }

    public static /* synthetic */ GenerateBillFloatingButtonMeta copy$default(GenerateBillFloatingButtonMeta generateBillFloatingButtonMeta, String str, Float f2, GenerateBillFloatingButtonStyle generateBillFloatingButtonStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = generateBillFloatingButtonMeta.icon;
        }
        if ((i2 & 2) != 0) {
            f2 = generateBillFloatingButtonMeta.dismissDelay;
        }
        if ((i2 & 4) != 0) {
            generateBillFloatingButtonStyle = generateBillFloatingButtonMeta.style;
        }
        return generateBillFloatingButtonMeta.copy(str, f2, generateBillFloatingButtonStyle);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getDismissDelay() {
        return this.dismissDelay;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final GenerateBillFloatingButtonStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final GenerateBillFloatingButtonMeta copy(String icon, Float dismissDelay, @NotNull GenerateBillFloatingButtonStyle style) {
        style.getClass();
        return new GenerateBillFloatingButtonMeta(icon, dismissDelay, style);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillFloatingButtonMeta)) {
            return false;
        }
        GenerateBillFloatingButtonMeta generateBillFloatingButtonMeta = (GenerateBillFloatingButtonMeta) other;
        return Intrinsics.e(this.icon, generateBillFloatingButtonMeta.icon) && Intrinsics.e(this.dismissDelay, generateBillFloatingButtonMeta.dismissDelay) && this.style == generateBillFloatingButtonMeta.style;
    }

    public final Float getDismissDelay() {
        return this.dismissDelay;
    }

    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final GenerateBillFloatingButtonStyle getStyle() {
        return this.style;
    }

    public int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f2 = this.dismissDelay;
        return this.style.hashCode() + ((iHashCode + (f2 != null ? f2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        return "GenerateBillFloatingButtonMeta(icon=" + this.icon + ", dismissDelay=" + this.dismissDelay + ", style=" + this.style + ")";
    }
}
