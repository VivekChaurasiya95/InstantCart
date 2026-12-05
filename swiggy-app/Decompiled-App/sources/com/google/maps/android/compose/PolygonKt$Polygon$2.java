package com.google.maps.android.compose;

import android.os.RemoteException;
import androidx.compose.ui.graphics.i0;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PolygonOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PolygonKt$Polygon$2 extends Lambda implements Function0<w> {
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f23377c = PolygonKt$Polygon$1.b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f23378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f23379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f23380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f23381g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PolygonKt$Polygon$2(m mVar, ArrayList arrayList, long j2, List list, long j3) {
        super(0);
        this.b = mVar;
        this.f23378d = arrayList;
        this.f23379e = j2;
        this.f23380f = list;
        this.f23381g = j3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.google.android.gms.maps.g gVar = this.b.f23411d;
        if (gVar == null) {
            defpackage.e.f("Error adding polygon");
            return null;
        }
        PolygonOptions polygonOptions = new PolygonOptions();
        Iterator it = this.f23378d.iterator();
        while (it.hasNext()) {
            polygonOptions.f21256a.add((LatLng) it.next());
        }
        polygonOptions.f21263i = false;
        polygonOptions.f21259e = i0.o(this.f23379e);
        polygonOptions.f21262h = false;
        for (List list : this.f23380f) {
            c0.j(list, "points must not be null.");
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add((LatLng) it2.next());
            }
            polygonOptions.b.add(arrayList);
        }
        polygonOptions.f21258d = i0.o(this.f23381g);
        polygonOptions.f21264j = 0;
        polygonOptions.f21265k = null;
        polygonOptions.f21257c = 4.0f;
        polygonOptions.f21261g = true;
        polygonOptions.f21260f = 2.0f;
        com.google.android.gms.maps.model.f fVarC = gVar.c(polygonOptions);
        try {
            fVarC.f21306a.zzy(new com.google.android.gms.dynamic.b(null));
            return new w(fVarC);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }
}
