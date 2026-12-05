package defpackage;

import android.content.Context;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27491a;
    public final s1 b;

    public h0(Context context, s1 s1Var) {
        Deobfuscator$devicefingerprint$Release.getString(-15751495669123L);
        context.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-15785855407491L);
        s1Var.getClass();
        this.f27491a = context;
        this.b = s1Var;
    }

    public final String a() {
        s1 s1Var = this.b;
        String string = Deobfuscator$devicefingerprint$Release.getString(-15850279916931L);
        try {
            s1Var.c();
            String strA = s1Var.a(this.f27491a, Deobfuscator$devicefingerprint$Release.getString(-15854574884227L));
            return strA == null ? Deobfuscator$devicefingerprint$Release.getString(-15910409459075L) : strA;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }
}
