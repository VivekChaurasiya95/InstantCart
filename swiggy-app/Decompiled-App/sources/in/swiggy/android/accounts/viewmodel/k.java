package in.swiggy.android.accounts.viewmodel;

import in.swiggy.android.accounts.partnerRewards.PartnerConfigType;
import in.swiggy.android.commons.utils.AppType;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f29731a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[PartnerConfigType.values().length];
        try {
            iArr[PartnerConfigType.PARTNER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[PartnerConfigType.STUDENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[PartnerConfigType.CORPORATE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f29731a = iArr;
        int[] iArr2 = new int[AppType.values().length];
        try {
            iArr2[AppType.Swiggy.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[AppType.Instamart.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[AppType.DineoutShell.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[AppType.Toing.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        b = iArr2;
    }
}
