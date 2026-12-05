package in.swiggy.android.tejas.network.proto;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.Message;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.WireTypeAdapterFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements TypeAdapterFactory {

    @NotNull
    private final Regex IS_GETTER_REGEX = new Regex("^is[^a-z].*$");

    @NotNull
    private final TypeAdapterFactory wireFactory;

    public d(WireTypeAdapterFactory wireTypeAdapterFactory) {
        this.wireFactory = wireTypeAdapterFactory;
    }

    public final void a(Object obj, JsonElement jsonElement) {
        Object objInvoke;
        String strConcat;
        if (jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            declaredFields.getClass();
            int length = declaredFields.length;
            int i2 = 0;
            int i3 = 0;
            while (i3 < length) {
                Field field = declaredFields[i3];
                WireField wireField = (WireField) field.getAnnotation(WireField.class);
                if (wireField != null) {
                    if (Modifier.isPrivate(field.getModifiers())) {
                        Regex regex = this.IS_GETTER_REGEX;
                        String name = field.getName();
                        name.getClass();
                        if (regex.f(name)) {
                            strConcat = field.getName();
                        } else {
                            String name2 = field.getName();
                            name2.getClass();
                            if (name2.length() > 0) {
                                StringBuilder sb = new StringBuilder();
                                String strValueOf = String.valueOf(name2.charAt(i2));
                                strValueOf.getClass();
                                String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                                sb.append((Object) upperCase);
                                sb.append(name2.substring(1));
                                name2 = sb.toString();
                            }
                            strConcat = "get".concat(name2);
                        }
                        objInvoke = obj.getClass().getMethod(strConcat, null).invoke(obj, null);
                    } else {
                        objInvoke = field.get(obj);
                    }
                    if (objInvoke == null) {
                        continue;
                    } else {
                        String strJsonName = wireField.jsonName();
                        if (strJsonName.length() == 0) {
                            strJsonName = field.getName();
                        }
                        String strDeclaredName = wireField.declaredName();
                        if (strDeclaredName.length() == 0) {
                            strDeclaredName = field.getName();
                        }
                        if (asJsonObject.has(strJsonName)) {
                            JsonElement jsonElement2 = asJsonObject.get(strJsonName);
                            if (!Intrinsics.e(strJsonName, strDeclaredName)) {
                                asJsonObject.remove(strJsonName);
                            }
                            if (objInvoke instanceof WireEnum) {
                                asJsonObject.addProperty(strDeclaredName, Integer.valueOf(((WireEnum) objInvoke).getF26656a()));
                            } else if (objInvoke instanceof List) {
                                Object objFirstOrNull = CollectionsKt.firstOrNull((List) objInvoke);
                                if (objFirstOrNull == null) {
                                    if (!Intrinsics.e(strJsonName, strDeclaredName)) {
                                        asJsonObject.add(strDeclaredName, jsonElement2);
                                    }
                                } else if (objFirstOrNull instanceof WireEnum) {
                                    JsonArray jsonArray = new JsonArray();
                                    for (Object obj2 : (Iterable) objInvoke) {
                                        obj2.getClass();
                                        jsonArray.add(Integer.valueOf(((WireEnum) obj2).getF26656a()));
                                    }
                                    asJsonObject.add(strDeclaredName, jsonArray);
                                } else if (objFirstOrNull instanceof Message) {
                                    JsonArray asJsonArray = jsonElement2.getAsJsonArray();
                                    int i4 = i2;
                                    for (Object obj3 : (Iterable) objInvoke) {
                                        int i5 = i4 + 1;
                                        if (i4 < 0) {
                                            a0.p();
                                            throw null;
                                        }
                                        if (obj3 != null) {
                                            JsonElement jsonElement3 = asJsonArray.get(i4);
                                            jsonElement3.getClass();
                                            a(obj3, jsonElement3);
                                        }
                                        i4 = i5;
                                    }
                                    if (!Intrinsics.e(strJsonName, strDeclaredName)) {
                                        asJsonObject.add(strDeclaredName, jsonElement2);
                                    }
                                } else if (!Intrinsics.e(strJsonName, strDeclaredName)) {
                                    asJsonObject.add(strDeclaredName, jsonElement2);
                                }
                            } else if (objInvoke instanceof Map) {
                                JsonObject asJsonObject2 = jsonElement2.getAsJsonObject();
                                for (Map.Entry entry : ((Map) objInvoke).entrySet()) {
                                    Object key = entry.getKey();
                                    Object value = entry.getValue();
                                    String strValueOf2 = String.valueOf(key);
                                    if (value instanceof WireEnum) {
                                        asJsonObject2.addProperty(strValueOf2, Integer.valueOf(((WireEnum) value).getF26656a()));
                                    } else if (value instanceof Message) {
                                        JsonElement jsonElement4 = asJsonObject2.get(strValueOf2);
                                        if (jsonElement4 != null) {
                                            a(value, jsonElement4);
                                        }
                                    } else if (value instanceof List) {
                                        List list = (List) value;
                                        asJsonObject2.getClass();
                                        Object objFirstOrNull2 = CollectionsKt.firstOrNull(list);
                                        if (objFirstOrNull2 != null) {
                                            if (objFirstOrNull2 instanceof WireEnum) {
                                                JsonArray jsonArray2 = new JsonArray();
                                                for (Object obj4 : list) {
                                                    obj4.getClass();
                                                    jsonArray2.add(Integer.valueOf(((WireEnum) obj4).getF26656a()));
                                                }
                                                asJsonObject2.add(strValueOf2, jsonArray2);
                                            } else if (objFirstOrNull2 instanceof Message) {
                                                JsonArray asJsonArray2 = asJsonObject2.getAsJsonArray(strValueOf2);
                                                int i6 = 0;
                                                for (Object obj5 : list) {
                                                    int i7 = i6 + 1;
                                                    if (i6 < 0) {
                                                        a0.p();
                                                        throw null;
                                                    }
                                                    if (obj5 != null) {
                                                        JsonElement jsonElement5 = asJsonArray2.get(i6);
                                                        jsonElement5.getClass();
                                                        a(obj5, jsonElement5);
                                                    }
                                                    i6 = i7;
                                                }
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                if (!Intrinsics.e(strJsonName, strDeclaredName)) {
                                    asJsonObject.add(strDeclaredName, jsonElement2);
                                }
                            } else if (objInvoke instanceof Message) {
                                jsonElement2.getClass();
                                a(objInvoke, jsonElement2);
                                if (!Intrinsics.e(strJsonName, strDeclaredName)) {
                                    asJsonObject.add(strDeclaredName, jsonElement2);
                                }
                            } else if (!Intrinsics.e(strJsonName, strDeclaredName)) {
                                asJsonObject.add(strDeclaredName, jsonElement2);
                            }
                        } else {
                            continue;
                        }
                    }
                }
                i3++;
                i2 = 0;
            }
        }
    }

    @Override // com.google.gson.TypeAdapterFactory
    public final TypeAdapter create(Gson gson, TypeToken typeToken) {
        gson.getClass();
        typeToken.getClass();
        TypeAdapter typeAdapterCreate = this.wireFactory.create(gson, typeToken);
        if (typeAdapterCreate == null) {
            return null;
        }
        return new c(typeAdapterCreate, this);
    }
}
