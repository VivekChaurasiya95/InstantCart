package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class j1 {
    public static final float a(long j2, long j3) {
        return Math.min(Float.intBitsToFloat((int) (j3 >> 32)) / Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)) / Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public static final androidx.compose.ui.q b(androidx.compose.ui.q qVar, Function1 function1) {
        return qVar.then(new i1(function1));
    }
}
