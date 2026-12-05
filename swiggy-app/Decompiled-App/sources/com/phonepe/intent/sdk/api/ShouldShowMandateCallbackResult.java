package com.phonepe.intent.sdk.api;

import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\u0013\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0005\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u0006\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/phonepe/intent/sdk/api/ShouldShowMandateCallbackResult;", "", "", "component1", "component2", "isSingleMandateSupported", "isRecurringMandateSupported", "copy", "", "toString", "", "hashCode", "other", "equals", "irjuc", "Z", "()Z", "cqqlq", "<init>", "(ZZ)V", "IntentSDK_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class ShouldShowMandateCallbackResult {

    /* JADX INFO: renamed from: cqqlq, reason: collision with root package name and from kotlin metadata */
    public final boolean isRecurringMandateSupported;

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name and from kotlin metadata */
    public final boolean isSingleMandateSupported;

    public ShouldShowMandateCallbackResult(boolean z, boolean z2) {
        this.isSingleMandateSupported = z;
        this.isRecurringMandateSupported = z2;
    }

    public static /* synthetic */ ShouldShowMandateCallbackResult copy$default(ShouldShowMandateCallbackResult shouldShowMandateCallbackResult, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = shouldShowMandateCallbackResult.isSingleMandateSupported;
        }
        if ((i2 & 2) != 0) {
            z2 = shouldShowMandateCallbackResult.isRecurringMandateSupported;
        }
        return shouldShowMandateCallbackResult.copy(z, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSingleMandateSupported() {
        return this.isSingleMandateSupported;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRecurringMandateSupported() {
        return this.isRecurringMandateSupported;
    }

    @NotNull
    public final ShouldShowMandateCallbackResult copy(boolean isSingleMandateSupported, boolean isRecurringMandateSupported) {
        return new ShouldShowMandateCallbackResult(isSingleMandateSupported, isRecurringMandateSupported);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShouldShowMandateCallbackResult)) {
            return false;
        }
        ShouldShowMandateCallbackResult shouldShowMandateCallbackResult = (ShouldShowMandateCallbackResult) other;
        return this.isSingleMandateSupported == shouldShowMandateCallbackResult.isSingleMandateSupported && this.isRecurringMandateSupported == shouldShowMandateCallbackResult.isRecurringMandateSupported;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean z = this.isSingleMandateSupported;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i2 = r0 * 31;
        boolean z2 = this.isRecurringMandateSupported;
        return i2 + (z2 ? 1 : z2);
    }

    public final boolean isRecurringMandateSupported() {
        return this.isRecurringMandateSupported;
    }

    public final boolean isSingleMandateSupported() {
        return this.isSingleMandateSupported;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ShouldShowMandateCallbackResult(isSingleMandateSupported=");
        sb.append(this.isSingleMandateSupported);
        sb.append(", isRecurringMandateSupported=");
        return l.x(sb, this.isRecurringMandateSupported, ')');
    }
}
