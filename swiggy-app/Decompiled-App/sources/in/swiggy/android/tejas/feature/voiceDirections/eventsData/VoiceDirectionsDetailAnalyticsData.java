package in.swiggy.android.tejas.feature.voiceDirections.eventsData;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b&\b\u0087\b\u0018\u0000 &2\u00020\u00012\u00020\u0002:\u0002'(R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u0012\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\b\u0010\u0005\u0012\u0004\b\t\u0010\u0007R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010\u0005\u0012\u0004\b\u000b\u0010\u0007R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\f\u0010\u0005\u0012\u0004\b\r\u0010\u0007R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0005\u0012\u0004\b\u000f\u0010\u0007R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0005\u0012\u0004\b\u0011\u0010\u0007R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0005\u0012\u0004\b\u0013\u0010\u0007R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0005\u0012\u0004\b\u0015\u0010\u0007R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0005\u0012\u0004\b\u0017\u0010\u0007R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0005\u0012\u0004\b\u0019\u0010\u0007R\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u0005\u0012\u0004\b\u001b\u0010\u0007R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u0005\u0012\u0004\b\u001d\u0010\u0007R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u0005\u0012\u0004\b\u001f\u0010\u0007R\u001e\u0010 \u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b \u0010\u0005\u0012\u0004\b!\u0010\u0007R\u001e\u0010\"\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\"\u0010\u0005\u0012\u0004\b#\u0010\u0007R\u001e\u0010$\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b$\u0010\u0005\u0012\u0004\b%\u0010\u0007¨\u0006)"}, d2 = {"Lin/swiggy/android/tejas/feature/voiceDirections/eventsData/VoiceDirectionsDetailAnalyticsData;", "Lin/swiggy/android/tejas/feature/voiceDirections/eventsData/VoiceDirectionsBaseAnalyticsData;", "Landroid/os/Parcelable;", "", "micPermissionEnabled", "Ljava/lang/String;", "getMicPermissionEnabled$annotations", "()V", "voiceRecordingStarted", "getVoiceRecordingStarted$annotations", "recordingDuration", "getRecordingDuration$annotations", "modeOfComplete", "getModeOfComplete$annotations", "recordingErrorReason", "getRecordingErrorReason$annotations", "playBackErrorReason", "getPlayBackErrorReason$annotations", "durationAtPause", "getDurationAtPause$annotations", "typeOfPlayback", "getTypeOfPlayback$annotations", "playBackStage", "getPlayBackStage$annotations", "playbackStageDuration", "getPlaybackStageDuration$annotations", "typeOfDelete", "getTypeOfDelete$annotations", "voiceNoteDuration", "getVoiceNoteDuration$annotations", "voiceNoteCreateSource", "getVoiceNoteCreateSource$annotations", "voiceNoteUpdateFlag", "getVoiceNoteUpdateFlag$annotations", "textNoteCreateSource", "getTextNoteCreateSource$annotations", "textNoteUpdateFlag", "getTextNoteUpdateFlag$annotations", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class VoiceDirectionsDetailAnalyticsData extends VoiceDirectionsBaseAnalyticsData implements Parcelable {
    public String durationAtPause;
    public String micPermissionEnabled;
    public String modeOfComplete;
    public String playBackErrorReason;
    public String playBackStage;
    public String playbackStageDuration;
    public String recordingDuration;
    public String recordingErrorReason;
    public String textNoteCreateSource;
    public String textNoteUpdateFlag;
    public String typeOfDelete;
    public String typeOfPlayback;
    public String voiceNoteCreateSource;
    public String voiceNoteDuration;
    public String voiceNoteUpdateFlag;
    public String voiceRecordingStarted;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    public static final Parcelable.Creator<VoiceDirectionsDetailAnalyticsData> CREATOR = new c();

    public static final class c implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new VoiceDirectionsDetailAnalyticsData(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new VoiceDirectionsDetailAnalyticsData[i2];
        }
    }

    public VoiceDirectionsDetailAnalyticsData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
        super(0);
        this.micPermissionEnabled = str;
        this.voiceRecordingStarted = str2;
        this.recordingDuration = str3;
        this.modeOfComplete = str4;
        this.recordingErrorReason = str5;
        this.playBackErrorReason = str6;
        this.durationAtPause = str7;
        this.typeOfPlayback = str8;
        this.playBackStage = str9;
        this.playbackStageDuration = str10;
        this.typeOfDelete = str11;
        this.voiceNoteDuration = str12;
        this.voiceNoteCreateSource = str13;
        this.voiceNoteUpdateFlag = str14;
        this.textNoteCreateSource = str15;
        this.textNoteUpdateFlag = str16;
    }

    public final void b(String str, String str2, String str3, String str4, String str5) {
        androidx.compose.ui.unit.a.u(str, str4, str5);
        this.typeOfPlayback = str;
        this.playBackStage = str2;
        this.playbackStageDuration = str3;
        this.playBackErrorReason = str4;
        this.recordingDuration = str5;
        this.modeOfComplete = null;
        this.micPermissionEnabled = null;
        this.voiceRecordingStarted = null;
        this.recordingErrorReason = null;
        this.durationAtPause = null;
        this.typeOfDelete = null;
        this.voiceNoteDuration = null;
        this.voiceNoteCreateSource = null;
        this.voiceNoteUpdateFlag = null;
        this.textNoteCreateSource = null;
        this.textNoteUpdateFlag = null;
        this.landing_source = null;
    }

    public final void c(String str, String str2) {
        str.getClass();
        this.recordingDuration = str;
        this.modeOfComplete = str2;
        this.micPermissionEnabled = null;
        this.voiceRecordingStarted = null;
        this.recordingErrorReason = null;
        this.playBackErrorReason = null;
        this.durationAtPause = null;
        this.typeOfPlayback = null;
        this.playBackStage = null;
        this.playbackStageDuration = null;
        this.typeOfDelete = null;
        this.voiceNoteDuration = null;
        this.voiceNoteCreateSource = null;
        this.voiceNoteUpdateFlag = null;
        this.textNoteCreateSource = null;
        this.textNoteUpdateFlag = null;
        this.landing_source = null;
    }

    @Override // in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this.voiceNoteCreateSource = str;
        this.voiceNoteUpdateFlag = str2;
        this.voiceNoteDuration = this.recordingDuration;
        this.recordingDuration = null;
        this.addressId = str3;
        this.voiceNoteUri = str4;
        this.textNote = str5;
        this.textNoteUpdateFlag = String.valueOf(bool);
        this.modeOfComplete = null;
        if (bool.equals(Boolean.TRUE)) {
            this.textNoteCreateSource = "cart-half-card";
        }
        this.landing_source = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceDirectionsDetailAnalyticsData)) {
            return false;
        }
        VoiceDirectionsDetailAnalyticsData voiceDirectionsDetailAnalyticsData = (VoiceDirectionsDetailAnalyticsData) obj;
        return Intrinsics.e(this.micPermissionEnabled, voiceDirectionsDetailAnalyticsData.micPermissionEnabled) && Intrinsics.e(this.voiceRecordingStarted, voiceDirectionsDetailAnalyticsData.voiceRecordingStarted) && Intrinsics.e(this.recordingDuration, voiceDirectionsDetailAnalyticsData.recordingDuration) && Intrinsics.e(this.modeOfComplete, voiceDirectionsDetailAnalyticsData.modeOfComplete) && Intrinsics.e(this.recordingErrorReason, voiceDirectionsDetailAnalyticsData.recordingErrorReason) && Intrinsics.e(this.playBackErrorReason, voiceDirectionsDetailAnalyticsData.playBackErrorReason) && Intrinsics.e(this.durationAtPause, voiceDirectionsDetailAnalyticsData.durationAtPause) && Intrinsics.e(this.typeOfPlayback, voiceDirectionsDetailAnalyticsData.typeOfPlayback) && Intrinsics.e(this.playBackStage, voiceDirectionsDetailAnalyticsData.playBackStage) && Intrinsics.e(this.playbackStageDuration, voiceDirectionsDetailAnalyticsData.playbackStageDuration) && Intrinsics.e(this.typeOfDelete, voiceDirectionsDetailAnalyticsData.typeOfDelete) && Intrinsics.e(this.voiceNoteDuration, voiceDirectionsDetailAnalyticsData.voiceNoteDuration) && Intrinsics.e(this.voiceNoteCreateSource, voiceDirectionsDetailAnalyticsData.voiceNoteCreateSource) && Intrinsics.e(this.voiceNoteUpdateFlag, voiceDirectionsDetailAnalyticsData.voiceNoteUpdateFlag) && Intrinsics.e(this.textNoteCreateSource, voiceDirectionsDetailAnalyticsData.textNoteCreateSource) && Intrinsics.e(this.textNoteUpdateFlag, voiceDirectionsDetailAnalyticsData.textNoteUpdateFlag);
    }

    public final void f(String str) {
        str.getClass();
        this.recordingDuration = str;
        this.modeOfComplete = "user_driven";
        this.micPermissionEnabled = null;
        this.voiceRecordingStarted = null;
        this.recordingErrorReason = null;
        this.playBackErrorReason = null;
        this.durationAtPause = null;
        this.typeOfPlayback = null;
        this.playBackStage = null;
        this.playbackStageDuration = null;
        this.typeOfDelete = null;
        this.voiceNoteDuration = null;
        this.voiceNoteCreateSource = null;
        this.voiceNoteUpdateFlag = null;
        this.textNoteCreateSource = null;
        this.textNoteUpdateFlag = null;
        this.landing_source = null;
    }

    public final void g(String str, String str2, String str3) {
        str.getClass();
        this.micPermissionEnabled = str;
        if (str2 == null) {
            str2 = "";
        }
        this.voiceRecordingStarted = str2;
        if (str3 == null) {
            str3 = "";
        }
        this.recordingErrorReason = str3;
        this.recordingDuration = null;
        this.modeOfComplete = null;
        this.playBackErrorReason = null;
        this.durationAtPause = null;
        this.typeOfPlayback = null;
        this.playBackStage = null;
        this.playbackStageDuration = null;
        this.typeOfDelete = null;
        this.voiceNoteDuration = null;
        this.voiceNoteCreateSource = null;
        this.voiceNoteUpdateFlag = null;
        this.textNoteCreateSource = null;
        this.textNoteUpdateFlag = null;
        this.landing_source = null;
    }

    public final int hashCode() {
        String str = this.micPermissionEnabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.voiceRecordingStarted;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.recordingDuration;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.modeOfComplete;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.recordingErrorReason;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.playBackErrorReason;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.durationAtPause;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.typeOfPlayback;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.playBackStage;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.playbackStageDuration;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.typeOfDelete;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.voiceNoteDuration;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.voiceNoteCreateSource;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.voiceNoteUpdateFlag;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.textNoteCreateSource;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.textNoteUpdateFlag;
        return iHashCode15 + (str16 != null ? str16.hashCode() : 0);
    }

    public final String toString() {
        String str = this.micPermissionEnabled;
        String str2 = this.voiceRecordingStarted;
        String str3 = this.recordingDuration;
        String str4 = this.modeOfComplete;
        String str5 = this.recordingErrorReason;
        String str6 = this.playBackErrorReason;
        String str7 = this.durationAtPause;
        String str8 = this.typeOfPlayback;
        String str9 = this.playBackStage;
        String str10 = this.playbackStageDuration;
        String str11 = this.typeOfDelete;
        String str12 = this.voiceNoteDuration;
        String str13 = this.voiceNoteCreateSource;
        String str14 = this.voiceNoteUpdateFlag;
        String str15 = this.textNoteCreateSource;
        String str16 = this.textNoteUpdateFlag;
        StringBuilder sbW = w.w("VoiceDirectionsDetailAnalyticsData(micPermissionEnabled=", str, ", voiceRecordingStarted=", str2, ", recordingDuration=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", modeOfComplete=", str4, ", recordingErrorReason=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", playBackErrorReason=", str6, ", durationAtPause=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", typeOfPlayback=", str8, ", playBackStage=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", playbackStageDuration=", str10, ", typeOfDelete=");
        androidx.compose.ui.unit.a.z(sbW, str11, ", voiceNoteDuration=", str12, ", voiceNoteCreateSource=");
        androidx.compose.ui.unit.a.z(sbW, str13, ", voiceNoteUpdateFlag=", str14, ", textNoteCreateSource=");
        return l.w(sbW, str15, ", textNoteUpdateFlag=", str16, ")");
    }

    @Override // in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.micPermissionEnabled);
        parcel.writeString(this.voiceRecordingStarted);
        parcel.writeString(this.recordingDuration);
        parcel.writeString(this.modeOfComplete);
        parcel.writeString(this.recordingErrorReason);
        parcel.writeString(this.playBackErrorReason);
        parcel.writeString(this.durationAtPause);
        parcel.writeString(this.typeOfPlayback);
        parcel.writeString(this.playBackStage);
        parcel.writeString(this.playbackStageDuration);
        parcel.writeString(this.typeOfDelete);
        parcel.writeString(this.voiceNoteDuration);
        parcel.writeString(this.voiceNoteCreateSource);
        parcel.writeString(this.voiceNoteUpdateFlag);
        parcel.writeString(this.textNoteCreateSource);
        parcel.writeString(this.textNoteUpdateFlag);
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsDetailAnalyticsData$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public VoiceDirectionsDetailAnalyticsData() {
        this(0);
    }

    public /* synthetic */ VoiceDirectionsDetailAnalyticsData(int i2) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
