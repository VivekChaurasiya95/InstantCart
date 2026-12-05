package in.swiggy.android.instamart_base.store.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\u000eR\"\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u0012\u0004\b\n\u0010\b\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/instamart_base/store/data/CTA;", "Landroid/os/Parcelable;", "", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getText$annotations", "()V", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "getLink$annotations", "link", "Companion", "in/swiggy/android/instamart_base/store/data/a", "in/swiggy/android/instamart_base/store/data/b", "instamart-base"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class CTA implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("link")
    private final String link;

    @NotNull
    public static final b Companion = new b();

    @NotNull
    public static final Parcelable.Creator<CTA> CREATOR = new com.google.android.material.internal.e(18);

    public /* synthetic */ CTA(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, a.f54210a.getDescriptor());
            throw null;
        }
        this.text = str;
        this.link = str2;
    }

    public static final /* synthetic */ void c(CTA cta, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, cta.text);
        bVar.i(serialDescriptor, 1, z1Var, cta.link);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CTA)) {
            return false;
        }
        CTA cta = (CTA) obj;
        return Intrinsics.e(this.text, cta.text) && Intrinsics.e(this.link, cta.link);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.link;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CTA(text=", this.text, ", link=", this.link, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.text);
        parcel.writeString(this.link);
    }

    public CTA(String str, String str2) {
        this.text = str;
        this.link = str2;
    }
}
