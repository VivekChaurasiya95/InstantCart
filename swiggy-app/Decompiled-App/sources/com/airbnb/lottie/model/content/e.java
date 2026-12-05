package com.airbnb.lottie.model.content;

import com.airbnb.lottie.x;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14359a;
    public final GradientType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.a f14363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.b f14364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineCapType f14365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f14366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f14367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f14368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.b f14369l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f14370m;

    public e(String str, GradientType gradientType, com.airbnb.lottie.model.animatable.a aVar, com.airbnb.lottie.model.animatable.a aVar2, com.airbnb.lottie.model.animatable.a aVar3, com.airbnb.lottie.model.animatable.a aVar4, com.airbnb.lottie.model.animatable.b bVar, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f2, ArrayList arrayList, com.airbnb.lottie.model.animatable.b bVar2, boolean z) {
        this.f14359a = str;
        this.b = gradientType;
        this.f14360c = aVar;
        this.f14361d = aVar2;
        this.f14362e = aVar3;
        this.f14363f = aVar4;
        this.f14364g = bVar;
        this.f14365h = shapeStroke$LineCapType;
        this.f14366i = shapeStroke$LineJoinType;
        this.f14367j = f2;
        this.f14368k = arrayList;
        this.f14369l = bVar2;
        this.f14370m = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        return new com.airbnb.lottie.animation.content.j(xVar, bVar, this);
    }
}
