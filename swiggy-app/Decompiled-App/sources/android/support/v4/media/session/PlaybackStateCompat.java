package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f97a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f98c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f99d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bundle f106k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f107a;
        public final CharSequence b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f109d;

        public CustomAction(Parcel parcel) {
            this.f107a = parcel.readString();
            this.b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f108c = parcel.readInt();
            this.f109d = parcel.readBundle(b.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.b) + ", mIcon=" + this.f108c + ", mExtras=" + this.f109d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.f107a);
            TextUtils.writeToParcel(this.b, parcel, i2);
            parcel.writeInt(this.f108c);
            parcel.writeBundle(this.f109d);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f97a = parcel.readInt();
        this.b = parcel.readLong();
        this.f99d = parcel.readFloat();
        this.f103h = parcel.readLong();
        this.f98c = parcel.readLong();
        this.f100e = parcel.readLong();
        this.f102g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f104i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f105j = parcel.readLong();
        this.f106k = parcel.readBundle(b.class.getClassLoader());
        this.f101f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f97a);
        sb.append(", position=");
        sb.append(this.b);
        sb.append(", buffered position=");
        sb.append(this.f98c);
        sb.append(", speed=");
        sb.append(this.f99d);
        sb.append(", updated=");
        sb.append(this.f103h);
        sb.append(", actions=");
        sb.append(this.f100e);
        sb.append(", error code=");
        sb.append(this.f101f);
        sb.append(", error message=");
        sb.append(this.f102g);
        sb.append(", custom actions=");
        sb.append(this.f104i);
        sb.append(", active item id=");
        return w.i(this.f105j, "}", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f97a);
        parcel.writeLong(this.b);
        parcel.writeFloat(this.f99d);
        parcel.writeLong(this.f103h);
        parcel.writeLong(this.f98c);
        parcel.writeLong(this.f100e);
        TextUtils.writeToParcel(this.f102g, parcel, i2);
        parcel.writeTypedList(this.f104i);
        parcel.writeLong(this.f105j);
        parcel.writeBundle(this.f106k);
        parcel.writeInt(this.f101f);
    }
}
