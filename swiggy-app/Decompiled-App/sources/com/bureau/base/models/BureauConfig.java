package com.bureau.base.models;

import android.app.Application;
import androidx.annotation.Keep;
import com.bureau.base.Environment;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\tHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/bureau/base/models/BureauConfig;", "", "credentialId", "", PaymentConstants.ENV, "Lcom/bureau/base/Environment;", "application", "Landroid/app/Application;", "enableSmartInsightFetch", "", "(Ljava/lang/String;Lcom/bureau/base/Environment;Landroid/app/Application;Z)V", "getApplication", "()Landroid/app/Application;", "getCredentialId", "()Ljava/lang/String;", "getEnableSmartInsightFetch", "()Z", "getEnvironment", "()Lcom/bureau/base/Environment;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "base_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BureauConfig {

    @NotNull
    private final Application application;

    @NotNull
    private final String credentialId;
    private final boolean enableSmartInsightFetch;

    @NotNull
    private final Environment environment;

    public BureauConfig(@NotNull String str, @NotNull Environment environment, @NotNull Application application, boolean z) {
        str.getClass();
        environment.getClass();
        application.getClass();
        this.credentialId = str;
        this.environment = environment;
        this.application = application;
        this.enableSmartInsightFetch = z;
    }

    public static /* synthetic */ BureauConfig copy$default(BureauConfig bureauConfig, String str, Environment environment, Application application, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bureauConfig.credentialId;
        }
        if ((i2 & 2) != 0) {
            environment = bureauConfig.environment;
        }
        if ((i2 & 4) != 0) {
            application = bureauConfig.application;
        }
        if ((i2 & 8) != 0) {
            z = bureauConfig.enableSmartInsightFetch;
        }
        return bureauConfig.copy(str, environment, application, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCredentialId() {
        return this.credentialId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Application getApplication() {
        return this.application;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnableSmartInsightFetch() {
        return this.enableSmartInsightFetch;
    }

    @NotNull
    public final BureauConfig copy(@NotNull String credentialId, @NotNull Environment environment, @NotNull Application application, boolean enableSmartInsightFetch) {
        credentialId.getClass();
        environment.getClass();
        application.getClass();
        return new BureauConfig(credentialId, environment, application, enableSmartInsightFetch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BureauConfig)) {
            return false;
        }
        BureauConfig bureauConfig = (BureauConfig) other;
        return Intrinsics.e(this.credentialId, bureauConfig.credentialId) && this.environment == bureauConfig.environment && Intrinsics.e(this.application, bureauConfig.application) && this.enableSmartInsightFetch == bureauConfig.enableSmartInsightFetch;
    }

    @NotNull
    public final Application getApplication() {
        return this.application;
    }

    @NotNull
    public final String getCredentialId() {
        return this.credentialId;
    }

    public final boolean getEnableSmartInsightFetch() {
        return this.enableSmartInsightFetch;
    }

    @NotNull
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = (this.application.hashCode() + ((this.environment.hashCode() + (this.credentialId.hashCode() * 31)) * 31)) * 31;
        boolean z = this.enableSmartInsightFetch;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    @NotNull
    public String toString() {
        return "BureauConfig(credentialId=" + this.credentialId + ", environment=" + this.environment + ", application=" + this.application + ", enableSmartInsightFetch=" + this.enableSmartInsightFetch + ")";
    }

    public /* synthetic */ BureauConfig(String str, Environment environment, Application application, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? Environment.ENV_PRODUCTION : environment, application, (i2 & 8) != 0 ? false : z);
    }
}
