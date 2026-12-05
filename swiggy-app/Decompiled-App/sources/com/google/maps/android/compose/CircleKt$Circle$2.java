package com.google.maps.android.compose;

import android.os.RemoteException;
import androidx.compose.ui.graphics.i0;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CircleKt$Circle$2 extends Lambda implements Function0<e> {
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f23280c = CircleKt$Circle$1.b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LatLng f23281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f23282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ double f23283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f23284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f23285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f23286i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleKt$Circle$2(m mVar, LatLng latLng, long j2, double d2, long j3, float f2, float f3) {
        super(0);
        this.b = mVar;
        this.f23281d = latLng;
        this.f23282e = j2;
        this.f23283f = d2;
        this.f23284g = j3;
        this.f23285h = f2;
        this.f23286i = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.google.android.gms.maps.g gVar;
        m mVar = this.b;
        if (mVar == null || (gVar = mVar.f23411d) == null) {
            defpackage.e.f("Error adding circle");
            return null;
        }
        CircleOptions circleOptions = new CircleOptions();
        circleOptions.f21206a = this.f23281d;
        circleOptions.f21212h = false;
        circleOptions.f21209e = i0.o(this.f23282e);
        circleOptions.b = this.f23283f;
        circleOptions.f21208d = i0.o(this.f23284g);
        circleOptions.f21213i = null;
        circleOptions.f21207c = this.f23285h;
        circleOptions.f21211g = true;
        circleOptions.f21210f = this.f23286i;
        com.google.android.gms.maps.model.c cVarA = gVar.a(circleOptions);
        try {
            cVarA.f21301a.zzv(new com.google.android.gms.dynamic.b(null));
            return new e(cVarA);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }
}
