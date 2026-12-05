package in.swiggy.android.track;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.b0;
import com.swiggy.gandalf.widgets.v2.HalfCardInfo;
import in.swiggy.android.track.v4.deeplink.model.QuickActionLoaderData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HalfCardInfo f66300a;
    public final QuickActionLoaderData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66301c = j.launchTrackQuickActionHalfCardFragment;

    public e(HalfCardInfo halfCardInfo, QuickActionLoaderData quickActionLoaderData) {
        this.f66300a = halfCardInfo;
        this.b = quickActionLoaderData;
    }

    @Override // androidx.navigation.b0
    public final Bundle a() {
        Bundle bundle = new Bundle();
        boolean zIsAssignableFrom = Parcelable.class.isAssignableFrom(HalfCardInfo.class);
        Serializable serializable = this.f66300a;
        if (zIsAssignableFrom) {
            bundle.putParcelable("halfCardInfo", (Parcelable) serializable);
        } else {
            if (!Serializable.class.isAssignableFrom(HalfCardInfo.class)) {
                kotlinx.io.a.y(HalfCardInfo.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                return null;
            }
            bundle.putSerializable("halfCardInfo", serializable);
        }
        boolean zIsAssignableFrom2 = Parcelable.class.isAssignableFrom(QuickActionLoaderData.class);
        Parcelable parcelable = this.b;
        if (zIsAssignableFrom2) {
            bundle.putParcelable("quickActionLoaderData", parcelable);
            return bundle;
        }
        if (Serializable.class.isAssignableFrom(QuickActionLoaderData.class)) {
            bundle.putSerializable("quickActionLoaderData", (Serializable) parcelable);
            return bundle;
        }
        kotlinx.io.a.y(QuickActionLoaderData.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
        return null;
    }

    @Override // androidx.navigation.b0
    public final int b() {
        return this.f66301c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f66300a, eVar.f66300a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        HalfCardInfo halfCardInfo = this.f66300a;
        int iHashCode = (halfCardInfo == null ? 0 : halfCardInfo.hashCode()) * 31;
        QuickActionLoaderData quickActionLoaderData = this.b;
        return iHashCode + (quickActionLoaderData != null ? quickActionLoaderData.hashCode() : 0);
    }

    public final String toString() {
        return "LaunchTrackQuickActionHalfCardFragment(halfCardInfo=" + this.f66300a + ", quickActionLoaderData=" + this.b + ")";
    }
}
