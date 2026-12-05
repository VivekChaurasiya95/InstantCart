package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.google.android.gms.internal.measurement.zzad;
import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzfx;
import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzic;
import com.google.android.gms.internal.measurement.zzio;
import com.google.android.gms.internal.measurement.zzkp;
import com.google.android.gms.internal.measurement.zzlc;
import com.google.android.gms.internal.measurement.zzmk;
import com.google.android.gms.internal.measurement.zzpp;
import com.google.android.gms.internal.measurement.zzqn;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrq;
import com.google.android.gms.internal.measurement.zzrw;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.airborne.ota.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class x3 extends p3 {
    public static int C(zzgn.zzk.zza zzaVar, String str) {
        if (zzaVar == null) {
            return -1;
        }
        for (int i2 = 0; i2 < zzaVar.zzd(); i2++) {
            if (str.equals(zzaVar.zzk(i2).zzg())) {
                return i2;
            }
        }
        return -1;
    }

    public static Bundle E(List list) {
        Bundle bundle = new Bundle();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgn.zzh zzhVar = (zzgn.zzh) it.next();
            String strZzg = zzhVar.zzg();
            if (zzhVar.zzj()) {
                bundle.putDouble(strZzg, zzhVar.zza());
            } else if (zzhVar.zzk()) {
                bundle.putFloat(strZzg, zzhVar.zzb());
            } else if (zzhVar.zzn()) {
                bundle.putString(strZzg, zzhVar.zzh());
            } else if (zzhVar.zzl()) {
                bundle.putLong(strZzg, zzhVar.zzd());
            }
        }
        return bundle;
    }

    public static Bundle F(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    arrayList2.add(F((Map) obj2, false));
                }
                bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
            }
        }
        return bundle;
    }

    public static zzgn.zzh I(zzgn.zzf zzfVar, String str) {
        for (zzgn.zzh zzhVar : zzfVar.zzh()) {
            if (zzhVar.zzg().equals(str)) {
                return zzhVar;
            }
        }
        return null;
    }

    public static zzmk J(zzlc.zzb zzbVar, byte[] bArr) {
        zzkp zzkpVarZza = zzkp.zza();
        return zzkpVarZza != null ? zzbVar.zza(bArr, zzkpVarZza) : zzbVar.zza(bArr);
    }

    public static zzbh K(zzad zzadVar) {
        Object obj;
        Bundle bundleF = F(zzadVar.zzc(), true);
        String string = (!bundleF.containsKey("_o") || (obj = bundleF.get("_o")) == null) ? Constants.APP_DIR : obj.toString();
        String strH = s1.h(zzadVar.zzb());
        if (strH == null) {
            strH = zzadVar.zzb();
        }
        return new zzbh(strH, new zzbc(bundleF), string, zzadVar.zza());
    }

    public static String N(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    public static ArrayList O(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i2 = 0; i2 < length; i2++) {
            long j2 = 0;
            for (int i3 = 0; i3 < 64; i3++) {
                int i4 = (i2 << 6) + i3;
                if (i4 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i4)) {
                    j2 |= 1 << i3;
                }
            }
            arrayList.add(Long.valueOf(j2));
        }
        return arrayList;
    }

    public static HashMap P(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            boolean z2 = obj instanceof Parcelable[];
            if (z2 || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (z2) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(P((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList2.get(i2);
                            i2++;
                            if (obj2 instanceof Bundle) {
                                arrayList.add(P((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(P((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static void R(Uri.Builder builder, String str, String str2, Set set) {
        if (set.contains(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static void S(Uri.Builder builder, String[] strArr, Bundle bundle, Set set) {
        for (String str : strArr) {
            String[] strArrSplit = str.split(",");
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[strArrSplit.length - 1];
            String string = bundle.getString(str2);
            if (string != null) {
                R(builder, str3, string, set);
            }
        }
    }

    public static void T(zzgn.zzf.zza zzaVar, String str, Long l2) {
        List<zzgn.zzh> listZzf = zzaVar.zzf();
        int i2 = 0;
        while (true) {
            if (i2 >= listZzf.size()) {
                i2 = -1;
                break;
            } else if (str.equals(listZzf.get(i2).zzg())) {
                break;
            } else {
                i2++;
            }
        }
        zzgn.zzh.zza zzaVarZza = zzgn.zzh.zze().zza(str);
        if (l2 != null) {
            zzaVarZza.zza(l2.longValue());
        }
        if (i2 >= 0) {
            zzaVar.zza(i2, zzaVarZza);
        } else {
            zzaVar.zza(zzaVarZza);
        }
    }

    public static void X(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
    }

    public static void Z(StringBuilder sb, int i2, String str, zzfn.zzd zzdVar) {
        if (zzdVar == null) {
            return;
        }
        X(sb, i2);
        sb.append(str);
        sb.append(" {\n");
        if (zzdVar.zzh()) {
            a0(sb, i2, "comparison_type", zzdVar.zza().name());
        }
        if (zzdVar.zzj()) {
            a0(sb, i2, "match_as_float", Boolean.valueOf(zzdVar.zzg()));
        }
        if (zzdVar.zzi()) {
            a0(sb, i2, "comparison_value", zzdVar.zzd());
        }
        if (zzdVar.zzl()) {
            a0(sb, i2, "min_comparison_value", zzdVar.zzf());
        }
        if (zzdVar.zzk()) {
            a0(sb, i2, "max_comparison_value", zzdVar.zze());
        }
        X(sb, i2);
        sb.append("}\n");
    }

    public static void a0(StringBuilder sb, int i2, String str, Object obj) {
        if (obj == null) {
            return;
        }
        X(sb, i2 + 1);
        sb.append(str);
        sb.append(ComposeSessionReplayConstants.Formats.COLON_SPACE);
        sb.append(obj);
        sb.append('\n');
    }

    public static void c0(StringBuilder sb, String str, zzgn.zzm zzmVar) {
        if (zzmVar == null) {
            return;
        }
        X(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (zzmVar.zzb() != 0) {
            X(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l2 : zzmVar.zzi()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (zzmVar.zzd() != 0) {
            X(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l3 : zzmVar.zzk()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l3);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (zzmVar.zza() != 0) {
            X(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (zzgn.zze zzeVar : zzmVar.zzh()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(zzeVar.zzf() ? Integer.valueOf(zzeVar.zza()) : null);
                sb.append(":");
                sb.append(zzeVar.zze() ? Long.valueOf(zzeVar.zzb()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (zzmVar.zzc() != 0) {
            X(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (zzgn.zzn zznVar : zzmVar.zzj()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(zznVar.zzf() ? Integer.valueOf(zznVar.zzb()) : null);
                sb.append(": [");
                Iterator<Long> it = zznVar.zze().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        X(sb, 3);
        sb.append("}\n");
    }

    public static boolean d0(int i2, List list) {
        if (i2 < (list.size() << 6)) {
            return ((1 << (i2 % 64)) & ((Long) list.get(i2 / 64)).longValue()) != 0;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.os.Bundle[], java.io.Serializable] */
    public static Serializable f0(zzgn.zzf zzfVar, String str) {
        zzgn.zzh zzhVarI = I(zzfVar, str);
        if (zzhVarI == null) {
            return null;
        }
        if (zzhVarI.zzn()) {
            return zzhVarI.zzh();
        }
        if (zzhVarI.zzl()) {
            return Long.valueOf(zzhVarI.zzd());
        }
        if (zzhVarI.zzj()) {
            return Double.valueOf(zzhVarI.zza());
        }
        if (zzhVarI.zzc() > 0) {
            return i0(zzhVarI.zzi());
        }
        return null;
    }

    public static boolean g0(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    public static Bundle[] i0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgn.zzh zzhVar = (zzgn.zzh) it.next();
            if (zzhVar != null) {
                Bundle bundle = new Bundle();
                for (zzgn.zzh zzhVar2 : zzhVar.zzi()) {
                    if (zzhVar2.zzn()) {
                        bundle.putString(zzhVar2.zzg(), zzhVar2.zzh());
                    } else if (zzhVar2.zzl()) {
                        bundle.putLong(zzhVar2.zzg(), zzhVar2.zzd());
                    } else if (zzhVar2.zzj()) {
                        bundle.putDouble(zzhVar2.zzg(), zzhVar2.zza());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    @Override // com.google.android.gms.measurement.internal.p3
    public final boolean B() {
        return false;
    }

    public final long D(byte[] bArr) {
        com.google.android.gms.common.internal.c0.i(bArr);
        u().v();
        MessageDigest messageDigestJ0 = a4.J0();
        if (messageDigestJ0 != null) {
            return a4.D(messageDigestJ0.digest(bArr));
        }
        zzj().f21443g.b("Failed to get MD5");
        return 0L;
    }

    public final Parcelable G(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(parcelObtain);
        } catch (SafeParcelReader$ParseException unused) {
            zzj().f21443g.b("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public final zzgn.zzf H(com.google.android.exoplayer2.source.dash.i iVar) {
        zzgn.zzf.zza zzaVarZze = zzgn.zzf.zze();
        long j2 = iVar.f18296c;
        String str = (String) iVar.f18299f;
        zzgn.zzf.zza zzaVarZza = zzaVarZze.zza(j2);
        zzbc zzbcVar = (zzbc) iVar.f18300g;
        zzbcVar.getClass();
        Bundle bundle = zzbcVar.f21746a;
        for (String str2 : bundle.keySet()) {
            zzgn.zzh.zza zzaVarZza2 = zzgn.zzh.zze().zza(str2);
            Object obj = bundle.get(str2);
            com.google.android.gms.common.internal.c0.i(obj);
            U(zzaVarZza2, obj);
            zzaVarZza.zza(zzaVarZza2);
        }
        if (((f1) this.b).f21416g.I(null, t.l1) && !TextUtils.isEmpty(str) && bundle.get("_o") == null) {
            zzaVarZza.zza((zzgn.zzh) ((zzlc) zzgn.zzh.zze().zza("_o").zzb(str).zzai()));
        }
        return (zzgn.zzf) ((zzlc) zzaVarZza.zzai());
    }

    public final zznk L(String str, zzgn.zzk.zza zzaVar, zzgn.zzf.zza zzaVar2, String str2) {
        int iIndexOf;
        f1 f1Var = (f1) this.b;
        if (zzrl.zza()) {
            f fVar = f1Var.f21416g;
            f fVar2 = f1Var.f21416g;
            if (fVar.I(str, t.F0)) {
                f1Var.n.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                String[] strArrSplit = fVar2.F(str, t.g0).split(",");
                HashSet hashSet = new HashSet(strArrSplit.length);
                for (String str3 : strArrSplit) {
                    Objects.requireNonNull(str3);
                    if (!hashSet.add(str3)) {
                        com.facebook.appevents.h.g(str3, "duplicate element: ");
                        return null;
                    }
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(hashSet);
                o3 o3Var = this.f21537c.f21667j;
                v0 v0VarY = o3Var.y();
                f1 f1Var2 = (f1) o3Var.b;
                String strR = v0VarY.R(str);
                Uri.Builder builder = new Uri.Builder();
                f fVar3 = f1Var2.f21416g;
                f fVar4 = f1Var2.f21416g;
                builder.scheme(fVar3.F(str, t.Z));
                if (TextUtils.isEmpty(strR)) {
                    builder.authority(fVar4.F(str, t.a0));
                } else {
                    builder.authority(strR + CLConstants.DOT_SALT_DELIMETER + fVar4.F(str, t.a0));
                }
                builder.path(fVar4.F(str, t.b0));
                R(builder, "gmp_app_id", zzaVar.zzx(), setUnmodifiableSet);
                R(builder, "gmp_version", "102001", setUnmodifiableSet);
                String strZzu = zzaVar.zzu();
                a0 a0Var = t.I0;
                if (fVar2.I(str, a0Var) && y().S(str)) {
                    strZzu = "";
                }
                R(builder, "app_instance_id", strZzu, setUnmodifiableSet);
                R(builder, "rdid", zzaVar.zzz(), setUnmodifiableSet);
                R(builder, "bundle_id", zzaVar.zzt(), setUnmodifiableSet);
                String strZze = zzaVar2.zze();
                String strC = s1.c(strZze);
                if (!TextUtils.isEmpty(strC)) {
                    strZze = strC;
                }
                R(builder, "app_event_name", strZze, setUnmodifiableSet);
                R(builder, "app_version", String.valueOf(zzaVar.zzb()), setUnmodifiableSet);
                String strZzy = zzaVar.zzy();
                if (fVar2.I(str, a0Var) && y().T(str) && !TextUtils.isEmpty(strZzy) && (iIndexOf = strZzy.indexOf(CLConstants.DOT_SALT_DELIMETER)) != -1) {
                    strZzy = strZzy.substring(0, iIndexOf);
                }
                R(builder, "os_version", strZzy, setUnmodifiableSet);
                R(builder, "timestamp", String.valueOf(zzaVar2.zzc()), setUnmodifiableSet);
                if (zzaVar.zzad()) {
                    R(builder, "lat", "1", setUnmodifiableSet);
                }
                R(builder, "privacy_sandbox_version", String.valueOf(zzaVar.zza()), setUnmodifiableSet);
                R(builder, "trigger_uri_source", "1", setUnmodifiableSet);
                R(builder, "trigger_uri_timestamp", String.valueOf(jCurrentTimeMillis), setUnmodifiableSet);
                R(builder, "request_uuid", str2, setUnmodifiableSet);
                List<zzgn.zzh> listZzf = zzaVar2.zzf();
                Bundle bundle = new Bundle();
                for (zzgn.zzh zzhVar : listZzf) {
                    String strZzg = zzhVar.zzg();
                    if (zzhVar.zzj()) {
                        bundle.putString(strZzg, String.valueOf(zzhVar.zza()));
                    } else if (zzhVar.zzk()) {
                        bundle.putString(strZzg, String.valueOf(zzhVar.zzb()));
                    } else if (zzhVar.zzn()) {
                        bundle.putString(strZzg, zzhVar.zzh());
                    } else if (zzhVar.zzl()) {
                        bundle.putString(strZzg, String.valueOf(zzhVar.zzd()));
                    }
                }
                S(builder, fVar2.F(str, t.f0).split(CLConstants.DELIMITER_REGEX), bundle, setUnmodifiableSet);
                List<zzgn.zzo> listZzab = zzaVar.zzab();
                Bundle bundle2 = new Bundle();
                for (zzgn.zzo zzoVar : listZzab) {
                    String strZzg2 = zzoVar.zzg();
                    if (zzoVar.zzi()) {
                        bundle2.putString(strZzg2, String.valueOf(zzoVar.zza()));
                    } else if (zzoVar.zzj()) {
                        bundle2.putString(strZzg2, String.valueOf(zzoVar.zzb()));
                    } else if (zzoVar.zzm()) {
                        bundle2.putString(strZzg2, zzoVar.zzh());
                    } else if (zzoVar.zzk()) {
                        bundle2.putString(strZzg2, String.valueOf(zzoVar.zzc()));
                    }
                }
                S(builder, fVar2.F(str, t.e0).split(CLConstants.DELIMITER_REGEX), bundle2, setUnmodifiableSet);
                R(builder, "dma", zzaVar.zzac() ? "1" : "0", setUnmodifiableSet);
                if (!zzaVar.zzw().isEmpty()) {
                    R(builder, "dma_cps", zzaVar.zzw(), setUnmodifiableSet);
                }
                if (fVar2.I(null, t.K0) && zzaVar.zzae()) {
                    zzgn.zza zzaVarZzg = zzaVar.zzg();
                    if (!zzaVarZzg.zzh().isEmpty()) {
                        R(builder, "dl_gclid", zzaVarZzg.zzh(), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzg().isEmpty()) {
                        R(builder, "dl_gbraid", zzaVarZzg.zzg(), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzf().isEmpty()) {
                        R(builder, "dl_gs", zzaVarZzg.zzf(), setUnmodifiableSet);
                    }
                    if (zzaVarZzg.zza() > 0) {
                        R(builder, "dl_ss_ts", String.valueOf(zzaVarZzg.zza()), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzk().isEmpty()) {
                        R(builder, "mr_gclid", zzaVarZzg.zzk(), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzj().isEmpty()) {
                        R(builder, "mr_gbraid", zzaVarZzg.zzj(), setUnmodifiableSet);
                    }
                    if (!zzaVarZzg.zzi().isEmpty()) {
                        R(builder, "mr_gs", zzaVarZzg.zzi(), setUnmodifiableSet);
                    }
                    if (zzaVarZzg.zzb() > 0) {
                        R(builder, "mr_click_ts", String.valueOf(zzaVarZzg.zzb()), setUnmodifiableSet);
                    }
                }
                return new zznk(1, builder.build().toString(), jCurrentTimeMillis);
            }
        }
        return null;
    }

    public final String M(zzgn.zzj zzjVar) {
        zzgn.zzc zzcVarZzv;
        f1 f1Var = (f1) this.b;
        if (zzjVar == null) {
            return "";
        }
        StringBuilder sbY = androidx.camera.camera2.internal.l.y("\nbatch {\n");
        if (zzrw.zza() && f1Var.f21416g.I(null, t.v0) && zzjVar.zza() > 0) {
            u();
            if (a4.z0(zzjVar.zza(0).zzz())) {
                if (zzjVar.zzh()) {
                    a0(sbY, 0, "upload_subdomain", zzjVar.zze());
                }
                if (zzjVar.zzg()) {
                    a0(sbY, 0, "sgtm_join_id", zzjVar.zzd());
                }
            }
        }
        for (zzgn.zzk zzkVar : zzjVar.zzf()) {
            if (zzkVar != null) {
                X(sbY, 1);
                sbY.append("bundle {\n");
                if (zzkVar.zzbp()) {
                    a0(sbY, 1, "protocol_version", Integer.valueOf(zzkVar.zzf()));
                }
                if (zzrq.zza() && f1Var.f21416g.I(zzkVar.zzz(), t.u0) && zzkVar.zzbs()) {
                    a0(sbY, 1, "session_stitching_token", zzkVar.zzao());
                }
                a0(sbY, 1, "platform", zzkVar.zzam());
                if (zzkVar.zzbk()) {
                    a0(sbY, 1, "gmp_version", Long.valueOf(zzkVar.zzn()));
                }
                if (zzkVar.zzbx()) {
                    a0(sbY, 1, "uploading_gmp_version", Long.valueOf(zzkVar.zzt()));
                }
                if (zzkVar.zzbi()) {
                    a0(sbY, 1, "dynamite_version", Long.valueOf(zzkVar.zzl()));
                }
                if (zzkVar.zzbb()) {
                    a0(sbY, 1, "config_version", Long.valueOf(zzkVar.zzj()));
                }
                a0(sbY, 1, "gmp_app_id", zzkVar.zzaj());
                a0(sbY, 1, "admob_app_id", zzkVar.zzy());
                a0(sbY, 1, "app_id", zzkVar.zzz());
                a0(sbY, 1, "app_version", zzkVar.zzac());
                if (zzkVar.zzay()) {
                    a0(sbY, 1, "app_version_major", Integer.valueOf(zzkVar.zzb()));
                }
                a0(sbY, 1, "firebase_instance_id", zzkVar.zzai());
                if (zzkVar.zzbg()) {
                    a0(sbY, 1, "dev_cert_hash", Long.valueOf(zzkVar.zzk()));
                }
                a0(sbY, 1, "app_store", zzkVar.zzab());
                if (zzkVar.zzbw()) {
                    a0(sbY, 1, "upload_timestamp_millis", Long.valueOf(zzkVar.zzs()));
                }
                if (zzkVar.zzbt()) {
                    a0(sbY, 1, "start_timestamp_millis", Long.valueOf(zzkVar.zzq()));
                }
                if (zzkVar.zzbj()) {
                    a0(sbY, 1, "end_timestamp_millis", Long.valueOf(zzkVar.zzm()));
                }
                if (zzkVar.zzbo()) {
                    a0(sbY, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzkVar.zzp()));
                }
                if (zzkVar.zzbn()) {
                    a0(sbY, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzkVar.zzo()));
                }
                a0(sbY, 1, "app_instance_id", zzkVar.zzaa());
                a0(sbY, 1, "resettable_device_id", zzkVar.zzan());
                a0(sbY, 1, "ds_id", zzkVar.zzah());
                if (zzkVar.zzbm()) {
                    a0(sbY, 1, "limited_ad_tracking", Boolean.valueOf(zzkVar.zzav()));
                }
                a0(sbY, 1, "os_version", zzkVar.zzal());
                a0(sbY, 1, "device_model", zzkVar.zzag());
                a0(sbY, 1, "user_default_language", zzkVar.zzap());
                if (zzkVar.zzbv()) {
                    a0(sbY, 1, "time_zone_offset_minutes", Integer.valueOf(zzkVar.zzh()));
                }
                if (zzkVar.zzba()) {
                    a0(sbY, 1, "bundle_sequential_index", Integer.valueOf(zzkVar.zzc()));
                }
                if (zzrw.zza()) {
                    u();
                    if (a4.z0(zzkVar.zzz()) && f1Var.f21416g.I(null, t.v0) && zzkVar.zzbf()) {
                        a0(sbY, 1, "delivery_index", Integer.valueOf(zzkVar.zzd()));
                    }
                }
                if (zzkVar.zzbr()) {
                    a0(sbY, 1, "service_upload", Boolean.valueOf(zzkVar.zzaw()));
                }
                a0(sbY, 1, "health_monitor", zzkVar.zzak());
                if (zzkVar.zzbq()) {
                    a0(sbY, 1, "retry_counter", Integer.valueOf(zzkVar.zzg()));
                }
                if (zzkVar.zzbd()) {
                    a0(sbY, 1, "consent_signals", zzkVar.zzae());
                }
                if (zzkVar.zzbl()) {
                    a0(sbY, 1, "is_dma_region", Boolean.valueOf(zzkVar.zzau()));
                }
                if (zzkVar.zzbe()) {
                    a0(sbY, 1, "core_platform_services", zzkVar.zzaf());
                }
                if (zzkVar.zzbc()) {
                    a0(sbY, 1, "consent_diagnostics", zzkVar.zzad());
                }
                if (zzkVar.zzbu()) {
                    a0(sbY, 1, "target_os_version", Long.valueOf(zzkVar.zzr()));
                }
                if (zzrl.zza() && f1Var.f21416g.I(zzkVar.zzz(), t.F0)) {
                    a0(sbY, 1, "ad_services_version", Integer.valueOf(zzkVar.zza()));
                    if (zzkVar.zzaz() && (zzcVarZzv = zzkVar.zzv()) != null) {
                        X(sbY, 2);
                        sbY.append("attribution_eligibility_status {\n");
                        a0(sbY, 2, "eligible", Boolean.valueOf(zzcVarZzv.zzf()));
                        a0(sbY, 2, "no_access_adservices_attribution_permission", Boolean.valueOf(zzcVarZzv.zzh()));
                        a0(sbY, 2, "pre_r", Boolean.valueOf(zzcVarZzv.zzi()));
                        a0(sbY, 2, "r_extensions_too_old", Boolean.valueOf(zzcVarZzv.zzj()));
                        a0(sbY, 2, "adservices_extension_too_old", Boolean.valueOf(zzcVarZzv.zze()));
                        a0(sbY, 2, "ad_storage_not_allowed", Boolean.valueOf(zzcVarZzv.zzd()));
                        a0(sbY, 2, "measurement_manager_disabled", Boolean.valueOf(zzcVarZzv.zzg()));
                        X(sbY, 2);
                        sbY.append("}\n");
                    }
                }
                if (zzqn.zza() && f1Var.f21416g.I(null, t.S0) && zzkVar.zzax()) {
                    zzgn.zza zzaVarZzu = zzkVar.zzu();
                    X(sbY, 2);
                    sbY.append("ad_campaign_info {\n");
                    if (zzaVarZzu.zzn()) {
                        a0(sbY, 2, "deep_link_gclid", zzaVarZzu.zzh());
                    }
                    if (zzaVarZzu.zzm()) {
                        a0(sbY, 2, "deep_link_gbraid", zzaVarZzu.zzg());
                    }
                    if (zzaVarZzu.zzl()) {
                        a0(sbY, 2, "deep_link_gad_source", zzaVarZzu.zzf());
                    }
                    if (zzaVarZzu.zzo()) {
                        a0(sbY, 2, "deep_link_session_millis", Long.valueOf(zzaVarZzu.zza()));
                    }
                    if (zzaVarZzu.zzs()) {
                        a0(sbY, 2, "market_referrer_gclid", zzaVarZzu.zzk());
                    }
                    if (zzaVarZzu.zzr()) {
                        a0(sbY, 2, "market_referrer_gbraid", zzaVarZzu.zzj());
                    }
                    if (zzaVarZzu.zzq()) {
                        a0(sbY, 2, "market_referrer_gad_source", zzaVarZzu.zzi());
                    }
                    if (zzaVarZzu.zzp()) {
                        a0(sbY, 2, "market_referrer_click_millis", Long.valueOf(zzaVarZzu.zzb()));
                    }
                    X(sbY, 2);
                    sbY.append("}\n");
                }
                List<zzgn.zzo> listZzas = zzkVar.zzas();
                if (listZzas != null) {
                    for (zzgn.zzo zzoVar : listZzas) {
                        if (zzoVar != null) {
                            X(sbY, 2);
                            sbY.append("user_property {\n");
                            a0(sbY, 2, "set_timestamp_millis", zzoVar.zzl() ? Long.valueOf(zzoVar.zzd()) : null);
                            a0(sbY, 2, "name", f1Var.f21422m.g(zzoVar.zzg()));
                            a0(sbY, 2, "string_value", zzoVar.zzh());
                            a0(sbY, 2, "int_value", zzoVar.zzk() ? Long.valueOf(zzoVar.zzc()) : null);
                            a0(sbY, 2, "double_value", zzoVar.zzi() ? Double.valueOf(zzoVar.zza()) : null);
                            X(sbY, 2);
                            sbY.append("}\n");
                        }
                    }
                }
                List<zzgn.zzd> listZzaq = zzkVar.zzaq();
                zzkVar.zzz();
                if (listZzaq != null) {
                    for (zzgn.zzd zzdVar : listZzaq) {
                        if (zzdVar != null) {
                            X(sbY, 2);
                            sbY.append("audience_membership {\n");
                            if (zzdVar.zzg()) {
                                a0(sbY, 2, "audience_id", Integer.valueOf(zzdVar.zza()));
                            }
                            if (zzdVar.zzh()) {
                                a0(sbY, 2, "new_audience", Boolean.valueOf(zzdVar.zzf()));
                            }
                            c0(sbY, "current_data", zzdVar.zzd());
                            if (zzdVar.zzi()) {
                                c0(sbY, "previous_data", zzdVar.zze());
                            }
                            X(sbY, 2);
                            sbY.append("}\n");
                        }
                    }
                }
                List<zzgn.zzf> listZzar = zzkVar.zzar();
                if (listZzar != null) {
                    for (zzgn.zzf zzfVar : listZzar) {
                        if (zzfVar != null) {
                            X(sbY, 2);
                            sbY.append("event {\n");
                            a0(sbY, 2, "name", f1Var.f21422m.c(zzfVar.zzg()));
                            if (zzfVar.zzk()) {
                                a0(sbY, 2, "timestamp_millis", Long.valueOf(zzfVar.zzd()));
                            }
                            if (zzfVar.zzj()) {
                                a0(sbY, 2, "previous_timestamp_millis", Long.valueOf(zzfVar.zzc()));
                            }
                            if (zzfVar.zzi()) {
                                a0(sbY, 2, "count", Integer.valueOf(zzfVar.zza()));
                            }
                            if (zzfVar.zzb() != 0) {
                                b0(sbY, 2, zzfVar.zzh());
                            }
                            X(sbY, 2);
                            sbY.append("}\n");
                        }
                    }
                }
                X(sbY, 1);
                sbY.append("}\n");
            }
        }
        sbY.append("} // End-of-batch\n");
        return sbY.toString();
    }

    public final List Q(List list, List list2) {
        int i2;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                zzj().f21446j.c("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    zzj().f21446j.a(num, "Ignoring bit index greater than bitSet size", Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i3 = size2;
            i2 = size;
            size = i3;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i2);
    }

    public final void U(zzgn.zzh.zza zzaVar, Object obj) {
        zzaVar.zze().zzc().zzb().zzd();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
            return;
        }
        if (!(obj instanceof Bundle[])) {
            zzj().f21443g.c("Ignoring invalid (type) event param value", obj);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : (Bundle[]) obj) {
            if (bundle != null) {
                zzgn.zzh.zza zzaVarZze = zzgn.zzh.zze();
                for (String str : bundle.keySet()) {
                    zzgn.zzh.zza zzaVarZza = zzgn.zzh.zze().zza(str);
                    Object obj2 = bundle.get(str);
                    if (obj2 instanceof Long) {
                        zzaVarZza.zza(((Long) obj2).longValue());
                    } else if (obj2 instanceof String) {
                        zzaVarZza.zzb((String) obj2);
                    } else if (obj2 instanceof Double) {
                        zzaVarZza.zza(((Double) obj2).doubleValue());
                    }
                    zzaVarZze.zza(zzaVarZza);
                }
                if (zzaVarZze.zza() > 0) {
                    arrayList.add((zzgn.zzh) ((zzlc) zzaVarZze.zzai()));
                }
            }
        }
        zzaVar.zza(arrayList);
    }

    public final void V(zzgn.zzk.zza zzaVar) {
        zzj().o.b("Checking account type status for ad personalization signals");
        if (j0(zzaVar.zzt())) {
            zzj().n.b("Turning off ad personalization due to account type");
            zzgn.zzo.zza zzaVarZza = zzgn.zzo.zze().zza("_npa");
            q qVarI = ((f1) this.b).i();
            qVarI.v();
            zzgn.zzo zzoVar = (zzgn.zzo) ((zzlc) zzaVarZza.zzb(qVarI.f21563h).zza(1L).zzai());
            for (int i2 = 0; i2 < zzaVar.zzd(); i2++) {
                if ("_npa".equals(zzaVar.zzk(i2).zzg())) {
                    zzaVar.zza(i2, zzoVar);
                    g gVarA = g.a(zzaVar.zzv());
                    gVarA.e(zzjc$zza.AD_PERSONALIZATION, zzal.CHILD_ACCOUNT);
                    zzaVar.zzf(gVarA.toString());
                }
            }
            zzaVar.zza(zzoVar);
            g gVarA2 = g.a(zzaVar.zzv());
            gVarA2.e(zzjc$zza.AD_PERSONALIZATION, zzal.CHILD_ACCOUNT);
            zzaVar.zzf(gVarA2.toString());
        }
    }

    public final void W(zzgn.zzo.zza zzaVar, Object obj) {
        com.google.android.gms.common.internal.c0.i(obj);
        zzaVar.zzc().zzb().zza();
        if (obj instanceof String) {
            zzaVar.zzb((String) obj);
            return;
        }
        if (obj instanceof Long) {
            zzaVar.zza(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzaVar.zza(((Double) obj).doubleValue());
        } else {
            zzj().f21443g.c("Ignoring invalid (type) user attribute value", obj);
        }
    }

    public final void Y(StringBuilder sb, int i2, zzfn.zzc zzcVar) {
        if (zzcVar == null) {
            return;
        }
        X(sb, i2);
        sb.append("filter {\n");
        if (zzcVar.zzg()) {
            a0(sb, i2, "complement", Boolean.valueOf(zzcVar.zzf()));
        }
        if (zzcVar.zzi()) {
            a0(sb, i2, "param_name", ((f1) this.b).f21422m.f(zzcVar.zze()));
        }
        if (zzcVar.zzj()) {
            int i3 = i2 + 1;
            zzfn.zzf zzfVarZzd = zzcVar.zzd();
            if (zzfVarZzd != null) {
                X(sb, i3);
                sb.append("string_filter");
                sb.append(" {\n");
                if (zzfVarZzd.zzj()) {
                    a0(sb, i3, "match_type", zzfVarZzd.zzb().name());
                }
                if (zzfVarZzd.zzi()) {
                    a0(sb, i3, "expression", zzfVarZzd.zze());
                }
                if (zzfVarZzd.zzh()) {
                    a0(sb, i3, "case_sensitive", Boolean.valueOf(zzfVarZzd.zzg()));
                }
                if (zzfVarZzd.zza() > 0) {
                    X(sb, i2 + 2);
                    sb.append("expression_list {\n");
                    for (String str : zzfVarZzd.zzf()) {
                        X(sb, i2 + 3);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                X(sb, i3);
                sb.append("}\n");
            }
        }
        if (zzcVar.zzh()) {
            Z(sb, i2 + 1, "number_filter", zzcVar.zzc());
        }
        X(sb, i2);
        sb.append("}\n");
    }

    public final void b0(StringBuilder sb, int i2, List list) {
        if (list == null) {
            return;
        }
        int i3 = i2 + 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzgn.zzh zzhVar = (zzgn.zzh) it.next();
            if (zzhVar != null) {
                X(sb, i3);
                sb.append("param {\n");
                a0(sb, i3, "name", zzhVar.zzm() ? ((f1) this.b).f21422m.f(zzhVar.zzg()) : null);
                a0(sb, i3, "string_value", zzhVar.zzn() ? zzhVar.zzh() : null);
                a0(sb, i3, "int_value", zzhVar.zzl() ? Long.valueOf(zzhVar.zzd()) : null);
                a0(sb, i3, "double_value", zzhVar.zzj() ? Double.valueOf(zzhVar.zza()) : null);
                if (zzhVar.zzc() > 0) {
                    b0(sb, i3, zzhVar.zzi());
                }
                X(sb, i3);
                sb.append("}\n");
            }
        }
    }

    public final boolean e0(long j2, long j3) {
        if (j2 == 0 || j3 <= 0) {
            return true;
        }
        ((f1) this.b).n.getClass();
        return Math.abs(System.currentTimeMillis() - j2) > j3;
    }

    public final byte[] h0(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            zzj().f21443g.c("Failed to gzip content", e2);
            throw e2;
        }
    }

    public final boolean j0(String str) {
        boolean zBooleanValue;
        f1 f1Var = (f1) this.b;
        if (!zzpp.zza() || !f1Var.f21416g.I(null, t.U0)) {
            com.google.android.gms.common.internal.c0.i(str);
            t0 t0VarS0 = x().s0(str);
            if (t0VarS0 != null) {
                q qVarI = f1Var.i();
                qVarI.v();
                f1 f1Var2 = (f1) qVarI.b;
                com.google.android.gms.common.util.c cVar = f1Var2.n;
                Context context = f1Var2.f21411a;
                cVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - qVarI.f21563h > 86400000) {
                    qVarI.f21562g = null;
                }
                Boolean bool = qVarI.f21562g;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    if (androidx.compose.ui.graphics.b.a(context, "android.permission.GET_ACCOUNTS") != 0) {
                        qVarI.zzj().f21447k.b("Permission error checking for dasher/unicorn accounts");
                        qVarI.f21563h = jCurrentTimeMillis;
                        qVarI.f21562g = Boolean.FALSE;
                    } else {
                        if (qVarI.f21561f == null) {
                            qVarI.f21561f = AccountManager.get(context);
                        }
                        try {
                            Account[] result = qVarI.f21561f.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
                            if (result == null || result.length <= 0) {
                                Account[] result2 = qVarI.f21561f.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
                                if (result2 != null && result2.length > 0) {
                                    qVarI.f21562g = Boolean.TRUE;
                                    qVarI.f21563h = jCurrentTimeMillis;
                                }
                                qVarI.f21563h = jCurrentTimeMillis;
                                qVarI.f21562g = Boolean.FALSE;
                            } else {
                                qVarI.f21562g = Boolean.TRUE;
                                qVarI.f21563h = jCurrentTimeMillis;
                            }
                            zBooleanValue = true;
                        } catch (AuthenticatorException e2) {
                            e = e2;
                            qVarI.zzj().f21444h.c("Exception checking account types", e);
                        } catch (OperationCanceledException e3) {
                            e = e3;
                            qVarI.zzj().f21444h.c("Exception checking account types", e);
                        } catch (IOException e4) {
                            e = e4;
                            qVarI.zzj().f21444h.c("Exception checking account types", e);
                        }
                    }
                    zBooleanValue = false;
                }
                if (zBooleanValue && t0VarS0.n()) {
                    v0 v0VarY = y();
                    v0VarY.v();
                    zzfx.zzd zzdVarN = v0VarY.N(str);
                    if (zzdVarN == null ? false : zzdVarN.zzo()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final byte[] k0(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i2 = gZIPInputStream.read(bArr2);
                if (i2 <= 0) {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr2, 0, i2);
            }
        } catch (IOException e2) {
            zzj().f21443g.c("Failed to ungzip content", e2);
            throw e2;
        }
    }

    public final ArrayList l0() {
        Context context = this.f21537c.f21669l.f21411a;
        List list = t.f21622a;
        zzic zzicVarZza = zzic.zza(context.getContentResolver(), zzio.zza("com.google.android.gms.measurement"), new androidx.emoji2.text.m(2));
        Map<String, String> mapZza = zzicVarZza == null ? Collections.EMPTY_MAP : zzicVarZza.zza();
        if (mapZza != null && !mapZza.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            int iIntValue = ((Integer) t.R.a(null)).intValue();
            for (Map.Entry<String, String> entry : mapZza.entrySet()) {
                if (entry.getKey().startsWith("measurement.id.")) {
                    try {
                        int i2 = Integer.parseInt(entry.getValue());
                        if (i2 != 0) {
                            arrayList.add(Integer.valueOf(i2));
                            if (arrayList.size() >= iIntValue) {
                                zzj().f21446j.c("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                                break;
                            }
                            continue;
                        } else {
                            continue;
                        }
                    } catch (NumberFormatException e2) {
                        zzj().f21446j.c("Experiment ID NumberFormatException", e2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }
}
