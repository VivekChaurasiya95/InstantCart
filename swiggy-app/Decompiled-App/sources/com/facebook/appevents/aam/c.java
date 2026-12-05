package com.facebook.appevents.aam;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArraySet f15943d = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15944a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f15945c;

    public c(String str, List list, String str2) {
        this.f15944a = str;
        this.b = str2;
        this.f15945c = list;
    }

    public static final CopyOnWriteArraySet a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
            return null;
        }
        try {
            return f15943d;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, c.class);
            return null;
        }
    }

    public final ArrayList b() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            return new ArrayList(this.f15945c);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final String c() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            return this.f15944a;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }
}
