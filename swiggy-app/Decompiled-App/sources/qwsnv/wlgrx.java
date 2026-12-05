package qwsnv;

import defpackage.w;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: loaded from: classes8.dex */
public final class wlgrx {

    /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
    public static final HashSet f90911irjuc = new HashSet(Arrays.asList("47DEQpj8HBSa+/TImW+5JCeuQeRkm5NMpJWZG3hSuFU=", "9Bwm9kIBsrAcvjMPTDjBzKtSD8OnnsGZPwlTJDMKteA=", "8Rw90Ej3Ttt8RRkrg+WYDS9n7IS03bk5bjP/UXPtaY8=", "Ko8tivDrEjiY90yGasP6ZpBU4jwXvHqVvQI0GS3GNdA="));

    public enum irjuc {
        /* JADX INFO: Fake field, exist only in values array */
        LOCAL("http://", "172.17.61.0:8080"),
        /* JADX INFO: Fake field, exist only in values array */
        STAGE("https://", "mercury-stg.phonepe.com"),
        UAT("https://", "mercury-uat.phonepe.com"),
        /* JADX INFO: Fake field, exist only in values array */
        TX("https://", "mercury-tx.phonepe.com"),
        PRODUCTION_T1("https://", "mercury-t1.phonepe.com"),
        PRODUCTION("https://", "newmercury.phonepe.com"),
        /* JADX INFO: Fake field, exist only in values array */
        API_STAGE("https://", "api-testing.phonepe.com"),
        API_UAT("https://", "api-preprod.phonepe.com"),
        API_PRODUCTION("https://", "api.phonepe.com"),
        SIMULATOR_STAGE("https://", "api-testing.phonepe.com"),
        SIMULATOR_UAT("https://", "api-preprod.phonepe.com");


        /* JADX INFO: renamed from: chmha, reason: collision with root package name */
        public final String f90920chmha;

        /* JADX INFO: renamed from: cqqlq, reason: collision with root package name */
        public final String f90921cqqlq;

        /* JADX INFO: renamed from: irjuc, reason: collision with root package name */
        public final String f90922irjuc;

        irjuc(String str, String str2) {
            this.f90920chmha = w.m(str, str2, "/v3/");
            this.f90922irjuc = str.concat(str2);
            this.f90921cqqlq = str2;
        }
    }

    public static irjuc chmha(boolean z) {
        return z ? irjuc.UAT : irjuc.PRODUCTION;
    }

    public static String cqqlq(boolean z) {
        return chmha(z).f90920chmha;
    }

    public static String irjuc(boolean z) {
        return chmha(z).f90922irjuc;
    }
}
