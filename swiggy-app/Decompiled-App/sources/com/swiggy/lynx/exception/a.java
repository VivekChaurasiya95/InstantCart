package com.swiggy.lynx.exception;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends in.swiggy.android.widget_item_large_dinersone_restaurant.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26932a;
    public final String b;

    public a(String str, String str2) {
        this.f26932a = str;
        this.b = str2;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final String p() {
        return l.v(new StringBuilder(), this.f26932a, " is not handled");
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final String q() {
        return this.b;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final int s() {
        return 1003;
    }
}
