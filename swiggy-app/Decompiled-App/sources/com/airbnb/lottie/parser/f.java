package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements g0 {
    public static final f b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f14473c = new f(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f14474d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f14475e = new f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f14476f = new f(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f14477g = new f(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14478a;

    public /* synthetic */ f(int i2) {
        this.f14478a = i2;
    }

    @Override // com.airbnb.lottie.parser.g0
    public final Object a(com.airbnb.lottie.parser.moshi.a aVar, float f2) {
        boolean z;
        switch (this.f14478a) {
            case 0:
                z = aVar.G() == JsonReader$Token.BEGIN_ARRAY;
                if (z) {
                    aVar.a();
                }
                double dU = aVar.u();
                double dU2 = aVar.u();
                double dU3 = aVar.u();
                double dU4 = aVar.G() == JsonReader$Token.NUMBER ? aVar.u() : 1.0d;
                if (z) {
                    aVar.e();
                }
                if (dU <= 1.0d && dU2 <= 1.0d && dU3 <= 1.0d) {
                    dU *= 255.0d;
                    dU2 *= 255.0d;
                    dU3 *= 255.0d;
                    if (dU4 <= 1.0d) {
                        dU4 *= 255.0d;
                    }
                }
                return Integer.valueOf(Color.argb((int) dU4, (int) dU, (int) dU2, (int) dU3));
            case 1:
                return Float.valueOf(p.d(aVar) * f2);
            case 2:
                return Integer.valueOf(Math.round(p.d(aVar) * f2));
            case 3:
                return p.b(aVar, f2);
            case 4:
                JsonReader$Token jsonReader$TokenG = aVar.G();
                if (jsonReader$TokenG == JsonReader$Token.BEGIN_ARRAY) {
                    return p.b(aVar, f2);
                }
                if (jsonReader$TokenG == JsonReader$Token.BEGIN_OBJECT) {
                    return p.b(aVar, f2);
                }
                if (jsonReader$TokenG != JsonReader$Token.NUMBER) {
                    com.facebook.appevents.h.g(jsonReader$TokenG, "Cannot convert json to point. Next token is ");
                    return null;
                }
                PointF pointF = new PointF(((float) aVar.u()) * f2, ((float) aVar.u()) * f2);
                while (aVar.r()) {
                    aVar.P();
                }
                return pointF;
            default:
                z = aVar.G() == JsonReader$Token.BEGIN_ARRAY;
                if (z) {
                    aVar.a();
                }
                float fU = (float) aVar.u();
                float fU2 = (float) aVar.u();
                while (aVar.r()) {
                    aVar.P();
                }
                if (z) {
                    aVar.e();
                }
                return new com.airbnb.lottie.value.c((fU / 100.0f) * f2, (fU2 / 100.0f) * f2);
        }
    }
}
