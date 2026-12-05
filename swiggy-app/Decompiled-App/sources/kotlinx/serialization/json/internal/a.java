package kotlinx.serialization.json.internal;

import com.google.android.gms.common.api.internal.e0;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.d0;
import org.apache.commons.io.FilenameUtils;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements kotlinx.serialization.json.j, Decoder, kotlinx.serialization.encoding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f88640a = new ArrayList();
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.serialization.json.b f88641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f88642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.serialization.json.i f88643e;

    public a(kotlinx.serialization.json.b bVar, String str) {
        this.f88641c = bVar;
        this.f88642d = str;
        this.f88643e = bVar.f88605a;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean A() {
        return !(G() instanceof kotlinx.serialization.json.w);
    }

    @Override // kotlinx.serialization.encoding.a
    public final Decoder B(o1 o1Var, int i2) {
        o1Var.getClass();
        return M(S(o1Var, i2), o1Var.h(i2));
    }

    @Override // kotlinx.serialization.encoding.a
    public final double C(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return K(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Object D(kotlinx.serialization.b bVar) {
        bVar.getClass();
        if (!(bVar instanceof kotlinx.serialization.internal.b)) {
            return bVar.deserialize(this);
        }
        kotlinx.serialization.json.b bVar2 = this.f88641c;
        kotlinx.serialization.json.i iVar = bVar2.f88605a;
        kotlinx.serialization.internal.b bVar3 = (kotlinx.serialization.internal.b) bVar;
        String strE = k.e(bVar3.getDescriptor(), bVar2);
        kotlinx.serialization.json.l lVarG = G();
        String strI = bVar3.getDescriptor().i();
        if (lVarG instanceof kotlinx.serialization.json.z) {
            kotlinx.serialization.json.z zVar = (kotlinx.serialization.json.z) lVarG;
            kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) zVar.get(strE);
            try {
                return k.j(bVar2, strE, zVar, com.facebook.appevents.f.o((kotlinx.serialization.internal.b) bVar, this, lVar != null ? kotlinx.serialization.json.m.f(kotlinx.serialization.json.m.k(lVar)) : null));
            } catch (SerializationException e2) {
                String message = e2.getMessage();
                message.getClass();
                throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, message, null, null, bVar2.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, zVar.toString()).toString() : null));
            }
        }
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(kotlinx.serialization.json.z.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarG.getClass()).f() + " as the serialized body of " + strI, V(), null, bVar2.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarG.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final byte E() {
        return I(U());
    }

    public abstract kotlinx.serialization.json.l F(String str);

    public final kotlinx.serialization.json.l G() {
        kotlinx.serialization.json.l lVarF;
        String str = (String) CollectionsKt.d0(this.f88640a);
        return (str == null || (lVarF = F(str)) == null) ? T() : lVarF;
    }

    public final boolean H(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        if (!(lVarF instanceof d0)) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of boolean", W(str), null, this.f88641c.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
        }
        d0 d0Var = (d0) lVarF;
        try {
            j0 j0Var = kotlinx.serialization.json.m.f88698a;
            Boolean boolB = a0.b(d0Var.a());
            if (boolB != null) {
                return boolB.booleanValue();
            }
            X(d0Var, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(d0Var, "boolean", str);
            throw null;
        }
    }

    public final byte I(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        if (!(lVarF instanceof d0)) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of byte", W(str), null, this.f88641c.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
        }
        d0 d0Var = (d0) lVarF;
        try {
            long jM = kotlinx.serialization.json.m.m(d0Var);
            Byte bValueOf = (-128 > jM || jM > 127) ? null : Byte.valueOf((byte) jM);
            if (bValueOf != null) {
                return bValueOf.byteValue();
            }
            X(d0Var, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(d0Var, "byte", str);
            throw null;
        }
    }

    public final char J(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        if (!(lVarF instanceof d0)) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of char", W(str), null, this.f88641c.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
        }
        d0 d0Var = (d0) lVarF;
        try {
            String strA = d0Var.a();
            strA.getClass();
            int length = strA.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return strA.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            X(d0Var, "char", str);
            throw null;
        }
    }

    public final double K(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        boolean z = lVarF instanceof d0;
        kotlinx.serialization.json.b bVar = this.f88641c;
        if (!z) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of double", W(str), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
        }
        d0 d0Var = (d0) lVarF;
        try {
            j0 j0Var = kotlinx.serialization.json.m.f88698a;
            double d2 = Double.parseDouble(d0Var.a());
            kotlinx.serialization.json.i iVar = bVar.f88605a;
            if (Math.abs(d2) <= Double.MAX_VALUE) {
                return d2;
            }
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, kotlin.jvm.internal.m.N(str, Double.valueOf(d2)), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, G().toString()).toString() : null));
        } catch (IllegalArgumentException unused) {
            X(d0Var, "double", str);
            throw null;
        }
    }

    public final float L(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        boolean z = lVarF instanceof d0;
        kotlinx.serialization.json.b bVar = this.f88641c;
        if (!z) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of float", W(str), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
        }
        d0 d0Var = (d0) lVarF;
        try {
            j0 j0Var = kotlinx.serialization.json.m.f88698a;
            float f2 = Float.parseFloat(d0Var.a());
            kotlinx.serialization.json.i iVar = bVar.f88605a;
            if (Math.abs(f2) <= Float.MAX_VALUE) {
                return f2;
            }
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, kotlin.jvm.internal.m.N(str, Float.valueOf(f2)), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, G().toString()).toString() : null));
        } catch (IllegalArgumentException unused) {
            X(d0Var, "float", str);
            throw null;
        }
    }

    public final Decoder M(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        if (!z.b(serialDescriptor)) {
            this.f88640a.add(str);
            return this;
        }
        kotlinx.serialization.json.l lVarF = F(str);
        String strI = serialDescriptor.i();
        boolean z = lVarF instanceof d0;
        kotlinx.serialization.json.b bVar = this.f88641c;
        if (z) {
            return new i(com.bumptech.glide.e.e(bVar, ((d0) lVarF).a()), bVar);
        }
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of " + strI, W(str), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
    }

    public final int N(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        if (!(lVarF instanceof d0)) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of int", W(str), null, this.f88641c.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
        }
        d0 d0Var = (d0) lVarF;
        try {
            long jM = kotlinx.serialization.json.m.m(d0Var);
            Integer numValueOf = (-2147483648L > jM || jM > 2147483647L) ? null : Integer.valueOf((int) jM);
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            X(d0Var, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(d0Var, "int", str);
            throw null;
        }
    }

    public final long O(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        if (lVarF instanceof d0) {
            d0 d0Var = (d0) lVarF;
            try {
                return kotlinx.serialization.json.m.m(d0Var);
            } catch (IllegalArgumentException unused) {
                X(d0Var, "long", str);
                throw null;
            }
        }
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of long", W(str), null, this.f88641c.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
    }

    public final short P(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        if (!(lVarF instanceof d0)) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of short", W(str), null, this.f88641c.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
        }
        d0 d0Var = (d0) lVarF;
        try {
            long jM = kotlinx.serialization.json.m.m(d0Var);
            Short shValueOf = (-32768 > jM || jM > 32767) ? null : Short.valueOf((short) jM);
            if (shValueOf != null) {
                return shValueOf.shortValue();
            }
            X(d0Var, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(d0Var, "short", str);
            throw null;
        }
    }

    public final String Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        boolean z = lVarF instanceof d0;
        kotlinx.serialization.json.b bVar = this.f88641c;
        if (!z) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of string", W(str), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
        }
        d0 d0Var = (d0) lVarF;
        if (!(d0Var instanceof kotlinx.serialization.json.t)) {
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, defpackage.w.D("Expected string value for a non-null key '", str, "', got null literal instead"), W(str), "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.", bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, G().toString()).toString() : null));
        }
        kotlinx.serialization.json.t tVar = (kotlinx.serialization.json.t) d0Var;
        if (tVar.f88701a) {
            return tVar.f88702c;
        }
        kotlinx.serialization.json.i iVar = bVar.f88605a;
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, defpackage.w.D("String literal for value of key '", str, "' should be quoted"), W(str), "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, G().toString()).toString() : null));
    }

    public String R(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return serialDescriptor.f(i2);
    }

    public final String S(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        String strR = R(serialDescriptor, i2);
        strR.getClass();
        return strR;
    }

    public abstract kotlinx.serialization.json.l T();

    public final Object U() {
        ArrayList arrayList = this.f88640a;
        Object objRemove = arrayList.remove(kotlin.collections.a0.i(arrayList));
        this.b = true;
        return objRemove;
    }

    public final String V() {
        ArrayList arrayList = this.f88640a;
        return arrayList.isEmpty() ? "$" : CollectionsKt.b0(arrayList, CLConstants.DOT_SALT_DELIMETER, "$.", null, null, 60);
    }

    public final String W(String str) {
        str.getClass();
        return V() + FilenameUtils.EXTENSION_SEPARATOR + str;
    }

    public final void X(d0 d0Var, String str, String str2) {
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Failed to parse literal '" + d0Var + "' as " + (kotlin.text.x.x(str, "i", false) ? "an " : "a ").concat(str) + " value", W(str2), null, this.f88641c.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, G().toString()).toString() : null));
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.a
    public final e0 a() {
        return this.f88641c.b;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public kotlinx.serialization.encoding.a b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        kotlinx.serialization.json.l lVarG = G();
        com.facebook.appevents.internal.e eVarD = serialDescriptor.d();
        boolean zE = Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.f88493c);
        kotlinx.serialization.json.b bVar = this.f88641c;
        if (zE || (eVarD instanceof kotlinx.serialization.descriptors.e)) {
            String strI = serialDescriptor.i();
            if (lVarG instanceof kotlinx.serialization.json.d) {
                return new q(bVar, (kotlinx.serialization.json.d) lVarG);
            }
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(kotlinx.serialization.json.d.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarG.getClass()).f() + " as the serialized body of " + strI, V(), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarG.toString()).toString() : null));
        }
        if (!Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.f88494d)) {
            String strI2 = serialDescriptor.i();
            if (lVarG instanceof kotlinx.serialization.json.z) {
                return new p(bVar, (kotlinx.serialization.json.z) lVarG, this.f88642d, 8);
            }
            throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(kotlinx.serialization.json.z.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarG.getClass()).f() + " as the serialized body of " + strI2, V(), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarG.toString()).toString() : null));
        }
        SerialDescriptor serialDescriptorB = k.b(bVar.b, serialDescriptor.h(0));
        com.facebook.appevents.internal.e eVarD2 = serialDescriptorB.d();
        if (!(eVarD2 instanceof kotlinx.serialization.descriptors.f) && !Intrinsics.e(eVarD2, kotlinx.serialization.descriptors.i.b)) {
            throw kotlin.jvm.internal.m.c(serialDescriptorB);
        }
        String strI3 = serialDescriptor.i();
        if (lVarG instanceof kotlinx.serialization.json.z) {
            return new r(bVar, (kotlinx.serialization.json.z) lVarG);
        }
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(kotlinx.serialization.json.z.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarG.getClass()).f() + " as the serialized body of " + strI3, V(), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarG.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.encoding.a
    public void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // kotlinx.serialization.json.j
    public final kotlinx.serialization.json.b d() {
        return this.f88641c;
    }

    @Override // kotlinx.serialization.encoding.a
    public final char e(o1 o1Var, int i2) {
        o1Var.getClass();
        return J(S(o1Var, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int f(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        String str = (String) U();
        str.getClass();
        kotlinx.serialization.json.l lVarF = F(str);
        String strI = serialDescriptor.i();
        boolean z = lVarF instanceof d0;
        kotlinx.serialization.json.b bVar = this.f88641c;
        if (z) {
            return k.g(serialDescriptor, bVar, ((d0) lVarF).a(), "");
        }
        throw new JsonDecodingException(kotlin.jvm.internal.m.o(-1, "Expected " + kotlin.jvm.internal.q.a(d0.class).f() + ", but had " + kotlin.jvm.internal.q.a(lVarF.getClass()).f() + " as the serialized body of " + strI, W(str), null, bVar.f88605a.f88630i ? kotlin.jvm.internal.m.L(-1, lVarF.toString()).toString() : null));
    }

    @Override // kotlinx.serialization.encoding.a
    public final long g(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return O(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.a
    public final byte h(o1 o1Var, int i2) {
        o1Var.getClass();
        return I(S(o1Var, i2));
    }

    @Override // kotlinx.serialization.json.j
    public final kotlinx.serialization.json.l i() {
        return G();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int j() {
        return N(U());
    }

    @Override // kotlinx.serialization.encoding.a
    public final int k(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return N(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final long l() {
        return O(U());
    }

    @Override // kotlinx.serialization.encoding.a
    public final String m(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return Q(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.a
    public final Object n(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.b bVar, Object obj) {
        serialDescriptor.getClass();
        bVar.getClass();
        this.f88640a.add(S(serialDescriptor, i2));
        Object objD = (bVar.getDescriptor().b() || A()) ? D(bVar) : null;
        if (!this.b) {
            U();
        }
        this.b = false;
        return objD;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Decoder p(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (CollectionsKt.d0(this.f88640a) != null) {
            return M(U(), serialDescriptor);
        }
        return new n(this.f88641c, T(), this.f88642d).p(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final short q() {
        return P(U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final float r() {
        return L(U());
    }

    @Override // kotlinx.serialization.encoding.a
    public final float s(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return L(S(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final double t() {
        return K(U());
    }

    @Override // kotlinx.serialization.encoding.a
    public final short u(o1 o1Var, int i2) {
        o1Var.getClass();
        return P(S(o1Var, i2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final boolean v() {
        return H(U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final char w() {
        return J(U());
    }

    @Override // kotlinx.serialization.encoding.a
    public final Object x(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.b bVar, Object obj) {
        serialDescriptor.getClass();
        bVar.getClass();
        this.f88640a.add(S(serialDescriptor, i2));
        bVar.getClass();
        Object objD = D(bVar);
        if (!this.b) {
            U();
        }
        this.b = false;
        return objD;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final String y() {
        return Q(U());
    }

    @Override // kotlinx.serialization.encoding.a
    public final boolean z(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return H(S(serialDescriptor, i2));
    }
}
