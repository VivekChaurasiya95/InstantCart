package in.swiggy.android.tejas.feature.home.model.primaryfilter;

import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/home/model/primaryfilter/VegModeUserPrefOption;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "field", "b", "", "isChecked", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class VegModeUserPrefOption implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<VegModeUserPrefOption> CREATOR = new a();
    private final String field;
    private final Boolean isChecked;
    private final String text;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new VegModeUserPrefOption(string, string2, boolValueOf);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new VegModeUserPrefOption[i2];
        }
    }

    public /* synthetic */ VegModeUserPrefOption(String str, String str2, int i2) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (Boolean) null);
    }

    public static VegModeUserPrefOption a(VegModeUserPrefOption vegModeUserPrefOption, Boolean bool) {
        String str = vegModeUserPrefOption.text;
        String str2 = vegModeUserPrefOption.field;
        vegModeUserPrefOption.getClass();
        return new VegModeUserPrefOption(str, str2, bool);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getField() {
        return this.field;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Boolean getIsChecked() {
        return this.isChecked;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VegModeUserPrefOption)) {
            return false;
        }
        VegModeUserPrefOption vegModeUserPrefOption = (VegModeUserPrefOption) obj;
        return Intrinsics.e(this.text, vegModeUserPrefOption.text) && Intrinsics.e(this.field, vegModeUserPrefOption.field) && Intrinsics.e(this.isChecked, vegModeUserPrefOption.isChecked);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.field;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isChecked;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.field;
        return k.j(w.w("VegModeUserPrefOption(text=", str, ", field=", str2, ", isChecked="), this.isChecked, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.field);
        Boolean bool = this.isChecked;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
    }

    public VegModeUserPrefOption(String str, String str2, Boolean bool) {
        this.text = str;
        this.field = str2;
        this.isChecked = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VegModeUserPrefOption() {
        String str = null;
        this(str, str, 7);
    }
}
