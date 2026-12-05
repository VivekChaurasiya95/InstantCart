package com.airbnb.lottie.model.content;

import com.airbnb.lottie.animation.content.v;
import com.airbnb.lottie.x;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14405a;
    public final com.airbnb.lottie.model.animatable.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f14406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.b f14409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ShapeStroke$LineCapType f14410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f14411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f14412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f14413j;

    public q(String str, com.airbnb.lottie.model.animatable.b bVar, ArrayList arrayList, com.airbnb.lottie.model.animatable.a aVar, com.airbnb.lottie.model.animatable.a aVar2, com.airbnb.lottie.model.animatable.b bVar2, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f2, boolean z) {
        this.f14405a = str;
        this.b = bVar;
        this.f14406c = arrayList;
        this.f14407d = aVar;
        this.f14408e = aVar2;
        this.f14409f = bVar2;
        this.f14410g = shapeStroke$LineCapType;
        this.f14411h = shapeStroke$LineJoinType;
        this.f14412i = f2;
        this.f14413j = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        return new v(xVar, bVar, this);
    }
}
