package androidx.databinding;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import androidx.activity.result.ActivityResult;
import androidx.work.multiprocess.parcelable.ParcelableForegroundRequestInfo;
import androidx.work.multiprocess.parcelable.ParcelableRemoteWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableRuntimeExtras;
import androidx.work.multiprocess.parcelable.ParcelableWorkInfo;
import androidx.work.multiprocess.parcelable.ParcelableWorkQuery;
import coil.memory.MemoryCache$Key;
import com.facebook.AuthenticationTokenClaims;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.mlkit.genai.common.GenAiException;
import java.util.LinkedHashMap;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10132a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Bundle bundle = null;
        switch (this.f10132a) {
            case 0:
                return new ObservableParcelable(parcel.readParcelable(r.class.getClassLoader()));
            case 1:
                return new a.a(parcel);
            case 2:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                if (objCreateFromParcel == null) {
                    return null;
                }
                MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                String strG = android.support.v4.media.a.g(mediaDescription);
                CharSequence charSequenceI = android.support.v4.media.a.i(mediaDescription);
                CharSequence charSequenceH = android.support.v4.media.a.h(mediaDescription);
                CharSequence charSequenceC = android.support.v4.media.a.c(mediaDescription);
                Bitmap bitmapE = android.support.v4.media.a.e(mediaDescription);
                Uri uriF = android.support.v4.media.a.f(mediaDescription);
                Bundle bundleD = android.support.v4.media.a.d(mediaDescription);
                if (bundleD != null) {
                    bundleD = android.support.v4.media.session.b.a(bundleD);
                }
                Uri uriA = bundleD != null ? (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
                if (uriA == null) {
                    bundle = bundleD;
                } else if (!bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || bundleD.size() != 2) {
                    bundleD.remove("android.support.v4.media.description.MEDIA_URI");
                    bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                    bundle = bundleD;
                }
                if (uriA == null) {
                    uriA = android.support.v4.media.b.a(mediaDescription);
                }
                MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, uriA);
                mediaDescriptionCompat.f87i = mediaDescription;
                return mediaDescriptionCompat;
            case 3:
                return new RatingCompat(parcel.readFloat(), parcel.readInt());
            case 4:
                parcel.getClass();
                return new ActivityResult(parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
            case 5:
                byte b = parcel.readByte();
                ObservableByte observableByte = new ObservableByte();
                observableByte.b = b;
                return observableByte;
            case 6:
                return new ObservableDouble(parcel.readDouble());
            case 7:
                short s = (short) parcel.readInt();
                ObservableShort observableShort = new ObservableShort();
                observableShort.b = s;
                return observableShort;
            case 8:
                return new ParcelableForegroundRequestInfo(parcel);
            case 9:
                return new ParcelableRemoteWorkRequest(parcel);
            case 10:
                return new ParcelableRuntimeExtras(parcel);
            case 11:
                return new ParcelableWorkInfo(parcel);
            case 12:
                return new ParcelableWorkQuery(parcel);
            case 13:
                String string = parcel.readString();
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
                return new MemoryCache$Key(string, linkedHashMap);
            case 14:
                parcel.getClass();
                return new AuthenticationTokenClaims(parcel);
            case 15:
                parcel.getClass();
                return new GraphRequest$ParcelableResourceWithMimeType(parcel);
            case 16:
                return new DrmInitData(parcel);
            case 17:
                return new EventMessage(parcel);
            case 18:
                return new VorbisComment(parcel);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new IcyInfo(parcel);
            case 20:
                return new BinaryFrame(parcel);
            case 21:
                return new ChapterTocFrame(parcel);
            case 22:
                return new GeobFrame(parcel);
            case 23:
                return new MlltFrame(parcel);
            case 24:
                return new TextInformationFrame(parcel);
            case 25:
                return new MdtaMetadataEntry(parcel);
            case 26:
                return new SmtaMetadataEntry(parcel);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new SpliceInsertCommand(parcel);
            case 28:
                return new SpliceScheduleCommand(parcel);
            default:
                return new com.google.android.exoplayer2.metadata.vorbis.VorbisComment(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f10132a) {
            case 0:
                return new ObservableParcelable[i2];
            case 1:
                return new a.a[i2];
            case 2:
                return new MediaDescriptionCompat[i2];
            case 3:
                return new RatingCompat[i2];
            case 4:
                return new ActivityResult[i2];
            case 5:
                return new ObservableByte[i2];
            case 6:
                return new ObservableDouble[i2];
            case 7:
                return new ObservableShort[i2];
            case 8:
                return new ParcelableForegroundRequestInfo[i2];
            case 9:
                return new ParcelableRemoteWorkRequest[i2];
            case 10:
                return new ParcelableRuntimeExtras[i2];
            case 11:
                return new ParcelableWorkInfo[i2];
            case 12:
                return new ParcelableWorkQuery[i2];
            case 13:
                return new MemoryCache$Key[i2];
            case 14:
                return new AuthenticationTokenClaims[i2];
            case 15:
                return new GraphRequest$ParcelableResourceWithMimeType[i2];
            case 16:
                return new DrmInitData[i2];
            case 17:
                return new EventMessage[i2];
            case 18:
                return new VorbisComment[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new IcyInfo[i2];
            case 20:
                return new BinaryFrame[i2];
            case 21:
                return new ChapterTocFrame[i2];
            case 22:
                return new GeobFrame[i2];
            case 23:
                return new MlltFrame[i2];
            case 24:
                return new TextInformationFrame[i2];
            case 25:
                return new MdtaMetadataEntry[i2];
            case 26:
                return new SmtaMetadataEntry[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new SpliceInsertCommand[i2];
            case 28:
                return new SpliceScheduleCommand[i2];
            default:
                return new com.google.android.exoplayer2.metadata.vorbis.VorbisComment[i2];
        }
    }
}
