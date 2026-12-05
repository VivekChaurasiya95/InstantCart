package com.google.android.material.animation;

import android.util.Property;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f21832a = new c(Float.class, "childrenAlpha");

    @Override // android.util.Property
    public final Object get(Object obj) {
        Float f2 = (Float) ((ViewGroup) obj).getTag(com.google.android.material.f.mtrl_internal_children_alpha_tag);
        return f2 != null ? f2 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        ViewGroup viewGroup = (ViewGroup) obj;
        Float f2 = (Float) obj2;
        float fFloatValue = f2.floatValue();
        viewGroup.setTag(com.google.android.material.f.mtrl_internal_children_alpha_tag, f2);
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            viewGroup.getChildAt(i2).setAlpha(fFloatValue);
        }
    }
}
