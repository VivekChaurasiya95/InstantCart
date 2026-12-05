package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.google.android.gms.internal.mlkit_genai_prompt.zzpy[], still in use, count: 1, list:
  (r0v1 com.google.android.gms.internal.mlkit_genai_prompt.zzpy[]) from 0x0024: INVOKE (r0v1 com.google.android.gms.internal.mlkit_genai_prompt.zzpy[]) STATIC call: kotlin.enums.b.a(java.lang.Enum[]):kotlin.enums.a A[MD:(java.lang.Enum[]):kotlin.enums.a (m)] (LINE:37)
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
public final class zzpy {
    INFERENCE_WITHOUT_CACHE,
    CACHE_CREATION,
    INFERENCE_WITH_CACHE;

    static {
        kotlin.enums.b.a(zzpyVarArr);
    }

    private zzpy() {
        super(str, i);
    }

    public static zzpy[] values() {
        return (zzpy[]) zzd.clone();
    }
}
