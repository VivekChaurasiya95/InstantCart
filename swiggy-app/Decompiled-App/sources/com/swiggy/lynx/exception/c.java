package com.swiggy.lynx.exception;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26934a;

    public c(String str) {
        str.getClass();
        this.f26934a = str;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final String p() {
        return "Provided payload is null. Please check payload";
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final String q() {
        return this.f26934a;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final int s() {
        return 1;
    }
}
