package in.swiggy.android.utils;

import android.content.Context;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014j\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#¨\u0006$"}, d2 = {"in/swiggy/android/utils/AppShortcutUtils$ShortcutType", "", "Lin/swiggy/android/utils/AppShortcutUtils$ShortcutType;", "", "id", "", "shortLabelRes", "longLabelRes", "iconRes", "deepLink", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/Integer;ILjava/lang/String;)V", "Landroid/content/Context;", LogCategory.CONTEXT, "orderId", "Lin/swiggy/android/utils/i;", "toConfig", "(Landroid/content/Context;Ljava/lang/String;)Lin/swiggy/android/utils/i;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "I", "getShortLabelRes", "()I", "Ljava/lang/Integer;", "getLongLabelRes", "()Ljava/lang/Integer;", "getIconRes", "getDeepLink", "WRITE_US", "SEARCH", "HELP", "FAVOURITES", OrderInfo.JOB_TYPE_INSTAMART, "LOGIN", "TRACK", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
enum AppShortcutUtils$ShortcutType {
    WRITE_US("shortcut_write_us", in.swiggy.android.commonapp.m.write_us_short, null, in.swiggy.android.commonapp.g.shortcut_write_us, "swiggy://webviewV2?webview_url=https://webviews.swiggy.com/feedback/uninstall_ceo_feedback.html", 4, null),
    SEARCH("shortcut_explore", in.swiggy.android.commonapp.m.explore, null, in.swiggy.android.commonapp.g.shortcut_explore, "swiggy://explore", 4, null),
    HELP("shortcut_help", in.swiggy.android.commonapp.m.help_short, null, in.swiggy.android.commonapp.g.shortcut_help, "swiggy://support", 4, null),
    FAVOURITES("shortcut_favourites", in.swiggy.android.commonapp.m.favourite_short, Integer.valueOf(in.swiggy.android.commonapp.m.favourite_long), in.swiggy.android.commonapp.g.shortcut_favourite, "swiggy://favourites"),
    INSTAMART("shortcut_instamart", in.swiggy.android.commonapp.m.im_short, null, in.swiggy.android.commonapp.g.shortcut_instamart, "swiggy://stores/instamart?entryId=as1&entryName=appShortcut&entryContext=android", 4, null),
    LOGIN("shortcut_login", in.swiggy.android.commonapp.m.login_short, null, in.swiggy.android.commonapp.g.shortcut_login, "swiggy://profile", 4, null),
    TRACK("shortcut_track", in.swiggy.android.commonapp.m.track_short, null, in.swiggy.android.commonapp.g.shortcut_track, "swiggy://track?ordId={orderId}", 4, null);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    private final String deepLink;
    private final int iconRes;

    @NotNull
    private final String id;
    private final Integer longLabelRes;
    private final int shortLabelRes;

    /* synthetic */ AppShortcutUtils$ShortcutType(String str, int i2, Integer num, int i3, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, (i4 & 4) != 0 ? null : num, i3, str2);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static /* synthetic */ i toConfig$default(AppShortcutUtils$ShortcutType appShortcutUtils$ShortcutType, Context context, String str, int i2, Object obj) {
        if (obj != null) {
            kotlinx.io.a.y("Super calls with default arguments not supported in this target, function: toConfig");
            return null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return appShortcutUtils$ShortcutType.toConfig(context, str);
    }

    @NotNull
    public final String getDeepLink() {
        return this.deepLink;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final Integer getLongLabelRes() {
        return this.longLabelRes;
    }

    public final int getShortLabelRes() {
        return this.shortLabelRes;
    }

    @NotNull
    public final i toConfig(@NotNull Context context, String orderId) {
        context.getClass();
        String strT = (this != TRACK || orderId == null) ? this.deepLink : kotlin.text.x.t(this.deepLink, "{orderId}", orderId, false);
        String str = this.id;
        String string = context.getString(this.shortLabelRes);
        string.getClass();
        Integer num = this.longLabelRes;
        return new i(str, string, num != null ? context.getString(num.intValue()) : null, this.iconRes, strT);
    }

    AppShortcutUtils$ShortcutType(String str, int i2, Integer num, int i3, String str2) {
        this.id = str;
        this.shortLabelRes = i2;
        this.longLabelRes = num;
        this.iconRes = i3;
        this.deepLink = str2;
    }
}
