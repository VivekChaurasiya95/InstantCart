package in.swiggy.android.commons.discovery;

import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/commons/discovery/LayoutType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", VoucherItemKt.DINEOUT, "FOOD", OrderInfo.JOB_TYPE_INSTAMART, "EVENTS", "GIFTING", "INVALID", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum LayoutType {
    DINEOUT(VoucherItemKt.DINEOUT),
    FOOD("FOOD"),
    INSTAMART(OrderInfo.JOB_TYPE_INSTAMART),
    EVENTS("EVENTS"),
    GIFTING("GIFTING"),
    INVALID("Invalid");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String value;

    LayoutType(String str) {
        this.value = str;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
