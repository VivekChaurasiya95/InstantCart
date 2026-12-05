package kotlinx.serialization.json.internal;

import androidx.core.view.d2;
import com.google.android.gms.common.api.internal.e0;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.g1;
import kotlinx.serialization.json.ClassDiscriminatorMode;

/* JADX INFO: loaded from: classes3.dex */
public class o extends androidx.compose.ui.modifier.b implements kotlinx.serialization.json.p {
    public final kotlinx.serialization.json.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f88663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.serialization.json.i f88664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f88665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f88666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f88667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f88668h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(kotlinx.serialization.json.b bVar, Function1 function1, int i2) {
        this(bVar, function1, (char) 0);
        this.f88667g = i2;
        switch (i2) {
            case 1:
                bVar.getClass();
                function1.getClass();
                this(bVar, function1, (char) 0);
                this.f88668h = new LinkedHashMap();
                break;
            case 2:
                bVar.getClass();
                function1.getClass();
                this(bVar, function1, (char) 0);
                this.f88668h = new ArrayList();
                break;
            default:
                bVar.getClass();
                function1.getClass();
                ((ArrayList) this.f7738a).add("primitive");
                break;
        }
    }

    @Override // kotlinx.serialization.json.p
    public final void A(kotlinx.serialization.json.l lVar) {
        lVar.getClass();
        if (this.f88665e == null || (lVar instanceof kotlinx.serialization.json.z)) {
            e(kotlinx.serialization.json.n.f88699a, lVar);
        } else {
            k.l(this.f88666f, lVar);
            throw null;
        }
    }

    @Override // androidx.compose.ui.modifier.b
    public final String H(String str, String str2) {
        str2.getClass();
        return str2;
    }

    @Override // androidx.compose.ui.modifier.b
    public String I(SerialDescriptor serialDescriptor, int i2) {
        int i3 = this.f88667g;
        serialDescriptor.getClass();
        switch (i3) {
            case 2:
                return String.valueOf(i2);
            default:
                kotlinx.serialization.json.b bVar = this.b;
                bVar.getClass();
                k.i(serialDescriptor, bVar);
                return serialDescriptor.f(i2);
        }
    }

    @Override // androidx.compose.ui.modifier.b
    public final void J(Object obj, boolean z) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.m.a(Boolean.valueOf(z)));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void K(Object obj, byte b) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.m.b(Byte.valueOf(b)));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void L(Object obj, char c2) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.m.c(String.valueOf(c2)));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void M(Object obj, double d2) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.m.b(Double.valueOf(d2)));
        this.f88664d.getClass();
        if (Math.abs(d2) > Double.MAX_VALUE) {
            throw kotlin.jvm.internal.m.b(str, Double.valueOf(d2));
        }
    }

    @Override // androidx.compose.ui.modifier.b
    public final void N(Object obj, SerialDescriptor serialDescriptor, int i2) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        b0(str, kotlinx.serialization.json.m.c(serialDescriptor.f(i2)));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void O(Object obj, float f2) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.m.b(Float.valueOf(f2)));
        this.f88664d.getClass();
        if (Math.abs(f2) > Float.MAX_VALUE) {
            throw kotlin.jvm.internal.m.b(str, Float.valueOf(f2));
        }
    }

    @Override // androidx.compose.ui.modifier.b
    public final Encoder P(Object obj, SerialDescriptor serialDescriptor) {
        String str = (String) obj;
        str.getClass();
        serialDescriptor.getClass();
        if (z.b(serialDescriptor)) {
            return new b(this, str);
        }
        if (z.a(serialDescriptor)) {
            return new b(this, str, serialDescriptor);
        }
        ((ArrayList) this.f7738a).add(str);
        return this;
    }

    @Override // androidx.compose.ui.modifier.b
    public final void Q(int i2, Object obj) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.m.b(Integer.valueOf(i2)));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void R(long j2, Object obj) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.m.b(Long.valueOf(j2)));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void S(Object obj) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.w.INSTANCE);
    }

    @Override // androidx.compose.ui.modifier.b
    public final void T(Object obj, short s) {
        String str = (String) obj;
        str.getClass();
        b0(str, kotlinx.serialization.json.m.b(Short.valueOf(s)));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void U(Object obj, String str) {
        String str2 = (String) obj;
        str2.getClass();
        str.getClass();
        b0(str2, kotlinx.serialization.json.m.c(str));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void V(Object obj, Object obj2) {
        String str = (String) obj;
        str.getClass();
        obj2.getClass();
        b0(str, kotlinx.serialization.json.m.c(obj2.toString()));
    }

    @Override // androidx.compose.ui.modifier.b
    public final void W(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        this.f88663c.invoke(a0());
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final e0 a() {
        return this.b.b;
    }

    public kotlinx.serialization.json.l a0() {
        switch (this.f88667g) {
            case 0:
                kotlinx.serialization.json.l lVar = (kotlinx.serialization.json.l) this.f88668h;
                if (lVar != null) {
                    return lVar;
                }
                com.google.gson.internal.c.t("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
                return null;
            case 1:
                return new kotlinx.serialization.json.z((LinkedHashMap) this.f88668h);
            default:
                return new kotlinx.serialization.json.d((ArrayList) this.f88668h);
        }
    }

    @Override // androidx.compose.ui.modifier.b, kotlinx.serialization.encoding.Encoder
    public final kotlinx.serialization.encoding.b b(SerialDescriptor serialDescriptor) {
        o oVar;
        serialDescriptor.getClass();
        Function1 g1Var = CollectionsKt.d0((ArrayList) this.f7738a) == null ? this.f88663c : new g1(this, 1);
        com.facebook.appevents.internal.e eVarD = serialDescriptor.d();
        boolean zE = Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.f88493c);
        kotlinx.serialization.json.b bVar = this.b;
        if (zE || (eVarD instanceof kotlinx.serialization.descriptors.e)) {
            oVar = new o(bVar, g1Var, 2);
        } else if (Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.f88494d)) {
            SerialDescriptor serialDescriptorB = k.b(bVar.b, serialDescriptor.h(0));
            com.facebook.appevents.internal.e eVarD2 = serialDescriptorB.d();
            if (!(eVarD2 instanceof kotlinx.serialization.descriptors.f) && !Intrinsics.e(eVarD2, kotlinx.serialization.descriptors.i.b)) {
                throw kotlin.jvm.internal.m.c(serialDescriptorB);
            }
            g1Var.getClass();
            s sVar = new s(bVar, g1Var, 1);
            sVar.f88681j = true;
            oVar = sVar;
        } else {
            oVar = new o(bVar, g1Var, 1);
        }
        String str = this.f88665e;
        if (str != null) {
            if (oVar instanceof s) {
                s sVar2 = (s) oVar;
                sVar2.b0(PayU3DS2Constants.KEY, kotlinx.serialization.json.m.c(str));
                String strI = this.f88666f;
                if (strI == null) {
                    strI = serialDescriptor.i();
                }
                sVar2.b0("value", kotlinx.serialization.json.m.c(strI));
            } else {
                String strI2 = this.f88666f;
                if (strI2 == null) {
                    strI2 = serialDescriptor.i();
                }
                oVar.b0(str, kotlinx.serialization.json.m.c(strI2));
            }
            this.f88665e = null;
            this.f88666f = null;
        }
        return oVar;
    }

    public void b0(String str, kotlinx.serialization.json.l lVar) {
        int i2 = this.f88667g;
        str.getClass();
        lVar.getClass();
        switch (i2) {
            case 0:
                if (str != "primitive") {
                    com.google.gson.internal.c.t("This output can only consume primitives with 'primitive' tag");
                } else if (((kotlinx.serialization.json.l) this.f88668h) != null) {
                    com.google.gson.internal.c.t("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                } else {
                    this.f88668h = lVar;
                    this.f88663c.invoke(lVar);
                }
                break;
            case 1:
                ((LinkedHashMap) this.f88668h).put(str, lVar);
                break;
            default:
                ((ArrayList) this.f88668h).add(Integer.parseInt(str), lVar);
                break;
        }
    }

    @Override // kotlinx.serialization.json.p
    public final kotlinx.serialization.json.b d() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    @Override // androidx.compose.ui.modifier.b, kotlinx.serialization.encoding.Encoder
    public final void e(kotlinx.serialization.h hVar, Object obj) {
        String strE;
        kotlinx.serialization.h hVarP;
        hVar.getClass();
        Object objD0 = CollectionsKt.d0((ArrayList) this.f7738a);
        kotlinx.serialization.json.b bVar = this.b;
        if (objD0 == null) {
            SerialDescriptor serialDescriptorB = k.b(bVar.b, hVar.getDescriptor());
            if ((serialDescriptorB.d() instanceof kotlinx.serialization.descriptors.f) || serialDescriptorB.d() == kotlinx.serialization.descriptors.i.b) {
                new o(bVar, this.f88663c, 0).e(hVar, obj);
                return;
            }
        }
        boolean z = hVar instanceof kotlinx.serialization.internal.b;
        ClassDiscriminatorMode classDiscriminatorMode = bVar.f88605a.f88629h;
        if (!z) {
            int i2 = u.f88684a[classDiscriminatorMode.ordinal()];
            if (i2 != 1 && i2 != 2) {
                if (i2 != 3) {
                    androidx.work.impl.model.p.j();
                    return;
                } else {
                    com.facebook.appevents.internal.e eVarD = hVar.getDescriptor().d();
                    strE = (Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.b) || Intrinsics.e(eVarD, kotlinx.serialization.descriptors.j.f88495e)) ? k.e(hVar.getDescriptor(), bVar) : null;
                }
            }
        } else if (classDiscriminatorMode != ClassDiscriminatorMode.NONE) {
        }
        if (z) {
            kotlinx.serialization.internal.b bVar2 = (kotlinx.serialization.internal.b) hVar;
            if (obj == null) {
                d2.h(bVar2.getDescriptor(), "Value for serializer ", " should always be non-null. Please report issue to the kotlinx.serialization tracker.");
                return;
            }
            hVarP = com.facebook.appevents.f.p(bVar2, this, obj);
        } else {
            hVarP = hVar;
        }
        if (strE != null) {
            k.a(bVar, hVar, hVarP, strE);
            k.d(hVarP.getDescriptor().d());
            String strI = hVarP.getDescriptor().i();
            this.f88665e = strE;
            this.f88666f = strI;
        }
        hVarP.serialize(this, obj);
    }

    @Override // androidx.compose.ui.modifier.b, kotlinx.serialization.encoding.b
    public void i(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.h hVar, Object obj) {
        switch (this.f88667g) {
            case 1:
                serialDescriptor.getClass();
                hVar.getClass();
                if (obj != null || this.f88664d.f88625d) {
                    super.i(serialDescriptor, i2, hVar, obj);
                }
                break;
            default:
                super.i(serialDescriptor, i2, hVar, obj);
                break;
        }
    }

    @Override // androidx.compose.ui.modifier.b, kotlinx.serialization.encoding.Encoder
    public final Encoder m(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (CollectionsKt.d0((ArrayList) this.f7738a) == null) {
            return new o(this.b, this.f88663c, 0).m(serialDescriptor);
        }
        if (this.f88665e != null) {
            this.f88666f = serialDescriptor.i();
        }
        return P(Z(), serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.b
    public final boolean o(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this.f88664d.f88623a;
    }

    @Override // androidx.compose.ui.modifier.b, kotlinx.serialization.encoding.Encoder
    public final void p() {
        String str = (String) CollectionsKt.d0((ArrayList) this.f7738a);
        if (str == null) {
            this.f88663c.invoke(kotlinx.serialization.json.w.INSTANCE);
        } else {
            b0(str, kotlinx.serialization.json.w.INSTANCE);
        }
    }

    @Override // androidx.compose.ui.modifier.b, kotlinx.serialization.encoding.Encoder
    public final void x() {
    }

    public o(kotlinx.serialization.json.b bVar, Function1 function1, char c2) {
        super(2);
        this.b = bVar;
        this.f88663c = function1;
        this.f88664d = bVar.f88605a;
    }
}
