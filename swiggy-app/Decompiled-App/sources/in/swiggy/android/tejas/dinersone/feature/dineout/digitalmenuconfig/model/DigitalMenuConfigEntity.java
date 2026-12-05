package in.swiggy.android.tejas.dinersone.feature.dineout.digitalmenuconfig.model;

import com.payu.threeDS2.constants.LoggingConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.dineout.digitalmenuconfig.model.DigitalMenuTheme;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003JI\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuConfigEntity;", "Ljava/io/Serializable;", LoggingConstants.VERSION_KEY, "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuVersion;", "menuLayout", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuLayout;", "themeInfo", "Lin/swiggy/android/tejas/commons/feature/dineout/digitalmenuconfig/model/DigitalMenuTheme;", "isNewPinFlow", "", "isNewPaymentFlow", "legalDrinkingAgeConfig", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/LegalDrinkingAgeConfigEntity;", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuVersion;Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuLayout;Lin/swiggy/android/tejas/commons/feature/dineout/digitalmenuconfig/model/DigitalMenuTheme;ZZLin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/LegalDrinkingAgeConfigEntity;)V", "getVersion", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuVersion;", "getMenuLayout", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/DigitalMenuLayout;", "getThemeInfo", "()Lin/swiggy/android/tejas/commons/feature/dineout/digitalmenuconfig/model/DigitalMenuTheme;", "()Z", "getLegalDrinkingAgeConfig", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalmenuconfig/model/LegalDrinkingAgeConfigEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DigitalMenuConfigEntity implements Serializable {
    private final boolean isNewPaymentFlow;
    private final boolean isNewPinFlow;
    private final LegalDrinkingAgeConfigEntity legalDrinkingAgeConfig;

    @NotNull
    private final DigitalMenuLayout menuLayout;
    private final DigitalMenuTheme themeInfo;

    @NotNull
    private final DigitalMenuVersion version;

    public /* synthetic */ DigitalMenuConfigEntity(DigitalMenuVersion digitalMenuVersion, DigitalMenuLayout digitalMenuLayout, DigitalMenuTheme digitalMenuTheme, boolean z, boolean z2, LegalDrinkingAgeConfigEntity legalDrinkingAgeConfigEntity, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(digitalMenuVersion, digitalMenuLayout, (i2 & 4) != 0 ? null : digitalMenuTheme, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? false : z2, (i2 & 32) != 0 ? null : legalDrinkingAgeConfigEntity);
    }

    public static /* synthetic */ DigitalMenuConfigEntity copy$default(DigitalMenuConfigEntity digitalMenuConfigEntity, DigitalMenuVersion digitalMenuVersion, DigitalMenuLayout digitalMenuLayout, DigitalMenuTheme digitalMenuTheme, boolean z, boolean z2, LegalDrinkingAgeConfigEntity legalDrinkingAgeConfigEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            digitalMenuVersion = digitalMenuConfigEntity.version;
        }
        if ((i2 & 2) != 0) {
            digitalMenuLayout = digitalMenuConfigEntity.menuLayout;
        }
        if ((i2 & 4) != 0) {
            digitalMenuTheme = digitalMenuConfigEntity.themeInfo;
        }
        if ((i2 & 8) != 0) {
            z = digitalMenuConfigEntity.isNewPinFlow;
        }
        if ((i2 & 16) != 0) {
            z2 = digitalMenuConfigEntity.isNewPaymentFlow;
        }
        if ((i2 & 32) != 0) {
            legalDrinkingAgeConfigEntity = digitalMenuConfigEntity.legalDrinkingAgeConfig;
        }
        boolean z3 = z2;
        LegalDrinkingAgeConfigEntity legalDrinkingAgeConfigEntity2 = legalDrinkingAgeConfigEntity;
        return digitalMenuConfigEntity.copy(digitalMenuVersion, digitalMenuLayout, digitalMenuTheme, z, z3, legalDrinkingAgeConfigEntity2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DigitalMenuVersion getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DigitalMenuLayout getMenuLayout() {
        return this.menuLayout;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DigitalMenuTheme getThemeInfo() {
        return this.themeInfo;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsNewPinFlow() {
        return this.isNewPinFlow;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsNewPaymentFlow() {
        return this.isNewPaymentFlow;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final LegalDrinkingAgeConfigEntity getLegalDrinkingAgeConfig() {
        return this.legalDrinkingAgeConfig;
    }

    @NotNull
    public final DigitalMenuConfigEntity copy(@NotNull DigitalMenuVersion version, @NotNull DigitalMenuLayout menuLayout, DigitalMenuTheme themeInfo, boolean isNewPinFlow, boolean isNewPaymentFlow, LegalDrinkingAgeConfigEntity legalDrinkingAgeConfig) {
        version.getClass();
        menuLayout.getClass();
        return new DigitalMenuConfigEntity(version, menuLayout, themeInfo, isNewPinFlow, isNewPaymentFlow, legalDrinkingAgeConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalMenuConfigEntity)) {
            return false;
        }
        DigitalMenuConfigEntity digitalMenuConfigEntity = (DigitalMenuConfigEntity) other;
        return this.version == digitalMenuConfigEntity.version && this.menuLayout == digitalMenuConfigEntity.menuLayout && this.themeInfo == digitalMenuConfigEntity.themeInfo && this.isNewPinFlow == digitalMenuConfigEntity.isNewPinFlow && this.isNewPaymentFlow == digitalMenuConfigEntity.isNewPaymentFlow && Intrinsics.e(this.legalDrinkingAgeConfig, digitalMenuConfigEntity.legalDrinkingAgeConfig);
    }

    public final LegalDrinkingAgeConfigEntity getLegalDrinkingAgeConfig() {
        return this.legalDrinkingAgeConfig;
    }

    @NotNull
    public final DigitalMenuLayout getMenuLayout() {
        return this.menuLayout;
    }

    public final DigitalMenuTheme getThemeInfo() {
        return this.themeInfo;
    }

    @NotNull
    public final DigitalMenuVersion getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = (this.menuLayout.hashCode() + (this.version.hashCode() * 31)) * 31;
        DigitalMenuTheme digitalMenuTheme = this.themeInfo;
        int iC = w.c(w.c((iHashCode + (digitalMenuTheme == null ? 0 : digitalMenuTheme.hashCode())) * 31, 31, this.isNewPinFlow), 31, this.isNewPaymentFlow);
        LegalDrinkingAgeConfigEntity legalDrinkingAgeConfigEntity = this.legalDrinkingAgeConfig;
        return iC + (legalDrinkingAgeConfigEntity != null ? legalDrinkingAgeConfigEntity.hashCode() : 0);
    }

    public final boolean isNewPaymentFlow() {
        return this.isNewPaymentFlow;
    }

    public final boolean isNewPinFlow() {
        return this.isNewPinFlow;
    }

    @NotNull
    public String toString() {
        return "DigitalMenuConfigEntity(version=" + this.version + ", menuLayout=" + this.menuLayout + ", themeInfo=" + this.themeInfo + ", isNewPinFlow=" + this.isNewPinFlow + ", isNewPaymentFlow=" + this.isNewPaymentFlow + ", legalDrinkingAgeConfig=" + this.legalDrinkingAgeConfig + ")";
    }

    public DigitalMenuConfigEntity(@NotNull DigitalMenuVersion digitalMenuVersion, @NotNull DigitalMenuLayout digitalMenuLayout, DigitalMenuTheme digitalMenuTheme, boolean z, boolean z2, LegalDrinkingAgeConfigEntity legalDrinkingAgeConfigEntity) {
        digitalMenuVersion.getClass();
        digitalMenuLayout.getClass();
        this.version = digitalMenuVersion;
        this.menuLayout = digitalMenuLayout;
        this.themeInfo = digitalMenuTheme;
        this.isNewPinFlow = z;
        this.isNewPaymentFlow = z2;
        this.legalDrinkingAgeConfig = legalDrinkingAgeConfigEntity;
    }
}
