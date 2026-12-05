package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class MultiSelectListPreference extends DialogPreference {

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashSet f11285a;

        public SavedState(Parcel parcel) {
            super(parcel);
            int i2 = parcel.readInt();
            HashSet hashSet = new HashSet();
            this.f11285a = hashSet;
            String[] strArr = new String[i2];
            parcel.readStringArray(strArr);
            Collections.addAll(hashSet, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            HashSet hashSet = this.f11285a;
            parcel.writeInt(hashSet.size());
            parcel.writeStringArray((String[]) hashSet.toArray(new String[hashSet.size()]));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        int iL = com.bumptech.glide.d.L(context, g.dialogPreferenceStyle, R.attr.dialogPreferenceStyle);
        super(context, attributeSet, iL);
        new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.MultiSelectListPreference, iL, 0);
        int i2 = j.MultiSelectListPreference_entries;
        int i3 = j.MultiSelectListPreference_android_entries;
        if (typedArrayObtainStyledAttributes.getTextArray(i2) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i3);
        }
        int i4 = j.MultiSelectListPreference_entryValues;
        int i5 = j.MultiSelectListPreference_android_entryValues;
        if (typedArrayObtainStyledAttributes.getTextArray(i4) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i5);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i2) {
        CharSequence[] textArray = typedArray.getTextArray(i2);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }
}
