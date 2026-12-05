package com.swiggy.lynx.exception;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends in.swiggy.android.widget_item_large_dinersone_restaurant.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26933a;

    public /* synthetic */ b(int i2) {
        this.f26933a = i2;
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final String p() {
        switch (this.f26933a) {
            case 0:
                return "Json cannot be parsed";
            default:
                return "No requestId present";
        }
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final String q() {
        switch (this.f26933a) {
        }
        return "";
    }

    @Override // in.swiggy.android.widget_item_large_dinersone_restaurant.di.a
    public final int s() {
        switch (this.f26933a) {
        }
        return 1;
    }
}
