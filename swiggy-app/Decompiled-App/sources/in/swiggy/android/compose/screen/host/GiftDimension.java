package in.swiggy.android.compose.screen.host;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/compose/screen/host/GiftDimension;", "Landroid/os/Parcelable;", "Absolute", "RelativeToScreenWidth", "RelativeToItemWidth", "RelativeToContainerWidth", "Lin/swiggy/android/compose/screen/host/GiftDimension$Absolute;", "Lin/swiggy/android/compose/screen/host/GiftDimension$RelativeToContainerWidth;", "Lin/swiggy/android/compose/screen/host/GiftDimension$RelativeToItemWidth;", "Lin/swiggy/android/compose/screen/host/GiftDimension$RelativeToScreenWidth;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class GiftDimension implements Parcelable {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/GiftDimension$Absolute;", "Lin/swiggy/android/compose/screen/host/GiftDimension;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Absolute extends GiftDimension {

        @NotNull
        public static final Parcelable.Creator<Absolute> CREATOR = new k4();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f33934a;

        public Absolute(float f2) {
            this.f33934a = f2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Absolute) && Float.compare(this.f33934a, ((Absolute) obj).f33934a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f33934a);
        }

        public final String toString() {
            return androidx.appcompat.widget.a1.j("Absolute(dp=", this.f33934a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeFloat(this.f33934a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/GiftDimension$RelativeToContainerWidth;", "Lin/swiggy/android/compose/screen/host/GiftDimension;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RelativeToContainerWidth extends GiftDimension {

        @NotNull
        public static final Parcelable.Creator<RelativeToContainerWidth> CREATOR = new l4();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f33935a;

        public RelativeToContainerWidth(float f2) {
            this.f33935a = f2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RelativeToContainerWidth) && Float.compare(this.f33935a, ((RelativeToContainerWidth) obj).f33935a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f33935a);
        }

        public final String toString() {
            return androidx.appcompat.widget.a1.j("RelativeToContainerWidth(ratio=", this.f33935a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeFloat(this.f33935a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/GiftDimension$RelativeToItemWidth;", "Lin/swiggy/android/compose/screen/host/GiftDimension;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RelativeToItemWidth extends GiftDimension {

        @NotNull
        public static final Parcelable.Creator<RelativeToItemWidth> CREATOR = new m4();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f33936a;

        public RelativeToItemWidth(float f2) {
            this.f33936a = f2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RelativeToItemWidth) && Float.compare(this.f33936a, ((RelativeToItemWidth) obj).f33936a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f33936a);
        }

        public final String toString() {
            return androidx.appcompat.widget.a1.j("RelativeToItemWidth(ratio=", this.f33936a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeFloat(this.f33936a);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/compose/screen/host/GiftDimension$RelativeToScreenWidth;", "Lin/swiggy/android/compose/screen/host/GiftDimension;", "compose-screen-host-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RelativeToScreenWidth extends GiftDimension {

        @NotNull
        public static final Parcelable.Creator<RelativeToScreenWidth> CREATOR = new n4();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f33937a;

        public RelativeToScreenWidth(float f2) {
            this.f33937a = f2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof RelativeToScreenWidth) && Float.compare(this.f33937a, ((RelativeToScreenWidth) obj).f33937a) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f33937a);
        }

        public final String toString() {
            return androidx.appcompat.widget.a1.j("RelativeToScreenWidth(ratio=", this.f33937a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.getClass();
            parcel.writeFloat(this.f33937a);
        }
    }
}
