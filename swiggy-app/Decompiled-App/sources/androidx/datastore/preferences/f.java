package androidx.datastore.preferences;

import androidx.datastore.preferences.protobuf.GeneratedMessageLite$MethodToInvoke;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.MapFieldLite;
import androidx.datastore.preferences.protobuf.UninitializedMessageException;
import androidx.datastore.preferences.protobuf.c0;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.p;
import androidx.datastore.preferences.protobuf.t0;
import androidx.datastore.preferences.protobuf.v0;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.x0;
import androidx.datastore.preferences.protobuf.y;
import androidx.datastore.preferences.protobuf.y0;
import androidx.datastore.preferences.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f extends z {
    private static final f DEFAULT_INSTANCE;
    private static volatile t0 PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private MapFieldLite<String, j> preferences_ = MapFieldLite.b;

    static {
        f fVar = new f();
        DEFAULT_INSTANCE = fVar;
        z.j(f.class, fVar);
    }

    public static MapFieldLite l(f fVar) {
        MapFieldLite<String, j> mapFieldLite = fVar.preferences_;
        if (!mapFieldLite.f10392a) {
            fVar.preferences_ = mapFieldLite.b();
        }
        return fVar.preferences_;
    }

    public static d n() {
        f fVar = DEFAULT_INSTANCE;
        fVar.getClass();
        return (d) ((x) fVar.c(GeneratedMessageLite$MethodToInvoke.NEW_BUILDER));
    }

    public static f o(InputStream inputStream) {
        androidx.datastore.preferences.protobuf.j iVar;
        f fVar = DEFAULT_INSTANCE;
        if (inputStream == null) {
            byte[] bArr = c0.b;
            int length = bArr.length;
            iVar = new androidx.datastore.preferences.protobuf.h(bArr, 0, length, false);
            try {
                iVar.e(length);
            } catch (InvalidProtocolBufferException e2) {
                com.google.gson.internal.c.q(e2);
                return null;
            }
        } else {
            iVar = new androidx.datastore.preferences.protobuf.i(inputStream);
        }
        p pVarA = p.a();
        z zVarI = fVar.i();
        try {
            v0 v0Var = v0.f10478c;
            v0Var.getClass();
            y0 y0VarA = v0Var.a(zVarI.getClass());
            l lVar = iVar.b;
            if (lVar == null) {
                lVar = new l(iVar);
            }
            y0VarA.e(zVarI, lVar, pVarA);
            y0VarA.c(zVarI);
            if (z.f(zVarI, true)) {
                return (f) zVarI;
            }
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        } catch (InvalidProtocolBufferException e3) {
            if (e3.f10391a) {
                throw new InvalidProtocolBufferException(e3.getMessage(), e3);
            }
            throw e3;
        } catch (UninitializedMessageException e4) {
            throw new InvalidProtocolBufferException(e4.getMessage());
        } catch (IOException e5) {
            if (e5.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e5.getCause());
            }
            throw new InvalidProtocolBufferException(e5.getMessage(), e5);
        } catch (RuntimeException e6) {
            if (e6.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e6.getCause());
            }
            throw e6;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.z
    public final Object c(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke) {
        t0 yVar;
        switch (c.f10374a[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new f();
            case 2:
                return new d(DEFAULT_INSTANCE);
            case 3:
                return new x0(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", e.f10385a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                t0 t0Var = PARSER;
                if (t0Var != null) {
                    return t0Var;
                }
                synchronized (f.class) {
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
                androidx.work.impl.model.p.k();
            case 7:
                return null;
        }
    }

    public final Map m() {
        return Collections.unmodifiableMap(this.preferences_);
    }
}
