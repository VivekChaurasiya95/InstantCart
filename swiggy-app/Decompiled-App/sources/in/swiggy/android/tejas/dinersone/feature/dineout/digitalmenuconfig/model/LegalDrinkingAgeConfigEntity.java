package in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model;

import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JY\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010&\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/LegalDrinkingAgeConfigEntity;", "Ljava/io/Serializable;", "isEnabled", "", "legalDrinkingAge", "", "titleText", "", "subtitleText", "consentText", "primaryButtonText", "secondaryButtonText", "windowTimeInSeconds", "<init>", "(ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "()Z", "getLegalDrinkingAge", "()I", "getTitleText", "()Ljava/lang/String;", "getSubtitleText", "getConsentText", "getPrimaryButtonText", "getSecondaryButtonText", "getWindowTimeInSeconds", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class LegalDrinkingAgeConfigEntity implements Serializable {

    @NotNull
    private final String consentText;
    private final boolean isEnabled;
    private final int legalDrinkingAge;

    @NotNull
    private final String primaryButtonText;

    @NotNull
    private final String secondaryButtonText;

    @NotNull
    private final String subtitleText;

    @NotNull
    private final String titleText;
    private final int windowTimeInSeconds;

    public LegalDrinkingAgeConfigEntity(boolean z, int i2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, int i3) {
        a.w(str, str2, str3, str4, str5);
        this.isEnabled = z;
        this.legalDrinkingAge = i2;
        this.titleText = str;
        this.subtitleText = str2;
        this.consentText = str3;
        this.primaryButtonText = str4;
        this.secondaryButtonText = str5;
        this.windowTimeInSeconds = i3;
    }

    public static /* synthetic */ LegalDrinkingAgeConfigEntity copy$default(LegalDrinkingAgeConfigEntity legalDrinkingAgeConfigEntity, boolean z, int i2, String str, String str2, String str3, String str4, String str5, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = legalDrinkingAgeConfigEntity.isEnabled;
        }
        if ((i4 & 2) != 0) {
            i2 = legalDrinkingAgeConfigEntity.legalDrinkingAge;
        }
        if ((i4 & 4) != 0) {
            str = legalDrinkingAgeConfigEntity.titleText;
        }
        if ((i4 & 8) != 0) {
            str2 = legalDrinkingAgeConfigEntity.subtitleText;
        }
        if ((i4 & 16) != 0) {
            str3 = legalDrinkingAgeConfigEntity.consentText;
        }
        if ((i4 & 32) != 0) {
            str4 = legalDrinkingAgeConfigEntity.primaryButtonText;
        }
        if ((i4 & 64) != 0) {
            str5 = legalDrinkingAgeConfigEntity.secondaryButtonText;
        }
        if ((i4 & 128) != 0) {
            i3 = legalDrinkingAgeConfigEntity.windowTimeInSeconds;
        }
        String str6 = str5;
        int i5 = i3;
        String str7 = str3;
        String str8 = str4;
        return legalDrinkingAgeConfigEntity.copy(z, i2, str, str2, str7, str8, str6, i5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLegalDrinkingAge() {
        return this.legalDrinkingAge;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConsentText() {
        return this.consentText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getWindowTimeInSeconds() {
        return this.windowTimeInSeconds;
    }

    @NotNull
    public final LegalDrinkingAgeConfigEntity copy(boolean isEnabled, int legalDrinkingAge, @NotNull String titleText, @NotNull String subtitleText, @NotNull String consentText, @NotNull String primaryButtonText, @NotNull String secondaryButtonText, int windowTimeInSeconds) {
        titleText.getClass();
        subtitleText.getClass();
        consentText.getClass();
        primaryButtonText.getClass();
        secondaryButtonText.getClass();
        return new LegalDrinkingAgeConfigEntity(isEnabled, legalDrinkingAge, titleText, subtitleText, consentText, primaryButtonText, secondaryButtonText, windowTimeInSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegalDrinkingAgeConfigEntity)) {
            return false;
        }
        LegalDrinkingAgeConfigEntity legalDrinkingAgeConfigEntity = (LegalDrinkingAgeConfigEntity) other;
        return this.isEnabled == legalDrinkingAgeConfigEntity.isEnabled && this.legalDrinkingAge == legalDrinkingAgeConfigEntity.legalDrinkingAge && Intrinsics.e(this.titleText, legalDrinkingAgeConfigEntity.titleText) && Intrinsics.e(this.subtitleText, legalDrinkingAgeConfigEntity.subtitleText) && Intrinsics.e(this.consentText, legalDrinkingAgeConfigEntity.consentText) && Intrinsics.e(this.primaryButtonText, legalDrinkingAgeConfigEntity.primaryButtonText) && Intrinsics.e(this.secondaryButtonText, legalDrinkingAgeConfigEntity.secondaryButtonText) && this.windowTimeInSeconds == legalDrinkingAgeConfigEntity.windowTimeInSeconds;
    }

    @NotNull
    public final String getConsentText() {
        return this.consentText;
    }

    public final int getLegalDrinkingAge() {
        return this.legalDrinkingAge;
    }

    @NotNull
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @NotNull
    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    @NotNull
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    @NotNull
    public final String getTitleText() {
        return this.titleText;
    }

    public final int getWindowTimeInSeconds() {
        return this.windowTimeInSeconds;
    }

    public int hashCode() {
        return Integer.hashCode(this.windowTimeInSeconds) + w.b(w.b(w.b(w.b(w.b(l.b(this.legalDrinkingAge, Boolean.hashCode(this.isEnabled) * 31, 31), 31, this.titleText), 31, this.subtitleText), 31, this.consentText), 31, this.primaryButtonText), 31, this.secondaryButtonText);
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        boolean z = this.isEnabled;
        int i2 = this.legalDrinkingAge;
        String str = this.titleText;
        String str2 = this.subtitleText;
        String str3 = this.consentText;
        String str4 = this.primaryButtonText;
        String str5 = this.secondaryButtonText;
        int i3 = this.windowTimeInSeconds;
        StringBuilder sbI = com.google.android.gms.internal.ads.a.i("LegalDrinkingAgeConfigEntity(isEnabled=", ", legalDrinkingAge=", i2, ", titleText=", z);
        a.z(sbI, str, ", subtitleText=", str2, ", consentText=");
        a.z(sbI, str3, ", primaryButtonText=", str4, ", secondaryButtonText=");
        sbI.append(str5);
        sbI.append(", windowTimeInSeconds=");
        sbI.append(i3);
        sbI.append(")");
        return sbI.toString();
    }
}
