package com.google.android.gms.internal.ads;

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
final class zzhaf {
    private static final char[] zza;

    static {
        char[] cArr = new char[80];
        zza = cArr;
        Arrays.fill(cArr, SafeJsonPrimitive.NULL_CHAR);
    }

    public static String zza(zzhad zzhadVar, String str) {
        StringBuilder sbZ = l.z("# ", str);
        zzd(zzhadVar, sbZ, 0);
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
            sb.append(zzhbg.zza(zzgxk.zzw((String) obj)));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzgxk) {
            sb.append(": \"");
            sb.append(zzhbg.zza((zzgxk) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof zzgys) {
            sb.append(" {");
            zzd((zzgys) obj, sb, i2 + 2);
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
    private static void zzd(zzhad zzhadVar, StringBuilder sb, int i2) {
        int i3;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = zzhadVar.getClass().getDeclaredMethods();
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
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 4), zzgys.zzbP(method2, zzhadVar, new Object[0]));
            } else if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                zzb(sb, i2, strSubstring.substring(0, strSubstring.length() - 3), zzgys.zzbP(method, zzhadVar, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objZzbP = zzgys.zzbP(method4, zzhadVar, new Object[0]);
                    if (method5 == null) {
                        if (objZzbP instanceof Boolean) {
                            if (((Boolean) objZzbP).booleanValue()) {
                                zzb(sb, i2, strSubstring, objZzbP);
                            }
                        } else if (objZzbP instanceof Integer) {
                            if (((Integer) objZzbP).intValue() != 0) {
                                zzb(sb, i2, strSubstring, objZzbP);
                            }
                        } else if (objZzbP instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objZzbP).floatValue()) != 0) {
                                zzb(sb, i2, strSubstring, objZzbP);
                            }
                        } else if (!(objZzbP instanceof Double)) {
                            if (objZzbP instanceof String) {
                                zEquals = objZzbP.equals("");
                            } else if (objZzbP instanceof zzgxk) {
                                zEquals = objZzbP.equals(zzgxk.zzb);
                            } else if (objZzbP instanceof zzhad) {
                                if (objZzbP != ((zzhad) objZzbP).zzbt()) {
                                    zzb(sb, i2, strSubstring, objZzbP);
                                }
                            } else if (!(objZzbP instanceof Enum) || ((Enum) objZzbP).ordinal() != 0) {
                                zzb(sb, i2, strSubstring, objZzbP);
                            }
                            if (!zEquals) {
                                zzb(sb, i2, strSubstring, objZzbP);
                            }
                        } else if (Double.doubleToRawLongBits(((Double) objZzbP).doubleValue()) != 0) {
                            zzb(sb, i2, strSubstring, objZzbP);
                        }
                    } else if (((Boolean) zzgys.zzbP(method5, zzhadVar, new Object[0])).booleanValue()) {
                        zzb(sb, i2, strSubstring, objZzbP);
                    }
                }
            }
            i3 = 3;
        }
        if (zzhadVar instanceof zzgyo) {
            Iterator itZzf = ((zzgyo) zzhadVar).zza.zzf();
            while (itZzf.hasNext()) {
                Map.Entry entry2 = (Map.Entry) itZzf.next();
                zzb(sb, i2, l.j(((zzgyp) entry2.getKey()).zza, "[", "]"), entry2.getValue());
            }
        }
        zzhbj zzhbjVar = ((zzgys) zzhadVar).zzt;
        if (zzhbjVar != null) {
            zzhbjVar.zzi(sb, i2);
        }
    }
}
