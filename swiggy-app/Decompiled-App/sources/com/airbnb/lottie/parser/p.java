package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.core.view.d2;
import com.airbnb.lottie.parser.moshi.JsonReader$Token;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final in.swiggy.android.widget.compact.item.compose.factory.j f14507a = in.swiggy.android.widget.compact.item.compose.factory.j.m(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "y");

    public static int a(com.airbnb.lottie.parser.moshi.a aVar) {
        aVar.a();
        int iU = (int) (aVar.u() * 255.0d);
        int iU2 = (int) (aVar.u() * 255.0d);
        int iU3 = (int) (aVar.u() * 255.0d);
        while (aVar.r()) {
            aVar.P();
        }
        aVar.e();
        return Color.argb(255, iU, iU2, iU3);
    }

    public static PointF b(com.airbnb.lottie.parser.moshi.a aVar, float f2) {
        int i2 = o.f14506a[aVar.G().ordinal()];
        if (i2 == 1) {
            float fU = (float) aVar.u();
            float fU2 = (float) aVar.u();
            while (aVar.r()) {
                aVar.P();
            }
            return new PointF(fU * f2, fU2 * f2);
        }
        if (i2 == 2) {
            aVar.a();
            float fU3 = (float) aVar.u();
            float fU4 = (float) aVar.u();
            while (aVar.G() != JsonReader$Token.END_ARRAY) {
                aVar.P();
            }
            aVar.e();
            return new PointF(fU3 * f2, fU4 * f2);
        }
        if (i2 != 3) {
            d2.q(aVar.G(), "Unknown point starts with ");
            return null;
        }
        aVar.d();
        float fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fD2 = 0.0f;
        while (aVar.r()) {
            int I = aVar.I(f14507a);
            if (I == 0) {
                fD = d(aVar);
            } else if (I != 1) {
                aVar.M();
                aVar.P();
            } else {
                fD2 = d(aVar);
            }
        }
        aVar.k();
        return new PointF(fD * f2, fD2 * f2);
    }

    public static ArrayList c(com.airbnb.lottie.parser.moshi.a aVar, float f2) {
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.G() == JsonReader$Token.BEGIN_ARRAY) {
            aVar.a();
            arrayList.add(b(aVar, f2));
            aVar.e();
        }
        aVar.e();
        return arrayList;
    }

    public static float d(com.airbnb.lottie.parser.moshi.a aVar) {
        JsonReader$Token jsonReader$TokenG = aVar.G();
        int i2 = o.f14506a[jsonReader$TokenG.ordinal()];
        if (i2 == 1) {
            return (float) aVar.u();
        }
        if (i2 != 2) {
            com.facebook.appevents.h.g(jsonReader$TokenG, "Unknown value for token of type ");
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        aVar.a();
        float fU = (float) aVar.u();
        while (aVar.r()) {
            aVar.P();
        }
        aVar.e();
        return fU;
    }
}
