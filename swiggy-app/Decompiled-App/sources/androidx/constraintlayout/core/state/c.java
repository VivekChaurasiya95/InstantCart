package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f9084f = new String("FIXED_DIMENSION");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f9085g = new String("WRAP_DIMENSION");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f9086h = new String("SPREAD_DIMENSION");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f9087i = new String("PARENT_DIMENSION");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f9088j = new String("PERCENT_DIMENSION");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9091d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9089a = 0;
    public int b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9090c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9092e = false;

    public c(String str) {
        this.f9091d = str;
    }

    public final void a(androidx.constraintlayout.core.widgets.e eVar, int i2) {
        boolean z = this.f9092e;
        String str = f9087i;
        int i3 = 2;
        String str2 = f9088j;
        String str3 = f9085g;
        if (i2 == 0) {
            if (z) {
                eVar.O(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
                String str4 = this.f9091d;
                if (str4 == str3) {
                    i3 = 1;
                } else if (str4 != str2) {
                    i3 = 0;
                }
                eVar.P(1.0f, i3, this.f9089a, this.b);
                return;
            }
            int i4 = this.f9089a;
            if (i4 > 0) {
                if (i4 < 0) {
                    eVar.d0 = 0;
                } else {
                    eVar.d0 = i4;
                }
            }
            int i5 = this.b;
            if (i5 < Integer.MAX_VALUE) {
                eVar.D[0] = i5;
            }
            String str5 = this.f9091d;
            if (str5 == str3) {
                eVar.O(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
                return;
            }
            if (str5 == str) {
                eVar.O(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
                return;
            } else {
                if (str5 == null) {
                    eVar.O(ConstraintWidget$DimensionBehaviour.FIXED);
                    eVar.S(this.f9090c);
                    return;
                }
                return;
            }
        }
        if (z) {
            eVar.Q(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            String str6 = this.f9091d;
            if (str6 == str3) {
                i3 = 1;
            } else if (str6 != str2) {
                i3 = 0;
            }
            eVar.R(1.0f, i3, this.f9089a, this.b);
            return;
        }
        int i6 = this.f9089a;
        if (i6 > 0) {
            if (i6 < 0) {
                eVar.e0 = 0;
            } else {
                eVar.e0 = i6;
            }
        }
        int i7 = this.b;
        if (i7 < Integer.MAX_VALUE) {
            eVar.D[1] = i7;
        }
        String str7 = this.f9091d;
        if (str7 == str3) {
            eVar.Q(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
            return;
        }
        if (str7 == str) {
            eVar.Q(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
        } else if (str7 == null) {
            eVar.Q(ConstraintWidget$DimensionBehaviour.FIXED);
            eVar.N(this.f9090c);
        }
    }
}
