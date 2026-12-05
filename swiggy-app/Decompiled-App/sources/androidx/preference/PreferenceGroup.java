package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PreferenceGroup extends Preference {

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new f();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11292a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f11292a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f11292a);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2);
        new Handler();
        new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.PreferenceGroup, i2, 0);
        int i4 = j.PreferenceGroup_orderingFromXml;
        typedArrayObtainStyledAttributes.getBoolean(i4, typedArrayObtainStyledAttributes.getBoolean(i4, true));
        if (typedArrayObtainStyledAttributes.hasValue(j.PreferenceGroup_initialExpandedChildrenCount)) {
            int i5 = j.PreferenceGroup_initialExpandedChildrenCount;
            if (typedArrayObtainStyledAttributes.getInt(i5, typedArrayObtainStyledAttributes.getInt(i5, Integer.MAX_VALUE)) != Integer.MAX_VALUE && TextUtils.isEmpty(this.f11289e)) {
                Log.e("PreferenceGroup", getClass().getSimpleName().concat(" should have a key defined if it contains an expandable preference"));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }
}
