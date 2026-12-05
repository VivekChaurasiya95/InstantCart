package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzfn;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f21357a;
    public Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f21358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f21359d;

    public static Boolean b(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean c(String str, zzfn.zzf zzfVar, h0 h0Var) {
        List<String> listZzf;
        com.google.android.gms.common.internal.c0.i(zzfVar);
        if (str != null && zzfVar.zzj() && zzfVar.zzb() != zzfn.zzf.zzb.UNKNOWN_MATCH_TYPE) {
            zzfn.zzf.zzb zzbVarZzb = zzfVar.zzb();
            zzfn.zzf.zzb zzbVar = zzfn.zzf.zzb.IN_LIST;
            if (zzbVarZzb != zzbVar ? zzfVar.zzi() : zzfVar.zza() != 0) {
                zzfn.zzf.zzb zzbVarZzb2 = zzfVar.zzb();
                boolean zZzg = zzfVar.zzg();
                String strZze = (zZzg || zzbVarZzb2 == zzfn.zzf.zzb.REGEXP || zzbVarZzb2 == zzbVar) ? zzfVar.zze() : zzfVar.zze().toUpperCase(Locale.ENGLISH);
                if (zzfVar.zza() == 0) {
                    listZzf = null;
                } else {
                    listZzf = zzfVar.zzf();
                    if (!zZzg) {
                        ArrayList arrayList = new ArrayList(listZzf.size());
                        Iterator<String> it = listZzf.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                        }
                        listZzf = Collections.unmodifiableList(arrayList);
                    }
                }
                zzfn.zzf.zzb zzbVar2 = zzfn.zzf.zzb.REGEXP;
                String str2 = zzbVarZzb2 == zzbVar2 ? strZze : null;
                if (zzbVarZzb2 != zzfn.zzf.zzb.IN_LIST ? strZze != null : listZzf != null && !listZzf.isEmpty()) {
                    if (!zZzg && zzbVarZzb2 != zzbVar2) {
                        str = str.toUpperCase(Locale.ENGLISH);
                    }
                    switch (b4.f21356a[zzbVarZzb2.ordinal()]) {
                        case 1:
                            if (str2 != null) {
                                try {
                                    return Boolean.valueOf(Pattern.compile(str2, zZzg ? 0 : 66).matcher(str).matches());
                                } catch (PatternSyntaxException unused) {
                                    h0Var.f21446j.c("Invalid regular expression in REGEXP audience filter. expression", str2);
                                }
                            }
                            break;
                        case 2:
                            return Boolean.valueOf(str.startsWith(strZze));
                        case 3:
                            return Boolean.valueOf(str.endsWith(strZze));
                        case 4:
                            return Boolean.valueOf(str.contains(strZze));
                        case 5:
                            return Boolean.valueOf(str.equals(strZze));
                        case 6:
                            if (listZzf != null) {
                                return Boolean.valueOf(listZzf.contains(str));
                            }
                            break;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    public static Boolean d(BigDecimal bigDecimal, zzfn.zzd zzdVar, double d2) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i2;
        boolean z;
        com.google.android.gms.common.internal.c0.i(zzdVar);
        if (zzdVar.zzh() && zzdVar.zza() != zzfn.zzd.zzb.UNKNOWN_COMPARISON_TYPE) {
            zzfn.zzd.zzb zzbVarZza = zzdVar.zza();
            zzfn.zzd.zzb zzbVar = zzfn.zzd.zzb.BETWEEN;
            if (zzbVarZza != zzbVar ? zzdVar.zzi() : zzdVar.zzl() && zzdVar.zzk()) {
                zzfn.zzd.zzb zzbVarZza2 = zzdVar.zza();
                try {
                    if (zzdVar.zza() == zzbVar) {
                        if (x3.g0(zzdVar.zzf()) && x3.g0(zzdVar.zze())) {
                            BigDecimal bigDecimal5 = new BigDecimal(zzdVar.zzf());
                            bigDecimal4 = new BigDecimal(zzdVar.zze());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (zzbVarZza2 == zzbVar ? bigDecimal2 != null : bigDecimal3 != null) {
                                i2 = b4.b[zzbVarZza2.ordinal()];
                                z = false;
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        if (i2 != 3) {
                                            if (i2 == 4 && bigDecimal3 != null) {
                                                if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                                                    z = true;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        } else if (bigDecimal2 != null) {
                                            if (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                            }
                                            if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d2).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d2).multiply(new BigDecimal(2)))) < 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                                }
                            }
                        }
                    } else if (x3.g0(zzdVar.zzd())) {
                        bigDecimal2 = new BigDecimal(zzdVar.zzd());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (zzbVarZza2 == zzbVar) {
                            i2 = b4.b[zzbVarZza2.ordinal()];
                            z = false;
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        if (i2 == 4) {
                                            if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d2).multiply(new BigDecimal(2)))) > 0) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        } else {
                            i2 = b4.b[zzbVarZza2.ordinal()];
                            z = false;
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 != 3) {
                                        if (i2 == 4) {
                                            if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d2).multiply(new BigDecimal(2)))) > 0) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public abstract int a();

    public abstract boolean e();

    public abstract boolean f();
}
