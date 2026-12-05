package kotlinx.serialization.json.internal;

import androidx.compose.ui.node.w1;
import com.google.android.gms.common.api.internal.e0;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.JsonDecodingException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends com.google.android.play.core.appupdate.b implements kotlinx.serialization.json.j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.serialization.json.b f88686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WriteMode f88687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final w1 f88688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e0 f88689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f88690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.android.play.core.appupdate.internal.l f88691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f88692k;

    public w(kotlinx.serialization.json.b bVar, WriteMode writeMode, w1 w1Var, SerialDescriptor serialDescriptor, com.google.android.play.core.appupdate.internal.l lVar) {
        writeMode.getClass();
        serialDescriptor.getClass();
        this.f88686e = bVar;
        this.f88687f = writeMode;
        this.f88688g = w1Var;
        this.f88689h = bVar.b;
        this.f88690i = -1;
        this.f88691j = lVar;
        this.f88692k = bVar.f88605a.f88625d ? null : new j(serialDescriptor);
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final boolean A() {
        boolean z;
        j jVar = this.f88692k;
        if (!(jVar != null ? jVar.b : false)) {
            w1 w1Var = this.f88688g;
            int iA = w1Var.A(w1Var.C());
            String str = (String) w1Var.f7908g;
            int length = str.length() - iA;
            if (length >= 4 && iA != -1) {
                int i2 = 0;
                while (true) {
                    if (i2 >= 4) {
                        if (length <= 4 || k.c(str.charAt(iA + 4)) != 0) {
                            w1Var.b = iA + 4;
                            z = true;
                            break;
                        }
                    } else if ("null".charAt(i2) == str.charAt(iA + i2)) {
                        i2++;
                    }
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x012d  */
    /* JADX WARN: Code duplicated, block: B:43:0x012e  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x012e, please report this as an issue */
    @Override // kotlinx.serialization.encoding.Decoder
    public final Object D(kotlinx.serialization.b bVar) {
        String message;
        kotlinx.serialization.json.b bVar2 = this.f88686e;
        w1 w1Var = this.f88688g;
        com.google.android.gms.cloudmessaging.l lVar = (com.google.android.gms.cloudmessaging.l) w1Var.f7905d;
        bVar.getClass();
        try {
            if (!(bVar instanceof kotlinx.serialization.internal.b)) {
                return bVar.deserialize(this);
            }
            String strE = k.e(((kotlinx.serialization.internal.b) bVar).getDescriptor(), bVar2);
            String strV = w1Var.v(strE);
            if (strV != null) {
                try {
                    kotlinx.serialization.b bVarO = com.facebook.appevents.f.o((kotlinx.serialization.internal.b) bVar, this, strV);
                    com.google.android.play.core.appupdate.internal.l lVar2 = new com.google.android.play.core.appupdate.internal.l();
                    lVar2.b = strE;
                    this.f88691j = lVar2;
                    return bVarO.deserialize(this);
                } catch (SerializationException e2) {
                    String message2 = e2.getMessage();
                    message2.getClass();
                    String strZ = StringsKt.Z(StringsKt.n0(message2, '\n'), CLConstants.DOT_SALT_DELIMETER);
                    String message3 = e2.getMessage();
                    message3.getClass();
                    w1.q(w1Var, strZ, 0, StringsKt.i0('\n', message3, ""), 2);
                    throw null;
                }
            }
            String strE2 = k.e(((kotlinx.serialization.internal.b) bVar).getDescriptor(), bVar2);
            kotlinx.serialization.json.l lVarI = i();
            String strI = ((kotlinx.serialization.internal.b) bVar).getDescriptor().i();
            if (lVarI instanceof kotlinx.serialization.json.z) {
                kotlinx.serialization.json.z zVar = (kotlinx.serialization.json.z) lVarI;
                kotlinx.serialization.json.l lVar3 = (kotlinx.serialization.json.l) zVar.get(strE2);
                try {
                    return k.j(bVar2, strE2, zVar, com.facebook.appevents.f.o((kotlinx.serialization.internal.b) bVar, this, lVar3 != null ? kotlinx.serialization.json.m.f(kotlinx.serialization.json.m.k(lVar3)) : null));
                } catch (SerializationException e3) {
                    String message4 = e3.getMessage();
                    message4.getClass();
                    throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, message4, null, null, bVar2.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, zVar.toString()).toString() : null));
                }
            }
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(kotlinx.serialization.json.z.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarI.getClass()).f() + " as the serialized body of " + strI, lVar.d(), null, bVar2.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarI.toString()).toString() : null));
            message = e.getMessage();
            message.getClass();
            if (StringsKt.K(message, "at path", false)) {
                throw e;
            }
            throw new MissingFieldException(e.getMessage() + " at path: " + lVar.d(), e, e.f88459a, e.b);
        } catch (MissingFieldException e4) {
            message = e4.getMessage();
            message.getClass();
            if (StringsKt.K(message, "at path", false)) {
                throw e4;
            }
            throw new MissingFieldException(e4.getMessage() + " at path: " + lVar.d(), e4, e4.f88459a, e4.b);
        }
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final byte E() {
        w1 w1Var = this.f88688g;
        long jI = w1Var.i();
        byte b = (byte) jI;
        if (jI == b) {
            return b;
        }
        w1.q(w1Var, "Failed to parse byte for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.a
    public final e0 a() {
        return this.f88689h;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final kotlinx.serialization.encoding.a b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        kotlinx.serialization.json.b bVar = this.f88686e;
        WriteMode writeModeK = k.k(serialDescriptor, bVar);
        w1 w1Var = this.f88688g;
        com.google.android.gms.cloudmessaging.l lVar = (com.google.android.gms.cloudmessaging.l) w1Var.f7905d;
        lVar.getClass();
        int i2 = lVar.b + 1;
        lVar.b = i2;
        if (i2 == ((Object[]) lVar.f20559d).length) {
            lVar.g();
        }
        ((Object[]) lVar.f20559d)[i2] = serialDescriptor;
        w1Var.h(writeModeK.begin);
        if (w1Var.w() == 4) {
            w1.q(w1Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int i3 = v.f88685a[writeModeK.ordinal()];
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            return new w(bVar, writeModeK, w1Var, serialDescriptor, this.f88691j);
        }
        return (this.f88687f == writeModeK && bVar.f88605a.f88625d) ? this : new w(bVar, writeModeK, w1Var, serialDescriptor, this.f88691j);
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.a
    public final void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor.e() == 0 && k.h(serialDescriptor, this.f88686e)) {
            while (o(serialDescriptor) != -1) {
            }
        }
        w1 w1Var = this.f88688g;
        if (w1Var.D()) {
            kotlin.jvm.internal.m.G(w1Var, "");
            throw null;
        }
        w1Var.h(this.f88687f.end);
        com.google.android.gms.cloudmessaging.l lVar = (com.google.android.gms.cloudmessaging.l) w1Var.f7905d;
        int i2 = lVar.b;
        int[] iArr = (int[]) lVar.f20560e;
        if (iArr[i2] == -2) {
            iArr[i2] = -1;
            lVar.b = i2 - 1;
        }
        int i3 = lVar.b;
        if (i3 != -1) {
            lVar.b = i3 - 1;
        }
    }

    @Override // kotlinx.serialization.json.j
    public final kotlinx.serialization.json.b d() {
        return this.f88686e;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final int f(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        w1 w1Var = this.f88688g;
        return k.g(serialDescriptor, this.f88686e, w1Var.k(), " at path ".concat(((com.google.android.gms.cloudmessaging.l) w1Var.f7905d).d()));
    }

    @Override // kotlinx.serialization.json.j
    public final kotlinx.serialization.json.l i() {
        return new t(this.f88686e.f88605a, this.f88688g).c();
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final int j() {
        w1 w1Var = this.f88688g;
        long jI = w1Var.i();
        int i2 = (int) jI;
        if (jI == i2) {
            return i2;
        }
        w1.q(w1Var, "Failed to parse int for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final long l() {
        return this.f88688g.i();
    }

    @Override // kotlinx.serialization.encoding.a
    public final int o(SerialDescriptor serialDescriptor) {
        w1 w1Var = this.f88688g;
        com.google.android.gms.cloudmessaging.l lVar = (com.google.android.gms.cloudmessaging.l) w1Var.f7905d;
        serialDescriptor.getClass();
        int[] iArr = v.f88685a;
        WriteMode writeMode = this.f88687f;
        int i2 = iArr[writeMode.ordinal()];
        char c2 = ':';
        boolean zD = false;
        int i3 = 0;
        zD = false;
        byte b = 1;
        int i4 = -1;
        if (i2 == 2) {
            int i5 = this.f88690i;
            boolean z = i5 % 2 != 0;
            if (!z) {
                w1Var.h(':');
            } else if (i5 != -1) {
                zD = w1Var.D();
            }
            if (w1Var.b()) {
                if (z) {
                    int i6 = this.f88690i;
                    int i7 = w1Var.b;
                    if (i6 == -1) {
                        if (zD) {
                            w1.q(w1Var, "Unexpected leading comma", i7, null, 4);
                            throw null;
                        }
                    } else if (!zD) {
                        w1.q(w1Var, "Expected comma after the key-value pair", i7, null, 4);
                        throw null;
                    }
                }
                i4 = this.f88690i + 1;
                this.f88690i = i4;
            } else if (zD) {
                kotlin.jvm.internal.m.G(w1Var, "object");
                throw null;
            }
        } else if (i2 != 4) {
            boolean zD2 = w1Var.D();
            if (w1Var.b()) {
                int i8 = this.f88690i;
                if (i8 != -1 && !zD2) {
                    w1.q(w1Var, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i4 = i8 + 1;
                this.f88690i = i4;
            } else if (zD2) {
                kotlin.jvm.internal.m.G(w1Var, "array");
                throw null;
            }
        } else {
            boolean zD3 = w1Var.D();
            while (true) {
                boolean zB = w1Var.b();
                j jVar = this.f88692k;
                if (zB) {
                    String strE = w1Var.e();
                    w1Var.h(c2);
                    kotlinx.serialization.json.b bVar = this.f88686e;
                    int iF = k.f(serialDescriptor, bVar, strE);
                    byte b2 = b;
                    if (iF != -3) {
                        if (jVar != null) {
                            kotlinx.serialization.internal.z zVar = jVar.f88658a;
                            if (iF < 64) {
                                zVar.f88593c |= 1 << iF;
                            } else {
                                int i9 = (iF >>> 6) - 1;
                                long[] jArr = zVar.f88594d;
                                jArr[i9] = jArr[i9] | (1 << (iF & 63));
                            }
                        }
                        i4 = iF;
                        break;
                    }
                    if (!k.h(serialDescriptor, bVar)) {
                        com.google.android.play.core.appupdate.internal.l lVar2 = this.f88691j;
                        if (lVar2 == null || !Intrinsics.e(lVar2.b, strE)) {
                            int i10 = lVar.b;
                            int[] iArr2 = (int[]) lVar.f20560e;
                            if (iArr2[i10] == -2) {
                                iArr2[i10] = -1;
                                lVar.b = i10 - 1;
                            }
                            int i11 = lVar.b;
                            if (i11 != -1) {
                                lVar.b = i11 - 1;
                            }
                            w1Var.p(StringsKt.U(6, ((String) w1Var.f7908g).subSequence(0, w1Var.b).toString(), strE), defpackage.w.e('\'', "Encountered an unknown key '", strE), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                            throw null;
                        }
                        lVar2.b = null;
                    }
                    ArrayList arrayList = new ArrayList();
                    byte bW = w1Var.w();
                    if (bW == 8 || bW == 6) {
                        while (true) {
                            byte bW2 = w1Var.w();
                            if (bW2 == b2) {
                                w1Var.e();
                            } else {
                                if (bW2 == 8 || bW2 == 6) {
                                    arrayList.add(Byte.valueOf(bW2));
                                } else if (bW2 == 9) {
                                    if (((Number) CollectionsKt.c0(arrayList)).byteValue() != 8) {
                                        w1.q(w1Var, "found ] instead of }", 0, null, 6);
                                        throw null;
                                    }
                                    f0.C(arrayList);
                                } else if (bW2 == 7) {
                                    if (((Number) CollectionsKt.c0(arrayList)).byteValue() != 6) {
                                        w1.q(w1Var, "found } instead of ]", 0, null, 6);
                                        throw null;
                                    }
                                    f0.C(arrayList);
                                } else if (bW2 == 10) {
                                    w1.q(w1Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                    throw null;
                                }
                                w1Var.f();
                                if (arrayList.size() == 0) {
                                    break;
                                }
                            }
                            b2 = 1;
                        }
                    } else {
                        w1Var.l();
                    }
                    zD3 = w1Var.D();
                    c2 = ':';
                    b = 1;
                } else if (!zD3) {
                    if (jVar == null) {
                        break;
                    }
                    kotlinx.serialization.internal.z zVar2 = jVar.f88658a;
                    Function2 function2 = zVar2.b;
                    SerialDescriptor serialDescriptor2 = zVar2.f88592a;
                    int iE = serialDescriptor2.e();
                    while (true) {
                        long j2 = zVar2.f88593c;
                        long j3 = -1;
                        if (j2 == -1) {
                            if (iE <= 64) {
                                break;
                            }
                            long[] jArr2 = zVar2.f88594d;
                            int length = jArr2.length;
                            loop3: while (i3 < length) {
                                int i12 = i3 + 1;
                                int i13 = i12 * 64;
                                long j4 = jArr2[i3];
                                while (true) {
                                    if (j4 != j3) {
                                        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j4);
                                        j4 |= 1 << iNumberOfTrailingZeros;
                                        int i14 = iNumberOfTrailingZeros + i13;
                                        if (((Boolean) ((JsonElementMarker$origin$1) function2).invoke(serialDescriptor2, Integer.valueOf(i14))).booleanValue()) {
                                            jArr2[i3] = j4;
                                            i4 = i14;
                                            break;
                                        }
                                        j3 = -1;
                                    } else {
                                        jArr2[i3] = j4;
                                        i3 = i12;
                                        j3 = -1;
                                    }
                                }
                            }
                            break;
                        }
                        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j2);
                        zVar2.f88593c |= 1 << iNumberOfTrailingZeros2;
                        if (((Boolean) ((JsonElementMarker$origin$1) function2).invoke(serialDescriptor2, Integer.valueOf(iNumberOfTrailingZeros2))).booleanValue()) {
                            i4 = iNumberOfTrailingZeros2;
                            break;
                        }
                    }
                } else {
                    kotlin.jvm.internal.m.G(w1Var, "object");
                    throw null;
                }
            }
        }
        if (writeMode != WriteMode.MAP) {
            ((int[]) lVar.f20560e)[lVar.b] = i4;
        }
        return i4;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final Decoder p(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return z.b(serialDescriptor) ? new i(this.f88688g, this.f88686e) : this;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final short q() {
        w1 w1Var = this.f88688g;
        long jI = w1Var.i();
        short s = (short) jI;
        if (jI == s) {
            return s;
        }
        w1.q(w1Var, "Failed to parse short for input '" + jI + '\'', 0, null, 6);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final float r() {
        w1 w1Var = this.f88688g;
        String strL = w1Var.l();
        try {
            float f2 = Float.parseFloat(strL);
            if (Math.abs(f2) <= Float.MAX_VALUE) {
                return f2;
            }
            w1.q(w1Var, kotlin.jvm.internal.m.N(null, Float.valueOf(f2)), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            w1.q(w1Var, defpackage.w.e('\'', "Failed to parse type 'float' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final double t() {
        w1 w1Var = this.f88688g;
        String strL = w1Var.l();
        try {
            double d2 = Double.parseDouble(strL);
            if (Math.abs(d2) <= Double.MAX_VALUE) {
                return d2;
            }
            w1.q(w1Var, kotlin.jvm.internal.m.N(null, Double.valueOf(d2)), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            w1.q(w1Var, defpackage.w.e('\'', "Failed to parse type 'double' for input '", strL), 0, null, 6);
            throw null;
        }
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final boolean v() {
        boolean z;
        boolean z2;
        w1 w1Var = this.f88688g;
        int iC = w1Var.C();
        String str = (String) w1Var.f7908g;
        if (iC == str.length()) {
            w1.q(w1Var, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(iC) == '\"') {
            iC++;
            z = true;
        } else {
            z = false;
        }
        int iA = w1Var.A(iC);
        if (iA >= str.length() || iA == -1) {
            w1.q(w1Var, "EOF", 0, null, 6);
            throw null;
        }
        int i2 = iA + 1;
        int iCharAt = str.charAt(iA) | SafeJsonPrimitive.NULL_CHAR;
        if (iCharAt == 102) {
            w1Var.d(i2, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                w1.q(w1Var, "Expected valid boolean literal prefix, but had '" + w1Var.l() + '\'', 0, null, 6);
                throw null;
            }
            w1Var.d(i2, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (w1Var.b == str.length()) {
            w1.q(w1Var, "EOF", 0, null, 6);
            throw null;
        }
        if (str.charAt(w1Var.b) == '\"') {
            w1Var.b++;
            return z2;
        }
        w1.q(w1Var, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final char w() {
        w1 w1Var = this.f88688g;
        String strL = w1Var.l();
        if (strL.length() == 1) {
            return strL.charAt(0);
        }
        w1.q(w1Var, defpackage.w.e('\'', "Expected single char, but got '", strL), 0, null, 6);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.a
    public final Object x(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.b bVar, Object obj) {
        com.google.android.gms.cloudmessaging.l lVar = (com.google.android.gms.cloudmessaging.l) this.f88688g.f7905d;
        serialDescriptor.getClass();
        bVar.getClass();
        boolean z = this.f88687f == WriteMode.MAP && (i2 & 1) == 0;
        if (z) {
            int[] iArr = (int[]) lVar.f20560e;
            int i3 = lVar.b;
            if (iArr[i3] == -2) {
                ((Object[]) lVar.f20559d)[i3] = m.f88661a;
            }
        }
        Object objD = D(bVar);
        if (z) {
            int[] iArr2 = (int[]) lVar.f20560e;
            int i4 = lVar.b;
            if (iArr2[i4] != -2) {
                int i5 = i4 + 1;
                lVar.b = i5;
                if (i5 == ((Object[]) lVar.f20559d).length) {
                    lVar.g();
                }
            }
            Object[] objArr = (Object[]) lVar.f20559d;
            int i6 = lVar.b;
            objArr[i6] = ((kotlinx.serialization.json.i) lVar.f20558c).f88630i ? objD : l.f88660a;
            ((int[]) lVar.f20560e)[i6] = -2;
        }
        return objD;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final String y() {
        return this.f88688g.k();
    }
}
