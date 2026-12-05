package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\b\"\u0004\b\u001e\u0010\n¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonCommsItem;", "Ljava/io/Serializable;", "<init>", "()V", "", "assetId", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "assetType", "b", "g", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonTextBox;", "textbox", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonTextBox;", "e", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonTextBox;", "j", "(Lin/swiggy/android/tejas/commons/oldapi/models/menu/PriceComparisonTextBox;)V", "", "showToolTip", "Z", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Z", "i", "(Z)V", "identifier", "c", "h", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PriceComparisonCommsItem implements Serializable {
    private String assetId;
    private String assetType;
    private String identifier;
    private boolean showToolTip;
    private PriceComparisonTextBox textbox;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAssetType() {
        return this.assetType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowToolTip() {
        return this.showToolTip;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PriceComparisonTextBox getTextbox() {
        return this.textbox;
    }

    public final void f(String str) {
        this.assetId = str;
    }

    public final void g(String str) {
        this.assetType = str;
    }

    public final void h(String str) {
        this.identifier = str;
    }

    public final void i(boolean z) {
        this.showToolTip = z;
    }

    public final void j(PriceComparisonTextBox priceComparisonTextBox) {
        this.textbox = priceComparisonTextBox;
    }
}
