package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
final class zzapp {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, SafeJsonPrimitive.NULL_CHAR);
    }

    public static String zza(zzapn zzapnVar, String str) {
        StringBuilder sbZ = l.z("# ", str);
        zzd(zzapnVar, sbZ, 0);
        return sbZ.toString();
    }

    public static void zzb(StringBuilder sb, int i2, String str, Object obj) {
        String strReplace;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                zzb(sb, i2, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                zzb(sb, i2, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        zzc(i2, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i3 = 1; i3 < str.length(); i3++) {
                char cCharAt = str.charAt(i3);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (!(obj instanceof String)) {
            if (obj instanceof zzanp) {
                sb.append(": \"");
                sb.append(zzaqg.zza(((zzanp) obj).zzl()));
                sb.append('\"');
                return;
            }
            if (obj instanceof zzaoo) {
                sb.append(" {");
                zzd((zzaoo) obj, sb, i2 + 2);
                sb.append("\n");
                zzc(i2, sb);
                sb.append("}");
                return;
            }
            if (!(obj instanceof Map.Entry)) {
                sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
                sb.append(obj);
                return;
            }
            int i4 = i2 + 2;
            sb.append(" {");
            Map.Entry entry = (Map.Entry) obj;
            zzb(sb, i4, PayU3DS2Constants.KEY, entry.getKey());
            zzb(sb, i4, "value", entry.getValue());
            sb.append("\n");
            zzc(i2, sb);
            sb.append("}");
            return;
        }
        sb.append(": \"");
        String strReplace2 = (String) obj;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        for (int i5 = 0; i5 < strReplace2.length(); i5++) {
            char cCharAt2 = strReplace2.charAt(i5);
            if (cCharAt2 < ' ' || cCharAt2 > '~') {
                strReplace = zzaqg.zza(strReplace2.getBytes(StandardCharsets.UTF_8));
                sb.append(strReplace);
                sb.append('\"');
            } else {
                if (cCharAt2 == '\"') {
                    z3 = true;
                } else if (cCharAt2 == '\'') {
                    z2 = true;
                } else if (cCharAt2 == '\\') {
                    z = true;
                }
            }
        }
        if (z) {
            strReplace2 = strReplace2.replace("\\", "\\\\");
        }
        strReplace = z2 ? strReplace2.replace("'", "\\'") : strReplace2;
        if (z3) {
            strReplace = strReplace.replace("\"", "\\\"");
        }
        sb.append(strReplace);
        sb.append('\"');
    }

    private static void zzc(int i2, StringBuilder sb) {
        while (i2 > 0) {
            int i3 = 80;
            if (i2 <= 80) {
                i3 = i2;
            }
            sb.append(zza, 0, i3);
            i2 -= i3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:66:0x017b  */
    private static void zzd(zzapn zzapnVar, StringBuilder sb, int i2) {
        int i3;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzapnVar.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i3 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i3);
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List") && (method2 = (Method) entry.getValue()) != null && method2.getReturnType().equals(List.class)) {
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 4), zzaoo.zzp(method2, zzapnVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 3), zzaoo.zzp(method, zzapnVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objZzp = zzaoo.zzp(method4, zzapnVar, new Object[0]);
                    if (method5 != null) {
                        zBooleanValue = ((Boolean) zzaoo.zzp(method5, zzapnVar, new Object[0])).booleanValue();
                    } else if (objZzp instanceof Boolean) {
                        if (((Boolean) objZzp).booleanValue()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    } else if (objZzp instanceof Integer) {
                        if (((Integer) objZzp).intValue() == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (objZzp instanceof Float) {
                        if (Float.floatToRawIntBits(((Float) objZzp).floatValue()) == 0) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (!(objZzp instanceof Double)) {
                        if (objZzp instanceof String) {
                            zEquals = objZzp.equals("");
                        } else if (objZzp instanceof zzanp) {
                            zEquals = objZzp.equals(zzanp.zza);
                        } else if (!(objZzp instanceof zzapn) ? !((objZzp instanceof Enum) && ((Enum) objZzp).ordinal() == 0) : objZzp != ((zzapn) objZzp).zzJ()) {
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = true;
                        }
                    } else if (Double.doubleToRawLongBits(((Double) objZzp).doubleValue()) == 0) {
                        zBooleanValue = false;
                    } else {
                        zBooleanValue = true;
                    }
                    if (zBooleanValue) {
                        zzb(sb, i2, strSubstring, objZzp);
                    }
                }
            }
            i3 = 3;
        }
        if (zzapnVar instanceof zzaol) {
            zzaog zzaogVar = ((zzaol) zzapnVar).zzb;
            zzaqe zzaqeVar = zzaogVar.zza;
            Iterator itEmptyIterator = zzaqeVar.isEmpty() ? Collections.emptyIterator() : zzaogVar.zzc ? new zzaow(zzaqeVar.entrySet().iterator()) : zzaqeVar.entrySet().iterator();
            if (itEmptyIterator.hasNext()) {
                throw null;
            }
        }
        zzaqj zzaqjVar = ((zzaoo) zzapnVar).zzc;
        if (zzaqjVar != null) {
            zzaqjVar.zzg(sb, i2);
        }
    }
}
