package in.swiggy.android.tejas.commons.feature.referral.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0016X\u0097\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralPageConfigs;", "Lin/swiggy/android/tejas/commons/feature/referral/model/ContactSynWidget;", "type", "", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, CollectionLinkProcessor.THEME, EntityTileTextContainer.TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getBackground", "getTheme", "getTitle", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReferralPageConfigs extends ContactSynWidget {

    @SerializedName(AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME)
    @NotNull
    private final String background;

    @SerializedName(CollectionLinkProcessor.THEME)
    @NotNull
    private final String theme;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("type")
    @NotNull
    private final String type;

    public ReferralPageConfigs(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a.D(str, str2, str3, str4);
        this.type = str;
        this.background = str2;
        this.theme = str3;
        this.title = str4;
    }

    public static /* synthetic */ ReferralPageConfigs copy$default(ReferralPageConfigs referralPageConfigs, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = referralPageConfigs.type;
        }
        if ((i2 & 2) != 0) {
            str2 = referralPageConfigs.background;
        }
        if ((i2 & 4) != 0) {
            str3 = referralPageConfigs.theme;
        }
        if ((i2 & 8) != 0) {
            str4 = referralPageConfigs.title;
        }
        return referralPageConfigs.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBackground() {
        return this.background;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ReferralPageConfigs copy(@NotNull String type, @NotNull String background, @NotNull String theme, @NotNull String title) {
        type.getClass();
        background.getClass();
        theme.getClass();
        title.getClass();
        return new ReferralPageConfigs(type, background, theme, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferralPageConfigs)) {
            return false;
        }
        ReferralPageConfigs referralPageConfigs = (ReferralPageConfigs) other;
        return Intrinsics.e(this.type, referralPageConfigs.type) && Intrinsics.e(this.background, referralPageConfigs.background) && Intrinsics.e(this.theme, referralPageConfigs.theme) && Intrinsics.e(this.title, referralPageConfigs.title);
    }

    @NotNull
    public final String getBackground() {
        return this.background;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @Override // in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget
    @NotNull
    public String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.title.hashCode() + w.b(w.b(this.type.hashCode() * 31, 31, this.background), 31, this.theme);
    }

    @NotNull
    public String toString() {
        String str = this.type;
        String str2 = this.background;
        return l.w(w.w("ReferralPageConfigs(type=", str, ", background=", str2, ", theme="), this.theme, ", title=", this.title, ")");
    }

    public /* synthetic */ ReferralPageConfigs(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContactSynWidget.PAGE_CONFIGS : str, str2, str3, str4);
    }
}
