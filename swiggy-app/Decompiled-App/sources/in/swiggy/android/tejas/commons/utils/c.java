package in.swiggy.android.tejas.commons.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import com.squareup.wire.WireEnum;
import java.io.IOException;
import java.lang.reflect.Field;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c extends TypeAdapter {
    final /* synthetic */ TypeToken<Object> $type;

    public c(TypeToken typeToken) {
        this.$type = typeToken;
    }

    @Override // com.google.gson.TypeAdapter
    /* JADX INFO: renamed from: read */
    public final Object read2(JsonReader jsonReader) throws IOException {
        Class<?> cls;
        Field[] declaredFields;
        Field field;
        jsonReader.getClass();
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        Class<? super Object> rawType = this.$type.getRawType();
        rawType.getClass();
        JsonToken jsonTokenPeek = jsonReader.peek();
        int i2 = jsonTokenPeek == null ? -1 : b.$EnumSwitchMapping$0[jsonTokenPeek.ordinal()];
        int i3 = 0;
        if (i2 == 1) {
            String strNextString = jsonReader.nextString();
            Object[] enumConstants = rawType.getEnumConstants();
            if (enumConstants != null) {
                int length = enumConstants.length;
                while (i3 < length) {
                    Object obj = enumConstants[i3];
                    obj.getClass();
                    if (Intrinsics.e(((Enum) obj).name(), strNextString)) {
                        return obj;
                    }
                    i3++;
                }
                return null;
            }
            Class<?>[] declaredClasses = rawType.getDeclaredClasses();
            declaredClasses.getClass();
            int length2 = declaredClasses.length;
            while (true) {
                if (i3 >= length2) {
                    cls = null;
                    break;
                }
                cls = declaredClasses[i3];
                if (cls.getSimpleName().equals(strNextString)) {
                    break;
                }
                i3++;
            }
            if (cls == null || (declaredFields = cls.getDeclaredFields()) == null || (field = (Field) x.y(declaredFields)) == null) {
                return null;
            }
            return field.get(null);
        }
        if (i2 != 2) {
            jsonReader.skipValue();
            return null;
        }
        int iNextInt = jsonReader.nextInt();
        Class<? super Object> rawType2 = this.$type.getRawType();
        rawType2.getClass();
        Object[] enumConstants2 = rawType.getEnumConstants();
        if (enumConstants2 != null) {
            int length3 = enumConstants2.length;
            while (i3 < length3) {
                Object obj2 = enumConstants2[i3];
                WireEnum wireEnum = obj2 instanceof WireEnum ? (WireEnum) obj2 : null;
                if (wireEnum != null && wireEnum.getF26764a() == iNextInt) {
                    return obj2;
                }
                i3++;
            }
            return null;
        }
        try {
            Object objInvoke = rawType2.getMethod("fromValue", Integer.TYPE).invoke(null, Integer.valueOf(iNextInt));
            if (objInvoke != null) {
                return objInvoke;
            }
            return null;
        } catch (Exception unused) {
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, Object obj) throws IOException {
        jsonWriter.getClass();
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        Object obj2 = (WireEnum) obj;
        Enum r1 = obj2 instanceof Enum ? (Enum) obj2 : null;
        String strName = r1 != null ? r1.name() : null;
        if (strName != null) {
            jsonWriter.value(strName);
        } else {
            jsonWriter.value(obj2.toString());
        }
    }
}
