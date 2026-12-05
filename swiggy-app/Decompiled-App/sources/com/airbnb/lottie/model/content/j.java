package com.airbnb.lottie.model.content;

import com.airbnb.lottie.animation.content.r;
import com.airbnb.lottie.animation.content.s;
import com.airbnb.lottie.animation.content.w;
import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14386a = 1;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.b f14387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.airbnb.lottie.model.animatable.f f14389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f14390f;

    public j(String str, com.airbnb.lottie.model.animatable.b bVar, com.airbnb.lottie.model.animatable.b bVar2, com.airbnb.lottie.model.animatable.e eVar, boolean z) {
        this.b = str;
        this.f14387c = bVar;
        this.f14389e = bVar2;
        this.f14390f = eVar;
        this.f14388d = z;
    }

    @Override // com.airbnb.lottie.model.content.b
    public final com.airbnb.lottie.animation.content.d a(x xVar, com.airbnb.lottie.j jVar, com.airbnb.lottie.model.layer.b bVar) {
        switch (this.f14386a) {
            case 0:
                return new r(xVar, bVar, this);
            case 1:
                return new s(xVar, bVar, this);
            default:
                return new w(bVar, this);
        }
    }

    public String toString() {
        int i2 = this.f14386a;
        Object obj = this.f14390f;
        com.airbnb.lottie.model.animatable.f fVar = this.f14389e;
        switch (i2) {
            case 0:
                return "RectangleShape{position=" + fVar + ", size=" + ((com.airbnb.lottie.model.animatable.f) obj) + '}';
            case 1:
            default:
                return super.toString();
            case 2:
                return "Trim Path: {start: " + this.f14387c + ", end: " + ((com.airbnb.lottie.model.animatable.b) fVar) + ", offset: " + ((com.airbnb.lottie.model.animatable.b) obj) + "}";
        }
    }

    public j(String str, com.airbnb.lottie.model.animatable.f fVar, com.airbnb.lottie.model.animatable.a aVar, com.airbnb.lottie.model.animatable.b bVar, boolean z) {
        this.b = str;
        this.f14389e = fVar;
        this.f14390f = aVar;
        this.f14387c = bVar;
        this.f14388d = z;
    }

    public j(String str, ShapeTrimPath$Type shapeTrimPath$Type, com.airbnb.lottie.model.animatable.b bVar, com.airbnb.lottie.model.animatable.b bVar2, com.airbnb.lottie.model.animatable.b bVar3, boolean z) {
        this.b = shapeTrimPath$Type;
        this.f14387c = bVar;
        this.f14389e = bVar2;
        this.f14390f = bVar3;
        this.f14388d = z;
    }
}
