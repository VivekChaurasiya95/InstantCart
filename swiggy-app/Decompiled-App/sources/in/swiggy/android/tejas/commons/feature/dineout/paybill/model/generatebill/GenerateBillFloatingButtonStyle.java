package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import in.swiggy.android.deeplinks.processor.CopyTextLinkProcessor;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButtonStyle;", "", "serverValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getServerValue", "()Ljava/lang/String;", "Invalid", CopyTextLinkProcessor.CLIPBOARD_COPY_TAG, "Icon", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum GenerateBillFloatingButtonStyle {
    Invalid("BUTTON_STYLE_INVALID"),
    Text("BUTTON_STYLE_TEXT"),
    Icon("BUTTON_STYLE_ICON");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String serverValue;

    GenerateBillFloatingButtonStyle(String str) {
        this.serverValue = str;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getServerValue() {
        return this.serverValue;
    }
}
