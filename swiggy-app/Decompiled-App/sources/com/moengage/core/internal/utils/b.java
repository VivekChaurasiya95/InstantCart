package com.moengage.core.internal.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import okhttp3.Handshake;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24605a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ b(int i2, Function0 function0) {
        this.f24605a = i2;
        this.b = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24605a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                return Unit.f87273a;
            case 1:
                function0.invoke();
                return Boolean.TRUE;
            case 2:
                function0.invoke();
                return Unit.f87273a;
            default:
                return Handshake.peerCertificates_delegate$lambda$0(function0);
        }
    }
}
