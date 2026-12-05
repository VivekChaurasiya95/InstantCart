package com.google.android.gms.maps.model;

import android.content.Intent;
import android.content.IntentSender;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.os.ResultReceiver;
import androidx.activity.result.IntentSenderRequest;
import androidx.databinding.ObservableChar;
import androidx.databinding.ObservableLong;
import androidx.versionedparcelable.ParcelImpl;
import androidx.work.multiprocess.parcelable.ParcelableInterruptRequest;
import androidx.work.multiprocess.parcelable.ParcelableResult;
import androidx.work.multiprocess.parcelable.ParcelableUpdateRequest;
import androidx.work.multiprocess.parcelable.ParcelableWorkInfos;
import androidx.work.multiprocess.parcelable.ParcelableWorkerParameters;
import com.facebook.AuthenticationToken;
import com.facebook.AuthenticationTokenHeader;
import com.facebook.Profile;
import com.google.android.exoplayer2.metadata.dvbsi.AppInfoTable;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import com.google.android.exoplayer2.offline.DownloadRequest;
import com.google.android.gms.maps.model.j;
import com.google.mlkit.genai.common.GenAiException;
import java.util.ArrayList;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21308a;

    public /* synthetic */ j(int i2) {
        this.f21308a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        android.support.v4.os.b bVar = null;
        switch (this.f21308a) {
            case 0:
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayListA = null;
                int iA0 = 0;
                int iA1 = 0;
                boolean zT = false;
                boolean zT2 = false;
                boolean zT3 = false;
                int iA2 = 0;
                float fX = 0.0f;
                float fX2 = 0.0f;
                ArrayList arrayListA2 = null;
                while (parcel.dataPosition() < iM0) {
                    int i2 = parcel.readInt();
                    switch ((char) i2) {
                        case 2:
                            arrayListA2 = in.swiggy.android.feature.logout.a.A(parcel, i2, LatLng.CREATOR);
                            break;
                        case 3:
                            ClassLoader classLoader = j.class.getClassLoader();
                            int iE0 = in.swiggy.android.feature.logout.a.e0(i2, parcel);
                            int iDataPosition = parcel.dataPosition();
                            if (iE0 != 0) {
                                parcel.readList(arrayList, classLoader);
                                parcel.setDataPosition(iDataPosition + iE0);
                            }
                            break;
                        case 4:
                            fX = in.swiggy.android.feature.logout.a.X(i2, parcel);
                            break;
                        case 5:
                            iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                            break;
                        case 6:
                            iA1 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                            break;
                        case 7:
                            fX2 = in.swiggy.android.feature.logout.a.X(i2, parcel);
                            break;
                        case '\b':
                            zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                            break;
                        case '\t':
                            zT2 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                            break;
                        case '\n':
                            zT3 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                            break;
                        case 11:
                            iA2 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                            break;
                        case '\f':
                            arrayListA = in.swiggy.android.feature.logout.a.A(parcel, i2, PatternItem.CREATOR);
                            break;
                        default:
                            in.swiggy.android.feature.logout.a.i0(i2, parcel);
                            break;
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                return new PolygonOptions(arrayListA2, arrayList, fX, iA0, iA1, fX2, zT, zT2, zT3, iA2, arrayListA);
            case 1:
                return new Parcelable(parcel) { // from class: android.support.v4.media.MediaBrowserCompat$MediaItem
                    public static final Parcelable.Creator<MediaBrowserCompat$MediaItem> CREATOR = new j(1);

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final int f79a;
                    public final MediaDescriptionCompat b;

                    {
                        this.f79a = parcel.readInt();
                        this.b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        return "MediaItem{mFlags=" + this.f79a + ", mDescription=" + this.b + '}';
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i3) {
                        parcel2.writeInt(this.f79a);
                        this.b.writeToParcel(parcel2, i3);
                    }
                };
            case 2:
                return new MediaMetadataCompat(parcel);
            case 3:
                ResultReceiver resultReceiver = new ResultReceiver();
                IBinder strongBinder = parcel.readStrongBinder();
                int i3 = android.support.v4.os.c.b;
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(android.support.v4.os.b.b0);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof android.support.v4.os.b)) {
                        android.support.v4.os.a aVar = new android.support.v4.os.a();
                        aVar.f112a = strongBinder;
                        bVar = aVar;
                    } else {
                        bVar = (android.support.v4.os.b) iInterfaceQueryLocalInterface;
                    }
                }
                resultReceiver.f111a = bVar;
                return resultReceiver;
            case 4:
                parcel.getClass();
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                parcelable.getClass();
                return new IntentSenderRequest((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 5:
                char c2 = (char) parcel.readInt();
                ObservableChar observableChar = new ObservableChar();
                observableChar.b = c2;
                return observableChar;
            case 6:
                return new ObservableLong(parcel.readLong());
            case 7:
                return new ParcelImpl(parcel);
            case 8:
                parcel.getClass();
                String string = parcel.readString();
                string.getClass();
                return new ParcelableInterruptRequest(string, parcel.readInt());
            case 9:
                return new ParcelableResult(parcel);
            case 10:
                return new ParcelableUpdateRequest(parcel);
            case 11:
                return new ParcelableWorkInfos(parcel);
            case 12:
                return new ParcelableWorkerParameters(parcel);
            case 13:
                parcel.getClass();
                return new AuthenticationToken(parcel);
            case 14:
                parcel.getClass();
                return new AuthenticationTokenHeader(parcel);
            case 15:
                parcel.getClass();
                return new Profile(parcel);
            case 16:
                String string2 = parcel.readString();
                string2.getClass();
                return new AppInfoTable(parcel.readInt(), string2);
            case 17:
                return new PictureFrame(parcel);
            case 18:
                return new IcyHeaders(parcel);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new ApicFrame(parcel);
            case 20:
                return new ChapterFrame(parcel);
            case 21:
                return new CommentFrame(parcel);
            case 22:
                return new InternalFrame(parcel);
            case 23:
                return new PrivFrame(parcel);
            case 24:
                return new UrlLinkFrame(parcel);
            case 25:
                return new MotionPhotoMetadata(parcel);
            case 26:
                return new PrivateCommand(parcel);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new SpliceNullCommand();
            case 28:
                return new TimeSignalCommand(parcel.readLong(), parcel.readLong());
            default:
                return new DownloadRequest(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.f21308a) {
            case 0:
                return new PolygonOptions[i2];
            case 1:
                return new MediaBrowserCompat$MediaItem[i2];
            case 2:
                return new MediaMetadataCompat[i2];
            case 3:
                return new ResultReceiver[i2];
            case 4:
                return new IntentSenderRequest[i2];
            case 5:
                return new ObservableChar[i2];
            case 6:
                return new ObservableLong[i2];
            case 7:
                return new ParcelImpl[i2];
            case 8:
                return new ParcelableInterruptRequest[i2];
            case 9:
                return new ParcelableResult[i2];
            case 10:
                return new ParcelableUpdateRequest[i2];
            case 11:
                return new ParcelableWorkInfos[i2];
            case 12:
                return new ParcelableWorkerParameters[i2];
            case 13:
                return new AuthenticationToken[i2];
            case 14:
                return new AuthenticationTokenHeader[i2];
            case 15:
                return new Profile[i2];
            case 16:
                return new AppInfoTable[i2];
            case 17:
                return new PictureFrame[i2];
            case 18:
                return new IcyHeaders[i2];
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new ApicFrame[i2];
            case 20:
                return new ChapterFrame[i2];
            case 21:
                return new CommentFrame[i2];
            case 22:
                return new InternalFrame[i2];
            case 23:
                return new PrivFrame[i2];
            case 24:
                return new UrlLinkFrame[i2];
            case 25:
                return new MotionPhotoMetadata[i2];
            case 26:
                return new PrivateCommand[i2];
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new SpliceNullCommand[i2];
            case 28:
                return new TimeSignalCommand[i2];
            default:
                return new DownloadRequest[i2];
        }
    }
}
