package in.swiggy.android.swiggylynx.ui;

import android.os.Bundle;
import android.os.Parcelable;
import in.swiggy.android.swiggylynx.model.DeliveryRatingClickEventNavArgs;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n implements androidx.navigation.g {

    @NotNull
    public static final m Companion = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LynxData f66010a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DeliveryRatingClickEventNavArgs f66011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f66014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f66015g;

    public /* synthetic */ n(LynxData lynxData, boolean z, DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs, String str, String str2, String str3, String str4, int i2) {
        this(lynxData, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : deliveryRatingClickEventNavArgs, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4);
    }

    @NotNull
    public static final n fromBundle(@NotNull Bundle bundle) {
        DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs;
        Companion.getClass();
        bundle.getClass();
        bundle.setClassLoader(n.class.getClassLoader());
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
        if (!bundle.containsKey("delivery_rating_click_event_args")) {
            deliveryRatingClickEventNavArgs = null;
        } else {
            if (!Parcelable.class.isAssignableFrom(DeliveryRatingClickEventNavArgs.class) && !Serializable.class.isAssignableFrom(DeliveryRatingClickEventNavArgs.class)) {
                kotlinx.io.a.y(DeliveryRatingClickEventNavArgs.class.getName().concat(" must implement Parcelable or Serializable or must be an Enum."));
                return null;
            }
            deliveryRatingClickEventNavArgs = (DeliveryRatingClickEventNavArgs) bundle.get("delivery_rating_click_event_args");
        }
        return new n(lynxData, z, deliveryRatingClickEventNavArgs, bundle.containsKey("orderJson") ? bundle.getString("orderJson") : null, bundle.containsKey("launchScreen") ? bundle.getString("launchScreen") : null, bundle.containsKey("source") ? bundle.getString("source") : null, bundle.containsKey(EntityTileTextContainer.TITLE) ? bundle.getString(EntityTileTextContainer.TITLE) : null);
    }

    public final LynxData a() {
        return this.f66010a;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        boolean zIsAssignableFrom = Parcelable.class.isAssignableFrom(LynxData.class);
        Parcelable parcelable = this.f66010a;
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
        boolean zIsAssignableFrom2 = Parcelable.class.isAssignableFrom(DeliveryRatingClickEventNavArgs.class);
        Parcelable parcelable2 = this.f66011c;
        if (zIsAssignableFrom2) {
            bundle.putParcelable("delivery_rating_click_event_args", parcelable2);
        } else if (Serializable.class.isAssignableFrom(DeliveryRatingClickEventNavArgs.class)) {
            bundle.putSerializable("delivery_rating_click_event_args", (Serializable) parcelable2);
        }
        bundle.putString("orderJson", this.f66012d);
        bundle.putString("launchScreen", this.f66013e);
        bundle.putString("source", this.f66014f);
        bundle.putString(EntityTileTextContainer.TITLE, this.f66015g);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f66010a, nVar.f66010a) && this.b == nVar.b && Intrinsics.e(this.f66011c, nVar.f66011c) && Intrinsics.e(this.f66012d, nVar.f66012d) && Intrinsics.e(this.f66013e, nVar.f66013e) && Intrinsics.e(this.f66014f, nVar.f66014f) && Intrinsics.e(this.f66015g, nVar.f66015g);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(this.f66010a.hashCode() * 31, 31, this.b);
        DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs = this.f66011c;
        int iHashCode = (iC + (deliveryRatingClickEventNavArgs == null ? 0 : deliveryRatingClickEventNavArgs.hashCode())) * 31;
        String str = this.f66012d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f66013e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f66014f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f66015g;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LynxActivityArgs(lynxData=");
        sb.append(this.f66010a);
        sb.append(", isFullScreen=");
        sb.append(this.b);
        sb.append(", deliveryRatingClickEventArgs=");
        sb.append(this.f66011c);
        sb.append(", orderJson=");
        sb.append(this.f66012d);
        sb.append(", launchScreen=");
        androidx.compose.ui.unit.a.z(sb, this.f66013e, ", source=", this.f66014f, ", title=");
        return androidx.camera.camera2.internal.l.v(sb, this.f66015g, ")");
    }

    public n(LynxData lynxData, boolean z, DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs, String str, String str2, String str3, String str4) {
        this.f66010a = lynxData;
        this.b = z;
        this.f66011c = deliveryRatingClickEventNavArgs;
        this.f66012d = str;
        this.f66013e = str2;
        this.f66014f = str3;
        this.f66015g = str4;
    }
}
