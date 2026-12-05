package in.swiggy.android.tejas.commons.oldapi.models.menu;

import com.google.firebase.remoteconfig.internal.Personalization;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/AddonVariantCombination;", "Ljava/io/Serializable;", "", "groupId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", Personalization.CHOICE_ID, "a", "", "isAvailable", "Z", "c", "()Z", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AddonVariantCombination implements Serializable {

    @NotNull
    private final String choiceId;

    @NotNull
    private final String groupId;
    private final boolean isAvailable;

    public AddonVariantCombination(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.groupId = str;
        this.choiceId = str2;
        this.isAvailable = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChoiceId() {
        return this.choiceId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddonVariantCombination)) {
            return false;
        }
        AddonVariantCombination addonVariantCombination = (AddonVariantCombination) obj;
        return Intrinsics.e(this.groupId, addonVariantCombination.groupId) && Intrinsics.e(this.choiceId, addonVariantCombination.choiceId) && this.isAvailable == addonVariantCombination.isAvailable;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isAvailable) + w.b(this.groupId.hashCode() * 31, 31, this.choiceId);
    }

    public final String toString() {
        String str = this.groupId;
        String str2 = this.choiceId;
        return w.q(w.w("AddonVariantCombination(groupId=", str, ", choiceId=", str2, ", isAvailable="), this.isAvailable, ")");
    }
}
