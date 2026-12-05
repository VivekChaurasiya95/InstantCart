package in.swiggy.android.commonsui.ui.view;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.w;
import androidx.customview.view.AbsSavedState;

/* JADX INFO: loaded from: classes4.dex */
public class VerticalViewPager$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<VerticalViewPager$SavedState> CREATOR = new w(5);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Parcelable f32470d;

    public VerticalViewPager$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
        this.f32469c = parcel.readInt();
        this.f32470d = parcel.readParcelable(classLoader);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentPager.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" position=");
        return androidx.camera.camera2.internal.l.r(sb, this.f32469c, "}");
    }

    @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        super.writeToParcel(parcel, i2);
        parcel.writeInt(this.f32469c);
        parcel.writeParcelable(this.f32470d, i2);
    }
}
