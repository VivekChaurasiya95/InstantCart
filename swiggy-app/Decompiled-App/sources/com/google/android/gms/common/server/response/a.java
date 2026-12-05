package com.google.android.gms.common.server.response;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.server.converter.StringToIntConverter;
import com.google.android.gms.common.util.f;
import defpackage.e;
import defpackage.w;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static final void b(StringBuilder sb, FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        int i2 = fastJsonResponse$Field.b;
        if (i2 == 11) {
            Class cls = fastJsonResponse$Field.f20862h;
            c0.i(cls);
            sb.append(((a) cls.cast(obj)).toString());
        } else {
            if (i2 != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(f.a((String) obj));
            sb.append("\"");
        }
    }

    @NonNull
    public static final Object zaD(@NonNull FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        StringToIntConverter stringToIntConverter = fastJsonResponse$Field.f20865k;
        if (stringToIntConverter != null) {
            obj = (String) stringToIntConverter.f20852c.get(((Integer) obj).intValue());
            if (obj == null && stringToIntConverter.b.containsKey("gms_unknown")) {
                return "gms_unknown";
            }
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(FastJsonResponse$Field fastJsonResponse$Field, Object obj) {
        int i2 = fastJsonResponse$Field.f20858d;
        StringToIntConverter stringToIntConverter = fastJsonResponse$Field.f20865k;
        c0.i(stringToIntConverter);
        HashMap map = stringToIntConverter.b;
        Integer num = (Integer) map.get((String) obj);
        Integer num2 = num;
        if (num == null) {
            num2 = (Integer) map.get("gms_unknown");
        }
        c0.i(num2);
        String str = fastJsonResponse$Field.f20860f;
        switch (i2) {
            case 0:
                setIntegerInternal(fastJsonResponse$Field, str, num2.intValue());
                break;
            case 1:
                zat(fastJsonResponse$Field, str, (BigInteger) num2);
                break;
            case 2:
                setLongInternal(fastJsonResponse$Field, str, ((Long) num2).longValue());
                break;
            case 3:
            default:
                e.f(l.u(new StringBuilder(String.valueOf(i2).length() + 33), "Unsupported type for conversion: ", i2));
                break;
            case 4:
                zay(fastJsonResponse$Field, str, ((Double) num2).doubleValue());
                break;
            case 5:
                zaA(fastJsonResponse$Field, str, (BigDecimal) num2);
                break;
            case 6:
                setBooleanInternal(fastJsonResponse$Field, str, ((Boolean) num2).booleanValue());
                break;
            case 7:
                setStringInternal(fastJsonResponse$Field, str, (String) num2);
                break;
            case 8:
            case 9:
                setDecodedBytesInternal(fastJsonResponse$Field, str, (byte[]) num2);
                break;
        }
    }

    public <T extends a> void addConcreteTypeArrayInternal(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, ArrayList<T> arrayList) {
        throw new UnsupportedOperationException("Concrete type array not supported");
    }

    public <T extends a> void addConcreteTypeInternal(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, @NonNull T t) {
        throw new UnsupportedOperationException("Concrete type not supported");
    }

    @NonNull
    public abstract Map<String, FastJsonResponse$Field<?, ?>> getFieldMappings();

    public Object getFieldValue(@NonNull FastJsonResponse$Field fastJsonResponse$Field) {
        String str = fastJsonResponse$Field.f20860f;
        if (fastJsonResponse$Field.f20862h == null) {
            return getValueObject(str);
        }
        if (!(getValueObject(str) == null)) {
            e.f(w.k("Concrete field shouldn't be value object: ", str));
            return null;
        }
        try {
            char upperCase = Character.toUpperCase(str.charAt(0));
            String strSubstring = str.substring(1);
            StringBuilder sb = new StringBuilder(String.valueOf(upperCase).length() + 3 + strSubstring.length());
            sb.append("get");
            sb.append(upperCase);
            sb.append(strSubstring);
            return getClass().getMethod(sb.toString(), null).invoke(this, null);
        } catch (Exception e2) {
            kotlinx.io.a.n(e2);
            return null;
        }
    }

    public abstract Object getValueObject(String str);

    public boolean isFieldSet(@NonNull FastJsonResponse$Field fastJsonResponse$Field) {
        if (fastJsonResponse$Field.f20858d != 11) {
            return isPrimitiveFieldSet(fastJsonResponse$Field.f20860f);
        }
        if (fastJsonResponse$Field.f20859e) {
            kotlinx.io.a.y("Concrete type arrays not supported");
            return false;
        }
        kotlinx.io.a.y("Concrete types not supported");
        return false;
    }

    public abstract boolean isPrimitiveFieldSet(String str);

    public void setBooleanInternal(@NonNull FastJsonResponse$Field<?, ?> fastJsonResponse$Field, @NonNull String str, boolean z) {
        throw new UnsupportedOperationException("Boolean not supported");
    }

    public void setDecodedBytesInternal(@NonNull FastJsonResponse$Field<?, ?> fastJsonResponse$Field, @NonNull String str, byte[] bArr) {
        throw new UnsupportedOperationException("byte[] not supported");
    }

    public void setIntegerInternal(@NonNull FastJsonResponse$Field<?, ?> fastJsonResponse$Field, @NonNull String str, int i2) {
        throw new UnsupportedOperationException("Integer not supported");
    }

    public void setLongInternal(@NonNull FastJsonResponse$Field<?, ?> fastJsonResponse$Field, @NonNull String str, long j2) {
        throw new UnsupportedOperationException("Long not supported");
    }

    public void setStringInternal(@NonNull FastJsonResponse$Field<?, ?> fastJsonResponse$Field, @NonNull String str, String str2) {
        throw new UnsupportedOperationException("String not supported");
    }

    public void setStringMapInternal(@NonNull FastJsonResponse$Field<?, ?> fastJsonResponse$Field, @NonNull String str, Map<String, String> map) {
        throw new UnsupportedOperationException("String map not supported");
    }

    public void setStringsInternal(@NonNull FastJsonResponse$Field<?, ?> fastJsonResponse$Field, @NonNull String str, ArrayList<String> arrayList) {
        throw new UnsupportedOperationException("String list not supported");
    }

    @NonNull
    public String toString() {
        Map<String, FastJsonResponse$Field<?, ?>> fieldMappings = getFieldMappings();
        StringBuilder sb = new StringBuilder(100);
        for (String str : fieldMappings.keySet()) {
            FastJsonResponse$Field<?, ?> fastJsonResponse$Field = fieldMappings.get(str);
            if (isFieldSet(fastJsonResponse$Field)) {
                Object objZaD = zaD(fastJsonResponse$Field, getFieldValue(fastJsonResponse$Field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                a1.B(sb, "\"", str, "\":");
                if (objZaD != null) {
                    switch (fastJsonResponse$Field.f20858d) {
                        case 8:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) objZaD, 0));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(Base64.encodeToString((byte[]) objZaD, 10));
                            sb.append("\"");
                            break;
                        case 10:
                            in.swiggy.android.orderdetails.utils.b.p0(sb, (HashMap) objZaD);
                            break;
                        default:
                            if (fastJsonResponse$Field.f20857c) {
                                ArrayList arrayList = (ArrayList) objZaD;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    if (i2 > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i2);
                                    if (obj != null) {
                                        b(sb, fastJsonResponse$Field, obj);
                                    }
                                }
                                sb.append("]");
                            } else {
                                b(sb, fastJsonResponse$Field, objZaD);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    public void zaA(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, BigDecimal bigDecimal) {
        throw new UnsupportedOperationException("BigDecimal not supported");
    }

    public void zaB(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigDecimal list not supported");
    }

    public void zaC(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Boolean list not supported");
    }

    public final void zaa(@NonNull FastJsonResponse$Field fastJsonResponse$Field, int i2) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, Integer.valueOf(i2));
        } else {
            setIntegerInternal(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, i2);
        }
    }

    public final void zab(@NonNull FastJsonResponse$Field fastJsonResponse$Field, ArrayList arrayList) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, arrayList);
        } else {
            zas(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, arrayList);
        }
    }

    public final void zac(@NonNull FastJsonResponse$Field fastJsonResponse$Field, BigInteger bigInteger) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, bigInteger);
        } else {
            zat(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, bigInteger);
        }
    }

    public final void zad(@NonNull FastJsonResponse$Field fastJsonResponse$Field, ArrayList arrayList) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, arrayList);
        } else {
            zau(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, arrayList);
        }
    }

    public final void zae(@NonNull FastJsonResponse$Field fastJsonResponse$Field, long j2) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, Long.valueOf(j2));
        } else {
            setLongInternal(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, j2);
        }
    }

    public final void zaf(@NonNull FastJsonResponse$Field fastJsonResponse$Field, ArrayList arrayList) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, arrayList);
        } else {
            zav(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, arrayList);
        }
    }

    public final void zag(@NonNull FastJsonResponse$Field fastJsonResponse$Field, float f2) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, Float.valueOf(f2));
        } else {
            zaw(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, f2);
        }
    }

    public final void zah(@NonNull FastJsonResponse$Field fastJsonResponse$Field, ArrayList arrayList) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, arrayList);
        } else {
            zax(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, arrayList);
        }
    }

    public final void zai(@NonNull FastJsonResponse$Field fastJsonResponse$Field, double d2) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, Double.valueOf(d2));
        } else {
            zay(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, d2);
        }
    }

    public final void zaj(@NonNull FastJsonResponse$Field fastJsonResponse$Field, ArrayList arrayList) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, arrayList);
        } else {
            zaz(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, arrayList);
        }
    }

    public final void zak(@NonNull FastJsonResponse$Field fastJsonResponse$Field, BigDecimal bigDecimal) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, bigDecimal);
        } else {
            zaA(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, bigDecimal);
        }
    }

    public final void zal(@NonNull FastJsonResponse$Field fastJsonResponse$Field, ArrayList arrayList) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, arrayList);
        } else {
            zaB(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, arrayList);
        }
    }

    public final void zam(@NonNull FastJsonResponse$Field fastJsonResponse$Field, boolean z) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, Boolean.valueOf(z));
        } else {
            setBooleanInternal(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, z);
        }
    }

    public final void zan(@NonNull FastJsonResponse$Field fastJsonResponse$Field, ArrayList arrayList) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, arrayList);
        } else {
            zaC(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, arrayList);
        }
    }

    public final void zao(@NonNull FastJsonResponse$Field fastJsonResponse$Field, String str) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, str);
        } else {
            setStringInternal(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, str);
        }
    }

    public final void zap(@NonNull FastJsonResponse$Field fastJsonResponse$Field, ArrayList arrayList) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, arrayList);
        } else {
            setStringsInternal(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, arrayList);
        }
    }

    public final void zaq(@NonNull FastJsonResponse$Field fastJsonResponse$Field, byte[] bArr) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, bArr);
        } else {
            setDecodedBytesInternal(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, bArr);
        }
    }

    public final void zar(@NonNull FastJsonResponse$Field fastJsonResponse$Field, Map map) {
        if (fastJsonResponse$Field.f20865k != null) {
            a(fastJsonResponse$Field, map);
        } else {
            setStringMapInternal(fastJsonResponse$Field, fastJsonResponse$Field.f20860f, map);
        }
    }

    public void zas(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Integer list not supported");
    }

    public void zat(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, BigInteger bigInteger) {
        throw new UnsupportedOperationException("BigInteger not supported");
    }

    public void zau(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("BigInteger list not supported");
    }

    public void zav(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Long list not supported");
    }

    public void zaw(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, float f2) {
        throw new UnsupportedOperationException("Float not supported");
    }

    public void zax(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Float list not supported");
    }

    public void zay(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, double d2) {
        throw new UnsupportedOperationException("Double not supported");
    }

    public void zaz(@NonNull FastJsonResponse$Field fastJsonResponse$Field, @NonNull String str, ArrayList arrayList) {
        throw new UnsupportedOperationException("Double list not supported");
    }
}
