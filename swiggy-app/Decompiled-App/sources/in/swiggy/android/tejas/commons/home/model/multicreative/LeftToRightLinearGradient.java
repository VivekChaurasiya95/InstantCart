package in.swiggy.android.tejas.commons.home.model.multicreative;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/home/model/multicreative/LeftToRightLinearGradient;", "", "startColorHexCode", "", "endColorHexCode", "midColorHexCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStartColorHexCode", "()Ljava/lang/String;", "getEndColorHexCode", "getMidColorHexCode", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LeftToRightLinearGradient {

    @SerializedName("end_color_hex_code")
    @NotNull
    private final String endColorHexCode;

    @SerializedName("mid_color_hex_code")
    private final String midColorHexCode;

    @SerializedName("start_color_hex_code")
    @NotNull
    private final String startColorHexCode;

    public LeftToRightLinearGradient(@NotNull String str, @NotNull String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.startColorHexCode = str;
        this.endColorHexCode = str2;
        this.midColorHexCode = str3;
    }

    @NotNull
    public final String getEndColorHexCode() {
        return this.endColorHexCode;
    }

    public final String getMidColorHexCode() {
        return this.midColorHexCode;
    }

    @NotNull
    public final String getStartColorHexCode() {
        return this.startColorHexCode;
    }

    public /* synthetic */ LeftToRightLinearGradient(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3);
    }
}
