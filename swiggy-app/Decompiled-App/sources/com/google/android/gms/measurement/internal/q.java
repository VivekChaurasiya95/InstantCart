package com.google.android.gms.measurement.internal;

import android.accounts.AccountManager;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends o1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21559d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AccountManager f21561f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f21562g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f21563h;

    public final String A() {
        w();
        return this.f21560e;
    }

    @Override // com.google.android.gms.measurement.internal.o1
    public final boolean y() {
        Calendar calendar = Calendar.getInstance();
        this.f21559d = ((long) (calendar.get(16) + calendar.get(15))) / 60000;
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f21560e = defpackage.w.m(language.toLowerCase(locale2), "-", locale.getCountry().toLowerCase(locale2));
        return false;
    }

    public final long z() {
        w();
        return this.f21559d;
    }
}
