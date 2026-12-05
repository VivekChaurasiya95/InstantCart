package in.swiggy.android.tejas.feature.openboxdelivery.models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.util.Constants;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/feature/openboxdelivery/models/StylizedText;", "Landroid/os/Parcelable;", "", Constants.SessionReplay.OFFLINE_KEY_BODY, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "highlightPreString", "f", "highlightPostString", "e", "highlightedTextColour", "g", "normalTextColour", "h", "startImageId", "i", "endImageId", "c", "backgroundColor", "getBackgroundColor", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class StylizedText implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<StylizedText> CREATOR = new a();

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final String body;

    @NotNull
    private final String endImageId;

    @NotNull
    private final String highlightPostString;

    @NotNull
    private final String highlightPreString;

    @NotNull
    private final String highlightedTextColour;

    @NotNull
    private final String normalTextColour;

    @NotNull
    private final String startImageId;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StylizedText(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new StylizedText[i2];
        }
    }

    public StylizedText(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        androidx.compose.ui.unit.a.u(str6, str7, str8);
        this.body = str;
        this.highlightPreString = str2;
        this.highlightPostString = str3;
        this.highlightedTextColour = str4;
        this.normalTextColour = str5;
        this.startImageId = str6;
        this.endImageId = str7;
        this.backgroundColor = str8;
    }

    public static StylizedText a(StylizedText stylizedText, String str) {
        String str2 = stylizedText.highlightPreString;
        String str3 = stylizedText.highlightPostString;
        String str4 = stylizedText.highlightedTextColour;
        String str5 = stylizedText.normalTextColour;
        String str6 = stylizedText.startImageId;
        String str7 = stylizedText.endImageId;
        String str8 = stylizedText.backgroundColor;
        androidx.compose.ui.unit.a.w(str2, str3, str4, str5, str6);
        str7.getClass();
        str8.getClass();
        return new StylizedText(str, str2, str3, str4, str5, str6, str7, str8);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEndImageId() {
        return this.endImageId;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getHighlightPostString() {
        return this.highlightPostString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StylizedText)) {
            return false;
        }
        StylizedText stylizedText = (StylizedText) obj;
        return Intrinsics.e(this.body, stylizedText.body) && Intrinsics.e(this.highlightPreString, stylizedText.highlightPreString) && Intrinsics.e(this.highlightPostString, stylizedText.highlightPostString) && Intrinsics.e(this.highlightedTextColour, stylizedText.highlightedTextColour) && Intrinsics.e(this.normalTextColour, stylizedText.normalTextColour) && Intrinsics.e(this.startImageId, stylizedText.startImageId) && Intrinsics.e(this.endImageId, stylizedText.endImageId) && Intrinsics.e(this.backgroundColor, stylizedText.backgroundColor);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getHighlightPreString() {
        return this.highlightPreString;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getHighlightedTextColour() {
        return this.highlightedTextColour;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getNormalTextColour() {
        return this.normalTextColour;
    }

    public final int hashCode() {
        return this.backgroundColor.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(this.body.hashCode() * 31, 31, this.highlightPreString), 31, this.highlightPostString), 31, this.highlightedTextColour), 31, this.normalTextColour), 31, this.startImageId), 31, this.endImageId);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getStartImageId() {
        return this.startImageId;
    }

    public final String toString() {
        String str = this.body;
        String str2 = this.highlightPreString;
        String str3 = this.highlightPostString;
        String str4 = this.highlightedTextColour;
        String str5 = this.normalTextColour;
        String str6 = this.startImageId;
        String str7 = this.endImageId;
        String str8 = this.backgroundColor;
        StringBuilder sbW = w.w("StylizedText(body=", str, ", highlightPreString=", str2, ", highlightPostString=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", highlightedTextColour=", str4, ", normalTextColour=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", startImageId=", str6, ", endImageId=");
        return l.w(sbW, str7, ", backgroundColor=", str8, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.body);
        parcel.writeString(this.highlightPreString);
        parcel.writeString(this.highlightPostString);
        parcel.writeString(this.highlightedTextColour);
        parcel.writeString(this.normalTextColour);
        parcel.writeString(this.startImageId);
        parcel.writeString(this.endImageId);
        parcel.writeString(this.backgroundColor);
    }
}
