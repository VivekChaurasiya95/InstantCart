package in.swiggy.android.fragments.p004dynamicwidget;

import in.swiggy.android.tejas.feature.home.model.k;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/fragments/dynamicwidget/DynamicWidgetDismissType;", "", "analyticsValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAnalyticsValue", "()Ljava/lang/String;", "OUTSIDE_CLICK", "CLOSE_BUTTON", "AUTO_DISMISS", "BACK_PRESS", k.OTHER, "dynamicwidget-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum DynamicWidgetDismissType {
    OUTSIDE_CLICK("outside_click"),
    CLOSE_BUTTON("close_button"),
    AUTO_DISMISS("auto_dismiss"),
    BACK_PRESS("back_press"),
    OTHER("other");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String analyticsValue;

    DynamicWidgetDismissType(String str) {
        this.analyticsValue = str;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getAnalyticsValue() {
        return this.analyticsValue;
    }
}
