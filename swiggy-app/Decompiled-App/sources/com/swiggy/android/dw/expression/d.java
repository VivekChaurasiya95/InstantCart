package com.swiggy.android.dw.expression;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements l {
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TokenType f25440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f25441d;

    public d(l lVar, TokenType tokenType, l lVar2) {
        lVar.getClass();
        tokenType.getClass();
        lVar2.getClass();
        this.b = lVar;
        this.f25440c = tokenType;
        this.f25441d = lVar2;
    }

    @Override // com.swiggy.android.dw.expression.l
    public final u a(u uVar) {
        Object failure;
        Object failure2;
        u uVarA = this.b.a(uVar);
        TokenType tokenType = TokenType.AND_AND;
        TokenType tokenType2 = this.f25440c;
        if (tokenType2 == tokenType && !in.swiggy.android.feature.fingerprint.e.B(uVarA, false)) {
            return new o(false);
        }
        if (tokenType2 == TokenType.OR_OR && in.swiggy.android.feature.fingerprint.e.B(uVarA, false)) {
            return new o(true);
        }
        u uVarA2 = this.f25441d.a(uVar);
        Long lValueOf = null;
        switch (c.f25439a[tokenType2.ordinal()]) {
            case 1:
                return new o(in.swiggy.android.feature.fingerprint.e.B(uVarA2, false));
            case 2:
                return new o(in.swiggy.android.feature.fingerprint.e.B(uVarA2, false));
            case 3:
                return new o(in.swiggy.android.feature.fingerprint.e.X(uVarA, uVarA2));
            case 4:
                return new o(!in.swiggy.android.feature.fingerprint.e.X(uVarA, uVarA2));
            case 5:
                return new o(in.swiggy.android.feature.fingerprint.e.E(uVarA, uVarA2) > 0);
            case 6:
                return new o(in.swiggy.android.feature.fingerprint.e.E(uVarA, uVarA2) >= 0);
            case 7:
                return new o(in.swiggy.android.feature.fingerprint.e.E(uVarA, uVarA2) < 0);
            case 8:
                return new o(in.swiggy.android.feature.fingerprint.e.E(uVarA, uVarA2) <= 0);
            case 9:
                uVarA.getClass();
                uVarA2.getClass();
                try {
                    kotlin.k kVar = Result.b;
                    failure = in.swiggy.android.feature.fingerprint.e.g0(uVarA);
                    break;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                v vVar = (v) failure;
                try {
                    failure2 = in.swiggy.android.feature.fingerprint.e.g0(uVarA2);
                    break;
                } catch (Throwable th2) {
                    kotlin.k kVar3 = Result.b;
                    failure2 = new Result.Failure(th2);
                }
                if (failure2 instanceof Result.Failure) {
                    failure2 = null;
                }
                v vVar2 = (v) failure2;
                if (vVar == null || vVar2 == null) {
                    return new t(androidx.camera.camera2.internal.l.o(in.swiggy.android.feature.fingerprint.e.o0(uVarA), in.swiggy.android.feature.fingerprint.e.o0(uVarA2)));
                }
                Long l2 = vVar2.b;
                double d2 = vVar.f25458a + vVar2.f25458a;
                Long l3 = vVar.b;
                if (l3 != null && l2 != null) {
                    long jLongValue = l3.longValue();
                    long jLongValue2 = l2.longValue();
                    if ((jLongValue2 <= 0 || jLongValue <= Long.MAX_VALUE - jLongValue2) && (jLongValue2 >= 0 || jLongValue >= Long.MIN_VALUE - jLongValue2)) {
                        lValueOf = Long.valueOf(jLongValue + jLongValue2);
                    }
                }
                return lValueOf != null ? new q(lValueOf.longValue()) : new p(d2);
            case 10:
                v vVarG0 = in.swiggy.android.feature.fingerprint.e.g0(uVarA);
                v vVarG1 = in.swiggy.android.feature.fingerprint.e.g0(uVarA2);
                double d3 = vVarG0.f25458a;
                double d4 = vVarG1.f25458a;
                Long l4 = vVarG1.b;
                double d5 = d3 - d4;
                Long l5 = vVarG0.b;
                if (l5 != null && l4 != null) {
                    long jLongValue3 = l5.longValue();
                    long jLongValue4 = l4.longValue();
                    if ((jLongValue4 <= 0 || jLongValue3 >= Long.MIN_VALUE + jLongValue4) && (jLongValue4 >= 0 || jLongValue3 <= Long.MAX_VALUE + jLongValue4)) {
                        lValueOf = Long.valueOf(jLongValue3 - jLongValue4);
                    }
                }
                return lValueOf != null ? new q(lValueOf.longValue()) : new p(d5);
            case 11:
                v vVarG2 = in.swiggy.android.feature.fingerprint.e.g0(uVarA);
                v vVarG3 = in.swiggy.android.feature.fingerprint.e.g0(uVarA2);
                double d6 = vVarG2.f25458a;
                double d7 = vVarG3.f25458a;
                Long l6 = vVarG3.b;
                double d8 = d6 * d7;
                Long l7 = vVarG2.b;
                if (l7 != null && l6 != null) {
                    long jLongValue5 = l7.longValue();
                    long jLongValue6 = l6.longValue();
                    if (jLongValue5 == 0 || jLongValue6 == 0) {
                        lValueOf = 0L;
                    } else if ((jLongValue5 != Long.MIN_VALUE || jLongValue6 != -1) && (jLongValue6 != Long.MIN_VALUE || jLongValue5 != -1)) {
                        long j2 = jLongValue5 * jLongValue6;
                        Long lValueOf2 = Long.valueOf(j2);
                        if (j2 / jLongValue6 == jLongValue5) {
                            lValueOf = lValueOf2;
                        }
                    }
                }
                return lValueOf != null ? new q(lValueOf.longValue()) : new p(d8);
            case 12:
                v vVarG4 = in.swiggy.android.feature.fingerprint.e.g0(uVarA);
                double d9 = in.swiggy.android.feature.fingerprint.e.g0(uVarA2).f25458a;
                if (d9 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    return new p(vVarG4.f25458a / d9);
                }
                com.google.gson.internal.c.t("Division by zero");
                return null;
            case 13:
                v vVarG5 = in.swiggy.android.feature.fingerprint.e.g0(uVarA);
                v vVarG6 = in.swiggy.android.feature.fingerprint.e.g0(uVarA2);
                double d10 = vVarG6.f25458a;
                Long l8 = vVarG6.b;
                if (d10 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    com.google.gson.internal.c.t("Division by zero");
                    return null;
                }
                double d11 = vVarG5.f25458a % d10;
                Long l9 = vVarG5.b;
                if (l9 != null && l8 != null) {
                    lValueOf = Long.valueOf(l9.longValue() % l8.longValue());
                }
                return lValueOf != null ? new q(lValueOf.longValue()) : new p(d11);
            default:
                com.google.gson.internal.c.t(defpackage.w.k("Unsupported binary operator ", tokenType2.getSymbol()));
                return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.b, dVar.b) && this.f25440c == dVar.f25440c && Intrinsics.e(this.f25441d, dVar.f25441d);
    }

    public final int hashCode() {
        return this.f25441d.hashCode() + ((this.f25440c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Binary(left=" + this.b + ", operator=" + this.f25440c + ", right=" + this.f25441d + ")";
    }
}
