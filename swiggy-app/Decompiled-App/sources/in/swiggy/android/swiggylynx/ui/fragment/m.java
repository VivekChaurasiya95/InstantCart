package in.swiggy.android.swiggylynx.ui.fragment;

import android.os.Bundle;
import android.os.Parcelable;
import defpackage.w;
import in.swiggy.android.swiggylynx.model.DeliveryRatingClickEventNavArgs;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.LynxSource;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class m implements androidx.navigation.g {

    @NotNull
    public static final l Companion = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LynxData f65976a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DeliveryRatingClickEventNavArgs f65978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LynxSource f65979e;

    public /* synthetic */ m(LynxData lynxData, String str, LynxSource lynxSource, int i2) {
        this(lynxData, false, (i2 & 4) != 0 ? null : str, null, (i2 & 16) != 0 ? null : lynxSource);
    }

    @NotNull
    public static final m fromBundle(@NotNull Bundle bundle) {
        DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs;
        Companion.getClass();
        bundle.getClass();
        bundle.setClassLoader(m.class.getClassLoader());
        LynxSource lynxSource = null;
        if (!bundle.containsKey("lynxData")) {
            com.google.gson.internal.c.t("Required argument \"lynxData\" is missing and does not have an android:defaultValue");
            return null;
        }
        if (!Parcelable.class.isAssignableFrom(LynxData.class) && !Serializable.class.isAssignableFrom(LynxData.class)) {
            kotlinx.io.a.y(LynxData.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
            return null;
        }
        LynxData lynxData = (LynxData) bundle.get("lynxData");
        if (lynxData == null) {
            com.google.gson.internal.c.t("Argument \"lynxData\" is marked as non-null but was passed a null value.");
            return null;
        }
        boolean z = bundle.containsKey("isFullScreen") ? bundle.getBoolean("isFullScreen") : false;
        String string = bundle.containsKey("nextStepData") ? bundle.getString("nextStepData") : null;
        if (!bundle.containsKey("delivery_rating_click_event_args")) {
            deliveryRatingClickEventNavArgs = null;
        } else {
            if (!Parcelable.class.isAssignableFrom(DeliveryRatingClickEventNavArgs.class) && !Serializable.class.isAssignableFrom(DeliveryRatingClickEventNavArgs.class)) {
                kotlinx.io.a.y(DeliveryRatingClickEventNavArgs.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                return null;
            }
            deliveryRatingClickEventNavArgs = (DeliveryRatingClickEventNavArgs) bundle.get("delivery_rating_click_event_args");
        }
        if (bundle.containsKey("source")) {
            if (!Parcelable.class.isAssignableFrom(LynxSource.class) && !Serializable.class.isAssignableFrom(LynxSource.class)) {
                kotlinx.io.a.y(LynxSource.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                return null;
            }
            lynxSource = (LynxSource) bundle.get("source");
        }
        return new m(lynxData, z, string, deliveryRatingClickEventNavArgs, lynxSource);
    }

    public final LynxData a() {
        return this.f65976a;
    }

    public final LynxSource b() {
        return this.f65979e;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        boolean zIsAssignableFrom = Parcelable.class.isAssignableFrom(LynxData.class);
        Parcelable parcelable = this.f65976a;
        if (zIsAssignableFrom) {
            parcelable.getClass();
            bundle.putParcelable("lynxData", parcelable);
        } else {
            if (!Serializable.class.isAssignableFrom(LynxData.class)) {
                kotlinx.io.a.y(LynxData.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                return null;
            }
            parcelable.getClass();
            bundle.putSerializable("lynxData", (Serializable) parcelable);
        }
        bundle.putBoolean("isFullScreen", this.b);
        bundle.putString("nextStepData", this.f65977c);
        boolean zIsAssignableFrom2 = Parcelable.class.isAssignableFrom(DeliveryRatingClickEventNavArgs.class);
        Parcelable parcelable2 = this.f65978d;
        if (zIsAssignableFrom2) {
            bundle.putParcelable("delivery_rating_click_event_args", parcelable2);
        } else if (Serializable.class.isAssignableFrom(DeliveryRatingClickEventNavArgs.class)) {
            bundle.putSerializable("delivery_rating_click_event_args", (Serializable) parcelable2);
        }
        boolean zIsAssignableFrom3 = Parcelable.class.isAssignableFrom(LynxSource.class);
        LynxSource lynxSource = this.f65979e;
        if (zIsAssignableFrom3) {
            bundle.putParcelable("source", lynxSource);
            return bundle;
        }
        if (Serializable.class.isAssignableFrom(LynxSource.class)) {
            bundle.putSerializable("source", lynxSource);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f65976a, mVar.f65976a) && this.b == mVar.b && Intrinsics.e(this.f65977c, mVar.f65977c) && Intrinsics.e(this.f65978d, mVar.f65978d) && this.f65979e == mVar.f65979e;
    }

    public final int hashCode() {
        int iC = w.c(this.f65976a.hashCode() * 31, 31, this.b);
        String str = this.f65977c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs = this.f65978d;
        int iHashCode2 = (iHashCode + (deliveryRatingClickEventNavArgs == null ? 0 : deliveryRatingClickEventNavArgs.hashCode())) * 31;
        LynxSource lynxSource = this.f65979e;
        return iHashCode2 + (lynxSource != null ? lynxSource.hashCode() : 0);
    }

    public final String toString() {
        return "LynxFragmentArgs(lynxData=" + this.f65976a + ", isFullScreen=" + this.b + ", nextStepData=" + this.f65977c + ", deliveryRatingClickEventArgs=" + this.f65978d + ", source=" + this.f65979e + ")";
    }

    public m(LynxData lynxData, boolean z, String str, DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs, LynxSource lynxSource) {
        this.f65976a = lynxData;
        this.b = z;
        this.f65977c = str;
        this.f65978d = deliveryRatingClickEventNavArgs;
        this.f65979e = lynxSource;
    }
}
