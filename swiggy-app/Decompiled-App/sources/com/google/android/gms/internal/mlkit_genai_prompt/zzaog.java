package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.gson.internal.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzaog {
    private static final zzaog zzd = new zzaog(true);
    final zzaqe zza = new zzapz();
    boolean zzb;
    boolean zzc;

    private zzaog(boolean z) {
        zzb();
        zzb();
    }

    public static zzaog zza() {
        return zzd;
    }

    private static boolean zze(Map.Entry entry) {
        zzaof zzaofVar = (zzaof) entry.getKey();
        if (zzaofVar.zzc() != zzaqt.MESSAGE) {
            return true;
        }
        if (!zzaofVar.zzd()) {
            return zzf(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!zzf(list.get(i2))) {
                return false;
            }
        }
        return true;
    }

    private static boolean zzf(Object obj) {
        if (obj instanceof zzapo) {
            return ((zzapo) obj).zzK();
        }
        if (obj instanceof zzaoy) {
            return true;
        }
        c.t("Wrong object type used with protocol message reflection.");
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static final void zzg(zzaof zzaofVar, Object obj) {
        boolean z;
        zzaofVar.zzb();
        obj.getClass();
        zzaqs zzaqsVar = zzaqs.zza;
        zzaqt zzaqtVar = zzaqt.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            case LONG:
                z = obj instanceof Long;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            case STRING:
                z = obj instanceof String;
                if (z) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            case BYTE_STRING:
                if ((obj instanceof zzanp) || (obj instanceof byte[])) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzaoq)) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            case MESSAGE:
                if ((obj instanceof zzapn) || (obj instanceof zzaoy)) {
                }
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
            default:
                kotlinx.io.a.m("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", new Object[]{Integer.valueOf(zzaofVar.zza()), zzaofVar.zzb().zza(), obj.getClass().getName()});
                break;
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzaog zzaogVar = new zzaog();
        zzaqe zzaqeVar = this.zza;
        int iZzc = zzaqeVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            Map.Entry entryZzg = zzaqeVar.zzg(i2);
            zzaogVar.zzc((zzaof) ((zzaqa) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzaqeVar.zzd()) {
            zzaogVar.zzc((zzaof) entry.getKey(), entry.getValue());
        }
        zzaogVar.zzc = this.zzc;
        return zzaogVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzaog) {
            return this.zza.equals(((zzaog) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        zzaqe zzaqeVar = this.zza;
        int iZzc = zzaqeVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            Object value = zzaqeVar.zzg(i2).getValue();
            if (value instanceof zzaoo) {
                ((zzaoo) value).zzr();
            }
        }
        Iterator it = zzaqeVar.zzd().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof zzaoo) {
                ((zzaoo) value2).zzr();
            }
        }
        zzaqeVar.zza();
        this.zzb = true;
    }

    public final void zzc(zzaof zzaofVar, Object obj) {
        if (!zzaofVar.zzd()) {
            zzg(zzaofVar, obj);
        } else {
            if (!(obj instanceof List)) {
                c.t("Wrong object type used with protocol message reflection.");
                return;
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                Object obj2 = list.get(i2);
                zzg(zzaofVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzaoy) {
            this.zzc = true;
        }
        this.zza.put(zzaofVar, obj);
    }

    public final boolean zzd() {
        zzaqe zzaqeVar = this.zza;
        int iZzc = zzaqeVar.zzc();
        for (int i2 = 0; i2 < iZzc; i2++) {
            if (!zze(zzaqeVar.zzg(i2))) {
                return false;
            }
        }
        Iterator it = zzaqeVar.zzd().iterator();
        while (it.hasNext()) {
            if (!zze((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzaog() {
    }
}
