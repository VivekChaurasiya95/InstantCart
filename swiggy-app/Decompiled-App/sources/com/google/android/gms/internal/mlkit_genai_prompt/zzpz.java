package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.google.android.gms.internal.mlkit_genai_prompt.zzpz[], still in use, count: 1, list:
  (r0v1 com.google.android.gms.internal.mlkit_genai_prompt.zzpz[]) from 0x002e: INVOKE (r0v1 com.google.android.gms.internal.mlkit_genai_prompt.zzpz[]) STATIC call: kotlin.enums.b.a(java.lang.Enum[]):kotlin.enums.a A[MD:(java.lang.Enum[]):kotlin.enums.a (m)] (LINE:47)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
final class zzpz {
    CREATE,
    INFERENCE,
    COUNT_TOKENS,
    CLOSE;

    static {
        kotlin.enums.b.a(zzpzVarArr);
    }

    private zzpz() {
        super(str, i);
    }

    public static zzpz[] values() {
        return (zzpz[]) zze.clone();
    }
}
