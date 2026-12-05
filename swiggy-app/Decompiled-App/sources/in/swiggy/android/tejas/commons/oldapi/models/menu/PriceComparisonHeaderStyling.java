package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\n¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonHeaderStyling;", "Ljava/io/Serializable;", "<init>", "()V", "", "textSize", "I", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()I", "h", "(I)V", "", "textColor", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "textFontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "c", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "g", "(Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "maxLines", "a", "e", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PriceComparisonHeaderStyling implements Serializable {
    private LabelFont textFontName;
    private int textSize = 14;

    @NotNull
    private String textColor = "";
    private int maxLines = 1;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LabelFont getTextFontName() {
        return this.textFontName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getTextSize() {
        return this.textSize;
    }

    public final void e(int i2) {
        this.maxLines = i2;
    }

    public final void f(String str) {
        str.getClass();
        this.textColor = str;
    }

    public final void g(LabelFont labelFont) {
        this.textFontName = labelFont;
    }

    public final void h(int i2) {
        this.textSize = i2;
    }
}
