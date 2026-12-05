package com.airbnb.lottie.animation.keyframe;

import android.graphics.PointF;
import com.airbnb.lottie.model.DocumentData$Justification;

/* JADX INFO: loaded from: classes3.dex */
public final class o extends in.swiggy.android.widget.compact.item.v2.compose.factory.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.value.b f14110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compact.item.v2.compose.factory.j f14111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.model.b f14112f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(com.airbnb.lottie.value.b bVar, in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar, com.airbnb.lottie.model.b bVar2) {
        super(5);
        this.f14110d = bVar;
        this.f14111e = jVar;
        this.f14112f = bVar2;
    }

    @Override // in.swiggy.android.widget.compact.item.v2.compose.factory.j
    public final Object w(com.airbnb.lottie.value.b bVar) {
        float f2 = bVar.f14587a;
        float f3 = bVar.b;
        String str = ((com.airbnb.lottie.model.b) bVar.f14588c).f14332a;
        String str2 = ((com.airbnb.lottie.model.b) bVar.f14589d).f14332a;
        float f4 = bVar.f14590e;
        float f5 = bVar.f14591f;
        float f6 = bVar.f14592g;
        com.airbnb.lottie.value.b bVar2 = this.f14110d;
        bVar2.f14587a = f2;
        bVar2.b = f3;
        bVar2.f14588c = str;
        bVar2.f14589d = str2;
        bVar2.f14590e = f4;
        bVar2.f14591f = f5;
        bVar2.f14592g = f6;
        String str3 = (String) this.f14111e.w(bVar2);
        com.airbnb.lottie.model.b bVar3 = (com.airbnb.lottie.model.b) (bVar.f14591f == 1.0f ? bVar.f14589d : bVar.f14588c);
        String str4 = bVar3.b;
        float f7 = bVar3.f14333c;
        DocumentData$Justification documentData$Justification = bVar3.f14334d;
        int i2 = bVar3.f14335e;
        float f8 = bVar3.f14336f;
        float f9 = bVar3.f14337g;
        int i3 = bVar3.f14338h;
        int i4 = bVar3.f14339i;
        float f10 = bVar3.f14340j;
        boolean z = bVar3.f14341k;
        PointF pointF = bVar3.f14342l;
        PointF pointF2 = bVar3.f14343m;
        com.airbnb.lottie.model.b bVar4 = this.f14112f;
        bVar4.f14332a = str3;
        bVar4.b = str4;
        bVar4.f14333c = f7;
        bVar4.f14334d = documentData$Justification;
        bVar4.f14335e = i2;
        bVar4.f14336f = f8;
        bVar4.f14337g = f9;
        bVar4.f14338h = i3;
        bVar4.f14339i = i4;
        bVar4.f14340j = f10;
        bVar4.f14341k = z;
        bVar4.f14342l = pointF;
        bVar4.f14343m = pointF2;
        return bVar4;
    }
}
