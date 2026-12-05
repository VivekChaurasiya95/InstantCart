package androidx.drawerlayout.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.w;
import androidx.customview.view.AbsSavedState;

/* JADX INFO: loaded from: classes3.dex */
public class DrawerLayout$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<DrawerLayout$SavedState> CREATOR = new w(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f10490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10493g;

    public DrawerLayout$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f10489c = 0;
        this.f10489c = parcel.readInt();
        this.f10490d = parcel.readInt();
        this.f10491e = parcel.readInt();
        this.f10492f = parcel.readInt();
        this.f10493g = parcel.readInt();
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f10489c);
        parcel.writeInt(this.f10490d);
        parcel.writeInt(this.f10491e);
        parcel.writeInt(this.f10492f);
        parcel.writeInt(this.f10493g);
    }
}
