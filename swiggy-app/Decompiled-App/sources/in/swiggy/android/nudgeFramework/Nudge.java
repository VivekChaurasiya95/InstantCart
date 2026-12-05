package in.swiggy.android.nudgeFramework;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.w;
import in.swiggy.android.nudgeFramework.network.models.NudgeCta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/nudgeFramework/Nudge;", "Landroid/os/Parcelable;", "nudgeFramework"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class Nudge implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Nudge> CREATOR = new com.google.android.material.internal.e(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60496a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f60499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final NudgeType f60500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final NudgeTargetScreen f60501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f60502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final NudgeCta f60503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final NudgePriority f60504j;

    public Nudge(String str, String str2, String str3, String str4, String str5, NudgeType nudgeType, NudgeTargetScreen nudgeTargetScreen, String str6, NudgeCta nudgeCta, NudgePriority nudgePriority) {
        str.getClass();
        nudgeType.getClass();
        nudgeTargetScreen.getClass();
        str6.getClass();
        nudgePriority.getClass();
        this.f60496a = str;
        this.b = str2;
        this.f60497c = str3;
        this.f60498d = str4;
        this.f60499e = str5;
        this.f60500f = nudgeType;
        this.f60501g = nudgeTargetScreen;
        this.f60502h = str6;
        this.f60503i = nudgeCta;
        this.f60504j = nudgePriority;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getF60499e() {
        return this.f60499e;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final NudgeCta getF60503i() {
        return this.f60503i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Nudge)) {
            return false;
        }
        Nudge nudge = (Nudge) obj;
        return Intrinsics.e(this.f60496a, nudge.f60496a) && Intrinsics.e(this.b, nudge.b) && Intrinsics.e(this.f60497c, nudge.f60497c) && Intrinsics.e(this.f60498d, nudge.f60498d) && Intrinsics.e(this.f60499e, nudge.f60499e) && this.f60500f == nudge.f60500f && this.f60501g == nudge.f60501g && Intrinsics.e(this.f60502h, nudge.f60502h) && Intrinsics.e(this.f60503i, nudge.f60503i) && this.f60504j == nudge.f60504j;
    }

    public final int hashCode() {
        int iHashCode = this.f60496a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f60497c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f60498d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f60499e;
        int iB = w.b((this.f60501g.hashCode() + ((this.f60500f.hashCode() + ((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31)) * 31, 31, this.f60502h);
        NudgeCta nudgeCta = this.f60503i;
        return this.f60504j.hashCode() + ((iB + (nudgeCta != null ? nudgeCta.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Nudge(id=", this.f60496a, ", title=", this.b, ", imageId=");
        androidx.compose.ui.unit.a.z(sbW, this.f60497c, ", body=", this.f60498d, ", addressId=");
        sbW.append(this.f60499e);
        sbW.append(", nudgeType=");
        sbW.append(this.f60500f);
        sbW.append(", targetScreen=");
        sbW.append(this.f60501g);
        sbW.append(", triggerName=");
        sbW.append(this.f60502h);
        sbW.append(", cta=");
        sbW.append(this.f60503i);
        sbW.append(", nudgePriority=");
        sbW.append(this.f60504j);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f60496a);
        parcel.writeString(this.b);
        parcel.writeString(this.f60497c);
        parcel.writeString(this.f60498d);
        parcel.writeString(this.f60499e);
        parcel.writeString(this.f60500f.name());
        parcel.writeString(this.f60501g.name());
        parcel.writeString(this.f60502h);
        NudgeCta nudgeCta = this.f60503i;
        if (nudgeCta == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            nudgeCta.writeToParcel(parcel, i2);
        }
        parcel.writeString(this.f60504j.name());
    }
}
