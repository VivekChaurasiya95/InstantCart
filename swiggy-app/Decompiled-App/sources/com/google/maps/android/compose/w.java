package com.google.maps.android.compose;

import android.os.RemoteException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.maps.model.f f23449a;
    public Function1 b = PolygonKt$Polygon$1.b;

    public w(com.google.android.gms.maps.model.f fVar) {
        this.f23449a = fVar;
    }

    @Override // com.google.maps.android.compose.o
    public final void a() {
    }

    @Override // com.google.maps.android.compose.o
    public final void b() {
    }

    @Override // com.google.maps.android.compose.o
    public final void c() {
        try {
            this.f23449a.f21306a.zzo();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }
}
