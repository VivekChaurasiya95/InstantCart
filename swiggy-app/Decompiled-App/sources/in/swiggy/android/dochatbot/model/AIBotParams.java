package in.swiggy.android.dochatbot.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.android.material.internal.f;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lin/swiggy/android/dochatbot/model/AIBotParams;", "Landroid/os/Parcelable;", "in/swiggy/android/nux/loginlimit/h", "do-chat-bot"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AIBotParams implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AIBotParams> CREATOR = new f(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45528a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f45530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f45531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f45532f;

    public AIBotParams(String str, String str2, String str3, String str4, boolean z, String str5) {
        this.f45528a = str;
        this.b = str2;
        this.f45529c = str3;
        this.f45530d = z;
        this.f45531e = str4;
        this.f45532f = str5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIBotParams)) {
            return false;
        }
        AIBotParams aIBotParams = (AIBotParams) obj;
        return Intrinsics.e(this.f45528a, aIBotParams.f45528a) && Intrinsics.e(this.b, aIBotParams.b) && Intrinsics.e(this.f45529c, aIBotParams.f45529c) && this.f45530d == aIBotParams.f45530d && Intrinsics.e(this.f45531e, aIBotParams.f45531e) && Intrinsics.e(this.f45532f, aIBotParams.f45532f);
    }

    public final int hashCode() {
        String str = this.f45528a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f45529c;
        int iC = w.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f45530d);
        String str4 = this.f45531e;
        int iHashCode3 = (iC + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f45532f;
        return iHashCode3 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("AIBotParams(source=", this.f45528a, ", id=", this.b, ", prompt=");
        androidx.compose.ui.unit.a.A(sbW, this.f45529c, ", isReview=", this.f45530d, ", subPage=");
        return l.w(sbW, this.f45531e, ", modelName=", this.f45532f, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.f45528a);
        parcel.writeString(this.b);
        parcel.writeString(this.f45529c);
        parcel.writeInt(this.f45530d ? 1 : 0);
        parcel.writeString(this.f45531e);
        parcel.writeString(this.f45532f);
    }

    public /* synthetic */ AIBotParams() {
        this(null, null, null, null, false, null);
    }
}
