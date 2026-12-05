package com.google.android.gms.internal.gtm;

import androidx.camera.camera2.internal.l;
import com.airbnb.lottie.compose.a;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public final class zzsd {
    public static zzam zza(zzam zzamVar) {
        zzan zzanVarZzg = zzam.zzg();
        zzanVarZzg.zzt(zzat.STRING);
        zzanVarZzg.zzt(zzamVar.zzh());
        zzanVarZzg.zzi();
        zzanVarZzg.zza(zzamVar.zzr());
        zzanVarZzg.zzo(zzamVar.zzP());
        return (zzam) zzanVarZzg.zzD();
    }

    public static zzrv zzb(zzac zzacVar) throws zzsc {
        zzam[] zzamVarArr = new zzam[zzacVar.zzf()];
        for (int i2 = 0; i2 < zzacVar.zzf(); i2++) {
            zze(i2, zzacVar, zzamVarArr, new HashSet(0));
        }
        zzrx zzrxVar = new zzrx(null);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < zzacVar.zze(); i3++) {
            arrayList.add(zzf(zzacVar.zzi(i3), zzacVar, zzamVarArr));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < zzacVar.zzc(); i4++) {
            arrayList2.add(zzf(zzacVar.zzh(i4), zzacVar, zzamVarArr));
        }
        ArrayList arrayList3 = new ArrayList();
        for (int i5 = 0; i5 < zzacVar.zza(); i5++) {
            zzrr zzrrVarZzf = zzf(zzacVar.zzg(i5), zzacVar, zzamVarArr);
            zzrxVar.zzb(zzrrVarZzf);
            arrayList3.add(zzrrVarZzf);
        }
        for (zzae zzaeVar : zzacVar.zzq()) {
            zzsb zzsbVar = new zzsb(null);
            Iterator it = zzaeVar.zzh().iterator();
            while (it.hasNext()) {
                zzsbVar.zzg((zzrr) arrayList2.get(((Integer) it.next()).intValue()));
            }
            Iterator it2 = zzaeVar.zzg().iterator();
            while (it2.hasNext()) {
                zzsbVar.zzf((zzrr) arrayList2.get(((Integer) it2.next()).intValue()));
            }
            Iterator it3 = zzaeVar.zze().iterator();
            while (it3.hasNext()) {
                zzsbVar.zzd((zzrr) arrayList.get(((Integer) it3.next()).intValue()));
            }
            Iterator it4 = zzaeVar.zzf().iterator();
            while (it4.hasNext()) {
                zzsbVar.zze(zzacVar.zzm(((Integer) it4.next()).intValue()).zzq());
            }
            Iterator it5 = zzaeVar.zzk().iterator();
            while (it5.hasNext()) {
                zzsbVar.zzj((zzrr) arrayList.get(((Integer) it5.next()).intValue()));
            }
            Iterator it6 = zzaeVar.zzl().iterator();
            while (it6.hasNext()) {
                zzsbVar.zzk(zzacVar.zzm(((Integer) it6.next()).intValue()).zzq());
            }
            Iterator it7 = zzaeVar.zzc().iterator();
            while (it7.hasNext()) {
                zzsbVar.zzb((zzrr) arrayList3.get(((Integer) it7.next()).intValue()));
            }
            Iterator it8 = zzaeVar.zzd().iterator();
            while (it8.hasNext()) {
                zzsbVar.zzc(zzacVar.zzm(((Integer) it8.next()).intValue()).zzq());
            }
            Iterator it9 = zzaeVar.zzi().iterator();
            while (it9.hasNext()) {
                zzsbVar.zzh((zzrr) arrayList3.get(((Integer) it9.next()).intValue()));
            }
            Iterator it10 = zzaeVar.zzj().iterator();
            while (it10.hasNext()) {
                zzsbVar.zzi(zzacVar.zzm(((Integer) it10.next()).intValue()).zzq());
            }
            zzrxVar.zzc(zzsbVar.zza());
        }
        zzrxVar.zze(zzacVar.zzn());
        zzrxVar.zzd(zzacVar.zzd());
        return zzrxVar.zza();
    }

    public static void zzc(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i2);
            }
        }
    }

    private static zzag zzd(zzam zzamVar) throws zzsc {
        zzxt zzxtVar = zzag.zza;
        if (!zzamVar.zzV(zzxtVar)) {
            zzh("Expected a ServingValue and didn't get one. Value is: ".concat(String.valueOf(zzamVar)));
        }
        return (zzag) zzamVar.zzU(zzxtVar);
    }

    private static zzam zze(int i2, zzac zzacVar, zzam[] zzamVarArr, Set set) throws zzsc {
        zzan zzanVar;
        zzan zzanVar2;
        Integer numValueOf = Integer.valueOf(i2);
        if (set.contains(numValueOf)) {
            zzh(a.k(i2, "Value cycle detected.  Current value reference: ", ".  Previous value references: ", set.toString(), CLConstants.DOT_SALT_DELIMETER));
        }
        zzan zzanVar3 = (zzan) ((zzam) zzg(zzacVar.zzr(), i2, "values")).zzZ();
        zzam zzamVar = zzamVarArr[i2];
        if (zzamVar != null) {
            return zzamVar;
        }
        set.add(numValueOf);
        zzat zzatVar = zzat.STRING;
        switch (zzanVar3.zzu()) {
            case STRING:
            case FUNCTION_ID:
            case INTEGER:
            case BOOLEAN:
                zzanVar = zzanVar3;
                break;
            case LIST:
                zzag zzagVarZzd = zzd((zzam) zzanVar3.zzD());
                zzan zzanVar4 = (zzan) zza((zzam) zzanVar3.zzD()).zzZ();
                zzanVar4.zzj();
                Iterator it = zzagVarZzd.zzf().iterator();
                while (it.hasNext()) {
                    zzanVar4.zze(zze(((Integer) it.next()).intValue(), zzacVar, zzamVarArr, set));
                }
                zzanVar = zzanVar4;
                break;
            case MAP:
                zzanVar2 = (zzan) zza((zzam) zzanVar3.zzD()).zzZ();
                zzag zzagVarZzd2 = zzd((zzam) zzanVar3.zzD());
                if (zzagVarZzd2.zzc() != zzagVarZzd2.zzd()) {
                    zzh(w.l("Uneven map keys (", ") and map values (", zzagVarZzd2.zzc(), zzagVarZzd2.zzd(), ")"));
                }
                zzanVar2.zzk();
                zzanVar2.zzl();
                Iterator it2 = zzagVarZzd2.zzg().iterator();
                while (it2.hasNext()) {
                    zzanVar2.zzf(zze(((Integer) it2.next()).intValue(), zzacVar, zzamVarArr, set));
                }
                Iterator it3 = zzagVarZzd2.zzh().iterator();
                while (it3.hasNext()) {
                    zzanVar2.zzg(zze(((Integer) it3.next()).intValue(), zzacVar, zzamVarArr, set));
                }
                zzanVar = zzanVar2;
                break;
            case MACRO_REFERENCE:
                zzanVar2 = (zzan) zza((zzam) zzanVar3.zzD()).zzZ();
                zzanVar2.zzr(com.google.android.gms.tagmanager.zzfu.zzm(com.google.android.gms.tagmanager.zzfu.zzk(zze(zzd((zzam) zzanVar3.zzD()).zza(), zzacVar, zzamVarArr, set))));
                zzanVar = zzanVar2;
                break;
            case TEMPLATE:
                zzanVar2 = (zzan) zza((zzam) zzanVar3.zzD()).zzZ();
                zzag zzagVarZzd3 = zzd((zzam) zzanVar3.zzD());
                zzanVar2.zzm();
                Iterator it4 = zzagVarZzd3.zzi().iterator();
                while (it4.hasNext()) {
                    zzanVar2.zzh(zze(((Integer) it4.next()).intValue(), zzacVar, zzamVarArr, set));
                }
                zzanVar = zzanVar2;
                break;
            default:
                zzanVar = null;
                break;
        }
        if (zzanVar == null) {
            zzh("Invalid value: ".concat(zzanVar3.toString()));
        }
        zzamVarArr[i2] = (zzam) zzanVar.zzD();
        set.remove(Integer.valueOf(i2));
        return (zzam) zzanVar.zzD();
    }

    private static zzrr zzf(zzu zzuVar, zzac zzacVar, zzam[] zzamVarArr) throws zzsc {
        zzrt zzrtVar = new zzrt(null);
        Iterator it = zzuVar.zzc().iterator();
        while (it.hasNext()) {
            zzaa zzaaVar = (zzaa) zzg(zzacVar.zzp(), ((Integer) it.next()).intValue(), "properties");
            String str = (String) zzg(zzacVar.zzo(), zzaaVar.zza(), UserMetadata.KEYDATA_FILENAME);
            int iZzc = zzaaVar.zzc();
            if (iZzc < 0 || iZzc >= zzamVarArr.length) {
                zzh(l.j(iZzc, "Index out of bounds detected: ", " in values"));
            }
            zzam zzamVar = zzamVarArr[iZzc];
            if (zzb.PUSH_AFTER_EVALUATE.toString().equals(str)) {
                zzrtVar.zzc(zzamVar);
            } else {
                zzrtVar.zzb(str, zzamVar);
            }
        }
        return zzrtVar.zza();
    }

    private static Object zzg(List list, int i2, String str) throws zzsc {
        if (i2 < 0 || i2 >= list.size()) {
            zzh(androidx.activity.a.i(i2, "Index out of bounds detected: ", " in ", str));
        }
        return list.get(i2);
    }

    private static void zzh(String str) throws zzsc {
        LogInstrumentation.e("GoogleTagManager", str);
        throw new zzsc(str);
    }
}
