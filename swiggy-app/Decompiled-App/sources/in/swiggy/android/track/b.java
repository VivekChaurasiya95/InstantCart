package in.swiggy.android.track;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.b0;
import com.swiggy.gandalf.widgets.v2.RatingHalfCardInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RatingHalfCardInfo f66263a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66264c = j.launchRatingHalfCardFragment;

    public b(RatingHalfCardInfo ratingHalfCardInfo, String str) {
        this.f66263a = ratingHalfCardInfo;
        this.b = str;
    }

    @Override // androidx.navigation.b0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        boolean zIsAssignableFrom = Parcelable.class.isAssignableFrom(RatingHalfCardInfo.class);
        Serializable serializable = this.f66263a;
        if (zIsAssignableFrom) {
            bundle.putParcelable("ratingHalfCardInfo", (Parcelable) serializable);
        } else {
            if (!Serializable.class.isAssignableFrom(RatingHalfCardInfo.class)) {
                kotlinx.io.a.y(RatingHalfCardInfo.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                return null;
            }
            bundle.putSerializable("ratingHalfCardInfo", serializable);
        }
        bundle.putString("requestId", this.b);
        return bundle;
    }

    @Override // androidx.navigation.b0
    public final int b() {
        return this.f66264c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f66263a, bVar.f66263a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        RatingHalfCardInfo ratingHalfCardInfo = this.f66263a;
        return this.b.hashCode() + ((ratingHalfCardInfo == null ? 0 : ratingHalfCardInfo.hashCode()) * 31);
    }

    public final String toString() {
        return "LaunchRatingHalfCardFragment(ratingHalfCardInfo=" + this.f66263a + ", requestId=" + this.b + ")";
    }
}
