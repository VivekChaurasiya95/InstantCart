package kotlinx.serialization.internal;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public class l1 implements SerialDescriptor, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f88543a;
    public final f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f88544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f88545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f88546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List[] f88547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f88548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f88549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f88550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f88551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f88552k;

    public l1(String str, f0 f0Var, int i2) {
        str.getClass();
        this.f88543a = str;
        this.b = f0Var;
        this.f88544c = i2;
        this.f88545d = -1;
        String[] strArr = new String[i2];
        final int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            strArr[i4] = "[UNINITIALIZED]";
        }
        this.f88546e = strArr;
        int i5 = this.f88544c;
        this.f88547f = new List[i5];
        this.f88548g = new boolean[i5];
        this.f88549h = kotlin.collections.p0.c();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f88550i = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: kotlinx.serialization.internal.k1
            public final /* synthetic */ l1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                int i6 = i3;
                l1 l1Var = this.b;
                switch (i6) {
                    case 0:
                        f0 f0Var2 = l1Var.b;
                        return (f0Var2 == null || (kSerializerArrChildSerializers = f0Var2.childSerializers()) == null) ? m1.f88555a : kSerializerArrChildSerializers;
                    case 1:
                        f0 f0Var3 = l1Var.b;
                        if (f0Var3 == null || (kSerializerArrTypeParametersSerializers = f0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return j1.b(arrayList);
                    default:
                        return Integer.valueOf(j1.d(l1Var, (SerialDescriptor[]) l1Var.f88551j.getF87262a()));
                }
            }
        });
        final int i6 = 1;
        this.f88551j = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: kotlinx.serialization.internal.k1
            public final /* synthetic */ l1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                int i7 = i6;
                l1 l1Var = this.b;
                switch (i7) {
                    case 0:
                        f0 f0Var2 = l1Var.b;
                        return (f0Var2 == null || (kSerializerArrChildSerializers = f0Var2.childSerializers()) == null) ? m1.f88555a : kSerializerArrChildSerializers;
                    case 1:
                        f0 f0Var3 = l1Var.b;
                        if (f0Var3 == null || (kSerializerArrTypeParametersSerializers = f0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return j1.b(arrayList);
                    default:
                        return Integer.valueOf(j1.d(l1Var, (SerialDescriptor[]) l1Var.f88551j.getF87262a()));
                }
            }
        });
        final int i7 = 2;
        this.f88552k = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: kotlinx.serialization.internal.k1
            public final /* synthetic */ l1 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                KSerializer[] kSerializerArrChildSerializers;
                ArrayList arrayList;
                KSerializer[] kSerializerArrTypeParametersSerializers;
                int i8 = i7;
                l1 l1Var = this.b;
                switch (i8) {
                    case 0:
                        f0 f0Var2 = l1Var.b;
                        return (f0Var2 == null || (kSerializerArrChildSerializers = f0Var2.childSerializers()) == null) ? m1.f88555a : kSerializerArrChildSerializers;
                    case 1:
                        f0 f0Var3 = l1Var.b;
                        if (f0Var3 == null || (kSerializerArrTypeParametersSerializers = f0Var3.typeParametersSerializers()) == null) {
                            arrayList = null;
                        } else {
                            arrayList = new ArrayList(kSerializerArrTypeParametersSerializers.length);
                            for (KSerializer kSerializer : kSerializerArrTypeParametersSerializers) {
                                arrayList.add(kSerializer.getDescriptor());
                            }
                        }
                        return j1.b(arrayList);
                    default:
                        return Integer.valueOf(j1.d(l1Var, (SerialDescriptor[]) l1Var.f88551j.getF87262a()));
                }
            }
        });
    }

    @Override // kotlinx.serialization.internal.m
    public final Set a() {
        return this.f88549h.keySet();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String str) {
        str.getClass();
        Integer num = (Integer) this.f88549h.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public com.facebook.appevents.internal.e d() {
        return kotlinx.serialization.descriptors.j.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e() {
        return this.f88544c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l1) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.e(this.f88543a, serialDescriptor.i()) && Arrays.equals((SerialDescriptor[]) this.f88551j.getF87262a(), (SerialDescriptor[]) ((l1) obj).f88551j.getF87262a())) {
                int iE = serialDescriptor.e();
                int i2 = this.f88544c;
                if (i2 == iE) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        if (Intrinsics.e(h(i3).i(), serialDescriptor.h(i3).i()) && Intrinsics.e(h(i3).d(), serialDescriptor.h(i3).d())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String f(int i2) {
        return this.f88546e[i2];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List g(int i2) {
        List list = this.f88547f[i2];
        return list == null ? EmptyList.f87280a : list;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return EmptyList.f87280a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public SerialDescriptor h(int i2) {
        return ((KSerializer[]) this.f88550i.getF87262a())[i2].getDescriptor();
    }

    public int hashCode() {
        return ((Number) this.f88552k.getF87262a()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String i() {
        return this.f88543a;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i2) {
        return this.f88548g[i2];
    }

    public final void k(String str, boolean z) {
        str.getClass();
        int i2 = this.f88545d + 1;
        this.f88545d = i2;
        String[] strArr = this.f88546e;
        strArr[i2] = str;
        this.f88548g[i2] = z;
        this.f88547f[i2] = null;
        if (i2 == this.f88544c - 1) {
            HashMap map = new HashMap();
            int length = strArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                map.put(strArr[i3], Integer.valueOf(i3));
            }
            this.f88549h = map;
        }
    }

    public final void l(Annotation annotation) {
        annotation.getClass();
        int i2 = this.f88545d;
        List[] listArr = this.f88547f;
        List arrayList = listArr[i2];
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            listArr[this.f88545d] = arrayList;
        }
        arrayList.add(annotation);
    }

    public String toString() {
        return j1.g(this);
    }
}
