package androidx.compose.ui.modifier;

import com.bumptech.glide.load.engine.bitmap_recycle.j;
import com.bumptech.glide.util.n;
import java.util.ArrayDeque;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.o1;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Encoder, kotlinx.serialization.encoding.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7738a;

    public b(int i2) {
        switch (i2) {
            case 2:
                this.f7738a = new ArrayList();
                break;
            default:
                char[] cArr = n.f15618a;
                this.f7738a = new ArrayDeque(20);
                break;
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void B(int i2) {
        Q(i2, Z());
    }

    @Override // kotlinx.serialization.encoding.b
    public void C(SerialDescriptor serialDescriptor, int i2, h hVar, Object obj) {
        serialDescriptor.getClass();
        hVar.getClass();
        ((ArrayList) this.f7738a).add(X(serialDescriptor, i2));
        e(hVar, obj);
    }

    @Override // kotlinx.serialization.encoding.b
    public void E(SerialDescriptor serialDescriptor, int i2, double d2) {
        serialDescriptor.getClass();
        M(X(serialDescriptor, i2), d2);
    }

    @Override // kotlinx.serialization.encoding.b
    public void F(SerialDescriptor serialDescriptor, int i2, long j2) {
        serialDescriptor.getClass();
        R(j2, X(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void G(String str) {
        str.getClass();
        U(Z(), str);
    }

    public String H(String str, String str2) {
        str2.getClass();
        if (str.length() == 0) {
            return str2;
        }
        return str + FilenameUtils.EXTENSION_SEPARATOR + str2;
    }

    public String I(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return serialDescriptor.f(i2);
    }

    public void J(Object obj, boolean z) {
        V(obj, Boolean.valueOf(z));
    }

    public void K(Object obj, byte b) {
        V(obj, Byte.valueOf(b));
    }

    public void L(Object obj, char c2) {
        V(obj, Character.valueOf(c2));
    }

    public void M(Object obj, double d2) {
        V(obj, Double.valueOf(d2));
    }

    public abstract void N(Object obj, SerialDescriptor serialDescriptor, int i2);

    public void O(Object obj, float f2) {
        V(obj, Float.valueOf(f2));
    }

    public Encoder P(Object obj, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        ((ArrayList) this.f7738a).add(obj);
        return this;
    }

    public void Q(int i2, Object obj) {
        V(obj, Integer.valueOf(i2));
    }

    public void R(long j2, Object obj) {
        V(obj, Long.valueOf(j2));
    }

    public abstract void S(Object obj);

    public void T(Object obj, short s) {
        V(obj, Short.valueOf(s));
    }

    public void U(Object obj, String str) {
        str.getClass();
        V(obj, str);
    }

    public abstract void V(Object obj, Object obj2);

    public void W(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    public String X(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        String strI = I(serialDescriptor, i2);
        strI.getClass();
        String str = (String) CollectionsKt.d0((ArrayList) this.f7738a);
        if (str == null) {
            str = "";
        }
        return H(str, strI);
    }

    public void Y(j jVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.f7738a;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(jVar);
        }
    }

    public Object Z() {
        ArrayList arrayList = (ArrayList) this.f7738a;
        if (arrayList.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        return arrayList.remove(a0.i(arrayList));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public kotlinx.serialization.encoding.b b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.b
    public void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (!((ArrayList) this.f7738a).isEmpty()) {
            Z();
        }
        W(serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public abstract /* bridge */ void e(h hVar, Object obj);

    @Override // kotlinx.serialization.encoding.Encoder
    public void f(double d2) {
        M(Z(), d2);
    }

    @Override // kotlinx.serialization.encoding.b
    public void g(o1 o1Var, int i2, char c2) {
        o1Var.getClass();
        L(X(o1Var, i2), c2);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void h(byte b) {
        K(Z(), b);
    }

    @Override // kotlinx.serialization.encoding.b
    public void i(SerialDescriptor serialDescriptor, int i2, h hVar, Object obj) {
        serialDescriptor.getClass();
        hVar.getClass();
        ((ArrayList) this.f7738a).add(X(serialDescriptor, i2));
        if (hVar.getDescriptor().b()) {
            e(hVar, obj);
        } else if (obj == null) {
            p();
        } else {
            x();
            e(hVar, obj);
        }
    }

    @Override // kotlinx.serialization.encoding.b
    public void j(o1 o1Var, int i2, byte b) {
        o1Var.getClass();
        K(X(o1Var, i2), b);
    }

    @Override // kotlinx.serialization.encoding.b
    public Encoder k(o1 o1Var, int i2) {
        o1Var.getClass();
        return P(X(o1Var, i2), o1Var.h(i2));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void l(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        N(Z(), serialDescriptor, i2);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public Encoder m(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return P(Z(), serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void n(long j2) {
        R(j2, Z());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void p() {
        S(Z());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void q(short s) {
        T(Z(), s);
    }

    @Override // kotlinx.serialization.encoding.b
    public void r(o1 o1Var, int i2, short s) {
        o1Var.getClass();
        T(X(o1Var, i2), s);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void s(boolean z) {
        J(Z(), z);
    }

    @Override // kotlinx.serialization.encoding.b
    public void t(SerialDescriptor serialDescriptor, int i2, float f2) {
        serialDescriptor.getClass();
        O(X(serialDescriptor, i2), f2);
    }

    @Override // kotlinx.serialization.encoding.b
    public void u(int i2, int i3, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        Q(i3, X(serialDescriptor, i2));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void v(float f2) {
        O(Z(), f2);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void w(char c2) {
        L(Z(), c2);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public void x() {
        CollectionsKt.c0((ArrayList) this.f7738a);
    }

    @Override // kotlinx.serialization.encoding.b
    public void y(SerialDescriptor serialDescriptor, int i2, boolean z) {
        serialDescriptor.getClass();
        J(X(serialDescriptor, i2), z);
    }

    @Override // kotlinx.serialization.encoding.b
    public void z(SerialDescriptor serialDescriptor, int i2, String str) {
        serialDescriptor.getClass();
        str.getClass();
        U(X(serialDescriptor, i2), str);
    }

    public b(Function0 function0) {
        this.f7738a = function0;
    }
}
