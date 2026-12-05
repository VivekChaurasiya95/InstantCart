package com.google.android.gms.internal.mlkit_genai_prompt;

import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaqs {
    public static final zzaqs zza;
    public static final zzaqs zzb;
    public static final zzaqs zzc;
    public static final zzaqs zzd;
    public static final zzaqs zze;
    public static final zzaqs zzf;
    public static final zzaqs zzg;
    public static final zzaqs zzh;
    public static final zzaqs zzi;
    public static final zzaqs zzj;
    public static final zzaqs zzk;
    public static final zzaqs zzl;
    public static final zzaqs zzm;
    public static final zzaqs zzn;
    public static final zzaqs zzo;
    public static final zzaqs zzp;
    public static final zzaqs zzq;
    public static final zzaqs zzr;
    private static final /* synthetic */ zzaqs[] zzs;
    private final zzaqt zzt;

    static {
        zzaqs zzaqsVar = new zzaqs("DOUBLE", 0, zzaqt.DOUBLE, 1);
        zza = zzaqsVar;
        zzaqs zzaqsVar2 = new zzaqs("FLOAT", 1, zzaqt.FLOAT, 5);
        zzb = zzaqsVar2;
        zzaqt zzaqtVar = zzaqt.LONG;
        zzaqs zzaqsVar3 = new zzaqs("INT64", 2, zzaqtVar, 0);
        zzc = zzaqsVar3;
        zzaqs zzaqsVar4 = new zzaqs("UINT64", 3, zzaqtVar, 0);
        zzd = zzaqsVar4;
        zzaqt zzaqtVar2 = zzaqt.INT;
        zzaqs zzaqsVar5 = new zzaqs("INT32", 4, zzaqtVar2, 0);
        zze = zzaqsVar5;
        zzaqs zzaqsVar6 = new zzaqs("FIXED64", 5, zzaqtVar, 1);
        zzf = zzaqsVar6;
        zzaqs zzaqsVar7 = new zzaqs("FIXED32", 6, zzaqtVar2, 5);
        zzg = zzaqsVar7;
        zzaqs zzaqsVar8 = new zzaqs("BOOL", 7, zzaqt.BOOLEAN, 0);
        zzh = zzaqsVar8;
        zzaqs zzaqsVar9 = new zzaqs("STRING", 8, zzaqt.STRING, 2);
        zzi = zzaqsVar9;
        zzaqt zzaqtVar3 = zzaqt.MESSAGE;
        zzaqs zzaqsVar10 = new zzaqs("GROUP", 9, zzaqtVar3, 3);
        zzj = zzaqsVar10;
        zzaqs zzaqsVar11 = new zzaqs(MerchantConstants.MESSAGE, 10, zzaqtVar3, 2);
        zzk = zzaqsVar11;
        zzaqs zzaqsVar12 = new zzaqs("BYTES", 11, zzaqt.BYTE_STRING, 2);
        zzl = zzaqsVar12;
        zzaqs zzaqsVar13 = new zzaqs("UINT32", 12, zzaqtVar2, 0);
        zzm = zzaqsVar13;
        zzaqs zzaqsVar14 = new zzaqs("ENUM", 13, zzaqt.ENUM, 0);
        zzn = zzaqsVar14;
        zzaqs zzaqsVar15 = new zzaqs("SFIXED32", 14, zzaqtVar2, 5);
        zzo = zzaqsVar15;
        zzaqs zzaqsVar16 = new zzaqs("SFIXED64", 15, zzaqtVar, 1);
        zzp = zzaqsVar16;
        zzaqs zzaqsVar17 = new zzaqs("SINT32", 16, zzaqtVar2, 0);
        zzq = zzaqsVar17;
        zzaqs zzaqsVar18 = new zzaqs("SINT64", 17, zzaqtVar, 0);
        zzr = zzaqsVar18;
        zzs = new zzaqs[]{zzaqsVar, zzaqsVar2, zzaqsVar3, zzaqsVar4, zzaqsVar5, zzaqsVar6, zzaqsVar7, zzaqsVar8, zzaqsVar9, zzaqsVar10, zzaqsVar11, zzaqsVar12, zzaqsVar13, zzaqsVar14, zzaqsVar15, zzaqsVar16, zzaqsVar17, zzaqsVar18};
    }

    private zzaqs(String str, int i2, zzaqt zzaqtVar, int i3) {
        super(str, i2);
        this.zzt = zzaqtVar;
    }

    public static zzaqs[] values() {
        return (zzaqs[]) zzs.clone();
    }

    public final zzaqt zza() {
        return this.zzt;
    }
}
