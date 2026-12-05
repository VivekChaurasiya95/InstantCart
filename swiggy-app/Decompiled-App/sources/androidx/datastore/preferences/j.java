package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.t0;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.x0;
import androidx.datastore.preferences.protobuf.y;
import androidx.datastore.preferences.protobuf.z;
import androidx.work.impl.model.p;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public final class j extends z {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final j DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile t0 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        j jVar = new j();
        DEFAULT_INSTANCE = jVar;
        z.j(j.class, jVar);
    }

    public static i D() {
        j jVar = DEFAULT_INSTANCE;
        jVar.getClass();
        return (i) ((x) jVar.c(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER));
    }

    public static void l(j jVar, long j2) {
        jVar.valueCase_ = 4;
        jVar.value_ = Long.valueOf(j2);
    }

    public static void m(j jVar, String str) {
        jVar.getClass();
        jVar.valueCase_ = 5;
        jVar.value_ = str;
    }

    public static void n(j jVar, h hVar) {
        jVar.getClass();
        jVar.value_ = hVar;
        jVar.valueCase_ = 6;
    }

    public static void o(j jVar, double d2) {
        jVar.valueCase_ = 7;
        jVar.value_ = Double.valueOf(d2);
    }

    public static void p(j jVar, ByteString byteString) {
        jVar.getClass();
        jVar.valueCase_ = 8;
        jVar.value_ = byteString;
    }

    public static void q(j jVar, boolean z) {
        jVar.valueCase_ = 1;
        jVar.value_ = Boolean.valueOf(z);
    }

    public static void r(j jVar, float f2) {
        jVar.valueCase_ = 2;
        jVar.value_ = Float.valueOf(f2);
    }

    public static void s(j jVar, int i2) {
        jVar.valueCase_ = 3;
        jVar.value_ = Integer.valueOf(i2);
    }

    public static j v() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    public final h B() {
        return this.valueCase_ == 6 ? (h) this.value_ : h.n();
    }

    public final PreferencesProto$Value$ValueCase C() {
        return PreferencesProto$Value$ValueCase.forNumber(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.z
    public final Object c(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        t0 yVar;
        switch (c.f10374a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new j();
            case 2:
                return new i(DEFAULT_INSTANCE);
            case 3:
                return new x0(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", h.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                t0 t0Var = PARSER;
                if (t0Var != null) {
                    return t0Var;
                }
                synchronized (j.class) {
                    try {
                        yVar = PARSER;
                        if (yVar == null) {
                            yVar = new y();
                            PARSER = yVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return yVar;
            case 6:
                return (byte) 1;
            default:
                p.k();
            case 7:
                return null;
        }
    }

    public final boolean t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public final ByteString u() {
        return this.valueCase_ == 8 ? (ByteString) this.value_ : ByteString.b;
    }

    public final double w() {
        return this.valueCase_ == 7 ? ((Double) this.value_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public final float x() {
        return this.valueCase_ == 2 ? ((Float) this.value_).floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public final int y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public final long z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
