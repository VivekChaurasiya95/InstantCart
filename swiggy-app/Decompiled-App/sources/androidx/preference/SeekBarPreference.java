package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes3.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f11294i;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new k();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11295a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11296c;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f11295a = parcel.readInt();
            this.b = parcel.readInt();
            this.f11296c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f11295a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.f11296c);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        int i2 = g.seekBarPreferenceStyle;
        super(context, attributeSet, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.SeekBarPreference, i2, 0);
        int i3 = typedArrayObtainStyledAttributes.getInt(j.SeekBarPreference_min, 0);
        int i4 = typedArrayObtainStyledAttributes.getInt(j.SeekBarPreference_android_max, 100);
        i4 = i4 < i3 ? i3 : i4;
        if (i4 != this.f11293h) {
            this.f11293h = i4;
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(j.SeekBarPreference_seekBarIncrement, 0);
        if (i5 != this.f11294i) {
            this.f11294i = Math.min(this.f11293h - i3, Math.abs(i5));
        }
        typedArrayObtainStyledAttributes.getBoolean(j.SeekBarPreference_adjustable, true);
        typedArrayObtainStyledAttributes.getBoolean(j.SeekBarPreference_showSeekBarValue, false);
        typedArrayObtainStyledAttributes.getBoolean(j.SeekBarPreference_updatesContinuously, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i2) {
        return Integer.valueOf(typedArray.getInt(i2, 0));
    }
}
