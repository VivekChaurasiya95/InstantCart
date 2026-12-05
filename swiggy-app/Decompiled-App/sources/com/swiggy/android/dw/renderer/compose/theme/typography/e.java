package com.swiggy.android.dw.renderer.compose.theme.typography;

import androidx.compose.ui.text.font.b0;
import androidx.compose.ui.text.font.m;
import androidx.compose.ui.text.font.t;
import in.swiggy.android.dls.j;

/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f25537a;
    public static final m b;

    static {
        b0 b0VarB = com.facebook.appevents.internal.e.b(j.gilroy_regular, t.f8453g, 8);
        b0 b0VarB2 = com.facebook.appevents.internal.e.b(j.gilroy_medium, t.f8454h, 8);
        b0 b0VarB3 = com.facebook.appevents.internal.e.b(j.gilroy_bold, t.f8456j, 8);
        int i2 = j.gilroy_black;
        t tVar = t.f8458l;
        f25537a = com.facebook.appevents.cloudbridge.c.a(b0VarB, b0VarB2, b0VarB3, com.facebook.appevents.internal.e.b(i2, tVar, 8));
        b = com.facebook.appevents.cloudbridge.c.a(com.facebook.appevents.internal.e.b(j.bigger_display, tVar, 8));
    }
}
