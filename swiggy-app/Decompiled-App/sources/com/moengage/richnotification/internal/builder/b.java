package com.moengage.richnotification.internal.builder;

import android.graphics.Bitmap;
import in.swiggy.android.swiggylynx.ui.LynxData;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24779a;
    public final /* synthetic */ Ref$ObjectRef b;

    public /* synthetic */ b(d dVar, Ref$ObjectRef ref$ObjectRef) {
        this.f24779a = 0;
        this.b = ref$ObjectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24779a;
        Ref$ObjectRef ref$ObjectRef = this.b;
        switch (i2) {
            case 0:
                return "RichPush_6.4.1_CarouselBuilder buildAutoStartCarousel() : Image Dimensions: Height: " + ((Bitmap) ref$ObjectRef.f87429a).getHeight() + " Width: " + ((Bitmap) ref$ObjectRef.f87429a).getWidth();
            case 1:
                return new LynxData((String) ref$ObjectRef.f87429a, true, -9, new HashMap(), new HashSet(), null, false, null, 192, null);
            case 2:
                return (in.swiggy.android.compose.search.result.h) ref$ObjectRef.f87429a;
            default:
                return RealWebSocket.failWebSocket$lambda$0$0(ref$ObjectRef);
        }
    }

    public /* synthetic */ b(Ref$ObjectRef ref$ObjectRef, int i2) {
        this.f24779a = i2;
        this.b = ref$ObjectRef;
    }
}
