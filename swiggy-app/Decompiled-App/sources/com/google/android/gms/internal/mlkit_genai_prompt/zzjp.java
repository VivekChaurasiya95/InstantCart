package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes4.dex */
final class zzjp {
    private static final Collector zza = Collector.of(new Supplier() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjd
        @Override // java.util.function.Supplier
        public final Object get() {
            int i2 = zzki.zzd;
            return new zzke(4);
        }
    }, new BiConsumer() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjg
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((zzke) obj).zzd(obj2);
        }
    }, new BinaryOperator() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjh
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            zzke zzkeVar = (zzke) obj;
            zzke zzkeVar2 = (zzke) obj2;
            zzkeVar.zzb(zzkeVar2.zza, zzkeVar2.zzb);
            return zzkeVar;
        }
    }, new Function() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzji
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((zzke) obj).zze();
        }
    }, new Collector.Characteristics[0]);

    static {
        Collector.of(new Supplier() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjj
            @Override // java.util.function.Supplier
            public final Object get() {
                return new zzko();
            }
        }, new BiConsumer() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjk
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((zzko) obj).zzd(obj2);
            }
        }, new BinaryOperator() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjl
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                zzko zzkoVar = (zzko) obj;
                zzko zzkoVar2 = (zzko) obj2;
                zzkoVar.zzb(zzkoVar2.zza, zzkoVar2.zzb);
                return zzkoVar;
            }
        }, new Function() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjm
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                zzko zzkoVar = (zzko) obj;
                int i2 = zzkoVar.zzb;
                if (i2 == 0) {
                    return zzlj.zza;
                }
                Object[] objArr = zzkoVar.zza;
                if (i2 == 1) {
                    Object obj2 = objArr[0];
                    Objects.requireNonNull(obj2);
                    return new zzlm(obj2);
                }
                zzkp zzkpVarZzl = zzkp.zzl(i2, objArr);
                zzkoVar.zzb = zzkpVarZzl.size();
                zzkoVar.zzc = true;
                return zzkpVarZzl;
            }
        }, new Collector.Characteristics[0]);
        Collector.of(new Supplier() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjn
            @Override // java.util.function.Supplier
            public final Object get() {
                int i2 = zzkn.zza;
                return new zzkm();
            }
        }, new BiConsumer() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjo
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((zzkm) obj).zza((zzlb) obj2);
            }
        }, new BinaryOperator() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzje
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                zzkm zzkmVar = (zzkm) obj;
                zzkmVar.zzb((zzkm) obj2);
                return zzkmVar;
            }
        }, new Function() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzjf
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((zzkm) obj).zzc();
            }
        }, new Collector.Characteristics[0]);
    }

    public static Collector zza() {
        return zza;
    }
}
