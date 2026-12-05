package kotlinx.serialization.json.internal;

import androidx.compose.ui.node.w1;
import com.google.android.gms.common.api.internal.e0;
import kotlin.text.c0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends com.google.android.play.core.appupdate.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w1 f88656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f88657f;

    public i(w1 w1Var, kotlinx.serialization.json.b bVar) {
        bVar.getClass();
        this.f88656e = w1Var;
        this.f88657f = bVar.b;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final byte E() {
        w1 w1Var = this.f88656e;
        String strL = w1Var.l();
        try {
            return c0.b(strL);
        } catch (IllegalArgumentException unused) {
            w1.q(w1Var, defpackage.w.e('\'', "Failed to parse type 'UByte' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.a
    public final e0 a() {
        return this.f88657f;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final int j() {
        w1 w1Var = this.f88656e;
        String strL = w1Var.l();
        try {
            return c0.c(strL);
        } catch (IllegalArgumentException unused) {
            w1.q(w1Var, defpackage.w.e('\'', "Failed to parse type 'UInt' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final long l() {
        w1 w1Var = this.f88656e;
        String strL = w1Var.l();
        try {
            return c0.f(strL);
        } catch (IllegalArgumentException unused) {
            w1.q(w1Var, defpackage.w.e('\'', "Failed to parse type 'ULong' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.a
    public final int o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final short q() {
        w1 w1Var = this.f88656e;
        String strL = w1Var.l();
        try {
            return c0.h(strL);
        } catch (IllegalArgumentException unused) {
            w1.q(w1Var, defpackage.w.e('\'', "Failed to parse type 'UShort' for input '", strL), 0, null, 6);
            throw null;
        }
    }
}
