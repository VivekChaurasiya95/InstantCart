package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CharSequence[] f11282h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f11283i;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f11284a;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f11284a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeString(this.f11284a);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.ListPreference, i2, 0);
        int i3 = j.ListPreference_entries;
        int i4 = j.ListPreference_android_entries;
        CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(i3);
        this.f11282h = textArray == null ? typedArrayObtainStyledAttributes.getTextArray(i4) : textArray;
        int i5 = j.ListPreference_entryValues;
        int i6 = j.ListPreference_android_entryValues;
        if (typedArrayObtainStyledAttributes.getTextArray(i5) == null) {
            typedArrayObtainStyledAttributes.getTextArray(i6);
        }
        int i7 = j.ListPreference_useSimpleSummaryProvider;
        if (typedArrayObtainStyledAttributes.getBoolean(i7, typedArrayObtainStyledAttributes.getBoolean(i7, false))) {
            if (com.moengage.core.internal.utils.a.f24603c == null) {
                com.moengage.core.internal.utils.a.f24603c = new com.moengage.core.internal.utils.a(14);
            }
            this.f11291g = com.moengage.core.internal.utils.a.f24603c;
            b();
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, j.Preference, i2, 0);
        int i8 = j.Preference_summary;
        int i9 = j.Preference_android_summary;
        String string = typedArrayObtainStyledAttributes2.getString(i8);
        this.f11283i = string == null ? typedArrayObtainStyledAttributes2.getString(i9) : string;
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public final CharSequence a() {
        e eVar = this.f11291g;
        if (eVar != null) {
            return eVar.g(this);
        }
        CharSequence charSequenceA = super.a();
        String str = this.f11283i;
        if (str != null) {
            String str2 = String.format(str, "");
            if (!TextUtils.equals(str2, charSequenceA)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return charSequenceA;
    }

    @Override // androidx.preference.Preference
    public final Object c(TypedArray typedArray, int i2) {
        return typedArray.getString(i2);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.bumptech.glide.d.L(context, g.dialogPreferenceStyle, R.attr.dialogPreferenceStyle));
    }
}
