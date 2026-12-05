package com.caverock.androidsvg;

import android.graphics.Canvas;
import androidx.camera.camera2.internal.t2;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s0 f15804a;
    public com.airbnb.lottie.animation.content.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f15805c;

    /* JADX WARN: Multi-variable type inference failed */
    public static x0 e(v0 v0Var, String str) {
        x0 x0VarE;
        x0 x0Var = (x0) v0Var;
        if (str.equals(x0Var.f15847c)) {
            return x0Var;
        }
        for (Object obj : v0Var.d()) {
            if (obj instanceof x0) {
                x0 x0Var2 = (x0) obj;
                if (str.equals(x0Var2.f15847c)) {
                    return x0Var2;
                }
                if ((obj instanceof v0) && (x0VarE = e((v0) obj, str)) != null) {
                    return x0VarE;
                }
            }
        }
        return null;
    }

    public final float a() {
        s0 s0Var = this.f15804a;
        if (s0Var == null) {
            com.google.gson.internal.c.t("SVG document is empty");
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        d0 d0Var = s0Var.r;
        d0 d0Var2 = s0Var.s;
        if (d0Var != null && d0Var2 != null) {
            SVG$Unit sVG$Unit = d0Var.b;
            SVG$Unit sVG$Unit2 = SVG$Unit.percent;
            if (sVG$Unit != sVG$Unit2 && d0Var2.b != sVG$Unit2) {
                if (d0Var.g() || d0Var2.g()) {
                    return -1.0f;
                }
                return d0Var.c() / d0Var2.c();
            }
        }
        t2 t2Var = s0Var.o;
        if (t2Var == null) {
            return -1.0f;
        }
        float f2 = t2Var.f1233d;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return -1.0f;
        }
        float f3 = t2Var.f1234e;
        if (f3 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return f2 / f3;
        }
        return -1.0f;
    }

    public final t2 b() {
        SVG$Unit sVG$Unit;
        SVG$Unit sVG$Unit2;
        SVG$Unit sVG$Unit3;
        SVG$Unit sVG$Unit4;
        float fC;
        SVG$Unit sVG$Unit5;
        s0 s0Var = this.f15804a;
        d0 d0Var = s0Var.r;
        d0 d0Var2 = s0Var.s;
        if (d0Var == null || d0Var.g() || (sVG$Unit = d0Var.b) == (sVG$Unit2 = SVG$Unit.percent) || sVG$Unit == (sVG$Unit3 = SVG$Unit.em) || sVG$Unit == (sVG$Unit4 = SVG$Unit.ex)) {
            return new t2(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float fC2 = d0Var.c();
        if (d0Var2 == null) {
            t2 t2Var = this.f15804a.o;
            fC = t2Var != null ? (t2Var.f1234e * fC2) / t2Var.f1233d : fC2;
        } else {
            if (d0Var2.g() || (sVG$Unit5 = d0Var2.b) == sVG$Unit2 || sVG$Unit5 == sVG$Unit3 || sVG$Unit5 == sVG$Unit4) {
                return new t2(-1.0f, -1.0f, -1.0f, -1.0f);
            }
            fC = d0Var2.c();
        }
        return new t2(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC2, fC);
    }

    public final float c() {
        if (this.f15804a != null) {
            return b().f1234e;
        }
        com.google.gson.internal.c.t("SVG document is empty");
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final float d() {
        if (this.f15804a != null) {
            return b().f1233d;
        }
        com.google.gson.internal.c.t("SVG document is empty");
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final void f(Canvas canvas, q qVar) {
        if (qVar == null) {
            qVar = new q();
        }
        if (!qVar.b()) {
            qVar.c(canvas.getWidth(), canvas.getHeight());
        }
        new a2(canvas).I(this, qVar);
    }

    public final x0 g(String str) {
        if (str != null) {
            if (str.startsWith("\"") && str.endsWith("\"")) {
                str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
            } else if (str.startsWith("'") && str.endsWith("'")) {
                str = str.substring(1, str.length() - 1).replace("\\'", "'");
            }
            String strReplace = str.replace("\\\n", "").replace("\\A", "\n");
            if (strReplace.length() > 1 && strReplace.startsWith(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX)) {
                String strSubstring = strReplace.substring(1);
                HashMap map = this.f15805c;
                if (strSubstring.length() == 0) {
                    return null;
                }
                if (strSubstring.equals(this.f15804a.f15847c)) {
                    return this.f15804a;
                }
                if (map.containsKey(strSubstring)) {
                    return (x0) map.get(strSubstring);
                }
                x0 x0VarE = e(this.f15804a, strSubstring);
                map.put(strSubstring, x0VarE);
                return x0VarE;
            }
        }
        return null;
    }
}
