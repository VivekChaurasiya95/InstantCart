package com.airbnb.lottie.parser.moshi;

import androidx.appcompat.widget.a1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.moengage.core.internal.repository.e;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import java.io.EOFException;
import java.io.IOException;
import kotlin.text.Charsets;
import okio.ByteString;
import okio.c0;
import okio.f;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ByteString f14496l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ByteString f14497m;
    public static final ByteString n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k0 f14498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f14499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f14501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f14503k;

    static {
        ByteString byteString = ByteString.f88811d;
        f14496l = e.d("'\\");
        f14497m = e.d("\"\\");
        n = e.d("{}[]:, \n\t\r\f/\\;#=");
        e.d("\n\r");
        e.d("*/");
    }

    public c(k0 k0Var) {
        this.b = new int[32];
        this.f14494c = new String[32];
        this.f14495d = new int[32];
        this.f14500h = 0;
        this.f14498f = k0Var;
        this.f14499g = k0Var.b;
        H(6);
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final String E() {
        String strH;
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU == 10) {
            strH = g0();
        } else if (iU == 9) {
            strH = f0(f14497m);
        } else if (iU == 8) {
            strH = f0(f14496l);
        } else if (iU == 11) {
            strH = this.f14503k;
            this.f14503k = null;
        } else if (iU == 16) {
            strH = Long.toString(this.f14501i);
        } else {
            if (iU != 17) {
                StringBuilder sb = new StringBuilder("Expected a string but was ");
                sb.append(G());
                b.a(sb, q());
                return null;
            }
            long j2 = this.f14502j;
            f fVar = this.f14499g;
            fVar.getClass();
            strH = fVar.H(j2, Charsets.UTF_8);
        }
        this.f14500h = 0;
        int[] iArr = this.f14495d;
        int i2 = this.f14493a - 1;
        iArr[i2] = iArr[i2] + 1;
        return strH;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final JsonReader$Token G() throws JsonEncodingException, EOFException {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        switch (iU) {
            case 1:
                return JsonReader$Token.BEGIN_OBJECT;
            case 2:
                return JsonReader$Token.END_OBJECT;
            case 3:
                return JsonReader$Token.BEGIN_ARRAY;
            case 4:
                return JsonReader$Token.END_ARRAY;
            case 5:
            case 6:
                return JsonReader$Token.BOOLEAN;
            case 7:
                return JsonReader$Token.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonReader$Token.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return JsonReader$Token.NAME;
            case 16:
            case 17:
                return JsonReader$Token.NUMBER;
            case 18:
                return JsonReader$Token.END_DOCUMENT;
            default:
                kotlinx.io.a.a();
                return null;
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int I(j jVar) {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU < 12 || iU > 15) {
            return -1;
        }
        if (iU == 15) {
            return V(this.f14503k, jVar);
        }
        int iW1 = this.f14498f.w1((c0) jVar.f69688c);
        if (iW1 != -1) {
            this.f14500h = 0;
            this.f14494c[this.f14493a - 1] = ((String[]) jVar.b)[iW1];
            return iW1;
        }
        String str = this.f14494c[this.f14493a - 1];
        String strX = X();
        int iV = V(strX, jVar);
        if (iV == -1) {
            this.f14500h = 15;
            this.f14503k = strX;
            this.f14494c[this.f14493a - 1] = str;
        }
        return iV;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void M() {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU == 14) {
            long jA = this.f14498f.a(n);
            f fVar = this.f14499g;
            if (jA == -1) {
                jA = fVar.b;
            }
            fVar.skip(jA);
        } else if (iU == 13) {
            k0(f14497m);
        } else if (iU == 12) {
            k0(f14496l);
        } else if (iU != 15) {
            StringBuilder sb = new StringBuilder("Expected a name but was ");
            sb.append(G());
            b.a(sb, q());
            return;
        }
        this.f14500h = 0;
        this.f14494c[this.f14493a - 1] = "null";
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void P() {
        int i2 = 0;
        do {
            int iU = this.f14500h;
            if (iU == 0) {
                iU = U();
            }
            if (iU == 3) {
                H(1);
            } else {
                if (iU == 1) {
                    H(3);
                } else if (iU == 4) {
                    i2--;
                    if (i2 < 0) {
                        StringBuilder sb = new StringBuilder("Expected a value but was ");
                        sb.append(G());
                        b.a(sb, q());
                        return;
                    }
                    this.f14493a--;
                } else if (iU == 2) {
                    i2--;
                    if (i2 < 0) {
                        StringBuilder sb2 = new StringBuilder("Expected a value but was ");
                        sb2.append(G());
                        b.a(sb2, q());
                        return;
                    }
                    this.f14493a--;
                } else {
                    f fVar = this.f14499g;
                    if (iU == 14 || iU == 10) {
                        long jA = this.f14498f.a(n);
                        if (jA == -1) {
                            jA = fVar.b;
                        }
                        fVar.skip(jA);
                    } else if (iU == 9 || iU == 13) {
                        k0(f14497m);
                    } else if (iU == 8 || iU == 12) {
                        k0(f14496l);
                    } else if (iU == 17) {
                        fVar.skip(this.f14502j);
                    } else if (iU == 18) {
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(G());
                        b.a(sb3, q());
                        return;
                    }
                }
                this.f14500h = 0;
            }
            i2++;
            this.f14500h = 0;
        } while (i2 != 0);
        int[] iArr = this.f14495d;
        int i3 = this.f14493a - 1;
        iArr[i3] = iArr[i3] + 1;
        this.f14494c[i3] = "null";
    }

    public final void S() throws JsonEncodingException {
        Q("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:175:0x0207  */
    /* JADX WARN: Code duplicated, block: B:177:0x020d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x013b  */
    public final int U() throws JsonEncodingException, EOFException {
        int i2;
        String str;
        String str2;
        long j2;
        char cQ;
        int i3;
        int i4;
        int i5;
        int i6;
        byte bQ;
        int i7;
        int[] iArr = this.b;
        int i8 = this.f14493a - 1;
        int i9 = iArr[i8];
        int i10 = 0;
        f fVar = this.f14499g;
        if (i9 == 1) {
            iArr[i8] = 2;
        } else if (i9 == 2) {
            int iB0 = b0(true);
            fVar.readByte();
            if (iB0 != 44) {
                if (iB0 == 59) {
                    S();
                    throw null;
                }
                if (iB0 == 93) {
                    this.f14500h = 4;
                    return 4;
                }
                Q("Unterminated array");
                throw null;
            }
        } else {
            if (i9 == 3 || i9 == 5) {
                iArr[i8] = 4;
                if (i9 == 5) {
                    int iB1 = b0(true);
                    fVar.readByte();
                    if (iB1 != 44) {
                        if (iB1 == 59) {
                            S();
                            throw null;
                        }
                        if (iB1 == 125) {
                            this.f14500h = 2;
                            return 2;
                        }
                        Q("Unterminated object");
                        throw null;
                    }
                }
                int iB2 = b0(true);
                if (iB2 == 34) {
                    fVar.readByte();
                    this.f14500h = 13;
                    return 13;
                }
                if (iB2 == 39) {
                    fVar.readByte();
                    S();
                    throw null;
                }
                if (iB2 != 125) {
                    S();
                    throw null;
                }
                if (i9 == 5) {
                    Q("Expected name");
                    throw null;
                }
                fVar.readByte();
                this.f14500h = 2;
                return 2;
            }
            if (i9 == 4) {
                iArr[i8] = 5;
                int iB3 = b0(true);
                fVar.readByte();
                if (iB3 != 58) {
                    if (iB3 != 61) {
                        Q("Expected ':'");
                        throw null;
                    }
                    S();
                    throw null;
                }
            } else if (i9 == 6) {
                iArr[i8] = 7;
            } else {
                if (i9 == 7) {
                    if (b0(false) == -1) {
                        this.f14500h = 18;
                        return 18;
                    }
                    S();
                    throw null;
                }
                if (i9 == 8) {
                    defpackage.e.f("JsonReader is closed");
                    return 0;
                }
            }
        }
        int iB4 = b0(true);
        if (iB4 == 34) {
            fVar.readByte();
            this.f14500h = 9;
            return 9;
        }
        if (iB4 == 39) {
            S();
            throw null;
        }
        if (iB4 != 44 && iB4 != 59) {
            if (iB4 == 91) {
                fVar.readByte();
                this.f14500h = 3;
                return 3;
            }
            if (iB4 != 93) {
                if (iB4 == 123) {
                    fVar.readByte();
                    this.f14500h = 1;
                    return 1;
                }
                byte bQ2 = fVar.q(0L);
                k0 k0Var = this.f14498f;
                if (bQ2 == 116 || bQ2 == 84) {
                    i2 = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bQ2 != 102 && bQ2 != 70) {
                        if (bQ2 == 110 || bQ2 == 78) {
                            i2 = 7;
                            str2 = "null";
                            str = "NULL";
                        } else {
                            j2 = 0;
                            i2 = 0;
                            i10 = 0;
                        }
                        if (i2 != 0) {
                            return i2;
                        }
                        int i11 = 1;
                        i3 = i10;
                        i4 = i3;
                        int i12 = i4;
                        long j3 = j2;
                        while (true) {
                            i5 = i4 + 1;
                            if (k0Var.request(i5)) {
                                bQ = fVar.q(i4);
                                if (bQ != 43) {
                                    if (bQ != 69 || bQ == 101) {
                                        i7 = 6;
                                        if (i3 != 2 || i3 == 4) {
                                            i3 = 5;
                                            i4 = i5;
                                        } else {
                                            i6 = i10;
                                        }
                                    } else if (bQ == 45) {
                                        i7 = 6;
                                        if (i3 == 0) {
                                            i3 = 1;
                                            i12 = 1;
                                        } else {
                                            if (i3 != 5) {
                                                i6 = i10;
                                            }
                                            i3 = i7;
                                        }
                                        i4 = i5;
                                    } else if (bQ != 46) {
                                        if (bQ >= 48 && bQ <= 57) {
                                            if (i3 == 1 || i3 == 0) {
                                                i7 = 6;
                                                j3 = -(bQ - 48);
                                                i3 = 2;
                                            } else {
                                                if (i3 == 2) {
                                                    if (j3 != j2) {
                                                        long j4 = (10 * j3) - ((long) (bQ - 48));
                                                        i11 &= (j3 > -922337203685477580L || (j3 == -922337203685477580L && j4 < j3)) ? 1 : i10;
                                                        j3 = j4;
                                                    }
                                                } else if (i3 == 3) {
                                                    i3 = 4;
                                                } else {
                                                    i7 = 6;
                                                    if (i3 == 5 || i3 == 6) {
                                                        i3 = 7;
                                                    }
                                                }
                                                i7 = 6;
                                                i4 = i5;
                                            }
                                            i4 = i5;
                                        } else if (!W(bQ)) {
                                        }
                                        i6 = i10;
                                    } else {
                                        i7 = 6;
                                        if (i3 == 2) {
                                            i3 = 3;
                                            i4 = i5;
                                        } else {
                                            i6 = i10;
                                        }
                                    }
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (W(fVar.q(j2))) {
                                        S();
                                        throw null;
                                    }
                                    Q("Expected value");
                                    throw null;
                                }
                                i7 = 6;
                                if (i3 != 5) {
                                    i6 = i10;
                                    if (i6 != 0) {
                                        return i6;
                                    }
                                    if (W(fVar.q(j2))) {
                                        Q("Expected value");
                                        throw null;
                                    }
                                    S();
                                    throw null;
                                }
                                i3 = i7;
                                i4 = i5;
                            }
                            if (i3 != 2 && i11 != 0 && ((j3 != Long.MIN_VALUE || i12 != 0) && (j3 != j2 || i12 == 0))) {
                                if (i12 == 0) {
                                    j3 = -j3;
                                }
                                this.f14501i = j3;
                                fVar.skip(i4);
                                i6 = 16;
                                this.f14500h = 16;
                            } else if (i3 != 2 || i3 == 4 || i3 == 7) {
                                this.f14502j = i4;
                                i6 = 17;
                                this.f14500h = 17;
                            } else {
                                i6 = i10;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (W(fVar.q(j2))) {
                                Q("Expected value");
                                throw null;
                            }
                            S();
                            throw null;
                        }
                    }
                    i2 = 6;
                    str2 = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                    str = "FALSE";
                }
                int length = str2.length();
                j2 = 0;
                int i13 = 1;
                while (true) {
                    if (i13 >= length) {
                        if (!k0Var.request(length + 1) || !W(fVar.q(length))) {
                            fVar.skip(length);
                            this.f14500h = i2;
                            break;
                        }
                    } else {
                        int i14 = i13 + 1;
                        if (k0Var.request(i14) && ((cQ = fVar.q(i13)) == str2.charAt(i13) || cQ == str.charAt(i13))) {
                            i13 = i14;
                        }
                    }
                    i2 = i10;
                    break;
                }
                if (i2 != 0) {
                    return i2;
                }
                int i15 = 1;
                i3 = i10;
                i4 = i3;
                int i16 = i4;
                long j5 = j2;
                while (true) {
                    i5 = i4 + 1;
                    if (k0Var.request(i5)) {
                        bQ = fVar.q(i4);
                        if (bQ != 43) {
                            if (bQ != 69) {
                                i7 = 6;
                                if (i3 != 2) {
                                }
                                i3 = 5;
                                i4 = i5;
                            } else {
                                i7 = 6;
                                if (i3 != 2) {
                                }
                                i3 = 5;
                                i4 = i5;
                            }
                            if (i6 != 0) {
                                return i6;
                            }
                            if (W(fVar.q(j2))) {
                                Q("Expected value");
                                throw null;
                            }
                            S();
                            throw null;
                        }
                        i7 = 6;
                        if (i3 != 5) {
                            i6 = i10;
                            if (i6 != 0) {
                                return i6;
                            }
                            if (W(fVar.q(j2))) {
                                Q("Expected value");
                                throw null;
                            }
                            S();
                            throw null;
                        }
                        i3 = i7;
                        i4 = i5;
                    }
                    if (i3 != 2) {
                        if (i3 != 2) {
                        }
                        this.f14502j = i4;
                        i6 = 17;
                        this.f14500h = 17;
                    } else {
                        if (i3 != 2) {
                        }
                        this.f14502j = i4;
                        i6 = 17;
                        this.f14500h = 17;
                    }
                    if (i6 != 0) {
                        return i6;
                    }
                    if (W(fVar.q(j2))) {
                        Q("Expected value");
                        throw null;
                    }
                    S();
                    throw null;
                }
            }
            if (i9 == 1) {
                fVar.readByte();
                this.f14500h = 4;
                return 4;
            }
        }
        if (i9 == 1 || i9 == 2) {
            S();
            throw null;
        }
        Q("Unexpected value");
        throw null;
    }

    public final int V(String str, j jVar) {
        int length = ((String[]) jVar.b).length;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(((String[]) jVar.b)[i2])) {
                this.f14500h = 0;
                this.f14494c[this.f14493a - 1] = str;
                return i2;
            }
        }
        return -1;
    }

    public final boolean W(int i2) throws JsonEncodingException {
        if (i2 == 9 || i2 == 10 || i2 == 12 || i2 == 13 || i2 == 32) {
            return false;
        }
        if (i2 != 35) {
            if (i2 == 44) {
                return false;
            }
            if (i2 != 47 && i2 != 61) {
                if (i2 == 123 || i2 == 125 || i2 == 58) {
                    return false;
                }
                if (i2 != 59) {
                    switch (i2) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        S();
        throw null;
    }

    public final String X() {
        String strF0;
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU == 14) {
            strF0 = g0();
        } else if (iU == 13) {
            strF0 = f0(f14497m);
        } else if (iU == 12) {
            strF0 = f0(f14496l);
        } else {
            if (iU != 15) {
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(G());
                b.a(sb, q());
                return null;
            }
            strF0 = this.f14503k;
        }
        this.f14500h = 0;
        this.f14494c[this.f14493a - 1] = strF0;
        return strF0;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void a() {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU == 3) {
            H(1);
            this.f14495d[this.f14493a - 1] = 0;
            this.f14500h = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(G());
            b.a(sb, q());
        }
    }

    public final int b0(boolean z) throws JsonEncodingException, EOFException {
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            k0 k0Var = this.f14498f;
            if (!k0Var.request(i3)) {
                if (!z) {
                    return -1;
                }
                com.google.gson.internal.c.v("End of input");
                return 0;
            }
            long j2 = i2;
            f fVar = this.f14499g;
            byte bQ = fVar.q(j2);
            if (bQ != 10 && bQ != 32 && bQ != 13 && bQ != 9) {
                fVar.skip(j2);
                if (bQ == 47) {
                    if (k0Var.request(2L)) {
                        S();
                        throw null;
                    }
                } else if (bQ == 35) {
                    S();
                    throw null;
                }
                return bQ;
            }
            i2 = i3;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f14500h = 0;
        this.b[0] = 8;
        this.f14493a = 1;
        this.f14499g.a();
        this.f14498f.close();
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void d() {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU == 1) {
            H(3);
            this.f14500h = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(G());
            b.a(sb, q());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void e() {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU != 4) {
            StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
            sb.append(G());
            b.a(sb, q());
        } else {
            int i2 = this.f14493a;
            this.f14493a = i2 - 1;
            int[] iArr = this.f14495d;
            int i3 = i2 - 2;
            iArr[i3] = iArr[i3] + 1;
            this.f14500h = 0;
        }
    }

    public final String f0(ByteString byteString) throws JsonEncodingException, EOFException {
        StringBuilder sb = null;
        while (true) {
            long jA = this.f14498f.a(byteString);
            if (jA == -1) {
                Q("Unterminated string");
                throw null;
            }
            f fVar = this.f14499g;
            if (fVar.q(jA) != 92) {
                if (sb == null) {
                    String strH = fVar.H(jA, Charsets.UTF_8);
                    fVar.readByte();
                    return strH;
                }
                sb.append(fVar.H(jA, Charsets.UTF_8));
                fVar.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(fVar.H(jA, Charsets.UTF_8));
            fVar.readByte();
            sb.append(h0());
        }
    }

    public final String g0() {
        long jA = this.f14498f.a(n);
        f fVar = this.f14499g;
        if (jA == -1) {
            return fVar.I();
        }
        fVar.getClass();
        return fVar.H(jA, Charsets.UTF_8);
    }

    public final char h0() throws JsonEncodingException, EOFException {
        int i2;
        k0 k0Var = this.f14498f;
        if (!k0Var.request(1L)) {
            Q("Unterminated escape sequence");
            throw null;
        }
        f fVar = this.f14499g;
        byte b = fVar.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return '\r';
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            Q("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!k0Var.request(4L)) {
            com.google.gson.internal.c.v("Unterminated escape sequence at path ".concat(q()));
            return (char) 0;
        }
        char c2 = 0;
        for (int i3 = 0; i3 < 4; i3++) {
            byte bQ = fVar.q(i3);
            char c3 = (char) (c2 << 4);
            if (bQ >= 48 && bQ <= 57) {
                i2 = bQ - 48;
            } else if (bQ >= 97 && bQ <= 102) {
                i2 = bQ - 87;
            } else {
                if (bQ < 65 || bQ > 70) {
                    Q("\\u".concat(fVar.H(4L, Charsets.UTF_8)));
                    throw null;
                }
                i2 = bQ - 55;
            }
            c2 = (char) (i2 + c3);
        }
        fVar.skip(4L);
        return c2;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final void k() {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU != 2) {
            StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
            sb.append(G());
            b.a(sb, q());
            return;
        }
        int i2 = this.f14493a;
        int i3 = i2 - 1;
        this.f14493a = i3;
        this.f14494c[i3] = null;
        int[] iArr = this.f14495d;
        int i4 = i2 - 2;
        iArr[i4] = iArr[i4] + 1;
        this.f14500h = 0;
    }

    public final void k0(ByteString byteString) throws JsonEncodingException, EOFException {
        while (true) {
            long jA = this.f14498f.a(byteString);
            if (jA == -1) {
                Q("Unterminated string");
                throw null;
            }
            f fVar = this.f14499g;
            if (fVar.q(jA) != 92) {
                fVar.skip(jA + 1);
                return;
            } else {
                fVar.skip(jA + 1);
                h0();
            }
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean r() throws JsonEncodingException, EOFException {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        return (iU == 2 || iU == 4 || iU == 18) ? false : true;
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final boolean s() {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU == 5) {
            this.f14500h = 0;
            int[] iArr = this.f14495d;
            int i2 = this.f14493a - 1;
            iArr[i2] = iArr[i2] + 1;
            return true;
        }
        if (iU != 6) {
            StringBuilder sb = new StringBuilder("Expected a boolean but was ");
            sb.append(G());
            b.a(sb, q());
            return false;
        }
        this.f14500h = 0;
        int[] iArr2 = this.f14495d;
        int i3 = this.f14493a - 1;
        iArr2[i3] = iArr2[i3] + 1;
        return false;
    }

    public final String toString() {
        return "JsonReader(" + this.f14498f + ")";
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final double u() throws JsonEncodingException, EOFException {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU == 16) {
            this.f14500h = 0;
            int[] iArr = this.f14495d;
            int i2 = this.f14493a - 1;
            iArr[i2] = iArr[i2] + 1;
            return this.f14501i;
        }
        if (iU == 17) {
            long j2 = this.f14502j;
            f fVar = this.f14499g;
            fVar.getClass();
            this.f14503k = fVar.H(j2, Charsets.UTF_8);
        } else if (iU == 9) {
            this.f14503k = f0(f14497m);
        } else if (iU == 8) {
            this.f14503k = f0(f14496l);
        } else if (iU == 10) {
            this.f14503k = g0();
        } else if (iU != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(G());
            b.a(sb, q());
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        this.f14500h = 11;
        try {
            double d2 = Double.parseDouble(this.f14503k);
            if (Double.isNaN(d2) || Double.isInfinite(d2)) {
                StringBuilder sbP = a1.p("JSON forbids NaN and infinities: ", " at path ", d2);
                sbP.append(q());
                throw new JsonEncodingException(sbP.toString());
            }
            this.f14503k = null;
            this.f14500h = 0;
            int[] iArr2 = this.f14495d;
            int i3 = this.f14493a - 1;
            iArr2[i3] = iArr2[i3] + 1;
            return d2;
        } catch (NumberFormatException unused) {
            throw new JsonDataException("Expected a double but was " + this.f14503k + " at path " + q());
        }
    }

    @Override // com.airbnb.lottie.parser.moshi.a
    public final int v() {
        int iU = this.f14500h;
        if (iU == 0) {
            iU = U();
        }
        if (iU == 16) {
            long j2 = this.f14501i;
            int i2 = (int) j2;
            if (j2 == i2) {
                this.f14500h = 0;
                int[] iArr = this.f14495d;
                int i3 = this.f14493a - 1;
                iArr[i3] = iArr[i3] + 1;
                return i2;
            }
            throw new JsonDataException("Expected an int but was " + this.f14501i + " at path " + q());
        }
        if (iU == 17) {
            long j3 = this.f14502j;
            f fVar = this.f14499g;
            fVar.getClass();
            this.f14503k = fVar.H(j3, Charsets.UTF_8);
        } else if (iU == 9 || iU == 8) {
            String strF0 = iU == 9 ? f0(f14497m) : f0(f14496l);
            this.f14503k = strF0;
            try {
                int i4 = Integer.parseInt(strF0);
                this.f14500h = 0;
                int[] iArr2 = this.f14495d;
                int i5 = this.f14493a - 1;
                iArr2[i5] = iArr2[i5] + 1;
                return i4;
            } catch (NumberFormatException unused) {
            }
        } else if (iU != 11) {
            StringBuilder sb = new StringBuilder("Expected an int but was ");
            sb.append(G());
            b.a(sb, q());
            return 0;
        }
        this.f14500h = 11;
        try {
            double d2 = Double.parseDouble(this.f14503k);
            int i6 = (int) d2;
            if (i6 == d2) {
                this.f14503k = null;
                this.f14500h = 0;
                int[] iArr3 = this.f14495d;
                int i7 = this.f14493a - 1;
                iArr3[i7] = iArr3[i7] + 1;
                return i6;
            }
            throw new JsonDataException("Expected an int but was " + this.f14503k + " at path " + q());
        } catch (NumberFormatException unused2) {
            throw new JsonDataException("Expected an int but was " + this.f14503k + " at path " + q());
        }
    }
}
