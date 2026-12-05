package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.exoplayer2.scheduler.a;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class WebImage extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<WebImage> CREATOR = new a(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20715a;
    public final Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20717d;

    public WebImage(int i2, Uri uri, int i3, int i4) {
        this.f20715a = i2;
        this.b = uri;
        this.f20716c = i3;
        this.f20717d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (j.t(this.b, webImage.b) && this.f20716c == webImage.f20716c && this.f20717d == webImage.f20717d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(this.f20716c), Integer.valueOf(this.f20717d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String string = this.b.toString();
        StringBuilder sbU = w.u("Image ", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, this.f20716c, this.f20717d, " ");
        sbU.append(string);
        return sbU.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20715a);
        x.X0(parcel, 2, this.b, i2, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20716c);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20717d);
        x.f1(iE1, parcel);
    }
}
