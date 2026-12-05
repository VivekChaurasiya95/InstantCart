package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzan;
import com.google.android.gms.internal.gtm.zzat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public abstract class zzfu {
    private static final Long zza = new Long(0);
    private static final Double zzb = new Double(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    private static final zzft zzc = zzft.zzd(0);
    private static final String zzd;
    private static final Boolean zze;
    private static final List zzf;
    private static final Map zzg;
    private static final zzam zzh;

    static {
        String str = new String("");
        zzd = str;
        zze = new Boolean(false);
        zzf = new ArrayList(0);
        zzg = new HashMap();
        zzh = zzb(str);
    }

    public static zzam zzb(Object obj) {
        zzan zzanVarZzg = zzam.zzg();
        zzat zzatVar = zzat.STRING;
        zzanVarZzg.zzt(zzatVar);
        if (obj instanceof zzam) {
            return (zzam) obj;
        }
        boolean z = false;
        if (obj instanceof String) {
            zzanVarZzg.zzt(zzatVar);
            zzanVarZzg.zzs((String) obj);
        } else if (obj instanceof List) {
            zzanVarZzg.zzt(zzat.LIST);
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                zzam zzamVarZzb = zzb(it.next());
                zzam zzamVar = zzh;
                if (zzamVarZzb == zzamVar) {
                    return zzamVar;
                }
                z2 = z2 || zzamVarZzb.zzP();
                arrayList.add(zzamVarZzb);
            }
            zzanVarZzg.zzj();
            zzanVarZzg.zzb(arrayList);
            z = z2;
        } else if (obj instanceof Map) {
            zzanVarZzg.zzt(zzat.MAP);
            Set<Map.Entry> setEntrySet = ((Map) obj).entrySet();
            ArrayList arrayList2 = new ArrayList(setEntrySet.size());
            ArrayList arrayList3 = new ArrayList(setEntrySet.size());
            boolean z3 = false;
            for (Map.Entry entry : setEntrySet) {
                zzam zzamVarZzb2 = zzb(entry.getKey());
                zzam zzamVarZzb3 = zzb(entry.getValue());
                zzam zzamVar2 = zzh;
                if (zzamVarZzb2 == zzamVar2 || zzamVarZzb3 == zzamVar2) {
                    return zzamVar2;
                }
                z3 = z3 || zzamVarZzb2.zzP() || zzamVarZzb3.zzP();
                arrayList2.add(zzamVarZzb2);
                arrayList3.add(zzamVarZzb3);
            }
            zzanVarZzg.zzk();
            zzanVarZzg.zzc(arrayList2);
            zzanVarZzg.zzl();
            zzanVarZzg.zzd(arrayList3);
            z = z3;
        } else if (zzq(obj)) {
            zzanVarZzg.zzt(zzatVar);
            zzanVarZzg.zzs(obj.toString());
        } else if (zzr(obj)) {
            zzanVarZzg.zzt(zzat.INTEGER);
            zzanVarZzg.zzq(zzo(obj));
        } else {
            if (!(obj instanceof Boolean)) {
                LogInstrumentation.e("GoogleTagManager", "Converting to Value from unknown object type: ".concat(String.valueOf(obj == null ? "null" : obj.getClass().toString())));
                return zzh;
            }
            zzanVarZzg.zzt(zzat.BOOLEAN);
            zzanVarZzg.zzn(((Boolean) obj).booleanValue());
        }
        zzanVarZzg.zzo(z);
        return (zzam) zzanVarZzg.zzD();
    }

    public static Object zzk(zzam zzamVar) {
        if (zzamVar == null) {
            return null;
        }
        zzat zzatVar = zzat.STRING;
        switch (zzamVar.zzh()) {
            case STRING:
                return zzamVar.zzq();
            case LIST:
                ArrayList arrayList = new ArrayList(zzamVar.zza());
                Iterator it = zzamVar.zzs().iterator();
                while (it.hasNext()) {
                    Object objZzk = zzk((zzam) it.next());
                    if (objZzk == null) {
                        return null;
                    }
                    arrayList.add(objZzk);
                }
                return arrayList;
            case MAP:
                if (zzamVar.zzc() != zzamVar.zzd()) {
                    LogInstrumentation.e("GoogleTagManager", "Converting an invalid value to object: ".concat(zzamVar.toString()));
                    return null;
                }
                HashMap map = new HashMap(zzamVar.zzd());
                for (int i2 = 0; i2 < zzamVar.zzc(); i2++) {
                    Object objZzk2 = zzk(zzamVar.zzl(i2));
                    Object objZzk3 = zzk(zzamVar.zzm(i2));
                    if (objZzk2 == null || objZzk3 == null) {
                        return null;
                    }
                    map.put(objZzk2, objZzk3);
                }
                return map;
            case MACRO_REFERENCE:
                LogInstrumentation.e("GoogleTagManager", "Trying to convert a macro reference to object");
                return null;
            case FUNCTION_ID:
                LogInstrumentation.e("GoogleTagManager", "Trying to convert a function id to object");
                return null;
            case INTEGER:
                return Long.valueOf(zzamVar.zzf());
            case TEMPLATE:
                StringBuilder sb = new StringBuilder();
                Iterator it2 = zzamVar.zzt().iterator();
                while (it2.hasNext()) {
                    String strZzm = zzm(zzk((zzam) it2.next()));
                    if (strZzm == zzd) {
                        return null;
                    }
                    sb.append(strZzm);
                }
                return sb.toString();
            case BOOLEAN:
                return Boolean.valueOf(zzamVar.zzO());
            default:
                LogInstrumentation.e("GoogleTagManager", "Failed to convert a value of type: ".concat(String.valueOf(zzamVar.zzh())));
                return null;
        }
    }

    public static String zzm(Object obj) {
        return obj == null ? zzd : obj.toString();
    }

    private static long zzo(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).longValue();
        }
        LogInstrumentation.e("GoogleTagManager", "getInt64 received non-Number");
        return 0L;
    }

    private static boolean zzq(Object obj) {
        if ((obj instanceof Double) || (obj instanceof Float)) {
            return true;
        }
        return (obj instanceof zzft) && ((zzft) obj).zzf();
    }

    private static boolean zzr(Object obj) {
        if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long)) {
            return true;
        }
        return (obj instanceof zzft) && ((zzft) obj).zzg();
    }
}
