package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new r(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80a;
    public final CharSequence b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f81c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f82d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap f83e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f84f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f85g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Uri f86h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaDescription f87i;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f80a = str;
        this.b = charSequence;
        this.f81c = charSequence2;
        this.f82d = charSequence3;
        this.f83e = bitmap;
        this.f84f = uri;
        this.f85g = bundle;
        this.f86h = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.b) + ", " + ((Object) this.f81c) + ", " + ((Object) this.f82d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        MediaDescription mediaDescriptionA = this.f87i;
        if (mediaDescriptionA == null) {
            MediaDescription.Builder builderB = a.b();
            a.n(builderB, this.f80a);
            a.p(builderB, this.b);
            a.o(builderB, this.f81c);
            a.j(builderB, this.f82d);
            a.l(builderB, this.f83e);
            a.m(builderB, this.f84f);
            a.k(builderB, this.f85g);
            b.b(builderB, this.f86h);
            mediaDescriptionA = a.a(builderB);
            this.f87i = mediaDescriptionA;
        }
        mediaDescriptionA.writeToParcel(parcel, i2);
    }
}
