package com.moengage.pushbase.internal.action;

import android.net.Uri;
import com.google.android.material.internal.l;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24673a;
    public final /* synthetic */ Uri b;

    public /* synthetic */ d(l lVar, Uri uri, int i2) {
        this.f24673a = i2;
        this.b = uri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24673a;
        Uri uri = this.b;
        switch (i2) {
            case 0:
                return "PushBase_9.5.0_RedirectionHandler inflateDeeplink() : Url: " + uri;
            default:
                return "PushBase_9.5.0_RedirectionHandler handleNonDefaultClickAction() : Uri: " + uri;
        }
    }
}
