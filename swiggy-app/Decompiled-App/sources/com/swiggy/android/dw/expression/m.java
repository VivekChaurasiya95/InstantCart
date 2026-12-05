package com.swiggy.android.dw.expression;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25449a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25450c;

    public m(ArrayList arrayList) {
        arrayList.getClass();
        this.f25449a = arrayList;
    }

    public final l a(Function0 function0, TokenType... tokenTypeArr) {
        l dVar = (l) function0.invoke();
        while (d((TokenType[]) Arrays.copyOf(tokenTypeArr, tokenTypeArr.length))) {
            dVar = new d(dVar, f().f25459a, (l) function0.invoke());
        }
        return dVar;
    }

    public final l b() {
        l lVarA = a(new ExpressionParser$or$1(0, this, m.class, "and", "and()Lcom/swiggy/android/dw/expression/ExpressionNode;", 0), TokenType.OR_OR);
        if (!d(TokenType.QUESTION)) {
            return lVarA;
        }
        int i2 = this.f25450c + 1;
        this.f25450c = i2;
        if (i2 > 64) {
            com.google.gson.internal.c.t("Expression nesting exceeds 64 levels");
            return null;
        }
        try {
            l lVarB = b();
            c(TokenType.COLON, "Expected ':' in ternary expression");
            return new g(lVarA, lVarB, b());
        } finally {
            this.f25450c--;
        }
    }

    public final w c(TokenType tokenType, String str) {
        if (e().f25459a != tokenType) {
            kotlinx.io.a.q(androidx.compose.ui.unit.a.i(e().f25460c, str, " at position "));
            return null;
        }
        int i2 = this.b;
        this.b = i2 + 1;
        return (w) this.f25449a.get(i2);
    }

    public final boolean d(TokenType... tokenTypeArr) {
        for (TokenType tokenType : tokenTypeArr) {
            if (e().f25459a == tokenType) {
                this.b++;
                return true;
            }
        }
        return false;
    }

    public final w e() {
        return (w) this.f25449a.get(this.b);
    }

    public final w f() {
        return (w) this.f25449a.get(this.b - 1);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x01d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0165 -> B:70:0x0197). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:82:0x01f0
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final com.swiggy.android.dw.expression.l g() {
        /*
            Method dump skipped, instruction units count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swiggy.android.dw.expression.m.g():com.swiggy.android.dw.expression.l");
    }
}
