package com.google.android.gms.internal.gtm;

import androidx.camera.camera2.internal.l;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
final class zzzi {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, SafeJsonPrimitive.NULL_CHAR);
    }

    public static String zza(zzzg zzzgVar, String str) {
        StringBuilder sbZ = l.z("# ", str);
        zzd(zzzgVar, sbZ, 0);
        return sbZ.toString();
    }

    public static void zzb(StringBuilder sb, int i2, String str, Object obj) {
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
        if (obj instanceof String) {
            sb.append(": \"");
            sb.append(zzaai.zza(new zzua(((String) obj).getBytes(zzye.zzb))));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzud) {
            sb.append(": \"");
            sb.append(zzaai.zza((zzud) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzxv) {
            sb.append(" {");
            zzd((zzxv) obj, sb, i2 + 2);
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

    /* JADX WARN: Code duplicated, block: B:102:0x01f6  */
    private static void zzd(zzzg zzzgVar, StringBuilder sb, int i2) {
        int i3;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzzgVar.getClass().getDeclaredMethods();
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
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 4), zzxv.zzaj(method2, zzzgVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 3), zzxv.zzaj(method, zzzgVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objZzaj = zzxv.zzaj(method4, zzzgVar, new Object[0]);
                    if (method5 == null) {
                        if (objZzaj instanceof Boolean) {
                            if (((Boolean) objZzaj).booleanValue()) {
                                zzb(sb, i2, strSubstring, objZzaj);
                            }
                        } else if (objZzaj instanceof Integer) {
                            if (((Integer) objZzaj).intValue() != 0) {
                                zzb(sb, i2, strSubstring, objZzaj);
                            }
                        } else if (objZzaj instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objZzaj).floatValue()) != 0) {
                                zzb(sb, i2, strSubstring, objZzaj);
                            }
                        } else if (!(objZzaj instanceof Double)) {
                            if (objZzaj instanceof String) {
                                zEquals = objZzaj.equals("");
                            } else if (objZzaj instanceof zzud) {
                                zEquals = objZzaj.equals(zzud.zzb);
                            } else if (objZzaj instanceof zzzg) {
                                if (objZzaj != ((zzzg) objZzaj).zzax()) {
                                    zzb(sb, i2, strSubstring, objZzaj);
                                }
                            } else if (!(objZzaj instanceof Enum) || ((Enum) objZzaj).ordinal() != 0) {
                                zzb(sb, i2, strSubstring, objZzaj);
                            }
                            if (!zEquals) {
                                zzb(sb, i2, strSubstring, objZzaj);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objZzaj).doubleValue()) != 0) {
                            zzb(sb, i2, strSubstring, objZzaj);
                        }
                    } else if (((Boolean) zzxv.zzaj(method5, zzzgVar, new Object[0])).booleanValue()) {
                        zzb(sb, i2, strSubstring, objZzaj);
                    }
                }
            }
            i3 = 3;
        }
        if (zzzgVar instanceof zzxr) {
            Iterator itZzg = ((zzxr) zzzgVar).zza.zzg();
            while (itZzg.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itZzg.next();
                zzb(sb, i2, l.j(((zzxs) entry2.getKey()).zzb, "[", "]"), entry2.getValue());
            }
        }
        zzaal zzaalVar = ((zzxv) zzzgVar).zzc;
        if (zzaalVar != null) {
            zzaalVar.zzi(sb, i2);
        }
    }
}
