package in.swiggy.android.tejas.feature.menu.filter.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/filter/model/MenuFilterType;", "", "<init>", "(Ljava/lang/String;I)V", "FILTER_TYPE_INVALID", "FILTER_TYPE_NORMAL", "FILTER_TYPE_VEG_TOGGLE", "FILTER_TYPE_PURE_VEG_DISPLAY", "FILTER_TYPE_NON_VEG_TOGGLE", "FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED", "isVegToggle", "", "isNonVegToggle", "isImageViewEnlarged", "isPureVegDisplay", "isNormal", "isInlineFilter", "isVegOrNonVegToggle", "isAlwaysEligible", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum MenuFilterType {
    FILTER_TYPE_INVALID,
    FILTER_TYPE_NORMAL,
    FILTER_TYPE_VEG_TOGGLE,
    FILTER_TYPE_PURE_VEG_DISPLAY,
    FILTER_TYPE_NON_VEG_TOGGLE,
    FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final boolean isAlwaysEligible() {
        return isImageViewEnlarged() || isPureVegDisplay();
    }

    public final boolean isImageViewEnlarged() {
        return this == FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED;
    }

    public final boolean isInlineFilter() {
        return this == FILTER_TYPE_NORMAL || this == FILTER_TYPE_IMAGE_VIEW_TOGGLE_ENLARGED;
    }

    public final boolean isNonVegToggle() {
        return this == FILTER_TYPE_NON_VEG_TOGGLE;
    }

    public final boolean isNormal() {
        return this == FILTER_TYPE_NORMAL;
    }

    public final boolean isPureVegDisplay() {
        return this == FILTER_TYPE_PURE_VEG_DISPLAY;
    }

    public final boolean isVegOrNonVegToggle() {
        return isVegToggle() || isNonVegToggle();
    }

    public final boolean isVegToggle() {
        return this == FILTER_TYPE_VEG_TOGGLE;
    }
}
