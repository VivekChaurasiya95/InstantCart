package com.google.maps.android.compose;

import android.os.RemoteException;
import androidx.compose.ui.graphics.i0;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.maps.model.ButtCap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PolylineOptions;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PolylineKt$Polyline$2 extends Lambda implements Function0<x> {
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f23386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f23387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f23388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ButtCap f23389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f23390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ButtCap f23391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f23392i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PolylineKt$Polyline$2(m mVar, Function1 function1, List list, long j2, ButtCap buttCap, List list2, ButtCap buttCap2, float f2) {
        super(0);
        this.b = mVar;
        this.f23386c = function1;
        this.f23387d = list;
        this.f23388e = j2;
        this.f23389f = buttCap;
        this.f23390g = list2;
        this.f23391h = buttCap2;
        this.f23392i = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.google.android.gms.maps.g gVar = this.b.f23411d;
        if (gVar == null) {
            defpackage.e.f("Error adding Polyline");
            return null;
        }
        PolylineOptions polylineOptions = new PolylineOptions();
        List list = this.f23387d;
        c0.j(list, "points must not be null.");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            polylineOptions.f21266a.add((LatLng) it.next());
        }
        polylineOptions.f21271g = true;
        polylineOptions.f21267c = i0.o(this.f23388e);
        polylineOptions.f21273i = this.f23389f;
        polylineOptions.f21270f = false;
        polylineOptions.f21274j = 0;
        polylineOptions.f21275k = this.f23390g;
        polylineOptions.f21272h = this.f23391h;
        polylineOptions.f21269e = true;
        polylineOptions.b = this.f23392i;
        polylineOptions.f21268d = 5.0f;
        com.google.android.gms.maps.model.g gVarD = gVar.d(polylineOptions);
        try {
            gVarD.f21307a.zzz(new com.google.android.gms.dynamic.b(null));
            return new x(gVarD, this.f23386c);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }
}
