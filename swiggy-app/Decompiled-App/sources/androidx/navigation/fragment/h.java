package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10974g;

    @Override // androidx.navigation.a0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof h) && super.equals(obj) && Intrinsics.e(this.f10974g, ((h) obj).f10974g);
    }

    @Override // androidx.navigation.a0
    public final void h(Context context, AttributeSet attributeSet) {
        super.h(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, l.FragmentNavigator);
        typedArrayObtainAttributes.getClass();
        String string = typedArrayObtainAttributes.getString(l.FragmentNavigator_android_name);
        if (string != null) {
            this.f10974g = string;
        }
        typedArrayObtainAttributes.recycle();
    }

    @Override // androidx.navigation.a0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f10974g;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // androidx.navigation.a0
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" class=");
        String str = this.f10974g;
        if (str == null) {
            sb.append("null");
        } else {
            sb.append(str);
        }
        return sb.toString();
    }
}
