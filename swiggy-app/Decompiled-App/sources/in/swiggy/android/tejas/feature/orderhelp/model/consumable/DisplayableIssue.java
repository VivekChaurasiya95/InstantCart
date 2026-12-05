package in.swiggy.android.tejas.feature.orderhelp.model.consumable;

import android.os.Parcel;
import android.os.Parcelable;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u0017\u0010\u0016\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0016\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/model/consumable/DisplayableIssue;", "Landroid/os/Parcelable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "getDescription", "hyperlink", "getHyperlink", "hyperlinkText", "getHyperlinkText", "issueId", "getIssueId", "", "isLeaf", "Z", "()Z", "isBackupNode", "issueType", "getIssueType", "isResolutionNode", "", "Lin/swiggy/android/tejas/feature/orderhelp/model/consumable/Option;", "options", "Ljava/util/List;", "getOptions", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class DisplayableIssue implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<DisplayableIssue> CREATOR = new a();
    private final String description;
    private final String hyperlink;
    private final String hyperlinkText;
    private final boolean isBackupNode;
    private final boolean isLeaf;
    private final boolean isResolutionNode;
    private final String issueId;

    @NotNull
    private final String issueType;

    @NotNull
    private final List<Option> options;

    @NotNull
    private final String title;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            boolean z2 = parcel.readInt() != 0;
            String string6 = parcel.readString();
            boolean z3 = parcel.readInt() != 0 ? z : false;
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(parcel.readParcelable(DisplayableIssue.class.getClassLoader()));
            }
            return new DisplayableIssue(string, string2, string3, string4, string5, z, z2, string6, z3, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new DisplayableIssue[i2];
        }
    }

    public DisplayableIssue(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, String str6, boolean z3, ArrayList arrayList) {
        str.getClass();
        str6.getClass();
        this.title = str;
        this.description = str2;
        this.hyperlink = str3;
        this.hyperlinkText = str4;
        this.issueId = str5;
        this.isLeaf = z;
        this.isBackupNode = z2;
        this.issueType = str6;
        this.isResolutionNode = z3;
        this.options = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayableIssue)) {
            return false;
        }
        DisplayableIssue displayableIssue = (DisplayableIssue) obj;
        return Intrinsics.e(this.title, displayableIssue.title) && Intrinsics.e(this.description, displayableIssue.description) && Intrinsics.e(this.hyperlink, displayableIssue.hyperlink) && Intrinsics.e(this.hyperlinkText, displayableIssue.hyperlinkText) && Intrinsics.e(this.issueId, displayableIssue.issueId) && this.isLeaf == displayableIssue.isLeaf && this.isBackupNode == displayableIssue.isBackupNode && Intrinsics.e(this.issueType, displayableIssue.issueType) && this.isResolutionNode == displayableIssue.isResolutionNode && Intrinsics.e(this.options, displayableIssue.options);
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.hyperlink;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.hyperlinkText;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.issueId;
        return this.options.hashCode() + w.c(w.b(w.c(w.c((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.isLeaf), 31, this.isBackupNode), 31, this.issueType), 31, this.isResolutionNode);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.description;
        String str3 = this.hyperlink;
        String str4 = this.hyperlinkText;
        String str5 = this.issueId;
        boolean z = this.isLeaf;
        boolean z2 = this.isBackupNode;
        String str6 = this.issueType;
        boolean z3 = this.isResolutionNode;
        List<Option> list = this.options;
        StringBuilder sbW = w.w("DisplayableIssue(title=", str, ", description=", str2, ", hyperlink=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", hyperlinkText=", str4, ", issueId=");
        androidx.compose.ui.unit.a.A(sbW, str5, ", isLeaf=", z, ", isBackupNode=");
        androidx.compose.ui.unit.a.B(sbW, z2, ", issueType=", str6, ", isResolutionNode=");
        sbW.append(z3);
        sbW.append(", options=");
        sbW.append(list);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeString(this.hyperlink);
        parcel.writeString(this.hyperlinkText);
        parcel.writeString(this.issueId);
        parcel.writeInt(this.isLeaf ? 1 : 0);
        parcel.writeInt(this.isBackupNode ? 1 : 0);
        parcel.writeString(this.issueType);
        parcel.writeInt(this.isResolutionNode ? 1 : 0);
        Iterator itR = x0.r(this.options, parcel);
        while (itR.hasNext()) {
            parcel.writeParcelable((Parcelable) itR.next(), i2);
        }
    }
}
