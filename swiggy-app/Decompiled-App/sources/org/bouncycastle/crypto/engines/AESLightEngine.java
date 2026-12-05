package org.bouncycastle.crypto.engines;

import com.google.gson.internal.c;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.e;
import in.swiggy.android.widget.deal.and.offer.compose.kit.b;
import java.lang.reflect.Array;
import kotlin.jvm.internal.u;
import org.apache.commons.io.file.d;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public class AESLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int m1 = -2139062144;
    private static final int m2 = 2139062143;
    private static final int m3 = 27;
    private static final int m4 = -1061109568;
    private static final int m5 = 1061109567;
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private int ROUNDS;
    private int[][] WorkingKey = null;
    private boolean forEncryption;
    private static final byte[] S = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, -128, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, 127, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, PSSSigner.TRAILER_IMPLICIT, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};
    private static final byte[] Si = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, -128, -20, 95, 96, 81, 127, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, 216, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, 212, 179, 125, AnalyticsEvent.EVENT_TYPE_LIMIT, 239, 197, 145};

    private static int FFmulX(int i2) {
        return (((i2 & m1) >>> 7) * 27) ^ ((m2 & i2) << 1);
    }

    private static int FFmulX2(int i2) {
        int i3 = (m5 & i2) << 2;
        int i4 = i2 & m4;
        int i5 = i4 ^ (i4 >>> 1);
        return (i5 >>> 5) ^ (i3 ^ (i5 >>> 2));
    }

    private void decryptBlock(int[][] iArr) {
        int i2 = this.C0;
        int i3 = this.ROUNDS;
        int[] iArr2 = iArr[i3];
        int i4 = i2 ^ iArr2[0];
        int i5 = this.C1 ^ iArr2[1];
        int i6 = this.C2 ^ iArr2[2];
        int i7 = i3 - 1;
        int iInv_mcol = iArr2[3] ^ this.C3;
        while (true) {
            byte[] bArr = Si;
            int i8 = i4 & 255;
            if (i7 <= 1) {
                int iInv_mcol2 = inv_mcol((((bArr[i8] & 255) ^ ((bArr[(iInv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr[(i6 >> 16) & 255] & 255) << 16)) ^ (bArr[(i5 >> 24) & 255] << 24)) ^ iArr[i7][0];
                int iInv_mcol3 = inv_mcol((((bArr[i5 & 255] & 255) ^ ((bArr[(i4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol >> 16) & 255] & 255) << 16)) ^ (bArr[(i6 >> 24) & 255] << 24)) ^ iArr[i7][1];
                int iInv_mcol4 = inv_mcol((((bArr[i6 & 255] & 255) ^ ((bArr[(i5 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i4 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol >> 24) & 255] << 24)) ^ iArr[i7][2];
                int iInv_mcol5 = inv_mcol((bArr[(i4 >> 24) & 255] << 24) ^ (((bArr[iInv_mcol & 255] & 255) ^ ((bArr[(i6 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i5 >> 16) & 255] & 255) << 16))) ^ iArr[i7][3];
                int i9 = (((bArr[iInv_mcol2 & 255] & 255) ^ ((bArr[(iInv_mcol5 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol4 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol3 >> 24) & 255] << 24);
                int[] iArr3 = iArr[0];
                this.C0 = i9 ^ iArr3[0];
                this.C1 = ((((bArr[iInv_mcol3 & 255] & 255) ^ ((bArr[(iInv_mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol5 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol4 >> 24) & 255] << 24)) ^ iArr3[1];
                this.C2 = ((((bArr[iInv_mcol4 & 255] & 255) ^ ((bArr[(iInv_mcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol2 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol5 >> 24) & 255] << 24)) ^ iArr3[2];
                this.C3 = ((((bArr[iInv_mcol5 & 255] & 255) ^ ((bArr[(iInv_mcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol3 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol2 >> 24) & 255] << 24)) ^ iArr3[3];
                return;
            }
            int iInv_mcol6 = inv_mcol((((bArr[i8] & 255) ^ ((bArr[(iInv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr[(i6 >> 16) & 255] & 255) << 16)) ^ (bArr[(i5 >> 24) & 255] << 24)) ^ iArr[i7][0];
            int iInv_mcol7 = inv_mcol((((bArr[i5 & 255] & 255) ^ ((bArr[(i4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol >> 16) & 255] & 255) << 16)) ^ (bArr[(i6 >> 24) & 255] << 24)) ^ iArr[i7][1];
            int iInv_mcol8 = inv_mcol((((bArr[i6 & 255] & 255) ^ ((bArr[(i5 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i4 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol >> 24) & 255] << 24)) ^ iArr[i7][2];
            int iInv_mcol9 = inv_mcol((bArr[(i4 >> 24) & 255] << 24) ^ (((bArr[iInv_mcol & 255] & 255) ^ ((bArr[(i6 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i5 >> 16) & 255] & 255) << 16)));
            int i10 = i7 - 1;
            int i11 = iInv_mcol9 ^ iArr[i7][3];
            int iInv_mcol10 = inv_mcol((((bArr[iInv_mcol6 & 255] & 255) ^ ((bArr[(i11 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol8 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol7 >> 24) & 255] << 24)) ^ iArr[i10][0];
            int iInv_mcol11 = inv_mcol((((bArr[iInv_mcol7 & 255] & 255) ^ ((bArr[(iInv_mcol6 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i11 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol8 >> 24) & 255] << 24)) ^ iArr[i10][1];
            int iInv_mcol12 = inv_mcol((((bArr[iInv_mcol8 & 255] & 255) ^ ((bArr[(iInv_mcol7 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol6 >> 16) & 255] & 255) << 16)) ^ (bArr[(i11 >> 24) & 255] << 24)) ^ iArr[i10][2];
            i7 -= 2;
            iInv_mcol = iArr[i10][3] ^ inv_mcol((((bArr[i11 & 255] & 255) ^ ((bArr[(iInv_mcol8 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iInv_mcol7 >> 16) & 255] & 255) << 16)) ^ (bArr[(iInv_mcol6 >> 24) & 255] << 24));
            i4 = iInv_mcol10;
            i5 = iInv_mcol11;
            i6 = iInv_mcol12;
        }
    }

    private void encryptBlock(int[][] iArr) {
        int i2 = this.C0;
        int[] iArr2 = iArr[0];
        int i3 = i2 ^ iArr2[0];
        int i4 = this.C1 ^ iArr2[1];
        int i5 = this.C2 ^ iArr2[2];
        int iMcol = iArr2[3] ^ this.C3;
        int i6 = 1;
        while (i6 < this.ROUNDS - 1) {
            byte[] bArr = S;
            int iMcol2 = mcol((((bArr[i3 & 255] & 255) ^ ((bArr[(i4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i5 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol >> 24) & 255] << 24)) ^ iArr[i6][0];
            int iMcol3 = mcol((((bArr[i4 & 255] & 255) ^ ((bArr[(i5 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol >> 16) & 255] & 255) << 16)) ^ (bArr[(i3 >> 24) & 255] << 24)) ^ iArr[i6][1];
            int iMcol4 = mcol((((bArr[i5 & 255] & 255) ^ ((bArr[(iMcol >> 8) & 255] & 255) << 8)) ^ ((bArr[(i3 >> 16) & 255] & 255) << 16)) ^ (bArr[(i4 >> 24) & 255] << 24)) ^ iArr[i6][2];
            int iMcol5 = mcol(((((bArr[(i3 >> 8) & 255] & 255) << 8) ^ (bArr[iMcol & 255] & 255)) ^ ((bArr[(i4 >> 16) & 255] & 255) << 16)) ^ (bArr[(i5 >> 24) & 255] << 24));
            int i7 = i6 + 1;
            int i8 = iMcol5 ^ iArr[i6][3];
            int iMcol6 = mcol((((bArr[iMcol2 & 255] & 255) ^ ((bArr[(iMcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol4 >> 16) & 255] & 255) << 16)) ^ (bArr[(i8 >> 24) & 255] << 24)) ^ iArr[i7][0];
            int iMcol7 = mcol((((bArr[iMcol3 & 255] & 255) ^ ((bArr[(iMcol4 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i8 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol2 >> 24) & 255] << 24)) ^ iArr[i7][1];
            int iMcol8 = mcol((((bArr[iMcol4 & 255] & 255) ^ ((bArr[(i8 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol2 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol3 >> 24) & 255] << 24)) ^ iArr[i7][2];
            i6 += 2;
            iMcol = iArr[i7][3] ^ mcol((((bArr[i8 & 255] & 255) ^ ((bArr[(iMcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(iMcol3 >> 16) & 255] & 255) << 16)) ^ (bArr[(iMcol4 >> 24) & 255] << 24));
            i3 = iMcol6;
            i4 = iMcol7;
            i5 = iMcol8;
        }
        byte[] bArr2 = S;
        int iMcol9 = mcol((((bArr2[i3 & 255] & 255) ^ ((bArr2[(i4 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i5 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol >> 24) & 255] << 24)) ^ iArr[i6][0];
        int iMcol10 = mcol((((bArr2[i4 & 255] & 255) ^ ((bArr2[(i5 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol >> 16) & 255] & 255) << 16)) ^ (bArr2[(i3 >> 24) & 255] << 24)) ^ iArr[i6][1];
        int iMcol11 = mcol((((bArr2[i5 & 255] & 255) ^ ((bArr2[(iMcol >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i3 >> 16) & 255] & 255) << 16)) ^ (bArr2[(i4 >> 24) & 255] << 24)) ^ iArr[i6][2];
        int iMcol12 = mcol(((((bArr2[(i3 >> 8) & 255] & 255) << 8) ^ (bArr2[iMcol & 255] & 255)) ^ ((bArr2[(i4 >> 16) & 255] & 255) << 16)) ^ (bArr2[(i5 >> 24) & 255] << 24)) ^ iArr[i6][3];
        int i9 = (((bArr2[iMcol9 & 255] & 255) ^ ((bArr2[(iMcol10 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol11 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol12 >> 24) & 255] << 24);
        int[] iArr3 = iArr[i6 + 1];
        this.C0 = iArr3[0] ^ i9;
        this.C1 = ((((bArr2[iMcol10 & 255] & 255) ^ ((bArr2[(iMcol11 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol12 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol9 >> 24) & 255] << 24)) ^ iArr3[1];
        this.C2 = ((((bArr2[iMcol11 & 255] & 255) ^ ((bArr2[(iMcol12 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol9 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol10 >> 24) & 255] << 24)) ^ iArr3[2];
        this.C3 = ((((bArr2[iMcol12 & 255] & 255) ^ ((bArr2[(iMcol9 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(iMcol10 >> 16) & 255] & 255) << 16)) ^ (bArr2[(iMcol11 >> 24) & 255] << 24)) ^ iArr3[3];
    }

    private int[][] generateWorkingKey(byte[] bArr, boolean z) {
        int i2;
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            c.t("Key length not 128/192/256 bits.");
            return null;
        }
        int i3 = length >>> 2;
        this.ROUNDS = i3 + 6;
        int i4 = 1;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i3 + 7, 4);
        char c2 = 3;
        if (i3 == 4) {
            i2 = 1;
            int iO = u.O(bArr, 0);
            iArr[0][0] = iO;
            int iO2 = u.O(bArr, 4);
            iArr[0][1] = iO2;
            int iO3 = u.O(bArr, 8);
            iArr[0][2] = iO3;
            int iO4 = u.O(bArr, 12);
            iArr[0][3] = iO4;
            for (int i5 = 1; i5 <= 10; i5++) {
                iO ^= subWord(shift(iO4, 8)) ^ rcon[i5 - 1];
                int[] iArr2 = iArr[i5];
                iArr2[0] = iO;
                iO2 ^= iO;
                iArr2[1] = iO2;
                iO3 ^= iO2;
                iArr2[2] = iO3;
                iO4 ^= iO3;
                iArr2[3] = iO4;
            }
        } else if (i3 == 6) {
            i2 = 1;
            int iO5 = u.O(bArr, 0);
            iArr[0][0] = iO5;
            int iO6 = u.O(bArr, 4);
            iArr[0][1] = iO6;
            int iO7 = u.O(bArr, 8);
            iArr[0][2] = iO7;
            int iO8 = u.O(bArr, 12);
            iArr[0][3] = iO8;
            int iO9 = u.O(bArr, 16);
            int iO10 = u.O(bArr, 20);
            int i6 = 1;
            int i7 = 1;
            while (true) {
                int[] iArr3 = iArr[i6];
                iArr3[0] = iO9;
                iArr3[1] = iO10;
                int iSubWord = iO5 ^ (subWord(shift(iO10, 8)) ^ i7);
                int[] iArr4 = iArr[i6];
                iArr4[2] = iSubWord;
                int i8 = iO6 ^ iSubWord;
                iArr4[3] = i8;
                int i9 = iO7 ^ i8;
                int[] iArr5 = iArr[i6 + 1];
                iArr5[0] = i9;
                int i10 = iO8 ^ i9;
                iArr5[1] = i10;
                int i11 = iO9 ^ i10;
                iArr5[2] = i11;
                int i12 = iO10 ^ i11;
                iArr5[3] = i12;
                int iSubWord2 = subWord(shift(i12, 8)) ^ (i7 << 1);
                i7 <<= 2;
                iO5 = iSubWord ^ iSubWord2;
                int[] iArr6 = iArr[i6 + 2];
                iArr6[0] = iO5;
                iO6 = i8 ^ iO5;
                iArr6[1] = iO6;
                iO7 = i9 ^ iO6;
                iArr6[2] = iO7;
                iO8 = i10 ^ iO7;
                iArr6[3] = iO8;
                i6 += 3;
                if (i6 >= 13) {
                    break;
                }
                iO9 = i11 ^ iO8;
                iO10 = i12 ^ iO9;
            }
        } else {
            if (i3 != 8) {
                e.f("Should never get here");
                return null;
            }
            int iO11 = u.O(bArr, 0);
            iArr[0][0] = iO11;
            int iO12 = u.O(bArr, 4);
            iArr[0][1] = iO12;
            int iO13 = u.O(bArr, 8);
            iArr[0][2] = iO13;
            int iO14 = u.O(bArr, 12);
            iArr[0][3] = iO14;
            int iO15 = u.O(bArr, 16);
            iArr[1][0] = iO15;
            int iO16 = u.O(bArr, 20);
            iArr[1][1] = iO16;
            int iO17 = u.O(bArr, 24);
            iArr[1][2] = iO17;
            int iO18 = u.O(bArr, 28);
            iArr[1][3] = iO18;
            int i13 = 1;
            int i14 = 2;
            while (true) {
                int iSubWord3 = subWord(shift(iO18, 8)) ^ i13;
                i13 <<= i4;
                iO11 ^= iSubWord3;
                int[] iArr7 = iArr[i14];
                iArr7[0] = iO11;
                iO12 ^= iO11;
                iArr7[i4] = iO12;
                iO13 ^= iO12;
                iArr7[2] = iO13;
                iO14 ^= iO13;
                iArr7[c2] = iO14;
                i2 = i4;
                int i15 = i14 + 1;
                char c3 = c2;
                if (i15 >= 15) {
                    break;
                }
                iO15 ^= subWord(iO14);
                int[] iArr8 = iArr[i15];
                iArr8[0] = iO15;
                iO16 ^= iO15;
                iArr8[i2] = iO16;
                iO17 ^= iO16;
                iArr8[2] = iO17;
                iO18 ^= iO17;
                iArr8[c3] = iO18;
                i14 += 2;
                i4 = i2;
                c2 = c3;
            }
        }
        if (!z) {
            for (int i16 = i2; i16 < this.ROUNDS; i16++) {
                for (int i17 = 0; i17 < 4; i17++) {
                    int[] iArr9 = iArr[i16];
                    iArr9[i17] = inv_mcol(iArr9[i17]);
                }
            }
        }
        return iArr;
    }

    private static int inv_mcol(int i2) {
        int iShift = shift(i2, 8) ^ i2;
        int iFFmulX = i2 ^ FFmulX(iShift);
        int iFFmulX2 = iShift ^ FFmulX2(iFFmulX);
        return iFFmulX ^ (iFFmulX2 ^ shift(iFFmulX2, 16));
    }

    private static int mcol(int i2) {
        int iShift = shift(i2, 8);
        int i3 = i2 ^ iShift;
        return FFmulX(i3) ^ (iShift ^ shift(i3, 16));
    }

    private void packBlock(byte[] bArr, int i2) {
        int i3 = this.C0;
        bArr[i2] = (byte) i3;
        bArr[i2 + 1] = (byte) (i3 >> 8);
        bArr[i2 + 2] = (byte) (i3 >> 16);
        bArr[i2 + 3] = (byte) (i3 >> 24);
        int i4 = this.C1;
        bArr[i2 + 4] = (byte) i4;
        bArr[i2 + 5] = (byte) (i4 >> 8);
        bArr[i2 + 6] = (byte) (i4 >> 16);
        bArr[i2 + 7] = (byte) (i4 >> 24);
        int i5 = this.C2;
        bArr[i2 + 8] = (byte) i5;
        bArr[i2 + 9] = (byte) (i5 >> 8);
        bArr[i2 + 10] = (byte) (i5 >> 16);
        bArr[i2 + 11] = (byte) (i5 >> 24);
        int i6 = this.C3;
        bArr[i2 + 12] = (byte) i6;
        bArr[i2 + 13] = (byte) (i6 >> 8);
        bArr[i2 + 14] = (byte) (i6 >> 16);
        bArr[i2 + 15] = (byte) (i6 >> 24);
    }

    private static int shift(int i2, int i3) {
        return (i2 << (-i3)) | (i2 >>> i3);
    }

    private static int subWord(int i2) {
        byte[] bArr = S;
        return (bArr[(i2 >> 24) & 255] << 24) | (bArr[i2 & 255] & 255) | ((bArr[(i2 >> 8) & 255] & 255) << 8) | ((bArr[(i2 >> 16) & 255] & 255) << 16);
    }

    private void unpackBlock(byte[] bArr, int i2) {
        int i3 = bArr[i2] & 255;
        this.C0 = i3;
        int i4 = ((bArr[i2 + 1] & 255) << 8) | i3;
        this.C0 = i4;
        int i5 = i4 | ((bArr[i2 + 2] & 255) << 16);
        this.C0 = i5;
        this.C0 = i5 | (bArr[i2 + 3] << 24);
        int i6 = bArr[i2 + 4] & 255;
        this.C1 = i6;
        int i7 = ((bArr[i2 + 5] & 255) << 8) | i6;
        this.C1 = i7;
        int i8 = i7 | ((bArr[i2 + 6] & 255) << 16);
        this.C1 = i8;
        this.C1 = i8 | (bArr[i2 + 7] << 24);
        int i9 = bArr[i2 + 8] & 255;
        this.C2 = i9;
        int i10 = ((bArr[i2 + 9] & 255) << 8) | i9;
        this.C2 = i10;
        int i11 = i10 | ((bArr[i2 + 10] & 255) << 16);
        this.C2 = i11;
        this.C2 = i11 | (bArr[i2 + 11] << 24);
        int i12 = bArr[i2 + 12] & 255;
        this.C3 = i12;
        int i13 = ((bArr[i2 + 13] & 255) << 8) | i12;
        this.C3 = i13;
        int i14 = i13 | ((bArr[i2 + 14] & 255) << 16);
        this.C3 = i14;
        this.C3 = (bArr[i2 + 15] << 24) | i14;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return CLConstants.AES_KEY_VAULT_KEY;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof KeyParameter)) {
            c.t(b.c(cipherParameters, "invalid parameter passed to AES init - "));
        } else {
            this.WorkingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey(), z);
            this.forEncryption = z;
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i2, byte[] bArr2, int i3) {
        if (this.WorkingKey == null) {
            e.f("AES engine not initialised");
            return 0;
        }
        if (i2 + 16 > bArr.length) {
            d.y("input buffer too short");
            return 0;
        }
        if (i3 + 16 > bArr2.length) {
            d.x("output buffer too short");
            return 0;
        }
        boolean z = this.forEncryption;
        unpackBlock(bArr, i2);
        int[][] iArr = this.WorkingKey;
        if (z) {
            encryptBlock(iArr);
        } else {
            decryptBlock(iArr);
        }
        packBlock(bArr2, i3);
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
