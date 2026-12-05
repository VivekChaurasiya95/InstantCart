package com.facebook.appevents.ml;

import androidx.camera.camera2.internal.l;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final HashMap f16177m = p0.e(new Pair("embedding.weight", "embed.weight"), new Pair("dense1.weight", "fc1.weight"), new Pair("dense2.weight", "fc2.weight"), new Pair("dense3.weight", "fc3.weight"), new Pair("dense1.bias", "fc1.bias"), new Pair("dense2.bias", "fc2.bias"), new Pair("dense3.bias", "fc3.bias"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16178a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f16180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f16181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f16182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f16183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f16184h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f16185i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f16186j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f16187k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f16188l;

    public b(HashMap map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16178a = (a) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.b = g.V((a) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16179c = g.V((a) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16180d = g.V((a) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16181e = (a) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16182f = (a) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16183g = (a) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16184h = g.U((a) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16185i = g.U((a) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16186j = (a) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            defpackage.e.f("Required value was null.");
            throw null;
        }
        this.f16187k = (a) obj11;
        this.f16188l = new HashMap();
        for (String str : x.U(new String[]{ModelManager$Task.MTML_INTEGRITY_DETECT.toKey(), ModelManager$Task.MTML_APP_EVENT_PREDICTION.toKey()})) {
            String strO = l.o(str, ".weight");
            String strO2 = l.o(str, ".bias");
            a aVar = (a) map.get(strO);
            a aVar2 = (a) map.get(strO2);
            if (aVar != null) {
                this.f16188l.put(strO, g.U(aVar));
            }
            if (aVar2 != null) {
                this.f16188l.put(strO2, aVar2);
            }
        }
    }

    public final a a(a aVar, String[] strArr, String str) {
        HashMap map = this.f16188l;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            try {
                str.getClass();
                a aVarT = g.t(g.w(strArr, this.f16178a), this.b);
                g.o(aVarT, this.f16181e);
                g.L(aVarT);
                a aVarT2 = g.t(aVarT, this.f16179c);
                g.o(aVarT2, this.f16182f);
                g.L(aVarT2);
                a aVarI = g.I(aVarT2, 2);
                a aVarT3 = g.t(aVarI, this.f16180d);
                g.o(aVarT3, this.f16183g);
                g.L(aVarT3);
                a aVarI2 = g.I(aVarT, aVarT.f16175a[1]);
                a aVarI3 = g.I(aVarI, aVarI.f16175a[1]);
                a aVarI4 = g.I(aVarT3, aVarT3.f16175a[1]);
                g.A(aVarI2);
                g.A(aVarI3);
                g.A(aVarI4);
                a aVarV = g.v(g.s(new a[]{aVarI2, aVarI3, aVarI4, aVar}), this.f16184h, this.f16186j);
                g.L(aVarV);
                a aVarV2 = g.v(aVarV, this.f16185i, this.f16187k);
                g.L(aVarV2);
                a aVar2 = (a) map.get(str.concat(".weight"));
                a aVar3 = (a) map.get(str.concat(".bias"));
                if (aVar2 != null && aVar3 != null) {
                    a aVarV3 = g.v(aVarV2, aVar2, aVar3);
                    g.P(aVarV3);
                    return aVarV3;
                }
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, this);
                return null;
            }
        }
        return null;
    }
}
