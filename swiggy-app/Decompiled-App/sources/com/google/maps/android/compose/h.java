package com.google.maps.android.compose;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f23407a;

    static {
        int[] iArr = new int[Lifecycle.Event.values().length];
        iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
        iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
        iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
        iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
        iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
        f23407a = iArr;
    }
}
