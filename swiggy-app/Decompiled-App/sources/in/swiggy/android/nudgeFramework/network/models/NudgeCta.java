package in.swiggy.android.nudgeFramework.network.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.dagger.j4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\r"}, d2 = {"Lin/swiggy/android/nudgeFramework/network/models/NudgeCta;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "ctaText", "", "Lin/swiggy/android/nudgeFramework/network/models/NudgeAction;", "b", "Ljava/util/List;", "()Ljava/util/List;", "nudgeActions", "nudgeFramework"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NudgeCta implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<NudgeCta> CREATOR = new com.google.android.material.internal.e(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cta_text")
    private final String ctaText;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("nudge_actions")
    private final List<NudgeAction> nudgeActions;

    public NudgeCta(String str, ArrayList arrayList) {
        this.ctaText = str;
        this.nudgeActions = arrayList;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getNudgeActions() {
        return this.nudgeActions;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NudgeCta)) {
            return false;
        }
        NudgeCta nudgeCta = (NudgeCta) obj;
        return Intrinsics.e(this.ctaText, nudgeCta.ctaText) && Intrinsics.e(this.nudgeActions, nudgeCta.nudgeActions);
    }

    public final int hashCode() {
        String str = this.ctaText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NudgeAction> list = this.nudgeActions;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return androidx.activity.a.j("NudgeCta(ctaText=", this.ctaText, ", nudgeActions=", this.nudgeActions, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.ctaText);
        List<NudgeAction> list = this.nudgeActions;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itN = j4.n(parcel, 1, list);
        while (itN.hasNext()) {
            ((NudgeAction) itN.next()).writeToParcel(parcel, i2);
        }
    }
}
