package androidx.savedstate.serialization;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.savedstate.serialization.serializers.h;
import androidx.savedstate.serialization.serializers.i;
import androidx.savedstate.serialization.serializers.p;
import com.google.android.gms.common.api.internal.e0;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.j;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends com.google.android.play.core.appupdate.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f11963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f11964f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f11965g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11966h;

    public f(Bundle bundle, d dVar) {
        bundle.getClass();
        dVar.getClass();
        this.f11963e = bundle;
        this.f11964f = dVar;
        this.f11965g = "";
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final boolean A() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        return !com.google.android.play.core.appupdate.b.w0(bundle, this.f11965g);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Object D(kotlinx.serialization.b bVar) {
        Object objA;
        bVar.getClass();
        SerialDescriptor descriptor = bVar.getDescriptor();
        if (Intrinsics.e(descriptor, c.f11948a)) {
            androidx.savedstate.serialization.serializers.c cVar = androidx.savedstate.serialization.serializers.c.f11972a;
            objA = androidx.savedstate.serialization.serializers.c.a(this);
        } else if (Intrinsics.e(descriptor, c.b)) {
            objA = androidx.savedstate.serialization.serializers.e.b.deserialize(this);
        } else if (Intrinsics.e(descriptor, c.f11949c)) {
            objA = androidx.savedstate.serialization.serializers.d.b.deserialize(this);
        } else if (Intrinsics.e(descriptor, c.f11950d)) {
            objA = androidx.savedstate.serialization.serializers.f.a(this);
        } else if (Intrinsics.e(descriptor, c.f11955i) || Intrinsics.e(descriptor, c.f11956j)) {
            objA = androidx.savedstate.serialization.serializers.a.a(this);
        } else if (Intrinsics.e(descriptor, c.f11957k) || Intrinsics.e(descriptor, c.f11958l)) {
            objA = androidx.savedstate.serialization.serializers.b.f11971a.deserialize(this);
        } else if (Intrinsics.e(descriptor, c.f11951e)) {
            Parcelable[] parcelableArrA = h.a(this);
            Object objDeserialize = bVar.deserialize(a.f11938e);
            objDeserialize.getClass();
            objA = Arrays.copyOf(parcelableArrA, parcelableArrA.length, com.facebook.appevents.internal.e.u(q.a(objDeserialize.getClass())));
        } else if (Intrinsics.e(descriptor, c.f11952f)) {
            objA = h.a(this);
        } else if (Intrinsics.e(descriptor, c.f11953g) || Intrinsics.e(descriptor, c.f11954h)) {
            objA = i.f11979a.deserialize(this);
        } else {
            objA = (Intrinsics.e(descriptor, c.f11959m) || Intrinsics.e(descriptor, c.n) || Intrinsics.e(descriptor, c.o)) ? p.f11987a.deserialize(this) : null;
        }
        if (objA != null) {
            return objA;
        }
        SerialDescriptor descriptor2 = bVar.getDescriptor();
        boolean zE = Intrinsics.e(descriptor2, b.f11940a);
        Bundle bundle = this.f11963e;
        if (zE) {
            bundle.getClass();
            String str = this.f11965g;
            str.getClass();
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(str);
            if (integerArrayList != null) {
                return integerArrayList;
            }
            androidx.camera.core.impl.utils.p.L(str);
            throw null;
        }
        if (Intrinsics.e(descriptor2, b.b)) {
            bundle.getClass();
            return com.google.android.play.core.appupdate.b.n0(bundle, this.f11965g);
        }
        if (Intrinsics.e(descriptor2, b.f11941c)) {
            bundle.getClass();
            String str2 = this.f11965g;
            str2.getClass();
            boolean[] booleanArray = bundle.getBooleanArray(str2);
            if (booleanArray != null) {
                return booleanArray;
            }
            androidx.camera.core.impl.utils.p.L(str2);
            throw null;
        }
        if (Intrinsics.e(descriptor2, b.f11942d)) {
            bundle.getClass();
            String str3 = this.f11965g;
            str3.getClass();
            char[] charArray = bundle.getCharArray(str3);
            if (charArray != null) {
                return charArray;
            }
            androidx.camera.core.impl.utils.p.L(str3);
            throw null;
        }
        if (Intrinsics.e(descriptor2, b.f11943e)) {
            bundle.getClass();
            String str4 = this.f11965g;
            str4.getClass();
            double[] doubleArray = bundle.getDoubleArray(str4);
            if (doubleArray != null) {
                return doubleArray;
            }
            androidx.camera.core.impl.utils.p.L(str4);
            throw null;
        }
        if (Intrinsics.e(descriptor2, b.f11944f)) {
            bundle.getClass();
            String str5 = this.f11965g;
            str5.getClass();
            float[] floatArray = bundle.getFloatArray(str5);
            if (floatArray != null) {
                return floatArray;
            }
            androidx.camera.core.impl.utils.p.L(str5);
            throw null;
        }
        if (Intrinsics.e(descriptor2, b.f11945g)) {
            bundle.getClass();
            return com.google.android.play.core.appupdate.b.e0(bundle, this.f11965g);
        }
        if (Intrinsics.e(descriptor2, b.f11946h)) {
            bundle.getClass();
            String str6 = this.f11965g;
            str6.getClass();
            long[] longArray = bundle.getLongArray(str6);
            if (longArray != null) {
                return longArray;
            }
            androidx.camera.core.impl.utils.p.L(str6);
            throw null;
        }
        if (!Intrinsics.e(descriptor2, b.f11947i)) {
            return bVar.deserialize(this);
        }
        bundle.getClass();
        String str7 = this.f11965g;
        str7.getClass();
        String[] stringArray = bundle.getStringArray(str7);
        if (stringArray != null) {
            return stringArray;
        }
        androidx.camera.core.impl.utils.p.L(str7);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final byte E() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        return (byte) com.google.android.play.core.appupdate.b.d0(bundle, this.f11965g);
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.a
    public final e0 a() {
        return this.f11964f.f11961a;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final kotlinx.serialization.encoding.a b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (Intrinsics.e(this.f11965g, "")) {
            return this;
        }
        Bundle bundle = this.f11963e;
        bundle.getClass();
        return new f(com.google.android.play.core.appupdate.b.k0(bundle, this.f11965g), this.f11964f);
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final int f(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        Bundle bundle = this.f11963e;
        bundle.getClass();
        return com.google.android.play.core.appupdate.b.d0(bundle, this.f11965g);
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final int j() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        return com.google.android.play.core.appupdate.b.d0(bundle, this.f11965g);
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final long l() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        String str = this.f11965g;
        str.getClass();
        long j2 = bundle.getLong(str, Long.MIN_VALUE);
        if (j2 != Long.MIN_VALUE || bundle.getLong(str, Long.MAX_VALUE) != Long.MAX_VALUE) {
            return j2;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public final int o(SerialDescriptor serialDescriptor) {
        int size;
        serialDescriptor.getClass();
        boolean zE = Intrinsics.e(serialDescriptor.d(), j.f88493c);
        Bundle bundle = this.f11963e;
        if (zE || Intrinsics.e(serialDescriptor.d(), j.f88494d)) {
            bundle.getClass();
            size = bundle.size();
        } else {
            size = serialDescriptor.e();
        }
        while (true) {
            int i2 = this.f11966h;
            if (i2 >= size) {
                return -1;
            }
            String strF = serialDescriptor.f(i2);
            if (serialDescriptor.j(this.f11966h)) {
                bundle.getClass();
                if (!com.google.android.play.core.appupdate.b.N(bundle, strF)) {
                    this.f11966h++;
                }
            }
            this.f11965g = strF;
            int i3 = this.f11966h;
            this.f11966h = i3 + 1;
            return i3;
        }
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final short q() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        return (short) com.google.android.play.core.appupdate.b.d0(bundle, this.f11965g);
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final float r() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        String str = this.f11965g;
        str.getClass();
        float f2 = bundle.getFloat(str, Float.MIN_VALUE);
        if (f2 != Float.MIN_VALUE || bundle.getFloat(str, Float.MAX_VALUE) != Float.MAX_VALUE) {
            return f2;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final double t() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        String str = this.f11965g;
        str.getClass();
        double d2 = bundle.getDouble(str, Double.MIN_VALUE);
        if (d2 != Double.MIN_VALUE || bundle.getDouble(str, Double.MAX_VALUE) != Double.MAX_VALUE) {
            return d2;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final boolean v() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        String str = this.f11965g;
        str.getClass();
        boolean z = bundle.getBoolean(str, false);
        if (z || !bundle.getBoolean(str, true)) {
            return z;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final char w() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        String str = this.f11965g;
        str.getClass();
        char c2 = bundle.getChar(str, (char) 0);
        if (c2 != 0 || bundle.getChar(str, (char) 65535) != 65535) {
            return c2;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    @Override // com.google.android.play.core.appupdate.b, kotlinx.serialization.encoding.Decoder
    public final String y() {
        Bundle bundle = this.f11963e;
        bundle.getClass();
        return com.google.android.play.core.appupdate.b.m0(bundle, this.f11965g);
    }
}
