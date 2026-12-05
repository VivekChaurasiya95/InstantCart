package in.swiggy.android.apputils.scenes;

import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/apputils/scenes/ScenesState;", "", "progress", "", "<init>", "(Ljava/lang/String;IF)V", "getProgress", "()F", "INVALID", MastheadContactSynWidget.COLLAPSED, MastheadContactSynWidget.EXPANDED, "COLLAPSED_HIDE_PROFILE_ICON", "apputils"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ScenesState {
    INVALID(-1.0f),
    COLLAPSED(b.DEFAULT_ASPECT_RATIO),
    EXPANDED(1.0f),
    COLLAPSED_HIDE_PROFILE_ICON(2.0f);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final float progress;

    ScenesState(float f2) {
        this.progress = f2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final float getProgress() {
        return this.progress;
    }
}
