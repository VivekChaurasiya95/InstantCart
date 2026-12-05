package com.swiggy.lynx.exception;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26935a;
    public final String b;

    public d(String str, String str2) {
        str.getClass();
        this.f26935a = str;
        this.b = str2;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final String p() {
        return this.b;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final String q() {
        return this.f26935a;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final int s() {
        return RibbonData.CONTENT_MODE_TEXT;
    }
}
