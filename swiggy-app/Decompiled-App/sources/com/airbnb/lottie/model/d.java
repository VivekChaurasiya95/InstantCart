package com.airbnb.lottie.model;

import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f14414a;
    public final char b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f14415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14417e;

    public d(ArrayList arrayList, char c2, double d2, String str, String str2) {
        this.f14414a = arrayList;
        this.b = c2;
        this.f14415c = d2;
        this.f14416d = str;
        this.f14417e = str2;
    }

    public static int a(char c2, String str, String str2) {
        return str2.hashCode() + w.b(c2 * 31, 31, str);
    }

    public final int hashCode() {
        return a(this.b, this.f14417e, this.f14416d);
    }
}
