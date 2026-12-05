package androidx.compose.ui.node;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f7764a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f7767e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7768f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7769g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f7770h;
    public boolean b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f7771i = new HashMap();

    public a(b bVar) {
        this.f7764a = bVar;
    }

    public static final void a(a aVar, androidx.compose.ui.layout.a aVar2, int i2, g1 g1Var) {
        long jB;
        HashMap map = aVar.f7771i;
        float f2 = i2;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f2)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f2)) & 4294967295L;
        loop0: while (true) {
            jB = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                jB = aVar.b(g1Var, jB);
                g1Var = g1Var.t;
                g1Var.getClass();
                if (g1Var.equals(aVar.f7764a.D())) {
                    break loop0;
                }
            } while (!aVar.c(g1Var).containsKey(aVar2));
            float fD = aVar.d(g1Var, aVar2);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fD);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fD);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
        int iRound = Math.round(aVar2 instanceof androidx.compose.ui.layout.s ? Float.intBitsToFloat((int) (jB & 4294967295L)) : Float.intBitsToFloat((int) (jB >> 32)));
        if (map.containsKey(aVar2)) {
            int iIntValue = ((Number) kotlin.collections.p0.d(map, aVar2)).intValue();
            androidx.compose.ui.layout.s sVar = androidx.compose.ui.layout.b.f7615a;
            iRound = ((Number) aVar2.f7609a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(aVar2, Integer.valueOf(iRound));
    }

    public abstract long b(g1 g1Var, long j2);

    public abstract Map c(g1 g1Var);

    public abstract int d(g1 g1Var, androidx.compose.ui.layout.a aVar);

    public final boolean e() {
        return this.f7765c || this.f7767e || this.f7768f || this.f7769g;
    }

    public final boolean f() {
        i();
        return this.f7770h != null;
    }

    public final void g() {
        this.b = true;
        b bVar = this.f7764a;
        b bVarE = bVar.e();
        if (bVarE == null) {
            return;
        }
        if (this.f7765c) {
            bVarE.f0();
        } else if (this.f7767e || this.f7766d) {
            bVarE.requestLayout();
        }
        if (this.f7768f) {
            bVar.f0();
        }
        if (this.f7769g) {
            bVar.requestLayout();
        }
        bVarE.a().g();
    }

    public final void h() {
        HashMap map = this.f7771i;
        map.clear();
        Function1<b, Unit> function1 = new Function1<b, Unit>() { // from class: androidx.compose.ui.node.AlignmentLines$recalculate$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                a aVar;
                b bVar = (b) obj;
                if (bVar.J() != Integer.MAX_VALUE) {
                    if (bVar.a().b) {
                        bVar.t();
                    }
                    Iterator it = bVar.a().f7771i.entrySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        aVar = this.b;
                        if (!zHasNext) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        a.a(aVar, (androidx.compose.ui.layout.a) entry.getKey(), ((Number) entry.getValue()).intValue(), bVar.D());
                    }
                    g1 g1Var = bVar.D().t;
                    g1Var.getClass();
                    while (!g1Var.equals(aVar.f7764a.D())) {
                        for (androidx.compose.ui.layout.a aVar2 : aVar.c(g1Var).keySet()) {
                            a.a(aVar, aVar2, aVar.d(g1Var, aVar2), g1Var);
                        }
                        g1Var = g1Var.t;
                        g1Var.getClass();
                    }
                }
                return Unit.f87273a;
            }
        };
        b bVar = this.f7764a;
        bVar.Z(function1);
        map.putAll(c(bVar.D()));
        this.b = false;
    }

    public final void i() {
        a aVarA;
        a aVarA2;
        boolean zE = e();
        b bVar = this.f7764a;
        if (!zE) {
            b bVarE = bVar.e();
            if (bVarE == null) {
                return;
            }
            bVar = bVarE.a().f7770h;
            if (bVar == null || !bVar.a().e()) {
                b bVar2 = this.f7770h;
                if (bVar2 == null || bVar2.a().e()) {
                    return;
                }
                b bVarE2 = bVar2.e();
                if (bVarE2 != null && (aVarA2 = bVarE2.a()) != null) {
                    aVarA2.i();
                }
                b bVarE3 = bVar2.e();
                bVar = (bVarE3 == null || (aVarA = bVarE3.a()) == null) ? null : aVarA.f7770h;
            }
        }
        this.f7770h = bVar;
    }
}
