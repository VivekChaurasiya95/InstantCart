package io.github.jamsesso.jsonlogic.evaluator.expressions;

import defpackage.w;
import io.github.jamsesso.jsonlogic.evaluator.JsonLogicEvaluationException;
import java.util.List;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements j {
    public static final i b = new i(">");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f85777c = new i(">=");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f85778d = new i("<");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f85779e = new i("<=");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85780a;

    public i(String str) {
        this.f85780a = str;
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.c
    public final String b() {
        return this.f85780a;
    }

    @Override // io.github.jamsesso.jsonlogic.evaluator.expressions.j
    public final Object c(List list, Object obj) throws JsonLogicEvaluationException {
        byte b2 = 3;
        int iMin = Math.min(list.size(), 3);
        String str = this.f85780a;
        if (iMin < 2) {
            throw new JsonLogicEvaluationException(w.D("'", str, "' requires at least 2 arguments"));
        }
        double[] dArr = new double[iMin];
        boolean z = false;
        for (int i2 = 0; i2 < iMin; i2++) {
            Object obj2 = list.get(i2);
            if (obj2 instanceof String) {
                try {
                    dArr[i2] = Double.parseDouble((String) obj2);
                } catch (NumberFormatException unused) {
                    return Boolean.FALSE;
                }
            } else {
                if (!(obj2 instanceof Number)) {
                    return Boolean.FALSE;
                }
                dArr[i2] = ((Number) obj2).doubleValue();
            }
        }
        if (list.size() < 3) {
            switch (str.hashCode()) {
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    b2 = str.equals("<") ? (byte) 0 : (byte) -1;
                    break;
                case 62:
                    b2 = str.equals(">") ? (byte) 1 : (byte) -1;
                    break;
                case 1921:
                    b2 = str.equals("<=") ? (byte) 2 : (byte) -1;
                    break;
                case 1983:
                    if (!str.equals(">=")) {
                        b2 = -1;
                    }
                    break;
                default:
                    b2 = -1;
                    break;
            }
            switch (b2) {
                case 0:
                    return Boolean.valueOf(dArr[0] < dArr[1]);
                case 1:
                    return Boolean.valueOf(dArr[0] > dArr[1]);
                case 2:
                    return Boolean.valueOf(dArr[0] <= dArr[1]);
                case 3:
                    return Boolean.valueOf(dArr[0] >= dArr[1]);
                default:
                    throw new JsonLogicEvaluationException(w.D("'", str, "' is not a comparison expression"));
            }
        }
        switch (str.hashCode()) {
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                b2 = str.equals("<") ? (byte) 0 : (byte) -1;
                break;
            case 62:
                b2 = str.equals(">") ? (byte) 1 : (byte) -1;
                break;
            case 1921:
                b2 = str.equals("<=") ? (byte) 2 : (byte) -1;
                break;
            case 1983:
                if (!str.equals(">=")) {
                    b2 = -1;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                double d2 = dArr[0];
                double d3 = dArr[1];
                if (d2 < d3 && d3 < dArr[2]) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                double d4 = dArr[0];
                double d5 = dArr[1];
                if (d4 > d5 && d5 > dArr[2]) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                double d6 = dArr[0];
                double d7 = dArr[1];
                if (d6 <= d7 && d7 <= dArr[2]) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                double d8 = dArr[0];
                double d9 = dArr[1];
                if (d8 >= d9 && d9 >= dArr[2]) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                throw new JsonLogicEvaluationException(w.D("'", str, "' does not support between comparisons"));
        }
    }
}
