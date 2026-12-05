package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import com.newrelic.agent.android.util.SafeJsonPrimitive;

/* JADX INFO: loaded from: classes3.dex */
public class Preference implements Comparable<Preference> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11286a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f11287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f11288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f11290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f11291g;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new d();

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i2) {
        this.b = Integer.MAX_VALUE;
        this.f11286a = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.Preference, i2, 0);
        typedArrayObtainStyledAttributes.getResourceId(j.Preference_icon, typedArrayObtainStyledAttributes.getResourceId(j.Preference_android_icon, 0));
        int i3 = j.Preference_key;
        int i4 = j.Preference_android_key;
        String string = typedArrayObtainStyledAttributes.getString(i3);
        this.f11289e = string == null ? typedArrayObtainStyledAttributes.getString(i4) : string;
        int i5 = j.Preference_title;
        int i6 = j.Preference_android_title;
        CharSequence text = typedArrayObtainStyledAttributes.getText(i5);
        this.f11287c = text == null ? typedArrayObtainStyledAttributes.getText(i6) : text;
        int i7 = j.Preference_summary;
        int i8 = j.Preference_android_summary;
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(i7);
        this.f11288d = text2 == null ? typedArrayObtainStyledAttributes.getText(i8) : text2;
        this.b = typedArrayObtainStyledAttributes.getInt(j.Preference_order, typedArrayObtainStyledAttributes.getInt(j.Preference_android_order, Integer.MAX_VALUE));
        int i9 = j.Preference_fragment;
        int i10 = j.Preference_android_fragment;
        if (typedArrayObtainStyledAttributes.getString(i9) == null) {
            typedArrayObtainStyledAttributes.getString(i10);
        }
        typedArrayObtainStyledAttributes.getResourceId(j.Preference_layout, typedArrayObtainStyledAttributes.getResourceId(j.Preference_android_layout, h.preference));
        typedArrayObtainStyledAttributes.getResourceId(j.Preference_widgetLayout, typedArrayObtainStyledAttributes.getResourceId(j.Preference_android_widgetLayout, 0));
        typedArrayObtainStyledAttributes.getBoolean(j.Preference_enabled, typedArrayObtainStyledAttributes.getBoolean(j.Preference_android_enabled, true));
        boolean z = typedArrayObtainStyledAttributes.getBoolean(j.Preference_selectable, typedArrayObtainStyledAttributes.getBoolean(j.Preference_android_selectable, true));
        typedArrayObtainStyledAttributes.getBoolean(j.Preference_persistent, typedArrayObtainStyledAttributes.getBoolean(j.Preference_android_persistent, true));
        int i11 = j.Preference_dependency;
        int i12 = j.Preference_android_dependency;
        if (typedArrayObtainStyledAttributes.getString(i11) == null) {
            typedArrayObtainStyledAttributes.getString(i12);
        }
        int i13 = j.Preference_allowDividerAbove;
        typedArrayObtainStyledAttributes.getBoolean(i13, typedArrayObtainStyledAttributes.getBoolean(i13, z));
        int i14 = j.Preference_allowDividerBelow;
        typedArrayObtainStyledAttributes.getBoolean(i14, typedArrayObtainStyledAttributes.getBoolean(i14, z));
        if (typedArrayObtainStyledAttributes.hasValue(j.Preference_defaultValue)) {
            this.f11290f = c(typedArrayObtainStyledAttributes, j.Preference_defaultValue);
        } else if (typedArrayObtainStyledAttributes.hasValue(j.Preference_android_defaultValue)) {
            this.f11290f = c(typedArrayObtainStyledAttributes, j.Preference_android_defaultValue);
        }
        typedArrayObtainStyledAttributes.getBoolean(j.Preference_shouldDisableView, typedArrayObtainStyledAttributes.getBoolean(j.Preference_android_shouldDisableView, true));
        if (typedArrayObtainStyledAttributes.hasValue(j.Preference_singleLineTitle)) {
            typedArrayObtainStyledAttributes.getBoolean(j.Preference_singleLineTitle, typedArrayObtainStyledAttributes.getBoolean(j.Preference_android_singleLineTitle, true));
        }
        typedArrayObtainStyledAttributes.getBoolean(j.Preference_iconSpaceReserved, typedArrayObtainStyledAttributes.getBoolean(j.Preference_android_iconSpaceReserved, false));
        int i15 = j.Preference_isPreferenceVisible;
        typedArrayObtainStyledAttributes.getBoolean(i15, typedArrayObtainStyledAttributes.getBoolean(i15, true));
        int i16 = j.Preference_enableCopying;
        typedArrayObtainStyledAttributes.getBoolean(i16, typedArrayObtainStyledAttributes.getBoolean(i16, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CharSequence a() {
        e eVar = this.f11291g;
        return eVar != null ? eVar.g(this) : this.f11288d;
    }

    public void b() {
    }

    public Object c(TypedArray typedArray, int i2) {
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Preference preference) {
        Preference preference2 = preference;
        int i2 = preference2.b;
        CharSequence charSequence = preference2.f11287c;
        int i3 = this.b;
        if (i3 != i2) {
            return i3 - i2;
        }
        CharSequence charSequence2 = this.f11287c;
        if (charSequence2 == charSequence) {
            return 0;
        }
        if (charSequence2 == null) {
            return 1;
        }
        if (charSequence == null) {
            return -1;
        }
        return charSequence2.toString().compareToIgnoreCase(charSequence.toString());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        CharSequence charSequence = this.f11287c;
        if (!TextUtils.isEmpty(charSequence)) {
            sb.append(charSequence);
            sb.append(SafeJsonPrimitive.NULL_CHAR);
        }
        CharSequence charSequenceA = a();
        if (!TextUtils.isEmpty(charSequenceA)) {
            sb.append(charSequenceA);
            sb.append(SafeJsonPrimitive.NULL_CHAR);
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.bumptech.glide.d.L(context, g.preferenceStyle, R.attr.preferenceStyle));
    }
}
