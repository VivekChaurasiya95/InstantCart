package in.swiggy.kmm.asseturlbuilder.v2.transformer.model;

import androidx.work.impl.model.p;
import in.swiggy.android.dovoucher.models.VoucherItemKt;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/kmm/asseturlbuilder/v2/transformer/model/Segment;", "", "(Ljava/lang/String;I)V", "getDefaultPrefix", "", "FOOD", OrderInfo.JOB_TYPE_INSTAMART, VoucherItemKt.DINEOUT, "EVENTS", "GIFTING", "SNACC", "HOME", "DIGITAL_MENU", "CREW", "asseturlbuilder_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum Segment {
    FOOD,
    INSTAMART,
    DINEOUT,
    EVENTS,
    GIFTING,
    SNACC,
    HOME,
    DIGITAL_MENU,
    CREW;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getDefaultPrefix() {
        switch (a.f84753a[ordinal()]) {
            case 1:
                return "";
            case 2:
                return "instamart";
            case 3:
            case 4:
                return "dineout";
            case 5:
                return "";
            case 6:
                return "snacc";
            case 7:
                return "";
            case 8:
                return "dineout";
            case 9:
                return "";
            default:
                p.j();
                return null;
        }
    }
}
