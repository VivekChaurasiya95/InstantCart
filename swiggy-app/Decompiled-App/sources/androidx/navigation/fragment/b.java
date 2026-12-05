package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.navigation.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends a0 implements androidx.navigation.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10957g;

    public b(e eVar) {
        super(eVar);
    }

    @Override // androidx.navigation.a0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && (obj instanceof b) && super.equals(obj) && Intrinsics.e(this.f10957g, ((b) obj).f10957g);
    }

    @Override // androidx.navigation.a0
    public final void h(Context context, AttributeSet attributeSet) {
        super.h(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, l.DialogFragmentNavigator);
        typedArrayObtainAttributes.getClass();
        String string = typedArrayObtainAttributes.getString(l.DialogFragmentNavigator_android_name);
        if (string != null) {
            this.f10957g = string;
        }
        typedArrayObtainAttributes.recycle();
    }

    @Override // androidx.navigation.a0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.f10957g;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String i() {
        String str = this.f10957g;
        if (str != null) {
            str.getClass();
            return str;
        }
        defpackage.e.f("DialogFragment class was not set");
        return null;
    }
}
