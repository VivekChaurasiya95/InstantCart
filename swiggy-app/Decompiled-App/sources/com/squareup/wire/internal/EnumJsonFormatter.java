package com.squareup.wire.internal;

import androidx.collection.d1;
import com.facebook.appevents.internal.e;
import com.squareup.wire.EnumAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireEnumConstant;
import com.swiggy.assure.v1.Badge;
import in.swiggy.android.network.interceptors.v;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.c;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0013R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/squareup/wire/internal/EnumJsonFormatter;", "E", "Lcom/squareup/wire/WireEnum;", "Lcom/squareup/wire/internal/JsonFormatter;", "adapter", "Lcom/squareup/wire/EnumAdapter;", "<init>", "(Lcom/squareup/wire/EnumAdapter;)V", "stringToValue", "", "", "valueToString", "unrecognizedClassConstructor", "Ljava/lang/reflect/Constructor;", "fromString", "value", "(Ljava/lang/String;)Lcom/squareup/wire/WireEnum;", "toStringOrNumber", "", "(Lcom/squareup/wire/WireEnum;)Ljava/lang/Object;", "wire-runtime"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EnumJsonFormatter<E extends WireEnum> implements JsonFormatter<E> {

    @NotNull
    private final Map<String, E> stringToValue;
    private Constructor<E> unrecognizedClassConstructor;

    @NotNull
    private final Map<E, String> valueToString;

    /* JADX WARN: Multi-variable type inference failed */
    public EnumJsonFormatter(@NotNull EnumAdapter<E> enumAdapter) throws IllegalAccessException {
        Annotation annotation;
        enumAdapter.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        c type = enumAdapter.getType();
        type.getClass();
        Class clsU = e.u(type);
        WireEnum[] wireEnumArr = (WireEnum[]) clsU.getEnumConstants();
        int i2 = 0;
        if (wireEnumArr == 0) {
            d1 d1VarU = v.u(clsU.getDeclaredClasses());
            while (d1VarU.hasNext()) {
                Class cls = (Class) d1VarU.next();
                String simpleName = cls.getSimpleName();
                if (!simpleName.equals("Companion")) {
                    Field[] declaredFields = cls.getDeclaredFields();
                    declaredFields.getClass();
                    Field field = (Field) x.x(declaredFields);
                    if (Intrinsics.e(field.getName(), "INSTANCE")) {
                        Object obj = field.get(null);
                        obj.getClass();
                        WireEnum wireEnum = (WireEnum) obj;
                        linkedHashMap.put(cls.getSimpleName(), wireEnum);
                        linkedHashMap.put(String.valueOf(wireEnum.getF27158a()), wireEnum);
                        linkedHashMap2.put(wireEnum, simpleName);
                        Annotation[] annotations = cls.getAnnotations();
                        annotations.getClass();
                        int length = annotations.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                annotation = null;
                                break;
                            }
                            annotation = annotations[i3];
                            if (annotation instanceof WireEnumConstant) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                        WireEnumConstant wireEnumConstant = annotation instanceof WireEnumConstant ? (WireEnumConstant) annotation : null;
                        if (wireEnumConstant != null && wireEnumConstant.declaredName().length() > 0) {
                            linkedHashMap.put(wireEnumConstant.declaredName(), wireEnum);
                            linkedHashMap2.put(wireEnum, wireEnumConstant.declaredName());
                        }
                    } else {
                        Constructor<?>[] constructors = cls.getConstructors();
                        constructors.getClass();
                        Object objX = x.x(constructors);
                        objX.getClass();
                        this.unrecognizedClassConstructor = (Constructor) objX;
                    }
                }
            }
        } else {
            while (i2 < wireEnumArr.length) {
                int i4 = i2 + 1;
                try {
                    Badge.BadgeType.BADGE_TYPE_POWERED_BY badge_type_powered_by = wireEnumArr[i2];
                    badge_type_powered_by.getClass();
                    String strName = ((Enum) badge_type_powered_by).name();
                    linkedHashMap.put(strName, badge_type_powered_by);
                    linkedHashMap.put(String.valueOf(badge_type_powered_by.getF27158a()), badge_type_powered_by);
                    linkedHashMap2.put(badge_type_powered_by, strName);
                    WireEnumConstant wireEnumConstant2 = (WireEnumConstant) clsU.getDeclaredField(strName).getAnnotation(WireEnumConstant.class);
                    if (wireEnumConstant2 != null && wireEnumConstant2.declaredName().length() > 0) {
                        linkedHashMap.put(wireEnumConstant2.declaredName(), badge_type_powered_by);
                        linkedHashMap2.put(badge_type_powered_by, wireEnumConstant2.declaredName());
                    }
                    i2 = i4;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    com.google.gson.internal.c.u(e2.getMessage());
                    throw null;
                }
            }
        }
        this.stringToValue = linkedHashMap;
        this.valueToString = linkedHashMap2;
    }

    @Override // com.squareup.wire.internal.JsonFormatter
    public E fromString(@NotNull String value) {
        value.getClass();
        E e2 = this.stringToValue.get(value);
        if (e2 != null) {
            return e2;
        }
        Constructor<E> constructor = this.unrecognizedClassConstructor;
        if (constructor != null) {
            return constructor.newInstance(Integer.valueOf(Integer.parseInt(value)));
        }
        return null;
    }

    @Override // com.squareup.wire.internal.JsonFormatter
    @NotNull
    public Object toStringOrNumber(@NotNull E value) {
        value.getClass();
        String str = this.valueToString.get(value);
        return str == null ? Integer.valueOf(value.getF27158a()) : str;
    }
}
